package com.bcpraha.prj.psafs.pl.exception.handler;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.metadata.BCcgCommonTOMetadata;
import com.bcpraha.common.spring.web.exception.handler.BCcAbstractExceptionHandler;
import com.bcpraha.prj.psafs.bl.common.protocol.BCxProtocolReleasingException;
import com.bcpraha.prj.psafs.pl.to.exception.BCnExceptionCustomMessageType;
import com.bcpraha.prj.psafs.pl.to.exception.protocol.BCcgdProtocolReleasingExceptionDataOTO;
import com.bcpraha.prj.psafs.pl.to.exception.protocol.BCigdProtocolReleasingExceptionDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolReleasingExceptionHandler}
 * </p>
 * <p>
 * Description: Protocol relasing exception handler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2021 15:12
 */
public class BCcProtocolReleasingExceptionHandler extends BCcAbstractExceptionHandler {

	@Override
	public Boolean matches(Exception aException) {
		return aException instanceof BCxProtocolReleasingException;
	}

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {
		BCxProtocolReleasingException exception = (BCxProtocolReleasingException) aException;

		Map<String, Object> modelMap = new HashMap<>();
		initializeExceptionModel(modelMap, aExceptionLogNumber, exception.getMessageType());

		BCigdProtocolReleasingExceptionDataOTO protocolReleasingExceptionDataOTO = fillProtocolReleasingExceptionDataOTO(
				new BCcgdProtocolReleasingExceptionDataOTO(),
				exception);
		modelMap.put(BCcgCommonTOMetadata.REQUEST_REQUEST_RESPONSE_OTO.CUSTOM_MESSAGE_DATA, protocolReleasingExceptionDataOTO);
		modelMap.put(
				BCcgCommonTOMetadata.REQUEST_REQUEST_RESPONSE_OTO.CUSTOM_MESSAGE_CODE,
				BCnExceptionCustomMessageType.PROTOCOL_RELEASING);

		return modelMap;
	}

	private BCigdProtocolReleasingExceptionDataOTO fillProtocolReleasingExceptionDataOTO(
			BCigdProtocolReleasingExceptionDataOTO aProtocolReleasingExceptionDataOTO,
			BCxProtocolReleasingException aException) {

		aProtocolReleasingExceptionDataOTO.setTitle(aException.getTitle());
		aProtocolReleasingExceptionDataOTO.setMessage(aException.getCustomMessage());
		aProtocolReleasingExceptionDataOTO.setProblemList(aException.getProblemList());
		return aProtocolReleasingExceptionDataOTO;
	}
}
