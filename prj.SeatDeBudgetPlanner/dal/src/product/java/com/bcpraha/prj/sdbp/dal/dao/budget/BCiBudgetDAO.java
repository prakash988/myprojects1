package com.bcpraha.prj.sdbp.dal.dao.budget;

import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.budget.analysis.BCiBudgetAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.budget.baseline.BCiBaselineBudgetItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;

/**
 * <p>
 * Title: {@link BCiBudgetDAO}
 * </p>
 * <p>
 * Description: Baseline Budget DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 18:16
 */
public interface BCiBudgetDAO extends BCiCommonDAO {

	/* baseline budget */

	/**
	 * Gets baseline budget according to the baseline budget identifier
	 *
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @param aLockMode Lock mode
	 * @return Baseline budget
	 */
	BCcBaselineBudgetEO getBaselineBudget(BCcDataId aBaselineBudgetId, LockMode aLockMode);

	/**
	 * Finds last baseline budget
	 *
	 * @param aPlanningYearId planning year id
	 * @param aCarBrand car brand
	 * @param aBaselineBudgetName baseline budget name
	 * @return Baseline budget or null
	 */
	BCcBaselineBudgetEO findLatestBaselineBudget(BCcDataId aPlanningYearId, BCnCarBrand aCarBrand, String aBaselineBudgetName);

	/**
	 * Inserts baseline budget
	 *
	 * @param aBaselineBudgetEO EO to insert
	 * @return reloaded EO
	 */
	BCcBaselineBudgetEO insertBaselineBudget(BCcBaselineBudgetEO aBaselineBudgetEO);

	/**
	 * Deletes baseline budget
	 *
	 * @param aBaselineBudgetEO EO to delete
	 */
	void deleteBaselineBudget(BCcBaselineBudgetEO aBaselineBudgetEO);

	/**
	 * Gets baseline budget list
	 *
	 * @param aPlanningYearId planning year id
	 * @param aCarBrand car brand
	 * @param aVersionNumber version number
	 * @param aBaselineBudgetName baseline budget name
	 * @return Baseline budget or null
	 */
	List<BCcBaselineBudgetEO> getBaselineBudgetList(
			BCcDataId aPlanningYearId,
			BCnCarBrand aCarBrand,
			Integer aVersionNumber,
			String aBaselineBudgetName);

	/**
	 * Resolves whether the baseline budget  is referenced or not
	 *
	 * @param aBaselineBudgetId the identifier of the baseline budget
	 * @return true, if the baseline budget is referenced
	 */
	boolean resolveIsBaselineBudgetReferenced(BCcDataId aBaselineBudgetId);

	/**
	 * @return baseline budget count
	 */
	Integer getBaselineBudgetCount();

	/* baseline budget item - list */

	/**
	 * Gets list of currently filtered baseline budgets
	 *
	 * @param aDataFilter the data filter
	 * @return baseline budget list
	 */
	List<BCiBaselineBudgetItemOTO> getBaselineBudgetItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of available baseline budgets
	 *
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getBaselineBudgetItemCount(BCiDataFilterITO<?> aDataFilter);

	/* Baseline budget item */

	/**
	 * @param aBaselineBudgetItemEO baseline budget item EO
	 * @return reloaded EO
	 */
	BCcBaselineBudgetItemEO insertBaselineBudgetItem(BCcBaselineBudgetItemEO aBaselineBudgetItemEO);

	/**
	 * @param aBaselineBudgetItemEO baseline budget item EO
	 */
	void deleteBaselineBudgetItem(BCcBaselineBudgetItemEO aBaselineBudgetItemEO);


	/* baseline budget customer category context */

	/**
	 * Finds baseline budget customer category context
	 *
	 * @param aPlanningYearId the planning year
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @return context EO
	 */
	BCcBaselineBudgetCustomerCategoryContextEO findDefaultBaselineBudgetCustomerCategoryContext(
			BCcDataId aPlanningYearId,
			BCcDataId aCustomerCategoryStructureId);

	/**
	 * Inserts baseline budget customer category context
	 *
	 * @param aBaselineBudgetCustomerCategoryContextEO baseline budget customer category context to insert
	 * @return reloaded baseline budget customer category context
	 */
	BCcBaselineBudgetCustomerCategoryContextEO insertBaselineBudgetCustomerCategoryContext(
			BCcBaselineBudgetCustomerCategoryContextEO aBaselineBudgetCustomerCategoryContextEO);

	/**
	 * Gets list of baseline budget customer category contexts
	 *
	 * @param aPlanningYearId planning year id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @return the list of baseline budget customer category context list
	 */
	List<BCcBaselineBudgetCustomerCategoryContextEO> getBaselineBudgetCustomerCategoryContextList(
			BCcDataId aPlanningYearId,
			BCcDataId aCustomerCategoryStructureId);

	/* budget analysis */

	/**
	 * Gets budget analysis according to the baseline budget identifier
	 *
	 * @param aBudgetAnalysisId Identifier of the budget analysis
	 * @param aLockMode Lock mode
	 * @return budget analysis
	 */
	BCcBudgetAnalysisEO getBudgetAnalysis(BCcDataId aBudgetAnalysisId, LockMode aLockMode);

	/**
	 * Inserts budget analysis
	 *
	 * @param aBudgetAnalysisEO EO to insert
	 * @return reloaded EO
	 */
	BCcBudgetAnalysisEO insertBudgetAnalysis(BCcBudgetAnalysisEO aBudgetAnalysisEO);

	/**
	 * Deletes budget analysis
	 *
	 * @param aBudgetAnalysisEO EO to delete
	 */
	void deleteBudgetAnalysis(BCcBudgetAnalysisEO aBudgetAnalysisEO);

	/**
	 * @param aCreatedByUserId created by user id
	 * @param aBudgetAnalysisVisibilityType budget analysis visibility type
	 * @return budget analysis count
	 */
	Integer getBudgetAnalysisCount(BCcDataId aCreatedByUserId, BCnBudgetAnalysisVisibilityType aBudgetAnalysisVisibilityType);

	/**
	 * Gets list of currently filtered budget analysis
	 *
	 * @param aPrivateBudgetAnalysisUserId user id
	 * @param aDataFilter the data filter
	 * @return budget analysis list
	 */
	List<BCiBudgetAnalysisItemOTO> getBudgetAnalysisItemList(
			BCcDataId aPrivateBudgetAnalysisUserId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of available budget analysis
	 *
	 * @param aPrivateBudgetAnalysisUserId user id
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getBudgetAnalysisItemCount(BCcDataId aPrivateBudgetAnalysisUserId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts budget analysis customer category
	 *
	 * @param aBudgetAnalysisCarModelEO budget analysis category EO to insert
	 * @return reloaded EO
	 */
	BCcBudgetAnalysisCarModelEO insertBudgetAnalysisCarModel(BCcBudgetAnalysisCarModelEO aBudgetAnalysisCarModelEO);

	/**
	 * Deletes budget analysis customer category
	 *
	 * @param aBudgetAnalysisCarModelEO budget analysis customer category EO to delete
	 */
	void deleteBudgetAnalysisCarModel(BCcBudgetAnalysisCarModelEO aBudgetAnalysisCarModelEO);

	/**
	 * Inserts budget analysis customer category
	 *
	 * @param aBudgetAnalysisCustomerCategoryEO budget analysis category EO to insert
	 * @return reloaded EO
	 */
	BCcBudgetAnalysisCustomerCategoryEO insertBudgetAnalysisCustomerCategory(BCcBudgetAnalysisCustomerCategoryEO aBudgetAnalysisCustomerCategoryEO);

	/**
	 * Deletes budget analysis customer category
	 *
	 * @param aBudgetAnalysisCustomerCategoryEO budget analysis customer category EO to delete
	 */
	void deleteBudgetAnalysisCustomerCategory(BCcBudgetAnalysisCustomerCategoryEO aBudgetAnalysisCustomerCategoryEO);

	/* Budget analysis promote action */

	/**
	 * @param aBudgetAnalysisPromoteActionEO budget analysis promote action EO
	 * @return reloaded budget analysis promote action EO
	 */
	BCcBudgetAnalysisPromoteActionEO insertBudgetAnalysisPromoteAction(BCcBudgetAnalysisPromoteActionEO aBudgetAnalysisPromoteActionEO);

	/**
	 * @param aBudgetAnalysisPromoteActionEO budget analysis promote action EO
	 */
	void deleteBudgetAnalysisPromoteAction(BCcBudgetAnalysisPromoteActionEO aBudgetAnalysisPromoteActionEO);

	/* Budget analysis promote action type budget group */

	/**
	 * Inserts budget analysis promote action type budget group
	 *
	 * @param aBudgetAnalysisPromoteActionTypeBudgetGroupEO budget analysis promote action type budget group EO to insert
	 * @return reloaded EO
	 */
	BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO insertBudgetAnalysisPromoteActionTypeBudgetGroup(
			BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO aBudgetAnalysisPromoteActionTypeBudgetGroupEO);

	/**
	 * Deletes budget analysis promote action type budget group
	 *
	 * @param aBudgetAnalysisPromoteActionTypeBudgetGroupEO budget analysis promote action type budget group EO to insert
	 */
	void deleteBudgetAnalysisPromoteActionTypeBudgetGroup(BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO aBudgetAnalysisPromoteActionTypeBudgetGroupEO);


	/* Budget analysis promote action transaction */

	/**
	 * @param aPromoteActionId budget analysis promote action identifier
	 * @param aTransactionId transaction identifier
	 * @return budget analysis promote action transaction EO
	 */
	BCcBudgetAnalysisPromoteActionTransactionEO getBudgetAnalysisPromoteActionTransaction(
			BCcDataId aPromoteActionId,
			BCcDataId aTransactionId);

	/**
	 * @param aBudgetAnalysisPromoteActionTransactionEO budget analysis promote action transaction EO
	 * @return reloaded budget analysis promote action transaction EO
	 */
	BCcBudgetAnalysisPromoteActionTransactionEO insertBudgetAnalysisPromoteActionTransaction(BCcBudgetAnalysisPromoteActionTransactionEO aBudgetAnalysisPromoteActionTransactionEO);

	/**
	 * @param aBudgetAnalysisPromoteActionTransactionEO budget analysis promote action transaction EO
	 */
	void deleteBudgetAnalysisPromoteActionTransaction(BCcBudgetAnalysisPromoteActionTransactionEO aBudgetAnalysisPromoteActionTransactionEO);

	/**
	 * @param aTransactionId transaction identifier
	 * @return list of budget analysis promote action transaction EOs
	 */
	List<BCcBudgetAnalysisPromoteActionTransactionEO> getBudgetAnalysisPromoteActionTransactionList(BCcDataId aTransactionId);
}
