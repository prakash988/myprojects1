package com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys;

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
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalIncentiveActionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalIncentiveActionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalIncentiveActionForGridEO}
 * </p>
 * <p>
 * Description: External incentive action for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/24/2020 9:38 AM
 */
@Entity
@Table(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcExternalIncentiveActionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXTERNAL_INCENTIVE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.EXTERNAL_INCENTIVE_ACTION_ID_FIELD_NAME)
	private BCcDataId externalIncentiveActionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId promoteActionId;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.ACTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String actionCode;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.ACTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String actionName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcExternalIncentiveActionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.ACTION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnExternalIncentiveActionState externalIncentiveActionState;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.ACCOUNT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String accountName;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.BUDGET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String budgetName;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.NEW_APPLICATION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer newApplicationCount;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.NEW_APPLICATION_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal newApplicationAmount;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.EXPORTED_APPLICATION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer exportedApplicationCount;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.EXPORTED_APPLICATION_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal exportedApplicationAmount;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.BOOKED_APPLICATION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer bookedApplicationCount;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.BOOKED_APPLICATION_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal bookedApplicationAmount;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.DECLINED_APPLICATION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer declinedApplicationCount;

	@Column(name = BCcgMetadata.V_EXT_INCENT_ACTION_FOR_GRID_ENTITY.DECLINED_APPLICATION_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal declinedApplicationAmount;

	@Override
	protected Object getBusinessKey() {
		return getExternalIncentiveActionId();
	}

	/**
	 * @return the externalIncentiveActionId
	 */
	public BCcDataId getExternalIncentiveActionId() {
		return externalIncentiveActionId;
	}

	/**
	 * @return the promoteActionId
	 */
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the actionCode
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * @return the actionName
	 */
	public String getActionName() {
		return actionName;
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
	 * @return the externalIncentiveActionState
	 */
	public BCnExternalIncentiveActionState getExternalIncentiveActionState() {
		return externalIncentiveActionState;
	}

	/**
	 * @return the accountName
	 */
	public String getAccountName() {
		return accountName;
	}

	/**
	 * @return the budgetName
	 */
	public String getBudgetName() {
		return budgetName;
	}

	/**
	 * @return the newApplicationCount
	 */
	public Integer getNewApplicationCount() {
		return newApplicationCount;
	}

	/**
	 * @return the newApplicationAmount
	 */
	public BigDecimal getNewApplicationAmount() {
		return newApplicationAmount;
	}

	/**
	 * @return the exportedApplicationCount
	 */
	public Integer getExportedApplicationCount() {
		return exportedApplicationCount;
	}

	/**
	 * @return the exportedApplicationAmount
	 */
	public BigDecimal getExportedApplicationAmount() {
		return exportedApplicationAmount;
	}

	/**
	 * @return the bookedApplicationCount
	 */
	public Integer getBookedApplicationCount() {
		return bookedApplicationCount;
	}

	/**
	 * @return the bookedApplicationAmount
	 */
	public BigDecimal getBookedApplicationAmount() {
		return bookedApplicationAmount;
	}

	/**
	 * @return the declinedApplicationCount
	 */
	public Integer getDeclinedApplicationCount() {
		return declinedApplicationCount;
	}

	/**
	 * @return the declinedApplicationAmount
	 */
	public BigDecimal getDeclinedApplicationAmount() {
		return declinedApplicationAmount;
	}

}
