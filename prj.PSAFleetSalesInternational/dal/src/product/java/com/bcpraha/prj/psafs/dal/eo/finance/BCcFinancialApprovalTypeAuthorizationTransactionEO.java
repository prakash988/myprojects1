package com.bcpraha.prj.psafs.dal.eo.finance;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeAuthorizationTransactionEO}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization Transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.06.2022 7:45
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalTypeAuthorizationTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalTypeAuthorizationTransactionId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersion;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	private BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorization;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroup;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.RANKING_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.RANKING_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.RANKING_NULLABLE)
	private Integer ranking;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.AUTHORIZATION_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	private BCnFinancialApprovalAuthorizationLevel authorizationLevel;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.AUTHORIZATION_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.AUTHORIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.AUTHORIZATION_TYPE_NULLABLE)
	private BCnFinancialApprovalAuthorizationType authorizationType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_BUYBACK_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_BUYBACK_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_BUYBACK_NULLABLE)
	private Boolean isBuyback;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_F2M_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_F2M_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_F2M_NULLABLE)
	private Boolean isF2m;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_MANDATORY_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_MANDATORY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_MANDATORY_NULLABLE)
	private Boolean isMandatory;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_EO.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRANSACTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> financialApprovalTypeAuthorizationMarketRestrictionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_RESTRICTION_EO.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRANSACTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalTypeAuthorizationRestrictionEO> financialApprovalTypeAuthorizationRestrictionCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTypeAuthorizationTransactionId();
	}

	/**
	 * Gets financial approval type authorization transaction id.
	 *
	 * @return the financial approval type authorization transaction id
	 */
	public BCcDataId getFinancialApprovalTypeAuthorizationTransactionId() {
		return financialApprovalTypeAuthorizationTransactionId;
	}

	/**
	 * Gets financial approval type version.
	 *
	 * @return the financial approval type version
	 */
	public BCcFinancialApprovalTypeVersionEO getFinancialApprovalTypeVersion() {
		return financialApprovalTypeVersion;
	}

	/**
	 * Sets financial approval type version.
	 *
	 * @param aFinancialApprovalTypeVersion the financial approval type version
	 */
	public void setFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersion) {
		financialApprovalTypeVersion = aFinancialApprovalTypeVersion;
	}

	/**
	 * Gets financial approval type authorization.
	 *
	 * @return the financial approval type authorization
	 */
	public BCcFinancialApprovalTypeAuthorizationEO getFinancialApprovalTypeAuthorization() {
		return financialApprovalTypeAuthorization;
	}

	/**
	 * Sets financial approval type authorization.
	 *
	 * @param aFinancialApprovalTypeAuthorization the financial approval type authorization
	 */
	public void setFinancialApprovalTypeAuthorization(BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorization) {
		financialApprovalTypeAuthorization = aFinancialApprovalTypeAuthorization;
	}

	/**
	 * Gets transaction eo.
	 *
	 * @return the transaction eo
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * Sets transaction eo.
	 *
	 * @param aTransactionEO the transaction eo
	 */
	public void setTransaction(BCcTransactionEO aTransactionEO) {
		transaction = aTransactionEO;
	}

	/**
	 * Gets financial approval authorization group.
	 *
	 * @return the financial approval authorization group
	 */
	public BCcFinancialApprovalAuthorizationGroupEO getFinancialApprovalAuthorizationGroup() {
		return financialApprovalAuthorizationGroup;
	}

	/**
	 * Sets financial approval authorization group.
	 *
	 * @param aFinancialApprovalAuthorizationGroup the financial approval authorization group
	 */
	public void setFinancialApprovalAuthorizationGroup(BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroup) {
		financialApprovalAuthorizationGroup = aFinancialApprovalAuthorizationGroup;
	}

	/**
	 * Gets ranking.
	 *
	 * @return the ranking
	 */
	public Integer getRanking() {
		return ranking;
	}

	/**
	 * Sets ranking.
	 *
	 * @param aRanking the ranking
	 */
	public void setRanking(Integer aRanking) {
		ranking = aRanking;
	}

	/**
	 * Gets authorization level.
	 *
	 * @return the authorization level
	 */
	public BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel() {
		return authorizationLevel;
	}

	/**
	 * Sets authorization level.
	 *
	 * @param aAuthorizationLevel the authorization level
	 */
	public void setAuthorizationLevel(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {
		authorizationLevel = aAuthorizationLevel;
	}

	/**
	 * Gets authorization type.
	 *
	 * @return the authorization type
	 */
	public BCnFinancialApprovalAuthorizationType getAuthorizationType() {
		return authorizationType;
	}

	/**
	 * Sets authorization type.
	 *
	 * @param aAuthorizationType the authorization type
	 */
	public void setAuthorizationType(BCnFinancialApprovalAuthorizationType aAuthorizationType) {
		authorizationType = aAuthorizationType;
	}

	/**
	 * Gets buyback.
	 *
	 * @return the buyback
	 */
	public Boolean getBuyback() {
		return isBuyback;
	}

	/**
	 * Sets buyback.
	 *
	 * @param aBuyback the buyback
	 */
	public void setBuyback(Boolean aBuyback) {
		isBuyback = aBuyback;
	}

	/**
	 * Gets f2m.
	 *
	 * @return the f2m
	 */
	public Boolean getF2m() {
		return isF2m;
	}

	/**
	 * Sets f2m.
	 *
	 * @param aF2M the f2m
	 */
	public void setF2m(Boolean aF2M) {
		isF2m = aF2M;
	}

	/**
	 * Gets mandatory.
	 *
	 * @return the mandatory
	 */
	public Boolean getMandatory() {
		return isMandatory;
	}

	/**
	 * Sets mandatory.
	 *
	 * @param aMandatory the mandatory
	 */
	public void setMandatory(Boolean aMandatory) {
		isMandatory = aMandatory;
	}

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Gets deleted.
	 *
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets original change date.
	 *
	 * @return the original change date
	 */
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * Sets original change date.
	 *
	 * @param aOriginalChangeDate the original change date
	 */
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}

	/**
	 * @return financial approval type authorization market restriction collection
	 */
	public Collection<BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> getFinancialApprovalTypeAuthorizationMarketRestrictionCollection() {
		return financialApprovalTypeAuthorizationMarketRestrictionCollection;
	}

	/**
	 * @return financial approval type authorization volume restriction collection
	 */
	public Collection<BCcFinancialApprovalTypeAuthorizationRestrictionEO> getFinancialApprovalTypeAuthorizationRestrictionCollection() {
		return financialApprovalTypeAuthorizationRestrictionCollection;
	}
}
