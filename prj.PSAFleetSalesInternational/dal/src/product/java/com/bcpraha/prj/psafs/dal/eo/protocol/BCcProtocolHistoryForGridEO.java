package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolHistoryChangeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalCancellationReasonEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolDealerAccessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolHistoryChangeTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTransformTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolHistoryForGridEO}
 * </p>
 * <p>
 * Description: Protocol history for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev : 573 $
 * @date 23.09.2020 14:10:58
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolHistoryForGridEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_HISTORY_IDENT_FIELD_NAME, unique = true)
	private String protocolHistoryIdent;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME)
	private BCcDataId protocolId;

	@Type(type = BCcProtocolHistoryChangeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_CHANGE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolHistoryChangeType changeType;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_OWNER_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolOwnerUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolValidUntil;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROMO_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodes;

	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolState protocolState;

	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.FINANCING_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolFinancingType protocolFinancingType;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.IS_SENT_TO_CUSTOMER_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isSentToCustomer;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.IS_SIGNED_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isSigned;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String comment;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isConfidential;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolRequestId;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolRequestCode;

	@Type(type = BCcProtocolRequestTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_REQUEST_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestType protocolRequestType;

	@Type(type = BCcProtocolRequestStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_REQUEST_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestState protocolRequestState;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId financialApprovalId;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String financialApprovalCode;

	@Type(type = BCcFinancialApprovalStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalState financialApprovalState;

	@Type(type = BCcFinancialApprovalCancellationReasonEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_CANCELLATION_REASON_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalCancellationReason financialApprovalCancellationReason;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolCarModelValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolCarModelValidUntil;

	@Type(type = BCcProtocolRequestTransformTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.TRANSFORM_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestTransformType transformType;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.DEALER_REST_MARGIN_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal dealerRestMargin;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal dealerRestMarginAmount;

	@Type(type = BCcProtocolDealerAccessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.DEALER_ACCESS_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolDealerAccessType dealerAccessType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_DEALER_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolDealerValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_DEALER_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolDealerValidUntil;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_LEASER_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolLeaserValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.PROTOCOL_LEASER_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolLeaserValidUntil;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.BENEFIT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String benefitName;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.BENEFIT_DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String benefitDescription;

	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.IS_DELETED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDeleted;

	/**
	 * Constructs {@link BCcProtocolHistoryForGridEO}
	 */
	public BCcProtocolHistoryForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolHistoryIdent();
	}

	/**
	 * @return the protocolHistoryIdent
	 */
	public String getProtocolHistoryIdent() {
		return protocolHistoryIdent;
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the changeType
	 */
	public BCnProtocolHistoryChangeType getChangeType() {
		return changeType;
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

	/**
	 * @return the protocolOwnerUserName
	 */
	public String getProtocolOwnerUserName() {
		return protocolOwnerUserName;
	}

	/**
	 * @return the protocolValidSince
	 */
	public Date getProtocolValidSince() {
		return protocolValidSince;
	}

	/**
	 * @return the protocolValidUntil
	 */
	public Date getProtocolValidUntil() {
		return protocolValidUntil;
	}

	/**
	 * @return the promoCodes
	 */
	public String getPromoCodes() {
		return promoCodes;
	}

	/**
	 * @return the protocolState
	 */
	public BCnProtocolState getProtocolState() {
		return protocolState;
	}

	/**
	 * @return the protocolFinancingType
	 */
	public BCnProtocolFinancingType getProtocolFinancingType() {
		return protocolFinancingType;
	}

	/**
	 * @return the sentToCustomer
	 */
	public Boolean getSentToCustomer() {
		return isSentToCustomer;
	}

	/**
	 * @return the signed
	 */
	public Boolean getSigned() {
		return isSigned;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @return the confidential
	 */
	public Boolean getConfidential() {
		return isConfidential;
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
	 * @return the protocolRequestType
	 */
	public BCnProtocolRequestType getProtocolRequestType() {
		return protocolRequestType;
	}

	/**
	 * @return the protocolRequestState
	 */
	public BCnProtocolRequestState getProtocolRequestState() {
		return protocolRequestState;
	}

	/**
	 * @return the financialApprovalId
	 */
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	/**
	 * @return the financialApprovalCode
	 */
	public String getFinancialApprovalCode() {
		return financialApprovalCode;
	}

	/**
	 * @return the financialApprovalState
	 */
	public BCnFinancialApprovalState getFinancialApprovalState() {
		return financialApprovalState;
	}

	/**
	 * @return the financialApprovalCancellationReason
	 */
	public BCnFinancialApprovalCancellationReason getFinancialApprovalCancellationReason() {
		return financialApprovalCancellationReason;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the protocolCarModelValidSince
	 */
	public Date getProtocolCarModelValidSince() {
		return protocolCarModelValidSince;
	}

	/**
	 * @return the protocolCarModelValidUntil
	 */
	public Date getProtocolCarModelValidUntil() {
		return protocolCarModelValidUntil;
	}

	/**
	 * @return the transformType
	 */
	public BCnProtocolRequestTransformType getTransformType() {
		return transformType;
	}

	/**
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @return the dealerRestMargin
	 */
	public BigDecimal getDealerRestMargin() {
		return dealerRestMargin;
	}

	/**
	 * @return the dealerRestMarginAmount
	 */
	public BigDecimal getDealerRestMarginAmount() {
		return dealerRestMarginAmount;
	}

	/**
	 * @return the dealerAccessType
	 */
	public BCnProtocolDealerAccessType getDealerAccessType() {
		return dealerAccessType;
	}

	/**
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * @return the protocolDealerValidSince
	 */
	public Date getProtocolDealerValidSince() {
		return protocolDealerValidSince;
	}

	/**
	 * @return the protocolDealerValidUntil
	 */
	public Date getProtocolDealerValidUntil() {
		return protocolDealerValidUntil;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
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
	 * @return the protocolLeaserValidSince
	 */
	public Date getProtocolLeaserValidSince() {
		return protocolLeaserValidSince;
	}

	/**
	 * @return the protocolLeaserValidUntil
	 */
	public Date getProtocolLeaserValidUntil() {
		return protocolLeaserValidUntil;
	}

	/**
	 * @return the benefitName
	 */
	public String getBenefitName() {
		return benefitName;
	}

	/**
	 * @return the benefitDescription
	 */
	public String getBenefitDescription() {
		return benefitDescription;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}
}
