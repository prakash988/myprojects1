package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelITO;

/**
 * <p>
 * Title: {@link BCsProtocolRequestWorkflowHelper}
 * </p>
 * <p>
 * Description: Protocol request workflow helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/1/2020 4:38 PM
 */
@Component
public final class BCsProtocolRequestWorkflowHelper {

	private static BCiProtocolRequestFacade protocolRequestFacade;

	private BCsProtocolRequestWorkflowHelper() {
	}

	/**
	 * @param aProtocolRequestFacade ...
	 */
	@Autowired
	public void setProtocolRequestFacade(BCiProtocolRequestFacade aProtocolRequestFacade) {
		protocolRequestFacade = aProtocolRequestFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiProtocolRequestFacade getProtocolRequestFacade() {
		return protocolRequestFacade;
	}

	/**
	 * @param aCarModelDetailForNew car model detail for new
	 * @param aDefaultCarLineId default car line id
	 * @param aDefaultCarName default car name
	 * @param aDefaultCarUtilization default car utilization
	 * @return car model ITO
	 */
	public static BCigdCarModelITO createCarModelITO(
			BCiCarModelDetailOTO aCarModelDetailForNew,
			BCcDataId aDefaultCarLineId,
			String aDefaultCarName,
			String aDefaultCarUtilization) {

		BCiCarModelAttributeITO carBodyITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarBody());
		BCiCarModelAttributeITO carCountryITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarCountry());
		BCiCarModelAttributeITO carCustomerSegmentITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarCustomerSegment());
		BCiCarModelAttributeITO carDesignITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarDesign());
		BCiCarModelAttributeITO carEngineITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarEngine());
		BCiCarModelAttributeITO carFuelITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarFuel());
		BCiCarModelAttributeITO carGearBoxITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarGearBox());
		BCiCarModelAttributeITO commercialCarModelITO = getCarModelAttributeITO(aCarModelDetailForNew.getCommercialCarModel());
		BCiCarModelAttributeITO commercialCarModelVersionITO = getCarModelAttributeITO(aCarModelDetailForNew.getCommercialCarModelVersion());
		BCiCarModelAttributeITO logisticCarModelVersionITO = getCarModelAttributeITO(aCarModelDetailForNew.getLogisticCarModelVersion());
		BCiCarModelAttributeITO carSerieITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarSerie());
		BCiCarModelAttributeITO carSpecialSerieITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarSpecialSerie());

		BCiCarModelYearAttributeOTO carModelYearOTO = aCarModelDetailForNew.getCarModelYear();
		BCigdCarModelAttributeITO carModelYearITO = new BCcgdCarModelAttributeITO();
		carModelYearITO.setCarModelAttributeAssignmentType(carModelYearOTO.getCarModelAttributeAssignmentType());
		carModelYearITO.setValueList(carModelYearOTO.getValueList());

		BCcgdCarModelITO carModelITO = new BCcgdCarModelITO();
		carModelITO.setActive(aCarModelDetailForNew.isActive());
		carModelITO.setCarBody(carBodyITO);
		carModelITO.setCarCountry(carCountryITO);
		carModelITO.setCarCustomerSegment(carCustomerSegmentITO);
		carModelITO.setCarDesign(carDesignITO);
		carModelITO.setCarEngine(carEngineITO);
		carModelITO.setCarFuel(carFuelITO);
		carModelITO.setCarGearBox(carGearBoxITO);
		carModelITO.setCommercialCarModel(commercialCarModelITO);
		carModelITO.setCommercialCarModelVersion(commercialCarModelVersionITO);
		carModelITO.setLogisticCarModelVersion(logisticCarModelVersionITO);
		carModelITO.setCarSerie(carSerieITO);
		carModelITO.setCarSpecialSerie(carSpecialSerieITO);
		carModelITO.setCarLineId(aCarModelDetailForNew.getCarLine() != null
				? aCarModelDetailForNew.getCarLine().getId() : aDefaultCarLineId);
		carModelITO.setCarModelName(
				aCarModelDetailForNew.getCarModelName() != null ? aCarModelDetailForNew.getCarModelName() : aDefaultCarName);
		carModelITO.setCarModelYear(carModelYearITO);
		carModelITO.setCarUtilization(
				aCarModelDetailForNew.getCarUtilization() != null ? aCarModelDetailForNew.getCarUtilization().getId() : aDefaultCarUtilization);
		carModelITO.setDescription(aCarModelDetailForNew.getDescription());
		carModelITO.setYear(aCarModelDetailForNew.getYear());

		return carModelITO;
	}

	private static BCigdCarModelAttributeITO getCarModelAttributeITO(BCiCarModelAttributeOTO aCarModelAttributeOTO) {
		if (aCarModelAttributeOTO == null) {
			return null;
		}

		List<String> carModelAttributeValueList = aCarModelAttributeOTO.getValueList().stream()
				.map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		BCigdCarModelAttributeITO carModelAttributeITO = new BCcgdCarModelAttributeITO();
		carModelAttributeITO.setCarModelAttributeAssignmentType(aCarModelAttributeOTO.getCarModelAttributeAssignmentType());
		carModelAttributeITO.setValueList(carModelAttributeValueList);

		return carModelAttributeITO;
	}
}
