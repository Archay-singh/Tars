package com.traffsys.audit;
import java.lang.reflect.Field;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import com.traffsys.entity.AuditLog;
import com.traffsys.serviceImpl.AuditService;
import com.traffsys.util.KeycloakUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

	private final HttpServletRequest request;
	private final AuditService auditService;
	private final KeycloakUtil keycloakUtil;

	@Around("@annotation(auditable)")
	public Object audit(ProceedingJoinPoint pjp, Auditable auditable) throws Throwable {

		Object result;
		try {
			result = pjp.proceed();
		} catch (Exception ex) {
			throw ex; // don't log failed business ops
		}

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		String username = keycloakUtil.getUsername(auth);
		String userIdStr = keycloakUtil.getUserId(auth);

		Integer actionBy = null;
		if (userIdStr != null) {
			actionBy = userIdStr.hashCode(); // OR store as String in DB (better)
		}

		String ip = request.getHeader("X-Forwarded-For");
		if (ip == null)
			ip = request.getRemoteAddr();

		String message = "";
		if (!auditable.successMessage().isEmpty()) {
			message = buildMessage(auditable.successMessage(), pjp.getArgs(), result, username);
		}
		if (!auditable.failMessage().isEmpty()) {
			message = buildMessage(auditable.failMessage(), pjp.getArgs(), result, username);
		}

		Long recordId = extractRecordId(pjp.getArgs());

		AuditLog log = AuditLog.builder().action(auditable.action().name()).actionOn(auditable.actionOn().name())
				.actionBy(actionBy).actionByUser(username).ipAddress(ip).message(message).recordId(recordId).build();
		auditService.save(log);

		return result;
	}

	private String buildMessage(String template, Object[] args, Object result, String actor) {

		String msg = template.replace("{actor}", actor);

// {0}, {1}
		for (int i = 0; i < args.length; i++) {
			msg = msg.replace("{" + i + "}", String.valueOf(args[i]));
		}

// {0.field}, {1.field}
		msg = resolveArgFields(msg, args);

// {result.field}
		if (result != null) {
			msg = resolveResultFields(msg, result);
		}

		return msg;
	}

	private String resolveArgFields(String msg, Object[] args) {

	    Pattern pattern = Pattern.compile("\\{(\\d+)\\.([a-zA-Z0-9_]+)}");
	    Matcher matcher = pattern.matcher(msg);

	    while (matcher.find()) {
	        int argIndex = Integer.parseInt(matcher.group(1));
	        String fieldName = matcher.group(2);

	        Object arg = args[argIndex];
	        Object value = readField(arg, fieldName);

	        msg = msg.replace(
	                "{" + argIndex + "." + fieldName + "}",
	                value != null ? value.toString() : "null"
	        );
	    }
	    return msg;
	}

	private String resolveResultFields(String msg, Object result) {
		Pattern pattern = Pattern.compile("\\{result\\.([a-zA-Z0-9_]+)}");
		Matcher matcher = pattern.matcher(msg);

		while (matcher.find()) {
			String fieldName = matcher.group(1);
			Object value = readField(result, fieldName);
			msg = msg.replace("{result." + fieldName + "}", value != null ? value.toString() : "null");
		}
		return msg;
	}

	private Object readField(Object obj, String fieldName) {
		try {
			Field field = obj.getClass().getDeclaredField(fieldName);
			field.setAccessible(true);
			return field.get(obj);
		} catch (Exception e) {
			return null;
		}
	}

	private Long extractRecordId(Object[] args) {
		for (Object arg : args) {
			if (arg instanceof Long) {
				return (Long) arg;
			}
		}
		return null;
	}

//    private Long extractRecordIdFromResult(Object result) {
//
//        if (result instanceof ResponseEntity<?> response) {
//            Object body = response.getBody();
//
//            if (body instanceof ApiResponse api && api.getData() instanceof MChallanReason r) {
//                return r.getId().longValue();
//            }
//        }
//
//        return null;
//    }
}
