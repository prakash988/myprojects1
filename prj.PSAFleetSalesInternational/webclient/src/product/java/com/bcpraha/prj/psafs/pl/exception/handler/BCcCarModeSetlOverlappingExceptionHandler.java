package com.bcpraha.prj.psafs.pl.exception.handler;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.common.common.metadata.BCcgCommonTOMetadata;
import com.bcpraha.common.spring.web.exception.handler.BCcAbstractExceptionHandler;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelSetOverlappingException;
import com.bcpraha.prj.psafs.pl.to.exception.BCnExceptionCustomMessageType;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCcgdCarModelSetOverlappingExceptionDataOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCcgdCarModelSetOverlappingInfoOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCiCarModelSetOverlappingExceptionDataOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCiCarModelSetOverlappingInfoOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCigdCarModelSetOverlappingExceptionDataOTO;

/**
 * <p>
 * Title: {@link BCcCarModeSetlOverlappingExceptionHandler}
 * </p>
 * <p>
 * Description: Car model overlapping exception handler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2021 15:56
 */
public class BCcCarModeSetlOverlappingExceptionHandler extends BCcAbstractExceptionHandler {

	@Override
	public Boolean matches(Exception aException) {
		return aException instanceof BCxCarModelSetOverlappingException;
	}

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {
		BCxCarModelSetOverlappingException exception = (BCxCarModelSetOverlappingException) aException;

		Map<String, Object> modelMap = new HashMap<>();
		initializeExceptionModel(modelMap, aExceptionLogNumber, exception.getMessageType());

		BCiCarModelSetOverlappingExceptionDataOTO carModelSetOverlappingExceptionDataOTO = fillCarModelSetOverlappingExceptionDataOTO(
				new BCcgdCarModelSetOverlappingExceptionDataOTO(),
				exception);
		modelMap.put(BCcgCommonTOMetadata.REQUEST_REQUEST_RESPONSE_OTO.CUSTOM_MESSAGE_DATA, carModelSetOverlappingExceptionDataOTO);
		modelMap.put(
				BCcgCommonTOMetadata.REQUEST_REQUEST_RESPONSE_OTO.CUSTOM_MESSAGE_CODE,
				BCnExceptionCustomMessageType.CAR_MODEL_SET_OVERLAPPING);

		return modelMap;
	}

	private BCiCarModelSetOverlappingExceptionDataOTO fillCarModelSetOverlappingExceptionDataOTO(
			BCigdCarModelSetOverlappingExceptionDataOTO aCarModelOverlappingExceptionDataOTO,
			BCxCarModelSetOverlappingException aException) {

		List<BCxCarModelSetOverlappingException.BCcCarModelSet> carModelSetList = aException.getCarModelSetList();
		List<BCiCarModelSetOverlappingInfoOTO> carModelSetOverlappingInfoList;
		if (carModelSetList == null) {
			carModelSetOverlappingInfoList = Collections.emptyList();
		}
		else {
			carModelSetOverlappingInfoList = carModelSetList.stream().map(aCarModelSet -> {

				BCcgdCarModelSetOverlappingInfoOTO carModelSetOverlappingInfoOTO = new BCcgdCarModelSetOverlappingInfoOTO();

				carModelSetOverlappingInfoOTO.setCarModelSetCode(aCarModelSet.getCarModelSetCode());
				carModelSetOverlappingInfoOTO.setCarModelSetName(aCarModelSet.getCarModelSetName());

				return carModelSetOverlappingInfoOTO;
			}).collect(Collectors.toList());
		}

		aCarModelOverlappingExceptionDataOTO.setMessage(aException.getCustomMessage());
		aCarModelOverlappingExceptionDataOTO.setSuggestion(aException.getSuggestion());
		aCarModelOverlappingExceptionDataOTO.setCarModelSetList(carModelSetOverlappingInfoList);

		return aCarModelOverlappingExceptionDataOTO;
	}

}
