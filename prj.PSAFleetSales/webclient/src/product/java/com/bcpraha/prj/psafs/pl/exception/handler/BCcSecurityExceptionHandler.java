package com.bcpraha.prj.psafs.pl.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.access.AccessDeniedException;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.exception.handler.BCcAbstractExceptionHandler;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;

/**
 * <p>
 * Title: {@link BCcSecurityExceptionHandler}
 * </p>
 * <p>
 * Description: {@link BCcSecurityExceptionHandler} exception handler.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 4.3.2013 21:53:49
 * @version $Rev: 209 $
 */
public class BCcSecurityExceptionHandler extends BCcAbstractExceptionHandler {

	@Override
	public Boolean matches(Exception aException) {
		return aException instanceof AccessDeniedException;
	}

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {
		Map<String, Object> modelMap = new HashMap<>();
		initializeExceptionModel(modelMap, aExceptionLogNumber, BCnMessageType.ERROR);
		modelMap.put(BCsJsonSerializerConstants.RESPONSE_MSG, BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_NOPERMISSION_TEXT));
		return modelMap;
	}

}
