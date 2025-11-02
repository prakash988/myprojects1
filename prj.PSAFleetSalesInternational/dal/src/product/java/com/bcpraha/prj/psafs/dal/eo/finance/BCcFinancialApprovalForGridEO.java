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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalBuybackTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalCancellationReasonEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalForGridEO}
 * </p>
 * <p>
 * Description: Financial Approval For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23.05.2022 15:49
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String mandantCode;

	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.ORIGIN_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataOriginType originType;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isConfidential;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolRequestId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolRequestCode;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.PROFITABILITY_STUDY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String profitabilityStudyCode;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.PROFITABILITY_STUDY_CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date profitabilityStudyCreatedAt;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String financialApprovalCode;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String financialApprovalTypeName;

	@Type(type = BCcFinancialApprovalStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalState financialApprovalState;

	@Type(type = BCcFinancialApprovalCancellationReasonEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CANCELLATION_REASON_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalCancellationReason cancellationReason;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId responsibleUserId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.RESPONSIBLE_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserName;

	@Type(type = BCcFinancialApprovalSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalSalesType salesType;

	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.FINANCING_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolFinancingType financingType;

	@Type(type = BCcFinancialApprovalBuybackTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.BUYBACK_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalBuybackType buybackType;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.IS_INTERNATIONAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isInternational;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.PENDING_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String pendingFinancialApprovalAuthorizationGroupNames;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcFinancialApprovalForGridEO}
	 */
	public BCcFinancialApprovalForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalId();
	}

	/**
	 * @return the financialApprovalId
	 */
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandant
	 */
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * @return the originType
	 */
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @return the confidential
	 */
	public boolean isConfidential() {
		return isConfidential;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the customerCode
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return the customerLegalName
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
	}

	/**
	 * @return the customerCategoryName
	 */
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @return the protocolRequestId
	 */
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	/**
	 * @return the protocolRequestCode
	 */
	public String getProtocolRequestCode() {
		return protocolRequestCode;
	}

	/**
	 * @return the profitabilityStudyCode
	 */
	public String getProfitabilityStudyCode() {
		return profitabilityStudyCode;
	}

	/**
	 * @return the profitabilityStudyCreatedAt
	 */
	public Date getProfitabilityStudyCreatedAt() {
		return profitabilityStudyCreatedAt;
	}

	/**
	 * @return the financialApprovalCode
	 */
	public String getFinancialApprovalCode() {
		return financialApprovalCode;
	}

	/**
	 * @return the financialApprovalTypeName
	 */
	public String getFinancialApprovalTypeName() {
		return financialApprovalTypeName;
	}

	/**
	 * @return the financialApprovalState
	 */
	public BCnFinancialApprovalState getFinancialApprovalState() {
		return financialApprovalState;
	}

	/**
	 * @return the cancellationReason
	 */
	public BCnFinancialApprovalCancellationReason getCancellationReason() {
		return cancellationReason;
	}

	/**
	 * @return the responsibleUserId
	 */
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	/**
	 * @return the responsibleUserName
	 */
	public String getResponsibleUserName() {
		return responsibleUserName;
	}

	/**
	 * @return the salesType
	 */
	public BCnFinancialApprovalSalesType getSalesType() {
		return salesType;
	}

	/**
	 * @return the financingType
	 */
	public BCnProtocolFinancingType getFinancingType() {
		return financingType;
	}

	/**
	 * @return the buybackType
	 */
	public BCnFinancialApprovalBuybackType getBuybackType() {
		return buybackType;
	}

	/**
	 * @return the international
	 */
	public boolean isInternational() {
		return isInternational;
	}

	/**
	 * @return the pendingFinancialApprovalAuthorizationGroupNames
	 */
	public String getPendingFinancialApprovalAuthorizationGroupNames() {
		return pendingFinancialApprovalAuthorizationGroupNames;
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
