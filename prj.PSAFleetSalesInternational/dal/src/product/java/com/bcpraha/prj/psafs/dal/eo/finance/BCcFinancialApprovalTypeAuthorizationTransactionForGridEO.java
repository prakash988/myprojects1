package com.bcpraha.prj.psafs.dal.eo.finance;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeAuthorizationTransactionForGridEO}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization Transaction For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.07.2022 10:22
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalTypeAuthorizationTransactionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalTypeAuthorizationTransactionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId financialApprovalTypeAuthorizationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId financialApprovalTypeVersionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId transactionId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.AUTHORIZATION_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String authorizationGroupName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.RANKING_FIELD_NAME, insertable = false, updatable = false)
	private Integer ranking;

	@Type(type = BCcFinancialApprovalAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.AUTHORIZATION_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalAuthorizationLevel authorizationLevel;

	@Type(type = BCcFinancialApprovalAuthorizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.AUTHORIZATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalAuthorizationType authorizationType;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.IS_BUYBACK_FIELD_NAME, insertable = false, updatable = false)
	private boolean isBuyback;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.IS_F2M_FIELD_NAME, insertable = false, updatable = false)
	private boolean isF2M;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.IS_MANDATORY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isMandatory;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.IS_VOLUME_RESTRICTION_FIELD_NAME, insertable = false, updatable = false)
	private boolean isVolumeRestriction;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.IS_MARGIN_RESTRICTION_FIELD_NAME, insertable = false, updatable = false)
	private boolean isMarginRestriction;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.INCLUDED_MARKET_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String includedMarketCodes;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.EXCLUDED_MARKET_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String excludedMarketCodes;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.IS_DELETED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDeleted;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_FOR_GRID_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date originalChangeDate;

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTypeAuthorizationTransactionId();
	}

	/**
	 * @return the financialApprovalTypeAuthorizationTransactionId
	 */
	public BCcDataId getFinancialApprovalTypeAuthorizationTransactionId() {
		return financialApprovalTypeAuthorizationTransactionId;
	}

	/**
	 * @return the financialApprovalTypeAuthorizationId
	 */
	public BCcDataId getFinancialApprovalTypeAuthorizationId() {
		return financialApprovalTypeAuthorizationId;
	}

	/**
	 * @return the financialApprovalTypeVersionId
	 */
	public BCcDataId getFinancialApprovalTypeVersionId() {
		return financialApprovalTypeVersionId;
	}

	/**
	 * @return the transactionId
	 */
	public BCcDataId getTransactionId() {
		return transactionId;
	}

	/**
	 * @return the authorizationGroupName
	 */
	public String getAuthorizationGroupName() {
		return authorizationGroupName;
	}

	/**
	 * @return the ranking
	 */
	public Integer getRanking() {
		return ranking;
	}

	/**
	 * @return the authorizationLevel
	 */
	public BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel() {
		return authorizationLevel;
	}

	/**
	 * @return the authorizationType
	 */
	public BCnFinancialApprovalAuthorizationType getAuthorizationType() {
		return authorizationType;
	}

	/**
	 * @return the buyback
	 */
	public boolean isBuyback() {
		return isBuyback;
	}

	/**
	 * @return the f2M
	 */
	public boolean isF2M() {
		return isF2M;
	}

	/**
	 * @return the mandatory
	 */
	public boolean isMandatory() {
		return isMandatory;
	}

	/**
	 * @return the volumeRestriction
	 */
	public boolean isVolumeRestriction() {
		return isVolumeRestriction;
	}

	/**
	 * @return the marginRestriction
	 */
	public boolean isMarginRestriction() {
		return isMarginRestriction;
	}

	/**
	 * @return the includedMarketCodes
	 */
	public String getIncludedMarketCodes() {
		return includedMarketCodes;
	}

	/**
	 * @return the excludedMarketCodes
	 */
	public String getExcludedMarketCodes() {
		return excludedMarketCodes;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @return the originalChangeDate
	 */
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}
}
