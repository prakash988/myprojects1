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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolProfitabilityStudyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestResponsibleUserGroupEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcOwnerAreaTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestForGridEO}
 * </p>
 * <p>
 * Description: protocol request for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12 /17/2020 11:25 AM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolRequestForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolRequestId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolRequestCode;

	@Type(type = BCcProtocolRequestTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_REQUEST_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestType protocolRequestType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolSalesType protocolSalesType;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isConfidential;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROMO_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodes;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROMO_CODE_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodeNames;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId kamDistrictId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.SALES_AREA_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesAreaId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.OWNER_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId ownerUserId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.OWNER_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String ownerUserName;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.OWNER_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String ownerAreaName;

	@Type(type = BCcOwnerAreaTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.OWNER_AREA_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnOwnerAreaType ownerAreaType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String paymentTermLeadTimeTypeName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESOURCE_KEY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeResourceKeyId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer paymentTermLeadTimeInDays;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CAR_MODEL_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.TOTAL_ANNUAL_DEMAND_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalAnnualDemand;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String comment;

	@Type(type = BCcProtocolRequestStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.PROTOCOL_REQUEST_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestState protocolRequestState;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.IS_PROCESSED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isProcessed;

	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.FINANCING_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolFinancingType protocolFinancingType;

	@Type(type = BCcProtocolProfitabilityStudyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CURRENT_PROFITABILITY_STUDY_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolProfitabilityStudyState currentProfitabilityStudyState;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId responsibleUserId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.RESPONSIBLE_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserName;

	@Type(type = BCcProtocolRequestResponsibleUserGroupEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_FOR_GRID_ENTITY.RESPONSIBLE_USER_GROUP_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolRequestResponsibleUserGroup responsibleUserGroup;

	/**
	 * Constructs {@link BCcProtocolRequestForGridEO}
	 */
	public BCcProtocolRequestForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestId();
	}

	/**
	 * Gets protocol request id.
	 *
	 * @return protocol request id
	 */
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	/**
	 * Gets market id.
	 *
	 * @return market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets mandant id.
	 *
	 * @return mandant id
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * Gets market mandant id.
	 *
	 * @return market mandant id
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets mandant.
	 *
	 * @return mandant mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Gets protocol request code.
	 *
	 * @return protocol request code
	 */
	public String getProtocolRequestCode() {
		return protocolRequestCode;
	}

	/**
	 * Gets protocol request type.
	 *
	 * @return protocol request type
	 */
	public BCnProtocolRequestType getProtocolRequestType() {
		return protocolRequestType;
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
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * Gets protocol type name.
	 *
	 * @return protocol type name
	 */
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * Gets protocol level.
	 *
	 * @return protocol level
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * Gets protocol sales type.
	 *
	 * @return protocol sales type
	 */
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * @return the confidential
	 */
	public boolean isConfidential() {
		return isConfidential;
	}

	/**
	 * Gets promo codes.
	 *
	 * @return promo codes
	 */
	public String getPromoCodes() {
		return promoCodes;
	}

	/**
	 * Gets promo code names.
	 *
	 * @return promo code names
	 */
	public String getPromoCodeNames() {
		return promoCodeNames;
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
	 * Gets customer id.
	 *
	 * @return customer id
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * Gets customer code.
	 *
	 * @return customer code
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * Gets customer national ident.
	 *
	 * @return customer national ident
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * Gets customer legal name.
	 *
	 * @return customer legal name
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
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
	 * Gets dealer id.
	 *
	 * @return dealer id
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * Gets dealer number.
	 *
	 * @return dealer number
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * Gets dealer name.
	 *
	 * @return dealer name
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * Gets car model count.
	 *
	 * @return the carModelCount
	 */
	public Integer getCarModelCount() {
		return carModelCount;
	}

	/**
	 * Gets total annual demand.
	 *
	 * @return total annual demand
	 */
	public Integer getTotalAnnualDemand() {
		return totalAnnualDemand;
	}

	/**
	 * Gets comment.
	 *
	 * @return comment comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Gets protocol request state.
	 *
	 * @return protocol request state
	 */
	public BCnProtocolRequestState getProtocolRequestState() {
		return protocolRequestState;
	}

	/**
	 * Is processed boolean.
	 *
	 * @return the processed
	 */
	public boolean isProcessed() {
		return isProcessed;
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
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Gets responsible user id.
	 *
	 * @return the responsibleUserId
	 */
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	/**
	 * Gets responsible user name.
	 *
	 * @return responsible user name
	 */
	public String getResponsibleUserName() {
		return responsibleUserName;
	}

	/**
	 * Gets responsible user group.
	 *
	 * @return the responsibleUserGroup
	 */
	public BCnProtocolRequestResponsibleUserGroup getResponsibleUserGroup() {
		return responsibleUserGroup;
	}

}
