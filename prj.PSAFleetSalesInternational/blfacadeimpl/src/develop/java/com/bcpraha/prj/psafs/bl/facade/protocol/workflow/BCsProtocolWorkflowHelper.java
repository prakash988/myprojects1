package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolDiscountFacade;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelYearAttributeOTO;

/**
 * <p>
 * Title: {@link BCsProtocolWorkflowHelper}
 * </p>
 * <p>
 * Description: Protocol workflow helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 2:36 PM
 */
@Component
public final class BCsProtocolWorkflowHelper {

	private static BCiProtocolFacade protocolFacade;
	private static BCiProtocolDiscountFacade protocolDiscountFacade;

	private BCsProtocolWorkflowHelper() {
	}

	/**
	 * @param aProtocolFacade ...
	 */
	@Autowired
	public void setProtocolFacade(BCiProtocolFacade aProtocolFacade) {
		protocolFacade = aProtocolFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiProtocolFacade getProtocolFacade() {
		return protocolFacade;
	}

	/**
	 * @param aProtocolDiscountFacade ...
	 */
	@Autowired
	public void setProtocolDiscountFacade(BCiProtocolDiscountFacade aProtocolDiscountFacade) {
		protocolDiscountFacade = aProtocolDiscountFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiProtocolDiscountFacade getProtocolDiscountFacade() {
		return protocolDiscountFacade;
	}

	/**
	 * @param aProtocolId protocol id
	 * @param aTransactionId transaction id
	 * @param aDefaultCarLineId default car line id
	 * @param aDefaultCarModelName default car model name
	 * @param aDefaultCarUtilization default car utilization
	 * @param aCarModelDetailOTO car model detail OTO
	 * @return BCcCarModelDetail
	 */
	public static BCiCarModelITO createCarModelDetail(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			BCcDataId aDefaultCarLineId,
			String aDefaultCarModelName,
			String aDefaultCarUtilization,
			BCiCarModelDetailOTO aCarModelDetailOTO) {

		BCiCarModelAttributeITO carBodyITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarBody());
		BCiCarModelAttributeITO carCountryITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarCountry());
		BCiCarModelAttributeITO carCustomerSegmentITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarCustomerSegment());
		BCiCarModelAttributeITO carDesignITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarDesign());
		BCiCarModelAttributeITO carEngineITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarEngine());
		BCiCarModelAttributeITO carFuelITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarFuel());
		BCiCarModelAttributeITO carGearBoxITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarGearBox());
		BCiCarModelAttributeITO commercialCarModelITO = getCarModelAttributeITO(aCarModelDetailOTO.getCommercialCarModel());
		BCiCarModelAttributeITO commercialCarModelVersionITO = getCarModelAttributeITO(aCarModelDetailOTO.getCommercialCarModelVersion());
		BCiCarModelAttributeITO logCarModelVersionTO = getCarModelAttributeITO(aCarModelDetailOTO.getLogisticCarModelVersion());
		BCiCarModelAttributeITO carSerieITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarSerie());
		BCiCarModelAttributeITO carSpecialSerieITO = getCarModelAttributeITO(aCarModelDetailOTO.getCarSpecialSerie());

		BCiCarModelYearAttributeOTO carModelYearOTO = aCarModelDetailOTO.getCarModelYear();
		BCcgdCarModelAttributeITO carModelYearITO = new BCcgdCarModelAttributeITO();
		carModelYearITO.setCarModelAttributeAssignmentType(carModelYearOTO.getCarModelAttributeAssignmentType());
		carModelYearITO.setValueList(carModelYearOTO.getValueList());

		BCcgdCarModelITO carModelITO = new BCcgdCarModelITO();
		carModelITO.setActive(aCarModelDetailOTO.isActive());
		carModelITO.setCarBody(carBodyITO);
		carModelITO.setCarCountry(carCountryITO);
		carModelITO.setCarCustomerSegment(carCustomerSegmentITO);
		carModelITO.setCarDesign(carDesignITO);
		carModelITO.setCarEngine(carEngineITO);
		carModelITO.setCarFuel(carFuelITO);
		carModelITO.setCarGearBox(carGearBoxITO);
		carModelITO.setCommercialCarModel(commercialCarModelITO);
		carModelITO.setCommercialCarModelVersion(commercialCarModelVersionITO);
		carModelITO.setLogisticCarModelVersion(logCarModelVersionTO);
		carModelITO.setCarSerie(carSerieITO);
		carModelITO.setCarSpecialSerie(carSpecialSerieITO);
		carModelITO.setCarLineId(aCarModelDetailOTO.getCarLine() != null
				? aCarModelDetailOTO.getCarLine().getId() : aDefaultCarLineId);
		carModelITO.setCarModelName(
				aCarModelDetailOTO.getCarModelName() != null ? aCarModelDetailOTO.getCarModelName() : aDefaultCarModelName);
		carModelITO.setCarModelYear(carModelYearITO);
		carModelITO.setCarUtilization(
				aCarModelDetailOTO.getCarUtilization() != null ? aCarModelDetailOTO.getCarUtilization().getId() : aDefaultCarUtilization);
		carModelITO.setDescription(aCarModelDetailOTO.getDescription());
		carModelITO.setYear(aCarModelDetailOTO.getYear());

		return carModelITO;
	}

	private static BCcgdCarModelAttributeITO getCarModelAttributeITO(BCiCarModelAttributeOTO aCarModelAttributeOTO) {
		if (aCarModelAttributeOTO == null) {
			return null;
		}

		List<String> carModelAttributeValueList = aCarModelAttributeOTO.getValueList().stream()
				.map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		BCcgdCarModelAttributeITO carModelAttributeITO = new BCcgdCarModelAttributeITO();
		carModelAttributeITO.setCarModelAttributeAssignmentType(aCarModelAttributeOTO.getCarModelAttributeAssignmentType());
		carModelAttributeITO.setValueList(carModelAttributeValueList);

		return carModelAttributeITO;
	}
}
