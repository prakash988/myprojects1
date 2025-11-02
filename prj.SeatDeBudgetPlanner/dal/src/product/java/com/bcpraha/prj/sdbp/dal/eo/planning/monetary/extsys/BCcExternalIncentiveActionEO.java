package com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalIncentiveActionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalIncentiveActionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalIncentiveActionEO}
 * </p>
 * <p>
 * Description: External incentive action EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.02.2020 23:43
 */
@Entity
@Table(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalIncentiveActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXTERNAL_INCENTIVE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXTERNAL_INCENTIVE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXTERNAL_INCENTIVE_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId externalIncentiveActionId;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	private BCcPromoteActionEO promoteAction;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_CODE_NULLABLE, length = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_CODE_LENGTH)
	private String actionCode;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_NAME_NULLABLE, length = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_NAME_LENGTH)
	private String actionName;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_STATE_NULLABLE)
	@Type(type = BCcExternalIncentiveActionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_STATE_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACTION_STATE_NULLABLE)
	private BCnExternalIncentiveActionState actionState;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACCOUNT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACCOUNT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACCOUNT_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACCOUNT_NAME_NULLABLE, length = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.ACCOUNT_NAME_LENGTH)
	private String accountName;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BUDGET_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BUDGET_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BUDGET_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BUDGET_NAME_NULLABLE, length = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BUDGET_NAME_LENGTH)
	private String budgetName;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.NEW_APPLICATION_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.NEW_APPLICATION_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.NEW_APPLICATION_COUNT_NULLABLE)
	private Integer newApplicationCount;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.NEW_APPLICATION_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.NEW_APPLICATION_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.NEW_APPLICATION_AMOUNT_NULLABLE)
	private BigDecimal newApplicationAmount;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXPORTED_APPLICATION_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXPORTED_APPLICATION_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXPORTED_APPLICATION_COUNT_NULLABLE)
	private Integer exportedApplicationCount;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXPORTED_APPLICATION_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXPORTED_APPLICATION_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.EXPORTED_APPLICATION_AMOUNT_NULLABLE)
	private BigDecimal exportedApplicationAmount;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BOOKED_APPLICATION_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BOOKED_APPLICATION_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BOOKED_APPLICATION_COUNT_NULLABLE)
	private Integer bookedApplicationCount;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BOOKED_APPLICATION_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BOOKED_APPLICATION_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.BOOKED_APPLICATION_AMOUNT_NULLABLE)
	private BigDecimal bookedApplicationAmount;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.DECLINED_APPLICATION_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.DECLINED_APPLICATION_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.DECLINED_APPLICATION_COUNT_NULLABLE)
	private Integer declinedApplicationCount;

	@Nullable(BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.DECLINED_APPLICATION_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.DECLINED_APPLICATION_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXT_INCENTIVE_ACTION_ENTITY.DECLINED_APPLICATION_AMOUNT_NULLABLE)
	private BigDecimal declinedApplicationAmount;

	/**
	 * Constructs {@link BCcExternalIncentiveActionEO}
	 */
	public BCcExternalIncentiveActionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalIncentiveActionId();
	}

	/**
	 * Gets externalIncentiveActionId
	 *
	 * @return externalIncentiveActionId
	 */
	public BCcDataId getExternalIncentiveActionId() {
		return externalIncentiveActionId;
	}

	/**
	 * @return the promoteAction
	 */
	public BCcPromoteActionEO getPromoteAction() {
		return promoteAction;
	}

	/**
	 * @param aPromoteAction the promoteAction
	 */
	public void setPromoteAction(BCcPromoteActionEO aPromoteAction) {
		promoteAction = aPromoteAction;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the actionCode
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * @param aActionCode the actionCode
	 */
	public void setActionCode(String aActionCode) {
		actionCode = aActionCode;
	}

	/**
	 * @return the actionName
	 */
	public String getActionName() {
		return actionName;
	}

	/**
	 * @param aActionName the actionName
	 */
	public void setActionName(String aActionName) {
		actionName = aActionName;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the actionState
	 */
	public BCnExternalIncentiveActionState getActionState() {
		return actionState;
	}

	/**
	 * @param aActionState the actionState
	 */
	public void setActionState(BCnExternalIncentiveActionState aActionState) {
		actionState = aActionState;
	}

	/**
	 * @return the accountName
	 */
	public String getAccountName() {
		return accountName;
	}

	/**
	 * @param aAccountName the accountName
	 */
	public void setAccountName(String aAccountName) {
		accountName = aAccountName;
	}

	/**
	 * @return the budgetName
	 */
	public String getBudgetName() {
		return budgetName;
	}

	/**
	 * @param aBudgetName the budgetName
	 */
	public void setBudgetName(String aBudgetName) {
		budgetName = aBudgetName;
	}

	/**
	 * @return the newApplicationCount
	 */
	public Integer getNewApplicationCount() {
		return newApplicationCount;
	}

	/**
	 * @param aNewApplicationCount the newApplicationCount
	 */
	public void setNewApplicationCount(Integer aNewApplicationCount) {
		newApplicationCount = aNewApplicationCount;
	}

	/**
	 * @return the newApplicationAmount
	 */
	public BigDecimal getNewApplicationAmount() {
		return newApplicationAmount;
	}

	/**
	 * @param aNewApplicationAmount the newApplicationAmount
	 */
	public void setNewApplicationAmount(BigDecimal aNewApplicationAmount) {
		newApplicationAmount = aNewApplicationAmount;
	}

	/**
	 * @return the exportedApplicationCount
	 */
	public Integer getExportedApplicationCount() {
		return exportedApplicationCount;
	}

	/**
	 * @param aExportedApplicationCount the exportedApplicationCount
	 */
	public void setExportedApplicationCount(Integer aExportedApplicationCount) {
		exportedApplicationCount = aExportedApplicationCount;
	}

	/**
	 * @return the exportedApplicationAmount
	 */
	public BigDecimal getExportedApplicationAmount() {
		return exportedApplicationAmount;
	}

	/**
	 * @param aExportedApplicationAmount the exportedApplicationAmount
	 */
	public void setExportedApplicationAmount(BigDecimal aExportedApplicationAmount) {
		exportedApplicationAmount = aExportedApplicationAmount;
	}

	/**
	 * @return the bookedApplicationCount
	 */
	public Integer getBookedApplicationCount() {
		return bookedApplicationCount;
	}

	/**
	 * @param aBookedApplicationCount the bookedApplicationCount
	 */
	public void setBookedApplicationCount(Integer aBookedApplicationCount) {
		bookedApplicationCount = aBookedApplicationCount;
	}

	/**
	 * @return the bookedApplicationAmount
	 */
	public BigDecimal getBookedApplicationAmount() {
		return bookedApplicationAmount;
	}

	/**
	 * @param aBookedApplicationAmount the bookedApplicationAmount
	 */
	public void setBookedApplicationAmount(BigDecimal aBookedApplicationAmount) {
		bookedApplicationAmount = aBookedApplicationAmount;
	}

	/**
	 * @return the declinedApplicationCount
	 */
	public Integer getDeclinedApplicationCount() {
		return declinedApplicationCount;
	}

	/**
	 * @param aDeclinedApplicationCount the declinedApplicationCount
	 */
	public void setDeclinedApplicationCount(Integer aDeclinedApplicationCount) {
		declinedApplicationCount = aDeclinedApplicationCount;
	}

	/**
	 * @return the declinedApplicationAmount
	 */
	public BigDecimal getDeclinedApplicationAmount() {
		return declinedApplicationAmount;
	}

	/**
	 * @param aDeclinedApplicationAmount the declinedApplicationAmount
	 */
	public void setDeclinedApplicationAmount(BigDecimal aDeclinedApplicationAmount) {
		declinedApplicationAmount = aDeclinedApplicationAmount;
	}
}
