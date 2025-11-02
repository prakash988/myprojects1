package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionTcoUsageTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBehaviorEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolDealerAccessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolProfitabilityStudyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolResponsibleUserGroupEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcOwnerAreaTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolForGridEO}
 * </p>
 * <p>
 * Description: Protocol for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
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
@Table(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.ORIGIN_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataOriginType originType;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isConfidential;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_RRDI_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String customerRrdiNumber;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PARENT_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId parentCustomerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PARENT_CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String parentCustomerName;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolSalesType protocolSalesType;

	@Type(type = BCcProtocolBehaviorEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_BEHAVIOR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolBehavior protocolBehavior;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeId;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String paymentTermLeadTimeTypeName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESOURCE_KEY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeResourceKeyId;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer paymentTermLeadTimeInDays;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROMO_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodes;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROMO_CODE_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodeNames;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.TCO_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String tcoCode;

	@Type(type = BCcProtocolBaseConditionTcoUsageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.TCO_USAGE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolBaseConditionTcoUsageType tcoUsageType;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CASH_CCB_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String cashCcbCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.LEASER_CCB_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String leaserCcbCode;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId kamDistrictId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.SALES_AREA_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesAreaId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.OWNER_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId ownerUserId;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.OWNER_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String ownerUserName;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.OWNER_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String ownerAreaName;

	@Type(type = BCcOwnerAreaTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.OWNER_AREA_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnOwnerAreaType ownerAreaType;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolState protocolState;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_STATE_CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolStateChangedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_STATE_CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolStateChangedAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.IS_OPEN_PROTOCOL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isOpenProtocolState;

	@Type(type = BCcProtocolResponsibleUserGroupEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.RESPONSIBLE_USER_GROUP_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolResponsibleUserGroup responsibleUserGroup;

	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.FINANCING_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolFinancingType protocolFinancingType;

	@Type(type = BCcProtocolProfitabilityStudyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CURRENT_PROFITABILITY_STUDY_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolProfitabilityStudyState currentProfitabilityStudyState;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String comment;

	@Type(type = BCcProtocolDealerAccessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.DEALER_ACCESS_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolDealerAccessType protocolDealerAccessType;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_DEALERS_FIELD_NAME, insertable = false, updatable = false)
	private String protocolDealers;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_LEASERS_FIELD_NAME, insertable = false, updatable = false)
	private String protocolLeasers;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CURRENT_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentCarCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.TARGET_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer targetCarCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcProtocolForGridEO}
	 */
	public BCcProtocolForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolId();
	}

	/**
	 * Gets protocol id.
	 *
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * Gets market id.
	 *
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets mandant id.
	 *
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * Gets market mandant id.
	 *
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * Gets market name.
	 *
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Gets origin type.
	 *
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
	 * Gets customer id.
	 *
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * Gets customer code.
	 *
	 * @return the customerCode
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * Gets customer national ident.
	 *
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return the customerRrdiNumber
	 */
	public String getCustomerRrdiNumber() {
		return customerRrdiNumber;
	}

	/**
	 * Gets customer legal name.
	 *
	 * @return the customerLegalName
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
	}

	/**
	 * Gets parent customer id.
	 *
	 * @return the parentCustomerId
	 */
	public BCcDataId getParentCustomerId() {
		return parentCustomerId;
	}

	/**
	 * Gets parent customer name.
	 *
	 * @return the parentCustomerName
	 */
	public String getParentCustomerName() {
		return parentCustomerName;
	}

	/**
	 * Gets protocol code.
	 *
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * Gets protocol type name.
	 *
	 * @return the protocolTypeName
	 */
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * Gets protocol level.
	 *
	 * @return the protocolLevel
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * Gets protocol sales type.
	 *
	 * @return the protocolSalesType
	 */
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * Gets protocol behavior.
	 *
	 * @return protocol behavior
	 */
	public BCnProtocolBehavior getProtocolBehavior() {
		return protocolBehavior;
	}

	/**
	 * Gets payment term lead time type id.
	 *
	 * @return payment term lead time type
	 */
	public BCcDataId getPaymentTermLeadTimeTypeId() {
		return paymentTermLeadTimeTypeId;
	}

	/**
	 * Gets payment term lead time type name.
	 *
	 * @return the payment term lead time type name
	 */
	public String getPaymentTermLeadTimeTypeName() {
		return paymentTermLeadTimeTypeName;
	}

	/**
	 * Gets payment term lead time type resource key id.
	 *
	 * @return the payment term lead time type resource key id
	 */
	public BCcDataId getPaymentTermLeadTimeTypeResourceKeyId() {
		return paymentTermLeadTimeTypeResourceKeyId;
	}

	/**
	 * Gets payment term lead time in days.
	 *
	 * @return payment term lead time in days
	 */
	public Integer getPaymentTermLeadTimeInDays() {
		return paymentTermLeadTimeInDays;
	}

	/**
	 * Gets promo codes.
	 *
	 * @return the promoCodes
	 */
	public String getPromoCodes() {
		return promoCodes;
	}

	/**
	 * Gets promo code names.
	 *
	 * @return the promoCodeNames
	 */
	public String getPromoCodeNames() {
		return promoCodeNames;
	}

	/**
	 * @return the tcoCode
	 */
	public String getTcoCode() {
		return tcoCode;
	}

	/**
	 * @return the tcoUsageType
	 */
	public BCnProtocolBaseConditionTcoUsageType getTcoUsageType() {
		return tcoUsageType;
	}

	/**
	 * @return the cashCcbCode
	 */
	public String getCashCcbCode() {
		return cashCcbCode;
	}

	/**
	 * @return the leaserCcbCode
	 */
	public String getLeaserCcbCode() {
		return leaserCcbCode;
	}

	/**
	 * Gets kam district id.
	 *
	 * @return the kamDistrictId
	 */
	public BCcDataId getKamDistrictId() {
		return kamDistrictId;
	}

	/**
	 * Gets sales area id.
	 *
	 * @return the salesAreaId
	 */
	public BCcDataId getSalesAreaId() {
		return salesAreaId;
	}

	/**
	 * Gets owner user id.
	 *
	 * @return the ownerUserId
	 */
	public BCcDataId getOwnerUserId() {
		return ownerUserId;
	}

	/**
	 * Gets owner user name.
	 *
	 * @return the ownerUserName
	 */
	public String getOwnerUserName() {
		return ownerUserName;
	}

	/**
	 * Gets owner area name.
	 *
	 * @return the ownerAreaName
	 */
	public String getOwnerAreaName() {
		return ownerAreaName;
	}

	/**
	 * Gets owner area type.
	 *
	 * @return the ownerAreaType
	 */
	public BCnOwnerAreaType getOwnerAreaType() {
		return ownerAreaType;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Gets protocol state.
	 *
	 * @return the protocolState
	 */
	public BCnProtocolState getProtocolState() {
		return protocolState;
	}

	/**
	 * Gets protocol state changed by user name.
	 *
	 * @return the protocolStateChangedByUserName
	 */
	public String getProtocolStateChangedByUserName() {
		return protocolStateChangedByUserName;
	}

	/**
	 * Gets protocol state changed at.
	 *
	 * @return the protocolStateChangedAt
	 */
	public Date getProtocolStateChangedAt() {
		return protocolStateChangedAt;
	}

	/**
	 * Is open protocol state boolean.
	 *
	 * @return is open protocol state
	 */
	public boolean isOpenProtocolState() {
		return isOpenProtocolState;
	}

	/**
	 * Gets responsible user group.
	 *
	 * @return the responsibleUserGroup
	 */
	public BCnProtocolResponsibleUserGroup getResponsibleUserGroup() {
		return responsibleUserGroup;
	}

	/**
	 * Gets protocol financing type.
	 *
	 * @return the protocolFinancingType
	 */
	public BCnProtocolFinancingType getProtocolFinancingType() {
		return protocolFinancingType;
	}

	/**
	 * Gets current profitability study state.
	 *
	 * @return the currentProfitabilityStudyState
	 */
	public BCnProtocolProfitabilityStudyState getCurrentProfitabilityStudyState() {
		return currentProfitabilityStudyState;
	}

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Gets protocol dealer access type.
	 *
	 * @return the protocolDealerAccessType
	 */
	public BCnProtocolDealerAccessType getProtocolDealerAccessType() {
		return protocolDealerAccessType;
	}

	/**
	 * @return the protocolDealers
	 */
	public String getProtocolDealers() {
		return protocolDealers;
	}

	/**
	 * @return the protocolLeasers
	 */
	public String getProtocolLeasers() {
		return protocolLeasers;
	}

	/**
	 * Gets current car count.
	 *
	 * @return the currentCarCount
	 */
	public Integer getCurrentCarCount() {
		return currentCarCount;
	}

	/**
	 * Gets target car count.
	 *
	 * @return the targetCarCount
	 */
	public Integer getTargetCarCount() {
		return targetCarCount;
	}

	/**
	 * Gets created by user name.
	 *
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * Gets created at.
	 *
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Gets changed by user name.
	 *
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
