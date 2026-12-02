package com.traffsys.audit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.traffsys.appConstant.AuditAction;
import com.traffsys.appConstant.AuditActionOn;


@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditable {

	AuditAction action();
    AuditActionOn actionOn();
    String recordId() default "";
    String successMessage() default "";
	String failMessage() default ""; // User {actor} updated user {0}
}
