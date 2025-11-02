package com.bcpraha.prj.psafs.bl.facade.to.admin.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiAffectedCarModelVersionCodesReportItemOTO}
 * </p>
 * <p>
 * Description: Affected car model version codes report item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.08.2018 13:54
 */
public interface BCiAffectedCarModelVersionCodesReportItemOTO extends BCiOutputDataObject {

	/**
	 * Gets carModelVersionCode
	 *
	 * @return value of carModelVersionCode
	 */
	String getCarModelVersionCode();

	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
	String getCarLineCode();

	/**
	 * Gets carBodyCode
	 *
	 * @return value of carBodyCode
	 */
	String getCarBodyCode();

	/**
	 * Gets carDesignCode
	 *
	 * @return value of carDesignCode
	 */
	String getCarDesignCode();

	/**
	 * Gets carEngineCode
	 *
	 * @return value of carEngineCode
	 */
	String getCarEngineCode();

	/**
	 * Gets carGearBoxCode
	 *
	 * @return value of carGearBoxCode
	 */
	String getCarGearBoxCode();

	/**
	 * Gets carCountryCode
	 *
	 * @return value of carCountryCode
	 */
	String getCarCountryCode();

	/**
	 * Gets carCustomerSegmentCode
	 *
	 * @return value of carCustomerSegmentCode
	 */
	String getCarCustomerSegmentCode();

	/**
	 * Gets carModelYearCode
	 *
	 * @return value of carModelYearCode
	 */
	String getCarModelYearCode();

	/**
	 * Gets carModelYearVersionCode
	 *
	 * @return value of carModelYearVersionCode
	 */
	String getCarModelYearVersionCode();

	/**
	 * Gets carUtilizationCode
	 *
	 * @return value of carUtilizationCode
	 */
	String getCarUtilizationCode();

	/**
	 * Gets carFuelCode
	 *
	 * @return value of carFuelCode
	 */
	String getCarFuelCode();

	/**
	 * Gets carTaxCode
	 *
	 * @return value of carTaxCode
	 */
	String getCarTaxCode();

	/**
	 * Gets carModelVersionName
	 *
	 * @return value of carModelVersionName
	 */
	String getCarModelVersionName();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	BCnCarModelAttributeState getState();
}
