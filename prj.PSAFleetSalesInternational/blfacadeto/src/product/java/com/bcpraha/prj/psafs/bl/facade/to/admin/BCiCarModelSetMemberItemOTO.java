package com.bcpraha.prj.psafs.bl.facade.to.admin;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCarModelSetMemberItemOTO}
 * </p>
 * <p>
 * Description: Car model set member item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.06.2018 10:53
 */
@PlTO(idProperty = "carModelId")
public interface BCiCarModelSetMemberItemOTO extends BCiOutputDataObject {

	/**
	 * @return the carModelId
	 */
	@NotNull
	BCcDataId getCarModelId();

	/**
	 * @return the sortOrder
	 */
	@NotNull
	Integer getSortOrder();

	/**
	 * @return carModelCode
	 */
	String getCarModelCode();

	/**
	 * @return carModelSetName
	 */
	String getCarModelName();

	/**
	 * @return carLineCode
	 */
	String getCarLineCode();

	/**
	 * @return carLineName
	 */
	String getCarLineName();

	/**
	 * @return carBodyCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarBodyCondition();

	/**
	 * @return carDesignCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarDesignCondition();

	/**
	 * @return carEngineCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarEngineCondition();

	/**
	 * @return carGearBoxCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarGearBoxCondition();

	/**
	 * @return countryCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCountryCondition();

	/**
	 * @return customerSegmentCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCustomerSegmentCondition();

	/**
	 * @return carModelYearCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarModelYearCondition();

	/**
	 * @return carFuelTypeCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarFuelTypeCondition();

	/**
	 * @return carUtilizationCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarUtilizationCondition();

	/**
	 * @return carCommercialCarModelCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCommercialCarModelCondition();

	/**
	 * @return carCommercialCarModelVersionCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCommercialCarModelVersionCondition();

	/**
	 * @return carLogisticCarModelVersionCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getLogisticCarModelVersionCondition();

	/**
	 * @return carSerieCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarSerieCondition();

	/**
	 * @return carSpecialSerieCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarSpecialSerieCondition();

	/**
	 * @return car model removing permission level
	 */
	BCnPermissionLevel getCarModelRemovingPermissionLevel();

}
