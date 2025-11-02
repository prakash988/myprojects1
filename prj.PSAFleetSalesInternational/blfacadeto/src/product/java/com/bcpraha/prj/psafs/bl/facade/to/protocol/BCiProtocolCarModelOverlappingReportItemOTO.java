package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelOverlappingReportItemOTO}
 * </p>
 * <p>
 * Description: Protocol car model overlapping report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2023 11:18
 */
public interface BCiProtocolCarModelOverlappingReportItemOTO extends BCiOutputDataObject {

	/**
	 * Gets customer code.
	 *
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer legal name.
	 *
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets protocol id.
	 *
	 * @return protocol id
	 */
	String getProtocolCode();

	/**
	 * Gets protocol state.
	 *
	 * @return the protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return carLineCode
	 */
	String getCarLineCode();

	/**
	 * @return carBodyCondition
	 */
	String getCarBodyCondition();

	/**
	 * @return the carBodyConditionIncluded flag
	 */
	Boolean getIsCarBodyConditionIncluded();

	/**
	 * @return carDesignCondition
	 */
	String getCarDesignCondition();

	/**
	 * @return the carDesignConditionIncluded flag
	 */
	Boolean getIsCarDesignConditionIncluded();

	/**
	 * @return carEngineCondition
	 */
	String getCarEngineCondition();

	/**
	 * @return the carEngineConditionIncluded flag
	 */
	Boolean getIsCarEngineConditionIncluded();

	/**
	 * @return carGearBoxCondition
	 */
	String getCarGearBoxCondition();

	/**
	 * @return the carGearBoxConditionIncluded flag
	 */
	Boolean getIsCarGearBoxConditionIncluded();

	/**
	 * @return countryCondition
	 */
	String getCountryCondition();

	/**
	 * @return the countryConditionIncluded flag
	 */
	Boolean getIsCountryConditionIncluded();

	/**
	 * @return customerSegmentCondition
	 */
	String getCustomerSegmentCondition();

	/**
	 * @return the customerSegmentConditionIncluded flag
	 */
	Boolean getIsCustomerSegmentConditionIncluded();

	/**
	 * @return carModelYearCondition
	 */
	String getCarModelYearCondition();

	/**
	 * @return the carModelYearConditionIncluded flag
	 */
	Boolean getIsCarModelYearConditionIncluded();

	/**
	 * @return carFuelTypeCondition
	 */
	String getCarFuelTypeCondition();

	/**
	 * @return the carFuelTypeConditionIncluded flag
	 */
	Boolean getIsCarFuelTypeConditionIncluded();

	/**
	 * @return carUtilizationCondition
	 */
	String getCarUtilizationCondition();

	/**
	 * @return the carUtilizationTypeConditionIncluded flag
	 */
	Boolean getIsCarUtilizationTypeConditionIncluded();

}
