package com.bcpraha.prj.psafs.dal.eo.sales;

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
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.sales.BCcSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesAnalysisForGridEO}
 * </p>
 * <p>
 * Description: sales analysis for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/26/2021 5:37 PM
 */
@Entity
@Table(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcSalesAnalysisForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSA_SALE_ENTITY.SALE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SALE_ID_FIELD_NAME, unique = true)
	private BCcDataId saleId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, unique = true)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.LEASER_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId leaserCustomerId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@Type(type = BCcSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnSalesType salesType;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_B2B_SALE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isB2bSale;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String orderNumber;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.LEASER_ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String leaserOrderNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderDate;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROMO_CODE_1_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode1;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_PROMO_CODE_1_MATCHING_FIELD_NAME, insertable = false, updatable = false)
	private boolean isPromoCode1Matching;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROMO_CODE_2_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode2;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.C1ST_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String c1stChannel;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String channel;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUB_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String subChannel;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUB_SUB_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private String subSubChannel;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DEAL_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealNumber;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DEAL_LINE_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealLineNumber;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DEAL_LINE_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String dealLineIdent;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.BUYBACK_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String buybackType;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.BUYBACK_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String buybackTypeName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.FLEET_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String fleetCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PAYMENT_METHOD_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String paymentMethodCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROMOTIONAL_OPERATION_1_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation1;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROMOTIONAL_OPERATION_2_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation2;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROMOTIONAL_OPERATION_3_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation3;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROMOTIONAL_OPERATION_4_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation4;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PROMOTIONAL_OPERATION_5_FIELD_NAME, insertable = false, updatable = false)
	private String promotionalOperation5;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.FINANCING_COMPANY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String financingCompanyCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.NET_PRICE_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal netPriceWithoutTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.NET_PRICE_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal netPriceIncludingTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PRICE_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal priceWithoutTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PRICE_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal priceIncludingTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.B2B_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal b2bDiscount;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.B2B_DISCOUNT_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal b2bDiscountWithoutTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.B2B_DISCOUNT_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal b2bDiscountIncludingTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.GLOBAL_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal globalDiscount;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.GLOBAL_DISCOUNT_WITHOUT_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal globalDiscountWithoutTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.GLOBAL_DISCOUNT_INCLUDING_TAXES_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal globalDiscountIncludingTaxes;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.BENEFITS_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal benefits;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal carDiscount;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CATALOGUE_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal cataloguePrice;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal cataloguePriceIncludingVat;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.INVOICE_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal invoiceAmount;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal invoiceAmountIncludingVat;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.OPTION_CATALOGUE_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal optionCataloguePrice;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.OPTION_INVOICE_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal optionInvoiceAmount;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.OPTION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer optionCount;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_FIELD_NAME, insertable = false, updatable = false)
	private String car;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAF_FIELD_NAME, insertable = false, updatable = false)
	private String caf;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.VEHICLE_STATUS_FIELD_NAME, insertable = false, updatable = false)
	private String vehicleStatus;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersionCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.REGISTRATION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String registrationNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date registrationDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.PRODUCTION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date productionDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SALES_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SALES_CANCELLATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesCancellationDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.ANNOUNCED_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date announcedDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.EXPECTED_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date expectedDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DEAL_CREATE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date dealCreateDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.WARRANTY_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date warrantyValidSince;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_MODEL_VERSION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersionName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_BODY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carBodyCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_DESIGN_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carDesignCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_ENGINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carEngineCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_GEAR_BOX_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carGearBoxCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_COUNTRY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carCountryCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carCustomerSegmentCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_MODEL_YEAR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYearCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_UTILIZATION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carUtilizationCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CAR_FUEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carFuelCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.ARCAD_ACTOR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String arcadActorCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.C1ST_CUSTOMER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String c1stCustomerIdent;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SALESMAN_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanIdent;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.COUNTERMARK_FIELD_NAME, insertable = false, updatable = false)
	private String countermark;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.TENANT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String tenantType;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_COMPANY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactCompanyName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_TVA_FIELD_NAME, insertable = false, updatable = false)
	private String contactTva;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_CONTACT_CUSTOMER_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isContactCustomerExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId contactCustomerId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String contactCustomerCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactCustomerLegalName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_CONTACT_PROTOCOL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isContactProtocolExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId contactProtocolId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String contactProtocolCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.CONTACT_PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactProtocolTypeName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_CONTACT_PROTOCOL_MATCHES_FIELD_NAME, insertable = false, updatable = false)
	private boolean isContactProtocolMatches;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_CONTACT_PROTOCOL_CAR_MODEL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isContactProtocolCarModelExists;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_COMPANY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String rContactCompanyName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_TVA_FIELD_NAME, insertable = false, updatable = false)
	private String rContactTva;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_R_CONTACT_CUSTOMER_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isRContactCustomerExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId rContactCustomerId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String rContactCustomerCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String rContactCustomerLegalName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_R_CONTACT_PROTOCOL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isRContactProtocolExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId rContactProtocolId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String rContactProtocolCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.R_CONTACT_PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String rContactProtocolTypeName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_R_CONTACT_PROTOCOL_MATCHES_FIELD_NAME, insertable = false, updatable = false)
	private boolean isRContactProtocolMatches;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_R_CONTACT_PROTOCOL_CAR_MODEL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isRContactProtocolCarModelExists;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_CUSTOMER_RRDI_FIELD_NAME, insertable = false, updatable = false)
	private String directCustomerRrdi;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_CUSTOMER_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectCustomerExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId directCustomerId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String directCustomerCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String directCustomerLegalName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_PROTOCOL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectProtocolExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId directProtocolId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String directProtocolCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String directProtocolTypeName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_PROTOCOL_MATCHES_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectProtocolMatches;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_PROTOCOL_CAR_MODEL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectProtocolCarModelExists;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_LEASER_CUSTOMER_RRDI_FIELD_NAME, insertable = false, updatable = false)
	private String directLeaserCustomerRrdi;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_LEASER_CUSTOMER_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectLeaserCustomerExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_LEASER_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId directLeaserCustomerId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_LEASER_CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String directLeaserCustomerCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_LEASER_CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String directLeaserCustomerLegalName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_LEASER_PROTOCOL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectLeaserProtocolExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_LEASER_PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId directLeaserProtocolId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_LEASER_PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String directLeaserProtocolCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.DIRECT_LEASER_PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String directLeaserProtocolTypeName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_LEASER_PROTOCOL_MATCHES_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectLeaserProtocolMatches;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_DIRECT_LEASER_PROTOCOL_CAR_MODEL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectLeaserProtocolCarModelExists;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_RRDI_FIELD_NAME, insertable = false, updatable = false)
	private String subscriberDirectCustomerRrdi;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_SUBSCRIBER_DIRECT_CUSTOMER_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSubscriberDirectCustomerExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId subscriberDirectCustomerId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String subscriberDirectCustomerCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String subscriberDirectCustomerLegalName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_SUBSCRIBER_DIRECT_PROTOCOL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSubscriberDirectProtocolExists;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId subscriberDirectProtocolId;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String subscriberDirectProtocolCode;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String subscriberDirectProtocolTypeName;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_SUBSCRIBER_DIRECT_PROTOCOL_MATCHES_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSubscriberDirectProtocolMatches;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.IS_SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_EXISTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSubscriberDirectProtocolCarModelExists;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_IS_CUSTOMER_FIELD_NAME, insertable = false, updatable = false)
	private boolean subscriberDirectIsCustomer;

	@Column(name = BCcgMetadata.V_SALES_ANALYSIS_FOR_GRID_ENTITY.SUBSCRIBER_DIRECT_IS_LEASER_FIELD_NAME, insertable = false, updatable = false)
	private boolean subscriberDirectIsLeaser;

	/**
	 * Constructs {@link BCcSalesAnalysisForGridEO}
	 */
	public BCcSalesAnalysisForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSaleId();
	}

	/**
	 * @return sale id
	 */
	public BCcDataId getSaleId() {
		return saleId;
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
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the leaserCustomerId
	 */
	public BCcDataId getLeaserCustomerId() {
		return leaserCustomerId;
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the protocolCarModelId
	 */
	public BCcDataId getProtocolCarModelId() {
		return protocolCarModelId;
	}

	/**
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the salesType
	 */
	public BCnSalesType getSalesType() {
		return salesType;
	}

	/**
	 * @return the b2bSale
	 */
	public boolean isB2bSale() {
		return isB2bSale;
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
	 * @return the promoCode1
	 */
	public String getPromoCode1() {
		return promoCode1;
	}

	/**
	 * @return the promoCode1Matching
	 */
	public boolean isPromoCode1Matching() {
		return isPromoCode1Matching;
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
	 * @return the buy back type name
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
	 * @return the net prince without taxes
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
	 * @return teh benefits
	 */
	public BigDecimal getBenefits() {
		return benefits;
	}

	/**
	 * @return the carDiscount
	 */
	public BigDecimal getCarDiscount() {
		return carDiscount;
	}

	/**
	 * @return the cataloguePrice
	 */
	public BigDecimal getCataloguePrice() {
		return cataloguePrice;
	}

	/**
	 * @return the cataloguePriceIncludingVat
	 */
	public BigDecimal getCataloguePriceIncludingVat() {
		return cataloguePriceIncludingVat;
	}

	/**
	 * @return the invoiceAmount
	 */
	public BigDecimal getInvoiceAmount() {
		return invoiceAmount;
	}

	/**
	 * @return the invoiceAmountIncludingVat
	 */
	public BigDecimal getInvoiceAmountIncludingVat() {
		return invoiceAmountIncludingVat;
	}

	/**
	 * @return the optionCataloguePrice
	 */
	public BigDecimal getOptionCataloguePrice() {
		return optionCataloguePrice;
	}

	/**
	 * @return the optionInvoiceAmount
	 */
	public BigDecimal getOptionInvoiceAmount() {
		return optionInvoiceAmount;
	}

	/**
	 * @return the optionCount
	 */
	public Integer getOptionCount() {
		return optionCount;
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
	 * @return teh deal create date
	 */
	public Date getDealCreateDate() {
		return dealCreateDate;
	}

	/**
	 * @return teh warranty valid since
	 */
	public Date getWarrantyValidSince() {
		return warrantyValidSince;
	}

	/**
	 * @return the carModelVersionName
	 */
	public String getCarModelVersionName() {
		return carModelVersionName;
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @return the carBodyCode
	 */
	public String getCarBodyCode() {
		return carBodyCode;
	}

	/**
	 * @return the carDesignCode
	 */
	public String getCarDesignCode() {
		return carDesignCode;
	}

	/**
	 * @return the carEngineCode
	 */
	public String getCarEngineCode() {
		return carEngineCode;
	}

	/**
	 * @return the carGearBoxCode
	 */
	public String getCarGearBoxCode() {
		return carGearBoxCode;
	}

	/**
	 * @return the carCountryCode
	 */
	public String getCarCountryCode() {
		return carCountryCode;
	}

	/**
	 * @return the carCustomerSegmentCode
	 */
	public String getCarCustomerSegmentCode() {
		return carCustomerSegmentCode;
	}

	/**
	 * @return the carModelYearCode
	 */
	public String getCarModelYearCode() {
		return carModelYearCode;
	}

	/**
	 * @return the carUtilizationCode
	 */
	public String getCarUtilizationCode() {
		return carUtilizationCode;
	}

	/**
	 * @return the carFuelCode
	 */
	public String getCarFuelCode() {
		return carFuelCode;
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
	 * @return the sales ident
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
	 * @return the contactCustomerExists
	 */
	public boolean isContactCustomerExists() {
		return isContactCustomerExists;
	}

	/**
	 * @return the contactCustomerId
	 */
	public BCcDataId getContactCustomerId() {
		return contactCustomerId;
	}

	/**
	 * @return the contactCustomerCode
	 */
	public String getContactCustomerCode() {
		return contactCustomerCode;
	}

	/**
	 * @return the contactCustomerLegalName
	 */
	public String getContactCustomerLegalName() {
		return contactCustomerLegalName;
	}

	/**
	 * @return the contactProtocolExists
	 */
	public boolean isContactProtocolExists() {
		return isContactProtocolExists;
	}

	/**
	 * @return the contactProtocolId
	 */
	public BCcDataId getContactProtocolId() {
		return contactProtocolId;
	}

	/**
	 * @return the contactProtocolCode
	 */
	public String getContactProtocolCode() {
		return contactProtocolCode;
	}

	/**
	 * @return the contactProtocolTypeName
	 */
	public String getContactProtocolTypeName() {
		return contactProtocolTypeName;
	}

	/**
	 * @return the contactProtocolMatches
	 */
	public boolean isContactProtocolMatches() {
		return isContactProtocolMatches;
	}

	/**
	 * @return the contactProtocolCarModelExists
	 */
	public boolean isContactProtocolCarModelExists() {
		return isContactProtocolCarModelExists;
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
	 * @return the RContactCustomerExists
	 */
	public boolean isRContactCustomerExists() {
		return isRContactCustomerExists;
	}

	/**
	 * @return the rContactCustomerId
	 */
	public BCcDataId getRContactCustomerId() {
		return rContactCustomerId;
	}

	/**
	 * @return the rContactCustomerCode
	 */
	public String getRContactCustomerCode() {
		return rContactCustomerCode;
	}

	/**
	 * @return the rContactCustomerLegalName
	 */
	public String getRContactCustomerLegalName() {
		return rContactCustomerLegalName;
	}

	/**
	 * @return the RContactProtocolExists
	 */
	public boolean isRContactProtocolExists() {
		return isRContactProtocolExists;
	}

	/**
	 * @return the rContactProtocolId
	 */
	public BCcDataId getRContactProtocolId() {
		return rContactProtocolId;
	}

	/**
	 * @return the rContactProtocolCode
	 */
	public String getRContactProtocolCode() {
		return rContactProtocolCode;
	}

	/**
	 * @return the rContactProtocolTypeName
	 */
	public String getRContactProtocolTypeName() {
		return rContactProtocolTypeName;
	}

	/**
	 * @return the RContactProtocolMatches
	 */
	public boolean isRContactProtocolMatches() {
		return isRContactProtocolMatches;
	}

	/**
	 * @return the RContactProtocolCarModelExists
	 */
	public boolean isRContactProtocolCarModelExists() {
		return isRContactProtocolCarModelExists;
	}

	/**
	 * @return the directCustomerRrdi
	 */
	public String getDirectCustomerRrdi() {
		return directCustomerRrdi;
	}

	/**
	 * @return the directCustomerExists
	 */
	public boolean isDirectCustomerExists() {
		return isDirectCustomerExists;
	}

	/**
	 * @return the directCustomerId
	 */
	public BCcDataId getDirectCustomerId() {
		return directCustomerId;
	}

	/**
	 * @return the directCustomerCode
	 */
	public String getDirectCustomerCode() {
		return directCustomerCode;
	}

	/**
	 * @return the directCustomerLegalName
	 */
	public String getDirectCustomerLegalName() {
		return directCustomerLegalName;
	}

	/**
	 * @return the directProtocolExists
	 */
	public boolean isDirectProtocolExists() {
		return isDirectProtocolExists;
	}

	/**
	 * @return the directProtocolId
	 */
	public BCcDataId getDirectProtocolId() {
		return directProtocolId;
	}

	/**
	 * @return the directProtocolCode
	 */
	public String getDirectProtocolCode() {
		return directProtocolCode;
	}

	/**
	 * @return the directProtocolTypeName
	 */
	public String getDirectProtocolTypeName() {
		return directProtocolTypeName;
	}

	/**
	 * @return the directProtocolMatches
	 */
	public boolean isDirectProtocolMatches() {
		return isDirectProtocolMatches;
	}

	/**
	 * @return the directProtocolCarModelExists
	 */
	public boolean isDirectProtocolCarModelExists() {
		return isDirectProtocolCarModelExists;
	}

	/**
	 * @return the directLeaserCustomerRrdi
	 */
	public String getDirectLeaserCustomerRrdi() {
		return directLeaserCustomerRrdi;
	}

	/**
	 * @return the directLeaserCustomerExists
	 */
	public boolean isDirectLeaserCustomerExists() {
		return isDirectLeaserCustomerExists;
	}

	/**
	 * @return the directLeaserCustomerId
	 */
	public BCcDataId getDirectLeaserCustomerId() {
		return directLeaserCustomerId;
	}

	/**
	 * @return the directLeaserCustomerCode
	 */
	public String getDirectLeaserCustomerCode() {
		return directLeaserCustomerCode;
	}

	/**
	 * @return the directLeaserCustomerLegalName
	 */
	public String getDirectLeaserCustomerLegalName() {
		return directLeaserCustomerLegalName;
	}

	/**
	 * @return the directLeaserProtocolExists
	 */
	public boolean isDirectLeaserProtocolExists() {
		return isDirectLeaserProtocolExists;
	}

	/**
	 * @return the directLeaserProtocolId
	 */
	public BCcDataId getDirectLeaserProtocolId() {
		return directLeaserProtocolId;
	}

	/**
	 * @return the directLeaserProtocolCode
	 */
	public String getDirectLeaserProtocolCode() {
		return directLeaserProtocolCode;
	}

	/**
	 * @return the directLeaserProtocolTypeName
	 */
	public String getDirectLeaserProtocolTypeName() {
		return directLeaserProtocolTypeName;
	}

	/**
	 * @return the directLeaserProtocolMatches
	 */
	public boolean isDirectLeaserProtocolMatches() {
		return isDirectLeaserProtocolMatches;
	}

	/**
	 * @return the directLeaserProtocolCarModelExists
	 */
	public boolean isDirectLeaserProtocolCarModelExists() {
		return isDirectLeaserProtocolCarModelExists;
	}

	/**
	 * @return the subscriberDirectCustomerRrdi
	 */
	public String getSubscriberDirectCustomerRrdi() {
		return subscriberDirectCustomerRrdi;
	}

	/**
	 * @return the subscriberDirectCustomerExists
	 */
	public boolean isSubscriberDirectCustomerExists() {
		return isSubscriberDirectCustomerExists;
	}

	/**
	 * @return the subscriberDirectCustomerId
	 */
	public BCcDataId getSubscriberDirectCustomerId() {
		return subscriberDirectCustomerId;
	}

	/**
	 * @return the subscriberDirectCustomerCode
	 */
	public String getSubscriberDirectCustomerCode() {
		return subscriberDirectCustomerCode;
	}

	/**
	 * @return the subscriberDirectCustomerLegalName
	 */
	public String getSubscriberDirectCustomerLegalName() {
		return subscriberDirectCustomerLegalName;
	}

	/**
	 * @return the subscriberDirectProtocolExists
	 */
	public boolean isSubscriberDirectProtocolExists() {
		return isSubscriberDirectProtocolExists;
	}

	/**
	 * @return the subscriberDirectProtocolId
	 */
	public BCcDataId getSubscriberDirectProtocolId() {
		return subscriberDirectProtocolId;
	}

	/**
	 * @return the subscriberDirectProtocolCode
	 */
	public String getSubscriberDirectProtocolCode() {
		return subscriberDirectProtocolCode;
	}

	/**
	 * @return the subscriberDirectProtocolTypeName
	 */
	public String getSubscriberDirectProtocolTypeName() {
		return subscriberDirectProtocolTypeName;
	}

	/**
	 * @return the subscriberDirectProtocolMatches
	 */
	public boolean isSubscriberDirectProtocolMatches() {
		return isSubscriberDirectProtocolMatches;
	}

	/**
	 * @return the subscriberDirectProtocolCarModelExists
	 */
	public boolean isSubscriberDirectProtocolCarModelExists() {
		return isSubscriberDirectProtocolCarModelExists;
	}

	/**
	 * @return the subscriberDirectIsCustomer
	 */
	public boolean isSubscriberDirectIsCustomer() {
		return subscriberDirectIsCustomer;
	}

	/**
	 * @return the subscriberDirectIsLeaser
	 */
	public boolean isSubscriberDirectIsLeaser() {
		return subscriberDirectIsLeaser;
	}
}
