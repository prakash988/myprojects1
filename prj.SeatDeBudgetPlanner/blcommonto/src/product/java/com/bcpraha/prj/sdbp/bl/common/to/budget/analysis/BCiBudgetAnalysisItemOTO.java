package com.bcpraha.prj.sdbp.bl.common.to.budget.analysis;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisItemOTO}
 * </p>
 * <p>
 * Description: Budget Analysis Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.03.2021 10:53
 */
@PlTO(idProperty = "budgetAnalysisId")
@BlTO
public interface BCiBudgetAnalysisItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the budget analysis
	 */
	BCcDataId getBudgetAnalysisId();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the carBrand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return budget analysis type
	 */
	BCnBudgetAnalysisType getBudgetAnalysisType();

	/**
	 * @return the budget analysis name
	 */
	String getBudgetAnalysisName();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return the visibility type
	 */
	BCnBudgetAnalysisVisibilityType getVisibilityType();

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
