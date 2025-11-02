package com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionItemOTO}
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
@PlTO(idProperty = "promoteActionVersionId")
public interface BCiPromoteActionVersionItemOTO extends BCiOutputDataObject {

	/**
	 * @return the promoteActionVersionId
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return the promoteActionId
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return the promoteActionCode
	 */
	String getPromoteActionCode();

	/**
	 * @return the promoteActionName
	 */
	String getPromoteActionName();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the promoteActionTypeId
	 */
	BCcDataId getPromoteActionTypeId();

	/**
	 * @return the promoteActionTypeGroupName
	 */
	String getPromoteActionTypeGroupName();

	/**
	 * @return the promoteActionTypeName
	 */
	String getPromoteActionTypeName();

	/**
	 * @return the dataSourceType
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return the salesType
	 */
	BCnPromoteActionSalesType getSalesType();

	/**
	 * @return the versionNumber
	 */
	Integer getVersionNumber();

	/**
	 * @return the validSince
	 */
	Date getValidSince();

	/**
	 * @return the validUntil
	 */
	Date getValidUntil();

	/**
	 * @return the promoteActionVersionState
	 */
	BCnPromoteActionVersionState getPromoteActionVersionState();

	/**
	 * @return the carModelCodes
	 */
	String getCarModelCodes();

	/**
	 * @return the customerCategoryCodes
	 */
	String getCustomerCategoryCodes();

	/**
	 * @return the externalActionNames
	 */
	String getExternalActionNames();

	/**
	 * @return the plannedAmount
	 */
	Integer getPlannedAmount();

	/**
	 * @return the plannedBudget
	 */
	BigDecimal getPlannedBudget();

	/**
	 * @return the budgetSectionState
	 */
	BCnPromoteActionSectionState getBudgetSectionState();

	/**
	 * @return the budgetApprovedByUserRoles
	 */
	String getBudgetApprovedByUserRoles();

	/**
	 * @return the budgetApprovalPendingByUserRoles
	 */
	String getBudgetApprovalPendingByUserRoles();

	/**
	 * @return the tocSectionState
	 */
	BCnPromoteActionSectionState getTocSectionState();

	/**
	 * @return the tocApprovedByUserRoles
	 */
	String getTocApprovedByUserRoles();

	/**
	 * @return the tocApprovalPendingByUserRoles
	 */
	String getTocApprovalPendingByUserRoles();

	/**
	 * @return the createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return the createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return the changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return the changedAt
	 */
	Date getChangedAt();

}
