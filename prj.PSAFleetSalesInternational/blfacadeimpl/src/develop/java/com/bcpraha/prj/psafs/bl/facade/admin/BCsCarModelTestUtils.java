package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;

/**
 * <p>
 * Title: {@link BCsCarModelTestUtils}
 * </p>
 * <p>
 * Description: The car model test utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.09.2019 9:28
 */
public final class BCsCarModelTestUtils {

	/**
	 * Fills {@link com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO}
	 *
	 * @param <T> the car model ITO type
	 * @param aCarModelITO ITO to fill
	 * @param aCarModelName the car model name
	 * @param aCarLineId the identifier of the car line
	 * @param aDescription the description
	 * @param aActive the active flag
	 * @param aYear the year
	 * @param aCarModelAttributeTestParameterList the list of car model attributes
	 * @param aCarModelFacade the car model facade
	 * @return the filled ITO
	 */
	public static <T extends BCigdCarModelITO> T fillCarModelITO(
			T aCarModelITO,
			String aCarModelName,
			BCcDataId aCarLineId,
			String aDescription,
			boolean aActive,
			Integer aYear,
			List<BCiCarModelAttributeTestParameter> aCarModelAttributeTestParameterList,
			BCiCarModelFacade aCarModelFacade) {

		BCiKeyValueOTO<String, String> defaultCarUtilizationKeyValueOTO = aCarModelFacade.getDefaultCarUtilization(aCarLineId);
		String carUtilizationCode = defaultCarUtilizationKeyValueOTO != null ? defaultCarUtilizationKeyValueOTO.getId() : null;

		aCarModelITO.setCarModelName(aCarModelName);
		aCarModelITO.setCarLineId(aCarLineId);
		aCarModelITO.setCarUtilization(carUtilizationCode);
		aCarModelITO.setDescription(aDescription);
		aCarModelITO.setActive(aActive);
		aCarModelITO.setYear(aYear);
		updateCarModelAttributeData(aCarModelITO, aCarModelAttributeTestParameterList);

		return aCarModelITO;
	}

	/**
	 * Updates the car model attribute data
	 *
	 * @param aCarModelITO the car model ITO
	 * @param aCarModelAttributeTestParameterList the list of the car model attributes
	 */
	public static void updateCarModelAttributeData(
			BCigdCarModelITO aCarModelITO,
			List<BCiCarModelAttributeTestParameter> aCarModelAttributeTestParameterList) {

		Map<BCnCarModelAttributeType, BCiCarModelAttributeTestParameter> carModelAttributeTestParameterMap =
				aCarModelAttributeTestParameterList == null ? Collections.emptyMap() : aCarModelAttributeTestParameterList.stream()
						.collect(Collectors.toMap(BCiCarModelAttributeTestParameter::getCarModelAttributeType, e -> e));

		aCarModelITO.setCarBody(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.BODY)));
		aCarModelITO.setCarDesign(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.DESIGN)));
		aCarModelITO.setCarEngine(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.ENGINE)));
		aCarModelITO.setCarGearBox(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.GEAR_BOX)));
		aCarModelITO.setCarCountry(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.COUNTRY)));
		aCarModelITO.setCarCustomerSegment(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT)));
		aCarModelITO.setCarModelYear(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.MODEL_YEAR)));
		aCarModelITO.setCarFuel(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.FUEL)));
		aCarModelITO.setCommercialCarModel(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL)));
		aCarModelITO.setCommercialCarModelVersion(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION)));
		aCarModelITO.setLogisticCarModelVersion(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION)));
		aCarModelITO.setCarSerie(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.SERIE)));
		aCarModelITO.setCarSpecialSerie(createCarModelAttributeITO(carModelAttributeTestParameterMap.get(BCnCarModelAttributeType.SPECIAL_SERIE)));
	}

	/**
	 * Creates the car model attribute ITO
	 *
	 * @param aCarModelAttributeTestParameter the car model attribute parameter
	 * @return the car model attribute ITO
	 */
	private static BCiCarModelAttributeITO createCarModelAttributeITO(BCiCarModelAttributeTestParameter aCarModelAttributeTestParameter) {

		BCcgdCarModelAttributeITO carModelAttributeITO = new BCcgdCarModelAttributeITO();

		if (aCarModelAttributeTestParameter == null) {
			carModelAttributeITO.setCarModelAttributeAssignmentType(BCnCarModelAttributeAssignmentType.IGNORE);
			carModelAttributeITO.setValueList(null);
		}
		else {
			carModelAttributeITO.setCarModelAttributeAssignmentType(aCarModelAttributeTestParameter.getAssignmentType());
			carModelAttributeITO.setValueList(aCarModelAttributeTestParameter.getValueList());
		}

		return carModelAttributeITO;
	}

}
