package com.traffsys.exception;
import java.nio.file.NoSuchFileException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.hibernate.MappingException;
import org.hibernate.type.SerializationException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.jwt.JwtValidationException;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.transaction.UnexpectedRollbackException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import com.traffsys.appConstant.APPSTATUSCODE;
import com.traffsys.dto.ApiResponse;
import com.traffsys.util.AppMsg;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.InvalidDefinitionException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	/** NOT IN USE **/
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(WebExchangeBindException.class)
	ApiResponse invalidRequestErrorHandler(WebExchangeBindException ex, ServerWebExchange exchange) {
		log.error("Invalid request exception occurred", ex);
		var errors = ex.getFieldErrors().stream().collect(Collectors.toMap(FieldError::getField,
				DefaultMessageSourceResolvable::getDefaultMessage, (existing, replacement) -> existing // in case of
																										// duplicate
																										// field errors
		));
		ApiResponse errorResponse = ApiResponse.builder().message(AppMsg.BAD_REQUEST).status(APPSTATUSCODE.FAIL.label)
				.requestId(exchange.getRequest().getId()).error(errors).build();
		return errorResponse;
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(IllegalArgumentException.class)
	public ApiResponse handleIllegalArgument(IllegalArgumentException ex) {
		log.error(ex.getMessage(), ex);
		return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message("Invalid argument").error(ex.getMessage())
				.build();
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@ExceptionHandler(ResourceNotFoundException.class)
	public ApiResponse handleResourceNotFoundException(ResourceNotFoundException ex) {
		log.error(ex.getMessage());
		return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label)
				.message(ex.getMessage())
				.data(Collections.emptyList())
				.error(ex.getMessage())
				.build();
	}
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(BadRequestExp.class)
	public ApiResponse handleBadRequestExp(BadRequestExp ex) {
		log.error(ex.getMessage(), ex);
		return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(ex.getMessage()).error(ex.getMessage())
				.build();
	}
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(AppException.class)
	public ApiResponse handleAppException(AppException ex) {
		log.error(ex.getMessage(), ex);
		return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(ex.getMessage()).error(ex.getMessage())
				.build();
	}

	@ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ApiResponse httpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException ex) {
		log.error("Http Request Method Not Supported Exception : {}", ex.getMessage());
		return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message("Method not allowed").build();
	}
	
	@ExceptionHandler(StorageException.class)
	public ResponseEntity<ApiResponse> handleStorageException(StorageException ex) {
		if(ex.getMessage().equals(AppMsg.EVIDENCE_NOT_PRESENT)) {
			return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.builder().status(APPSTATUSCODE.FAIL.label)
					.message(ex.getMessage()).build());
		}
		log.error(ex.getMessage(), ex);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.builder().status(APPSTATUSCODE.FAIL.label)
				.message(ex.getMessage()).build());
	}

	@ResponseStatus(HttpStatus.CONFLICT)
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ApiResponse handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
		log.error(ex.getMessage(), ex);
		String message = ex.getLocalizedMessage() != null ? ex.getLocalizedMessage() : ex.getMessage();
		String userMessage = message;
		if (message != null && message.contains("Duplicate entry")) {
			// Extract "Duplicate entry 'value'"
			int endIndex = message.indexOf("for key");
			if (endIndex > 0) {
				userMessage = message.substring(0, endIndex).trim();
			}
			if (userMessage.startsWith("(conn=")) {
				int startIndex = userMessage.indexOf(") ");
				if (startIndex > 0) {
					userMessage = userMessage.substring(startIndex + 2).trim();
				}
			} else if (userMessage.contains("(conn=")) {
				int startIndex = userMessage.indexOf(") ");
				if (startIndex > 0) {
					userMessage = userMessage.substring(startIndex + 2).trim();
				}
			}
		}

		Map<String, Object> error = new HashMap<>();
		error.put("error", "DBCV:001");
		return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(userMessage).error(error).build();
	}

	@ResponseStatus(HttpStatus.CONFLICT)
	@ExceptionHandler(SQLIntegrityConstraintViolationException.class)
	public ApiResponse handleSqlConstraintViolation(SQLIntegrityConstraintViolationException ex) {
		log.error(ex.getMessage(), ex);
		String message = ex.getLocalizedMessage() != null ? ex.getLocalizedMessage() : ex.getMessage();
		String userMessage = message;
		if (message != null && message.contains("Duplicate entry")) {
			// Extract "Duplicate entry 'value'"
			int endIndex = message.indexOf("for key");
			if (endIndex > 0) {
				userMessage = message.substring(0, endIndex).trim();
			}
			if (userMessage.startsWith("(conn=")) {
				int startIndex = userMessage.indexOf(") ");
				if (startIndex > 0) {
					userMessage = userMessage.substring(startIndex + 2).trim();
				}
			}
		}

		Map<String, Object> error = new HashMap<>();
		error.put("error", "DBCV:002");
		error.put("message", ex.getMessage());
		return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(userMessage).error(error).build();
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ApiResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getAllErrors().forEach(error -> {
			String fieldName = ((FieldError) error).getField();
			String errorMessage = error.getDefaultMessage();
			errors.put(fieldName, errorMessage);
		});
		ApiResponse response = ApiResponse.builder().message(AppMsg.FAIL).status(APPSTATUSCODE.FAIL.label).error(errors)
				.build();
		log.error(ex.getMessage(), ex);
		return response;
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(ConstraintViolationException.class)
	public ApiResponse handleConstraintViolation(ConstraintViolationException ex) {
		Map<String, String> errors = new HashMap<>();
		ex.getConstraintViolations().forEach(error -> {
			String fieldName = StreamSupport.stream(error.getPropertyPath().spliterator(), false)
					.reduce((first, second) -> second).orElse(null).toString();
			String errorMessage = error.getMessage();
			errors.put(fieldName, errorMessage);
		});
		ApiResponse response = ApiResponse.builder().message(AppMsg.FAIL).status(APPSTATUSCODE.FAIL.label).error(errors)
				.build();
		if(!ex.getMessage().contains("insert into violations"))
			log.error(ex.getMessage(), ex);
		return response;
	}

	/****/
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	@ExceptionHandler(LockedException.class)
	public ApiResponse handleLockedException(LockedException ex) {
		return ApiResponse.builder().message(AppMsg.ACCOUNT_LOCKED).status(APPSTATUSCODE.FAIL.label)
				.error(ex.getMessage()).build();
	}

	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	@ExceptionHandler(DisabledException.class)
	public ApiResponse handleDisabledException(DisabledException ex) {
		return ApiResponse.builder().message(AppMsg.ACCOUNT_DISABLED).status(APPSTATUSCODE.FAIL.label)
				.error(ex.getMessage()).build();
	}

	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	@ExceptionHandler(BadCredentialsException.class)
	public ApiResponse handleBadCredentialsException(BadCredentialsException ex) {
		return ApiResponse.builder().message(AppMsg.BAD_CREDENTIALS).status(APPSTATUSCODE.FAIL.label)
				.error(AppMsg.BAD_CREDENTIALS).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(MessagingException.class)
	public ApiResponse handleMessagingException(MessagingException ex) {
		return ApiResponse.builder().message(AppMsg.BAD_CREDENTIALS).status(APPSTATUSCODE.FAIL.label)
				.error(ex.getMessage()).build();
	}

	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	@ExceptionHandler(OAuth2AuthenticationException.class)
	public ApiResponse handleOAuth2AuthenticationException(OAuth2AuthenticationException ex) {
		log.error("OAUTH-EXP", ex);
		if ("invalid_grant".equals(ex.getError().getErrorCode())) {
			return ApiResponse.builder().message(AppMsg.BAD_CREDENTIALS).status(APPSTATUSCODE.FAIL.label)
					.error(ex.getMessage()).build();
		}
		return ApiResponse.builder().message(AppMsg.BAD_CREDENTIALS).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	@ExceptionHandler(InvalidBearerTokenException.class)
	public ApiResponse handleInvalidBearerTokenException(InvalidBearerTokenException ex) {
		log.error("TOKEN-EXP", ex);
		return ApiResponse.builder().message(AppMsg.BAD_CREDENTIALS).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	@ExceptionHandler(JwtValidationException.class)
	public ApiResponse handleInvalidBearerTokenException(JwtValidationException ex) {
		log.error("TOKEN-EXP", ex);
		return ApiResponse.builder().message(AppMsg.BAD_CREDENTIALS).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ApiResponse handleHttpMessageNotReadableException(HttpMessageNotReadableException ex, HttpServletRequest request) {
		if(request.getRequestURI().contains("vio/violations"))
			log.error("Invalid JSON request for URI: {} Error -> [{}]", request.getRequestURI(), ex.getMessage());
		else
			log.error("Invalid JSON request for URI: {}", request.getRequestURI(), ex);

		Map<String, Object> response = new HashMap<>();

		// Extract the root cause to get detailed parsing issue
		Throwable rootCause = ex.getRootCause();
		if (rootCause != null) {
			response.put("message", rootCause.getMessage());

			// Try to extract the field/key causing the error (Jackson specific)
			if (rootCause instanceof com.fasterxml.jackson.databind.JsonMappingException mappingEx) {
				List<String> fieldNames = mappingEx.getPath().stream()
						.map(ref -> ref.getFieldName() != null ? ref.getFieldName() : String.valueOf(ref.getIndex()))
						.toList();

				response.put("invalidField", String.join(".", fieldNames));
			}
		}

		return ApiResponse.builder().message(AppMsg.BAD_REQUEST).status(APPSTATUSCODE.FAIL.label).error(response)
				.build();

	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(InvalidDataAccessResourceUsageException.class)
	public ApiResponse invalidDataAccessResourceUsageException(InvalidDataAccessResourceUsageException ex) {
		log.error("InvalidDataAccessResourceUsageException", ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	//
	/*
	 * @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	 * 
	 * @ExceptionHandler(RedisConnectionFailureException.class) public ApiResponse
	 * redisConnectionFailureException(RedisConnectionFailureException ex) {
	 * log.error("Redis Connection Failure Exception : ", ex.getMessage(), ex);
	 * return
	 * ApiResponse.builder().message(AppMsg.REDIS_ERROR).status(APPSTATUSCODE.FAIL.
	 * label).build(); }
	 */

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(SerializationException.class)
	public ApiResponse serializationException(SerializationException ex) {
		log.error("Redis Serialization Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.REDIS_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(HttpMessageNotWritableException.class)
	public ApiResponse httpMessageNotWritableException(HttpMessageNotWritableException ex) {
		log.error("Http Message Not Writable Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(IllegalStateException.class)
	public ApiResponse illegalStateException(IllegalStateException ex) {
		log.error("Illegal State Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(ObjectOptimisticLockingFailureException.class)
	public ApiResponse objectOptimisticLockingFailureException(ObjectOptimisticLockingFailureException ex) {
		log.error("Object Optimistic Locking Failure Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.NO_CONTENT)
	@ExceptionHandler(NoSuchFileException.class)
	public ApiResponse noSuchFileException(NoSuchFileException ex) {
		log.error("No Such File Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.RESOURCE_NOT_FOUND).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(InvalidDefinitionException.class)
	public ApiResponse invalidDefinitionException(InvalidDefinitionException ex) {
		log.error("Invalid Definition Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(NullPointerException.class)
	public ApiResponse nullPointerException(NullPointerException ex) {
		log.error("Null Pointer Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(MappingException.class)
	public ApiResponse mappingExceptionMapper(MappingException ex) {
		log.error("Mapping Exception Mapper : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(org.springframework.dao.InvalidDataAccessApiUsageException.class)
	public ApiResponse invalidDataAccessApiUsageExceptionSq(InvalidDataAccessApiUsageException ex) {
		log.error("Invalid Data Access Api Usage Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.INTERNAL_SERVER_ERROR).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ApiResponse missingServletRequestParameterException(MissingServletRequestParameterException ex) {
		String paramName = ex.getParameterName();
		log.error("Missing Servlet Request Parameter Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(String.format("Missing required request parameter: %s", paramName))
				.status(APPSTATUSCODE.FAIL.label).error(AppMsg.BAD_REQUEST).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(RuntimeException.class)
	public ApiResponse runtimeException(RuntimeException ex) {
		log.error("Runtime Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message("INTERNAL_SERVER_ERROR").status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(PropertyReferenceException.class)
	public ApiResponse propertyReferenceException(PropertyReferenceException ex) {
		log.error("Property Reference Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.BAD_REQUEST).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(OutOfMemoryError.class)
	public ApiResponse outOfMemoryError(OutOfMemoryError ex) {
		log.error("Out Of Memory Error : ", ex.getMessage(), ex);
		return ApiResponse.builder().message("OUT_OF_MEMORY").status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(UnexpectedRollbackException.class)
	public ApiResponse unexpectedRollbackException(UnexpectedRollbackException ex) {
		log.error("Unexpected Rollback Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(AppMsg.FAIL).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.OK)
	@ExceptionHandler(VahanException.class)
	public ApiResponse vahanException(VahanException ex) {
		log.error("Vahan Error : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(ex.getMessage()).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ExceptionHandler(NetException.class)
	public ApiResponse handleNetException(NetException ex) {
		log.error("Net Exception [Error while calling external API] : ", ex.getMessage(), ex);
		return ApiResponse.builder().message(ex.getMessage()).status(APPSTATUSCODE.FAIL.label).build();
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
	public ApiResponse httpMediaTypeNotAcceptableException(HttpMediaTypeNotAcceptableException ex) {
		log.error("Http Media Type Not Acceptable Exception : ", ex.getMessage(), ex);
		return ApiResponse.builder().message("Media Type Not Acceptable").status(APPSTATUSCODE.FAIL.label).build();
	}

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<ApiResponse> responseStatusException(ResponseStatusException ex) {
		log.error("Net Exception [Error while calling external API] : ", ex.getMessage(), ex);
		HttpStatusCode status = ex.getStatusCode();
		String message = (status instanceof HttpStatus httpStatus) ? httpStatus.getReasonPhrase()
				: "Failed to get response";
		Object errorBody;
		try {
			errorBody = new ObjectMapper().readTree(ex.getReason());
		} catch (Exception e) {
			errorBody = ex.getReason();
		}
		return ResponseEntity.status(ex.getStatusCode()).body(ApiResponse.builder().status(APPSTATUSCODE.FAIL.label)
				.message("E-N01:" + message).error(errorBody).build());

	}
	
	
}
