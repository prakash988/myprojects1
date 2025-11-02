package com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignmentFlatItemOTO}
 * </p>
 * <p>
 * Description: Car model version assignment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.11.2021 15:39
 */
@BlTO
public interface BCiCarModelVersionAssignmentFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model option id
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
	 * @return logistic car model version code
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

	/**
	 * @return <code>true</code> if the item is selected in the grid
	 */
	Boolean getIsSelected();

	/**
	 * @return original isSelected
	 */
	Boolean getOriginalIsSelected();

	/**
	 * @return modified isSelected
	 */
	Boolean getModifiedIsSelected();

	/**
	 * @return isSelected change date
	 */
	Date getIsSelectedChangeDate();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return original car count
	 */
	Integer getOriginalCarCount();

	/**
	 * @return modified car count
	 */
	Integer getModifiedCarCount();

	/**
	 * @return car count change date
	 */
	Date getCarCountChangeDate();

	/**
	 * @return the change date for the whole record
	 */
	Date getChangeDate();

	/**
	 * @return profitability study option count
	 */
	Integer getProfitabilityStudyOptionCount();

	/**
	 * @return profitability study option codes
	 */
	String getProfitabilityStudyOptionCodes();

}
