package com.bcpraha.prj.psafs.dal.eo.extsys.cronos;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosSaleEO}
 * </p>
 * <p>
 * Description: External cronos sale EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 3.3.2021 18:05:30
 */
@Entity
@Table(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.ENTITY_NAME)
public class BCcExternalCronosSaleEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_CF1X_ENTITY.CRONOS_CF1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CRONOS_CF1X_ID_FIELD_NAME, unique = true)
	private BCcDataId cronosCf1xId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, unique = true)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String salesType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String orderNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.LEASER_ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String leaserOrderNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.ORDER_CREATE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderCreateDate;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DEALER_RRDI_FIELD_NAME, insertable = false, updatable = false)
	private String dealerRrdi;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROMO_CODE_1_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode1;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROMO_CODE_2_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode2;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.C1ST_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String c1stChannel;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String channel;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SUB_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String subChannel;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SUB_SUB_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String subSubChannel;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DEAL_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DEAL_LINE_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealLineNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DEAL_LINE_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String dealLineIdent;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.BUYBACK_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String buybackType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.BUYBACK_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String buybackTypeName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.FLEET_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String fleetCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PAYMENT_METHOD_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String paymentMethodCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROMOTIONAL_OPERATION_1_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation1;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROMOTIONAL_OPERATION_2_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation2;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROMOTIONAL_OPERATION_3_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation3;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROMOTIONAL_OPERATION_4_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation4;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PROMOTIONAL_OPERATION_5_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation5;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.FINANCING_COMPANY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String financingCompanyCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.NET_PRICE_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal netPriceWithoutTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.NET_PRICE_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal netPriceIncludingTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PRICE_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal priceWithoutTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PRICE_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal priceIncludingTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.B2B_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal b2bDiscount;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.B2B_DISCOUNT_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal b2bDiscountWithoutTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.B2B_DISCOUNT_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal b2bDiscountIncludingTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.GLOBAL_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal globalDiscount;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.GLOBAL_DISCOUNT_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal globalDiscountWithoutTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.GLOBAL_DISCOUNT_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal globalDiscountIncludingTaxes;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.BENEFITS_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal benefits;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CAR_FIELD_NAME, insertable = false, updatable = false)
	private String car;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CAF_FIELD_NAME, insertable = false, updatable = false)
	private String caf;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.VEHICLE_STATUS_FIELD_NAME, insertable = false, updatable = false)
	private String vehicleStatus;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.LCDV_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersionCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.REGISTRATION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String registrationNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date registrationDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.PRODUCTION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date productionDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SALES_CREATE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesCreateDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SALES_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SALES_CANCELLATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesCancellationDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.ANNOUNCED_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date announcedDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.EXPECTED_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date expectedDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DEAL_CREATE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date dealCreateDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.WARRANTY_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date warrantyValidSince;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.TI1X_ID_FIELD_NAME, insertable = false, updatable = false)
	private String ti1xId;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.ARCAD_ACTOR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String arcadActorCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.C1ST_CUSTOMER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String c1stCustomerIdent;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SALESMAN_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanIdent;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.COUNTERMARK_FIELD_NAME, insertable = false, updatable = false)
	private String countermark;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.TENANT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String tenantType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CONTACT_COMPANY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactCompanyName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CONTACT_TVA_FIELD_NAME, insertable = false, updatable = false)
	private String contactTva;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.R_CONTACT_COMPANY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String rContactCompanyName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.R_CONTACT_TVA_FIELD_NAME, insertable = false, updatable = false)
	private String rContactTva;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DIRECT_CUSTOMER_RRDI_FIELD_NAME, insertable = false, updatable = false)
	private String directCustomerRrdi;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_RRDI_FIELD_NAME, insertable = false, updatable = false)
	private String directLeaserCustomerRrdi;

	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_RRDI_FIELD_NAME, insertable = false, updatable = false)
	private String subscriberDirectCustomerRrdi;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CF1X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId cf1xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CONTACT_CF2X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId contactCf2xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.R_CONTACT_CF2X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId rContactCf2xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.AF1X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId af1xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.ECDC_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId ecdcLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.VE1X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId ve1xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.CR1X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId cr1xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.LA1X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId la1xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.DT1X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId dt1xLastExternalSystemLogId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CRONOS_SALE_ENTITY.LO1X_LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId lo1xLastExternalSystemLogId;

	/**
	 * Constructs {@link BCcExternalCronosSaleEO}
	 */
	public BCcExternalCronosSaleEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCronosCf1xId();
	}

	/**
	 * @return cronos CF1X id
	 */
	public BCcDataId getCronosCf1xId() {
		return cronosCf1xId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the salesType
	 */
	public String getSalesType() {
		return salesType;
	}

	/**
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @return the leaser order number
	 */
	public String getLeaserOrderNumber() {
		return leaserOrderNumber;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @return the orderCreateDate
	 */
	public Date getOrderCreateDate() {
		return orderCreateDate;
	}

	/**
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerRrdi
	 */
	public String getDealerRrdi() {
		return dealerRrdi;
	}

	/**
	 * @return the promoCode1
	 */
	public String getPromoCode1() {
		return promoCode1;
	}

	/**
	 * @return the promoCode2
	 */
	public String getPromoCode2() {
		return promoCode2;
	}

	/**
	 * @return the c1st channel
	 */
	public String getC1stChannel() {
		return c1stChannel;
	}

	/**
	 * @return the channel
	 */
	public String getChannel() {
		return channel;
	}

	/**
	 * @return the subChannel
	 */
	public String getSubChannel() {
		return subChannel;
	}

	/**
	 * @return the subSubChannel
	 */
	public String getSubSubChannel() {
		return subSubChannel;
	}

	/**
	 * @return the dealNumber
	 */
	public String getDealNumber() {
		return dealNumber;
	}

	/**
	 * @return the deal line number
	 */
	public String getDealLineNumber() {
		return dealLineNumber;
	}

	/**
	 * @return the deal line ident
	 */
	public String getDealLineIdent() {
		return dealLineIdent;
	}

	/**
	 * @return the buybackType
	 */
	public String getBuybackType() {
		return buybackType;
	}

	/**
	 * @return the buyback type name
	 */
	public String getBuybackTypeName() {
		return buybackTypeName;
	}

	/**
	 * @return the fleet code
	 */
	public String getFleetCode() {
		return fleetCode;
	}

	/**
	 * @return the payment method code
	 */
	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	/**
	 * @return the promotional operation 1
	 */
	public String getPromotionalOperation1() {
		return promotionalOperation1;
	}

	/**
	 * @return the promotional operation 2
	 */
	public String getPromotionalOperation2() {
		return promotionalOperation2;
	}

	/**
	 * @return the promotional operation 3
	 */
	public String getPromotionalOperation3() {
		return promotionalOperation3;
	}

	/**
	 * @return the promotional operation 4
	 */
	public String getPromotionalOperation4() {
		return promotionalOperation4;
	}

	/**
	 * @return the promotional operation 5
	 */
	public String getPromotionalOperation5() {
		return promotionalOperation5;
	}

	/**
	 * @return the financing company code
	 */
	public String getFinancingCompanyCode() {
		return financingCompanyCode;
	}

	/**
	 * @return the net price without taxes
	 */
	public BigDecimal getNetPriceWithoutTaxes() {
		return netPriceWithoutTaxes;
	}

	/**
	 * @return the net price including taxes
	 */
	public BigDecimal getNetPriceIncludingTaxes() {
		return netPriceIncludingTaxes;
	}

	/**
	 * @return the price without taxes
	 */
	public BigDecimal getPriceWithoutTaxes() {
		return priceWithoutTaxes;
	}

	/**
	 * @return the price including taxes
	 */
	public BigDecimal getPriceIncludingTaxes() {
		return priceIncludingTaxes;
	}

	/**
	 * @return the b2bDiscount
	 */
	public BigDecimal getB2bDiscount() {
		return b2bDiscount;
	}

	/**
	 * @return the b2b discount without taxes
	 */
	public BigDecimal getB2bDiscountWithoutTaxes() {
		return b2bDiscountWithoutTaxes;
	}

	/**
	 * @return the b2b discount including taxes
	 */
	public BigDecimal getB2bDiscountIncludingTaxes() {
		return b2bDiscountIncludingTaxes;
	}

	/**
	 * @return the global discount
	 */
	public BigDecimal getGlobalDiscount() {
		return globalDiscount;
	}

	/**
	 * @return the global discount without taxes
	 */
	public BigDecimal getGlobalDiscountWithoutTaxes() {
		return globalDiscountWithoutTaxes;
	}

	/**
	 * @return the global discount including taxes
	 */
	public BigDecimal getGlobalDiscountIncludingTaxes() {
		return globalDiscountIncludingTaxes;
	}

	/**
	 * @return the benefits
	 */
	public BigDecimal getBenefits() {
		return benefits;
	}

	/**
	 * @return the car
	 */
	public String getCar() {
		return car;
	}

	/**
	 * @return the caf
	 */
	public String getCaf() {
		return caf;
	}

	/**
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @return the vehicle status
	 */
	public String getVehicleStatus() {
		return vehicleStatus;
	}

	/**
	 * @return the carModelVersionCode
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * @return the registrationNumber
	 */
	public String getRegistrationNumber() {
		return registrationNumber;
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @return the productionDate
	 */
	public Date getProductionDate() {
		return productionDate;
	}

	/**
	 * @return the salesCreateDate
	 */
	public Date getSalesCreateDate() {
		return salesCreateDate;
	}

	/**
	 * @return the salesDate
	 */
	public Date getSalesDate() {
		return salesDate;
	}

	/**
	 * @return the salesCancellationDate
	 */
	public Date getSalesCancellationDate() {
		return salesCancellationDate;
	}

	/**
	 * @return the announced delivery date
	 */
	public Date getAnnouncedDeliveryDate() {
		return announcedDeliveryDate;
	}

	/**
	 * @return the expected delivery date
	 */
	public Date getExpectedDeliveryDate() {
		return expectedDeliveryDate;
	}

	/**
	 * @return the deal create date
	 */
	public Date getDealCreateDate() {
		return dealCreateDate;
	}

	/**
	 * @return the warranty valid since
	 */
	public Date getWarrantyValidSince() {
		return warrantyValidSince;
	}

	/**
	 * @return the ti1xId
	 */
	public String getTi1xId() {
		return ti1xId;
	}

	/**
	 * @return the arcad actor code
	 */
	public String getArcadActorCode() {
		return arcadActorCode;
	}

	/**
	 * @return the c1st customer ident
	 */
	public String getC1stCustomerIdent() {
		return c1stCustomerIdent;
	}

	/**
	 * @return the business customer number
	 */
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @return the salesman ident
	 */
	public String getSalesmanIdent() {
		return salesmanIdent;
	}

	/**
	 * @return the countermark
	 */
	public String getCountermark() {
		return countermark;
	}

	/**
	 * @return the tenant type
	 */
	public String getTenantType() {
		return tenantType;
	}

	/**
	 * @return the contactCompanyName
	 */
	public String getContactCompanyName() {
		return contactCompanyName;
	}

	/**
	 * @return the contactTva
	 */
	public String getContactTva() {
		return contactTva;
	}

	/**
	 * @return the rContactCompanyName
	 */
	public String getRContactCompanyName() {
		return rContactCompanyName;
	}

	/**
	 * @return the rContactTva
	 */
	public String getRContactTva() {
		return rContactTva;
	}

	/**
	 * @return the directCustomerRrdi
	 */
	public String getDirectCustomerRrdi() {
		return directCustomerRrdi;
	}

	/**
	 * @return the directLeaserCustomerRrdi
	 */
	public String getDirectLeaserCustomerRrdi() {
		return directLeaserCustomerRrdi;
	}

	/**
	 * @return the subscriberDirectCustomerRrdi
	 */
	public String getSubscriberDirectCustomerRrdi() {
		return subscriberDirectCustomerRrdi;
	}

	/**
	 * @return the cf1xLastExternalSystemLogId
	 */
	public BCcDataId getCf1xLastExternalSystemLogId() {
		return cf1xLastExternalSystemLogId;
	}

	/**
	 * @return the contactCf2xLastExternalSystemLogId
	 */
	public BCcDataId getContactCf2xLastExternalSystemLogId() {
		return contactCf2xLastExternalSystemLogId;
	}

	/**
	 * @return the rContactCf2xLastExternalSystemLogId
	 */
	public BCcDataId getRContactCf2xLastExternalSystemLogId() {
		return rContactCf2xLastExternalSystemLogId;
	}

	/**
	 * @return the af1xLastExternalSystemLogId
	 */
	public BCcDataId getAf1xLastExternalSystemLogId() {
		return af1xLastExternalSystemLogId;
	}

	/**
	 * @return the ecdcLastExternalSystemLogId
	 */
	public BCcDataId getEcdcLastExternalSystemLogId() {
		return ecdcLastExternalSystemLogId;
	}

	/**
	 * @return the ve1xLastExternalSystemLogId
	 */
	public BCcDataId getVe1xLastExternalSystemLogId() {
		return ve1xLastExternalSystemLogId;
	}

	/**
	 * @return the cr1xLastExternalSystemLogId
	 */
	public BCcDataId getCr1xLastExternalSystemLogId() {
		return cr1xLastExternalSystemLogId;
	}

	/**
	 * @return the la1xLastExternalSystemLogId
	 */
	public BCcDataId getLa1xLastExternalSystemLogId() {
		return la1xLastExternalSystemLogId;
	}

	/**
	 * @return the dt1xLastExternalSystemLogId
	 */
	public BCcDataId getDt1xLastExternalSystemLogId() {
		return dt1xLastExternalSystemLogId;
	}

	/**
	 * @return the lo1xLastExternalSystemLogId
	 */
	public BCcDataId getLo1xLastExternalSystemLogId() {
		return lo1xLastExternalSystemLogId;
	}
}
