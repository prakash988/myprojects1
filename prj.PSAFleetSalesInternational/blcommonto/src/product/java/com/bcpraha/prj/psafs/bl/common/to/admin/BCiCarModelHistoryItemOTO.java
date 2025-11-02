package com.bcpraha.prj.psafs.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelHistoryItemOTO}
 * </p>
 * <p>
 * Description: car model history item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/24/2021 9:21 AM
 */
@PlTO(idProperty = "carModelHistoryId")
@BlTO
public interface BCiCarModelHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model history id
	 */
	BCcDataId getCarModelHistoryId();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model description
	 */
	String getCarModelDescription();

	/**
	 * @return car line code
	 */
	String getCarLineCode();

	/**
	 * @return car line name
	 */
	String getCarLineName();

	/**
	 * @return car body configuration
	 */
	String getCarBodyCondition();

	/**
	 * @return is car body condition included
	 */
	boolean isCarBodyConditionIncluded();

	/**
	 * @return car design condition
	 */
	String getCarDesignCondition();

	/**
	 * @return is car design condition included
	 */
	boolean isCarDesignConditionIncluded();

	/**
	 * @return car engine condition
	 */
	String getCarEngineCondition();

	/**
	 * @return is car engine condition included
	 */
	boolean isCarEngineConditionIncluded();

	/**
	 * @return car gear box condition
	 */
	String getCarGearBoxCondition();

	/**
	 * @return is car gear box condition included
	 */
	boolean isCarGearBoxConditionIncluded();

	/**
	 * @return country condition
	 */
	String getCountryCondition();

	/**
	 * @return is country condition included
	 */
	boolean isCountryConditionIncluded();

	/**
	 * @return customer segment condition
	 */
	String getCustomerSegmentCondition();

	/**
	 * @return is customer segment condition included
	 */
	boolean isCustomerSegmentConditionIncluded();

	/**
	 * @return car model year condition
	 */
	String getCarModelYearCondition();

	/**
	 * @return is car model year condition included
	 */
	boolean isCarModelYearConditionIncluded();

	/**
	 * @return car fuel type condition
	 */
	String getCarFuelTypeCondition();

	/**
	 * @return is car fuel type condition included
	 */
	boolean isCarFuelTypeConditionIncluded();

	/**
	 * @return car utilization type condition
	 */
	String getCarUtilizationTypeCondition();

	/**
	 * @return is car utilization type condition included
	 */
	boolean isCarUtilizationTypeConditionIncluded();

	/**
	 * @return commercialCarModelCondition
	 */
	String getCommercialCarModelCondition();

	/**
	 * @return the commercialCarModelConditionIncluded flag
	 */
	boolean isCommercialCarModelConditionIncluded();

	/**
	 * @return commercialCarModelVersionCondition
	 */
	String getCommercialCarModelVersionCondition();

	/**
	 * @return logisticCarModelVersionCondition
	 */
	String getLogisticCarModelVersionCondition();

	/**
	 * @return the logisticCarModelVersionConditionIncluded flag
	 */
	boolean isLogisticCarModelVersionConditionIncluded();

	/**
	 * @return the commercialCarModelVersionConditionIncluded flag
	 */
	boolean isCommercialCarModelVersionConditionIncluded();

	/**
	 * @return carSerieCondition
	 */
	String getCarSerieCondition();

	/**
	 * @return the carSerieConditionIncluded flag
	 */
	boolean isCarSerieConditionIncluded();

	/**
	 * @return carSpecialCondition
	 */
	String getCarSpecialSerieCondition();

	/**
	 * @return the carSpecialConditionIncluded flag
	 */
	boolean isCarSpecialSerieConditionIncluded();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();
}