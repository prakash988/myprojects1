package com.bcpraha.common.common.datamng.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

/**
 * <p>
 * Title: {@link Numeric}
 * </p>
 * <p>
 * Description: Numeric annotation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 08.12.2023 14:12
 */
@Target({ ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(
		validatedBy = { BCcNumericValidator.class}
)
@Documented
public @interface Numeric {
	/**
	 * @return Set a message or localization key.
	 */
	String message() default "Numeric constraints violated, defined precision exceeded.Expected precision [{precision}], scale [{scale}]";

	/**
	 * @return Groups
	 */
	Class<?>[] groups() default {};

	/**
	 * @return Payload
	 */
	Class<? extends Payload>[] payload() default {};

	/**
	 * @return precision of the number
	 */
	int precision();

	/**
	 * @return scale of the number
	 */
	int scale();
}
