package com.bcpraha.prj.psafs.pl.exception.handler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.web.exception.handler.BCcAbstractExceptionHandler;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;
import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.common.util.common.BCsExceptionUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCcAuthenticationExceptionHandler}
 * </p>
 * <p>
 * Description: Authentication exception handler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2020 17:11
 */
public class BCcAuthenticationExceptionHandler extends BCcAbstractExceptionHandler {

	@Override
	public Boolean matches(Exception aException) {
		return aException instanceof AuthenticationException;
	}

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {

		Map<String, Object> modelMap = new HashMap<>();
		initializeExceptionModel(modelMap, aExceptionLogNumber, BCnMessageType.ERROR);

		Object responseMsg;
		if (aException instanceof InternalAuthenticationServiceException) {
			BCcKeyValuePair<List<String>, BCnMessageType> consolidatedMsgs = BCsExceptionUtils.collectLocalizedErrorMessages(aException);
			initializeExceptionModel(modelMap, aExceptionLogNumber, consolidatedMsgs.getValue());
			responseMsg = consolidatedMsgs.getKey();
		}
		else if (aException instanceof OAuth2AuthenticationException) {
			OAuth2AuthenticationException oAuth2AuthenticationException = (OAuth2AuthenticationException) aException;
			if (oAuth2AuthenticationException.getError().getDescription() != null) {
				responseMsg = oAuth2AuthenticationException.getError().getDescription();
			}
			else {
				responseMsg = BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_FATAL_TEXT);
			}
		}
		else {
			responseMsg = BCsLocalizator.getText(BCrgPSAFSBundle.WEBCLIENT_AUTHENTICATION_ERROR);
		}

		modelMap.put(
				BCsJsonSerializerConstants.RESPONSE_MSG,
				responseMsg);

		return modelMap;
	}
}
