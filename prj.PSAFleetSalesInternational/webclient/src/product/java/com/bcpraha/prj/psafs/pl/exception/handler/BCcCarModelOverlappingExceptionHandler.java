package com.bcpraha.prj.psafs.pl.exception.handler;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.common.common.metadata.BCcgCommonTOMetadata;
import com.bcpraha.common.spring.web.exception.handler.BCcLocalizedExceptionHandler;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelOverlappingException;
import com.bcpraha.prj.psafs.pl.to.exception.BCnExceptionCustomMessageType;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCcgdCarModelOverlappingExceptionDataOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCcgdCarModelOverlappingInfoOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCcgdCarModelOverlappingPeriodOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCiCarModelOverlappingExceptionDataOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCiCarModelOverlappingInfoOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCiCarModelOverlappingPeriodOTO;
import com.bcpraha.prj.psafs.pl.to.exception.car.BCigdCarModelOverlappingExceptionDataOTO;

/**
 * <p>
 * Title: {@link BCcCarModelOverlappingExceptionHandler}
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
public class BCcCarModelOverlappingExceptionHandler extends BCcLocalizedExceptionHandler {

	@Override
	public Boolean matches(Exception aException) {
		return aException instanceof BCxCarModelOverlappingException;
	}

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {
		BCxCarModelOverlappingException exception = (BCxCarModelOverlappingException) aException;

		Map<String, Object> modelMap = super.handleException(aException, aExceptionLogNumber);
		//initializeExceptionModel(modelMap, aExceptionLogNumber, exception.getMessageType());

		BCiCarModelOverlappingExceptionDataOTO carModelOverlappingExceptionDataOTO = fillCarModelOverlappingExceptionDataOTO(
				new BCcgdCarModelOverlappingExceptionDataOTO(),
				exception);
		modelMap.put(BCcgCommonTOMetadata.REQUEST_REQUEST_RESPONSE_OTO.CUSTOM_MESSAGE_DATA, carModelOverlappingExceptionDataOTO);
		modelMap.put(
				BCcgCommonTOMetadata.REQUEST_REQUEST_RESPONSE_OTO.CUSTOM_MESSAGE_CODE,
				BCnExceptionCustomMessageType.CAR_MODEL_OVERLAPPING);

		return modelMap;
	}

	private BCiCarModelOverlappingExceptionDataOTO fillCarModelOverlappingExceptionDataOTO(
			BCigdCarModelOverlappingExceptionDataOTO aCarModelOverlappingExceptionDataOTO,
			BCxCarModelOverlappingException aException) {

		List<BCxCarModelOverlappingException.BCcOverlappingPeriod> overlappingPeriodList = aException.getOverlappingPeriodList();
		List<BCiCarModelOverlappingPeriodOTO> carModelOverlappingPeriodList;
		if (overlappingPeriodList == null) {
			carModelOverlappingPeriodList = Collections.emptyList();
		}
		else {
			carModelOverlappingPeriodList = overlappingPeriodList.stream().map(aCarModelPeriod -> {

				List<BCiCarModelOverlappingInfoOTO> carModelOverlappingInfoList = aCarModelPeriod.getCarModelList().stream().map(aCarModel -> {
					BCcgdCarModelOverlappingInfoOTO carModelOverlappingInfoOTO = new BCcgdCarModelOverlappingInfoOTO();
					carModelOverlappingInfoOTO.setCarModelName(aCarModel.getCarModelName());
					carModelOverlappingInfoOTO.setCarModelCode(aCarModel.getCarModelCode());
					carModelOverlappingInfoOTO.setStartDate(aCarModel.getStartDate());
					carModelOverlappingInfoOTO.setEndDate(aCarModel.getEndDate());
					return carModelOverlappingInfoOTO;
				}).collect(Collectors.toList());

				BCcgdCarModelOverlappingPeriodOTO carModelOverlappingPeriodOTO = new BCcgdCarModelOverlappingPeriodOTO();
				carModelOverlappingPeriodOTO.setStartDate(aCarModelPeriod.getStartDate());
				carModelOverlappingPeriodOTO.setEndDate(aCarModelPeriod.getEndDate());
				carModelOverlappingPeriodOTO.setCarModelList(carModelOverlappingInfoList);

				return carModelOverlappingPeriodOTO;
			}).collect(Collectors.toList());
		}

		aCarModelOverlappingExceptionDataOTO.setMessage(aException.getCustomMessage());
		aCarModelOverlappingExceptionDataOTO.setSuggestion(aException.getSuggestion());
		aCarModelOverlappingExceptionDataOTO.setPeriodList(carModelOverlappingPeriodList);

		return aCarModelOverlappingExceptionDataOTO;
	}

}
