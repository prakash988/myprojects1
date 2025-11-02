package com.bcpraha.common.common.datamng.annotation;

import java.math.BigDecimal;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * <p>
 * Title: {@link BCcNumericValidator}
 * </p>
 * <p>
 * Description: Numeric validator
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
public class BCcNumericValidator implements ConstraintValidator<Numeric, Number> {

	private int precision;
	private int scale;

	/**
	 * Constructs {@link BCcNumericValidator}
	 */
	public BCcNumericValidator() {
	}

	/**
	 * Initialization
	 *
	 * @param aConstraintAnnotation aConstraintAnnotation concrete annotation
	 */
	@Override
	public void initialize(Numeric aConstraintAnnotation) {
		precision = aConstraintAnnotation.precision();
		scale = aConstraintAnnotation.scale();
	}

	/**
	 * Checking logic
	 *
	 * @param aNumber number to be validated
	 * @param aConstraintValidatorContext constraint validator context
	 * @return true if the validated number satisfies numeric constraints (the precision according to its fixed scale), false otherwise
	 */
	@Override
	public boolean isValid(Number aNumber, ConstraintValidatorContext aConstraintValidatorContext) {

		if (aNumber == null) {
			return true;
		}

		BigDecimal bigDecimalNumber;
		if (aNumber instanceof BigDecimal) {
			bigDecimalNumber = (BigDecimal) aNumber;
		}
		else {
			bigDecimalNumber = (new BigDecimal(aNumber.toString())).stripTrailingZeros();
		}

		boolean valid = precision >= bigDecimalNumber.precision() - bigDecimalNumber.scale() + scale;
		return valid;
	}

}
