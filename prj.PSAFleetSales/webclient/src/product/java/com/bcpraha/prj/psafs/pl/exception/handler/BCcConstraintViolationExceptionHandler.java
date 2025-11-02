package com.bcpraha.prj.psafs.pl.exception.handler;

import java.util.HashMap;
import java.util.Map;

import javax.validation.ConstraintViolationException;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.BCsLogUtils;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.exception.handler.BCcAbstractExceptionHandler;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;

/**
 * <p>
 * Title: {@link BCcConstraintViolationExceptionHandler}
 * </p>
 * <p>
 * Description: Constraint violation exception handler implementation. Needed for Hibernate
 * validator 5.1.x since it does not show the violations by itself.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Mar 19, 2015 1:12:10 PM
 * @version $Rev$
 */
public class BCcConstraintViolationExceptionHandler extends BCcAbstractExceptionHandler {

	@Override
	public Boolean matches(Exception aException) {
		return aException instanceof ConstraintViolationException || aException instanceof org.hibernate.exception.ConstraintViolationException;
	}

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {

		if (aException instanceof ConstraintViolationException) {
			ConstraintViolationException e = (ConstraintViolationException) aException;
			BCsLogUtils.logErrorMessage(BCcConstraintViolationExceptionHandler.class, StringUtils.join(e.getConstraintViolations(), "\n"));
		}
		else if (aException instanceof org.hibernate.exception.ConstraintViolationException) {
			org.hibernate.exception.ConstraintViolationException e = (org.hibernate.exception.ConstraintViolationException) aException;
			BCsLogUtils.logErrorMessage(BCcConstraintViolationExceptionHandler.class, e.getLocalizedMessage());
		}

		Map<String, Object> modelMap = new HashMap<>();
		initializeExceptionModel(modelMap, aExceptionLogNumber, BCnMessageType.ERROR);
		modelMap.put(BCsJsonSerializerConstants.RESPONSE_MSG, BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_FATAL_TEXT));
		return modelMap;
	}

}
