package com.bcpraha.prj.psafs.bl.common.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiCarModelVersionItemOTO}
 * </p>
 * <p>
 * Description: Car model version item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.04.2022 10:05
 */
@PlTO(idProperty = "carModelVersionId")
@BlTO
public interface BCiCarModelVersionItemOTO extends BCiOutputDataObject {

	/**
	 * @return external car model option id
	 */
	BCcDataId getCarModelVersionId();

	/**
	 * @return the LCDV code
	 */
	String getCarModelVersionCode();

	/**
	 * @return car model version name
	 */
	String getCarModelVersionName();

	/**
	 * @return is default version
	 */
	boolean isDefaultVersion();

	/**
	 * @return state
	 */
	BCnCarModelAttributeState getState();

	/**
	 * @return is significant
	 */
	Boolean getSignificant();

	/**
	 * @return carLineCode
	 */
	String getCarLineCode();

	/**
	 * @return carLineName
	 */
	String getCarLineName();

	/**
	 * @return carBodyCode
	 */
	String getCarBodyCode();

	/**
	 * @return carDesignCode
	 */
	String getCarDesignCode();

	/**
	 * @return carEngineCode
	 */
	String getCarEngineCode();

	/**
	 * @return carGearBoxCode
	 */
	String getCarGearBoxCode();

	/**
	 * @return countryCode
	 */
	String getCountryCode();

	/**
	 * @return customerSegmentCode
	 */
	String getCustomerSegmentCode();

	/**
	 * @return carModelYearCode
	 */
	String getCarModelYearCode();

	/**
	 * @return carModelYearCode
	 */
	String getCarModelYearVersionCode();

	/**
	 * @return carUtilizationCode
	 */
	String getCarUtilizationCode();

	/**
	 * @return carFuelTypeCode
	 */
	String getCarFuelTypeCode();

	/**
	 * @return car tax code
	 */
	String getCarTaxCode();

	/**
	 * @return the commercial car model code
	 */
	String getCommercialCarModelCode();

	/**
	 * @return the commercial car model version code
	 */
	String getCommercialCarModelVersionCode();

	/**
	 * @return the logistic car model version code
	 */
	String getLogisticCarModelVersionCode();

	/**
	 * @return the car model serie code
	 */
	String getCarModelSerieCode();

	/**
	 * @return the car model special serie code
	 */
	String getCarModelSpecialSerieCode();

}
