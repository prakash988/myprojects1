package com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiSelectableItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionItemOTO}
 * </p>
 * <p>
 * Description: Promote action item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2019 14:08
 */
@BlTO
@PlTO(idProperty = "promoteActionId")
public interface BCiPromoteActionItemOTO extends BCiSelectableItemOTO {

	/**
	 * @return the promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return current promote action id
	 */
	BCcDataId getCurrentPromoteActionVersionId();

	/**
	 * @return the the unique code of the promote action
	 */
	String getPromoteActionCode();

	/**
	 * @return the name of the promote action
	 */
	String getPromoteActionName();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the promote action type id
	 */
	BCcDataId getPromoteActionTypeId();

	/**
	 * @return the promote action type group name
	 */
	String getPromoteActionTypeGroupName();

	/**
	 * @return the promote action type name
	 */
	String getPromoteActionTypeName();

	/**
	 * @return the data source types
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return the sales type
	 */
	BCnPromoteActionSalesType getSalesType();

	/**
	 * @return the version number
	 */
	Integer getVersionNumber();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the end date of the promote action
	 */
	Date getValidUntil();

	/**
	 * @return the promote action version state
	 */
	BCnPromoteActionVersionState getPromoteActionVersionState();

	/**
	 * @return the published version number
	 */
	Integer getPublishedVersionNumber();

	/**
	 * @return the published at
	 */
	Date getPublishedAt();

	/**
	 * @return customer category structure name
	 */
	String getCustomerCategoryStructureName();

	/**
	 * @return the car model codes
	 */
	String getCarModelCodes();

	/**
	 * @return the customer category codes
	 */
	String getCustomerCategoryCodes();

	/**
	 * @return the external action names
	 */
	String getExternalActionNames();

	/**
	 * @return the planned amount of units (cars) for this action
	 */
	Integer getPlannedAmount();

	/**
	 * @return the actual amount of units (cars) for this action
	 */
	Integer getActualAmount();

	/**
	 * @return the planned budget
	 */
	BigDecimal getPlannedBudget();

	/**
	 * @return the actual budget
	 */
	BigDecimal getActualBudget();

	/**
	 * @return the forecastWithPrognosisPlannedCarCount
	 */
	Integer getForecastWithPrognosisPlannedCarCount();

	/**
	 * @return the forecastWithPrognosisActualCarCount
	 */
	Integer getForecastWithPrognosisActualCarCount();

	/**
	 * @return the forecastWithPrognosisCarExploitation
	 */
	BigDecimal getForecastWithPrognosisCarExploitation();

	/**
	 * @return the forecastWithPrognosisDeltaActualCarCount
	 */
	Integer getForecastWithPrognosisDeltaActualCarCount();

	/**
	 * @return the forecastWithPrognosisCarTrafficLight
	 */
	BCnTrafficLight getForecastWithPrognosisCarTrafficLight();

	/**
	 * @return the forecastWithPrognosisPlannedBudget
	 */
	BigDecimal getForecastWithPrognosisPlannedBudget();

	/**
	 * @return the forecastWithPrognosisActualAmount
	 */
	BigDecimal getForecastWithPrognosisActualAmount();

	/**
	 * @return the forecastWithPrognosisAmountExploitation
	 */
	BigDecimal getForecastWithPrognosisAmountExploitation();

	/**
	 * @return the forecastWithPrognosisDeltaActualAmount
	 */
	BigDecimal getForecastWithPrognosisDeltaActualAmount();

	/**
	 * @return the forecastWithPrognosisAmountTrafficLight
	 */
	BCnTrafficLight getForecastWithPrognosisAmountTrafficLight();

	/**
	 * @return the name of the user who created the action
	 */
	String getCreatedByUserName();

	/**
	 * @return the date when the action was created
	 */
	Date getCreatedAt();

	/**
	 * @return the name of the user who modified the action
	 */
	String getChangedByUserName();

	/**
	 * @return the date when the action was modified
	 */
	Date getChangedAt();

}
