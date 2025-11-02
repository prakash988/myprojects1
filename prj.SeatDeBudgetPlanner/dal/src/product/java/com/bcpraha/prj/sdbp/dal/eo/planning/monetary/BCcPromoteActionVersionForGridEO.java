package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSalesTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionVersionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionVersionForGridEO}
 * </p>
 * <p>
 * Description: Promote action version for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/24/2020 11:03 AM
 */
@Entity
@Table(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcPromoteActionVersionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME)
	private BCcDataId promoteActionVersionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME)
	private BCcDataId promoteActionId;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PROMOTE_ACTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionCode;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PROMOTE_ACTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionName;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PROMOTE_ACTION_TYPE_ID_FIELD_NAME)
	private BCcDataId promoteActionTypeId;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PA_TYPE_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionTypeGroupName;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PROMOTE_ACTION_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionTypeName;

	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataSourceType dataSourceType;

	@Type(type = BCcPromoteActionSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPromoteActionSalesType salesType;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.VERSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private Integer versionNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcPromoteActionVersionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PROMOTE_ACTION_VERSION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPromoteActionVersionState promoteActionVersionState;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.CAR_MODEL_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCodes;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCodes;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.EXTERNAL_ACTION_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String externalActionNames;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PLANNED_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer plannedAmount;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.PLANNED_BUDGET_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal plannedBudget;

	@Type(type = BCcPromoteActionSectionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.BUDGET_SECTION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPromoteActionSectionState budgetSectionState;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.BUDGET_APPROVED_BY_USER_ROLES_FIELD_NAME, insertable = false, updatable = false)
	private String budgetApprovedByUserRoles;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.BA_PENDING_BY_USER_ROLES_FIELD_NAME, insertable = false, updatable = false)
	private String budgetApprovalPendingByUserRoles;

	@Type(type = BCcPromoteActionSectionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.TOC_SECTION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPromoteActionSectionState tocSectionState;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.TOC_APPROVED_BY_USER_ROLES_FIELD_NAME, insertable = false, updatable = false)
	private String tocApprovedByUserRoles;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.TA_PENDING_BY_USER_ROLES_FIELD_NAME, insertable = false, updatable = false)
	private String tocApprovalPendingByUserRoles;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_VERSION_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionVersionId();
	}

	/**
	 * @return the promoteActionVersionId
	 */
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	/**
	 * @return the promoteActionId
	 */
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	/**
	 * @return the promoteActionCode
	 */
	public String getPromoteActionCode() {
		return promoteActionCode;
	}

	/**
	 * @return the promoteActionName
	 */
	public String getPromoteActionName() {
		return promoteActionName;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the promoteActionTypeId
	 */
	public BCcDataId getPromoteActionTypeId() {
		return promoteActionTypeId;
	}

	/**
	 * @return the promoteActionTypeGroupName
	 */
	public String getPromoteActionTypeGroupName() {
		return promoteActionTypeGroupName;
	}

	/**
	 * @return the promoteActionTypeName
	 */
	public String getPromoteActionTypeName() {
		return promoteActionTypeName;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @return the salesType
	 */
	public BCnPromoteActionSalesType getSalesType() {
		return salesType;
	}

	/**
	 * @return the versionNumber
	 */
	public Integer getVersionNumber() {
		return versionNumber;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the promoteActionVersionState
	 */
	public BCnPromoteActionVersionState getPromoteActionVersionState() {
		return promoteActionVersionState;
	}

	/**
	 * @return the carModelCodes
	 */
	public String getCarModelCodes() {
		return carModelCodes;
	}

	/**
	 * @return the customerCategoryCodes
	 */
	public String getCustomerCategoryCodes() {
		return customerCategoryCodes;
	}

	/**
	 * @return the externalActionNames
	 */
	public String getExternalActionNames() {
		return externalActionNames;
	}

	/**
	 * @return the plannedAmount
	 */
	public Integer getPlannedAmount() {
		return plannedAmount;
	}

	/**
	 * @return the plannedBudget
	 */
	public BigDecimal getPlannedBudget() {
		return plannedBudget;
	}

	/**
	 * @return the budgetSectionState
	 */
	public BCnPromoteActionSectionState getBudgetSectionState() {
		return budgetSectionState;
	}

	/**
	 * @return the budgetApprovedByUserRoles
	 */
	public String getBudgetApprovedByUserRoles() {
		return budgetApprovedByUserRoles;
	}

	/**
	 * @return the budgetApprovalPendingByUserRoles
	 */
	public String getBudgetApprovalPendingByUserRoles() {
		return budgetApprovalPendingByUserRoles;
	}

	/**
	 * @return the tocSectionState
	 */
	public BCnPromoteActionSectionState getTocSectionState() {
		return tocSectionState;
	}

	/**
	 * @return the tocApprovedByUserRoles
	 */
	public String getTocApprovedByUserRoles() {
		return tocApprovedByUserRoles;
	}

	/**
	 * @return the tocApprovalPendingByUserRoles
	 */
	public String getTocApprovalPendingByUserRoles() {
		return tocApprovalPendingByUserRoles;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
