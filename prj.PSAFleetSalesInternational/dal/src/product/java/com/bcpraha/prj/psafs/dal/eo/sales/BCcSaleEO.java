package com.bcpraha.prj.psafs.dal.eo.sales;

import java.math.BigDecimal;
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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSaleEO}
 * </p>
 * <p>
 * Description: sale EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/26/2021 5:36 PM
 */
@Entity
@Table(name = BCcgMetadata.DSA_SALE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSA_SALE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSA_SALE_ENTITY.SEQUENCE_NAME)
})
public class BCcSaleEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSA_SALE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSA_SALE_ENTITY.SALE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.SALE_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SALE_ID_NULLABLE, unique = true)
	private BCcDataId saleId;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.LEASER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO leaserCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol; // protocol code + market mandant

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer; // dealerNumber - findDealerByFrrBrsNumber

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.ORDER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.ORDER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.ORDER_NUMBER_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.ORDER_NUMBER_LENGTH)
	private String orderNumber;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.LEASER_ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.LEASER_ORDER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.LEASER_ORDER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.LEASER_ORDER_NUMBER_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.LEASER_ORDER_NUMBER_LENGTH)
	private String leaserOrderNumber;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.ORDER_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.ORDER_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.ORDER_DATE_NULLABLE)
	private Date orderDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CODE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CODE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROTOCOL_CODE_LENGTH)
	private String protocolCode;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_1_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_1_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_1_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_1_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_1_LENGTH)
	private String promoCode1;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_2_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_2_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_2_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_2_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROMO_CODE_2_LENGTH)
	private String promoCode2;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.C1ST_CHANNEL_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CHANNEL_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CHANNEL_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CHANNEL_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CHANNEL_LENGTH)
	private String c1stChannel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CHANNEL_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.CHANNEL_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CHANNEL_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CHANNEL_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.CHANNEL_LENGTH)
	private String channel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SUB_CHANNEL_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.SUB_CHANNEL_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.SUB_CHANNEL_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SUB_CHANNEL_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.SUB_CHANNEL_LENGTH)
	private String subChannel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SUB_SUB_CHANNEL_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.SUB_SUB_CHANNEL_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.SUB_SUB_CHANNEL_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SUB_SUB_CHANNEL_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.SUB_SUB_CHANNEL_LENGTH)
	private String subSubChannel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DEAL_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.DEAL_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.DEAL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DEAL_NUMBER_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.DEAL_NUMBER_LENGTH)
	private String dealNumber;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_NUMBER_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_NUMBER_LENGTH)
	private String dealLineNumber;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_IDENT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_IDENT_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.DEAL_LINE_IDENT_LENGTH)
	private String dealLineIdent;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_LENGTH)
	private String buybackType;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_NAME_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_NAME_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.BUYBACK_TYPE_NAME_LENGTH)
	private String buybackTypeName;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.FLEET_CODE_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.FLEET_CODE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.FLEET_CODE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.FLEET_CODE_LENGTH)
	private String fleetCode;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PAYMENT_METHOD_CODE_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PAYMENT_METHOD_CODE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PAYMENT_METHOD_CODE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PAYMENT_METHOD_CODE_LENGTH)
	private String paymentMethodCode;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_1_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_1_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_1_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_1_LENGTH)
	private String promotionalOperation1;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_2_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_2_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_2_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_2_LENGTH)
	private String promotionalOperation2;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_3_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_3_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_3_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_3_LENGTH)
	private String promotionalOperation3;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_4_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_4_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_4_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_4_LENGTH)
	private String promotionalOperation4;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_5_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_5_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_5_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.PROMOTIONAL_OPERATION_5_LENGTH)
	private String promotionalOperation5;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.FINANCING_COMPANY_CODE_NULLABLE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.FINANCING_COMPANY_CODE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.FINANCING_COMPANY_CODE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.FINANCING_COMPANY_CODE_LENGTH)
	private String financingCompanyCode;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_WITHOUT_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_WITHOUT_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_WITHOUT_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_WITHOUT_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_WITHOUT_TAXES_NULLABLE)
	private BigDecimal netPriceWithoutTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_INCLUDING_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_INCLUDING_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_INCLUDING_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_INCLUDING_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.NET_PRICE_INCLUDING_TAXES_NULLABLE)
	private BigDecimal netPriceIncludingTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PRICE_WITHOUT_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.PRICE_WITHOUT_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.PRICE_WITHOUT_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PRICE_WITHOUT_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PRICE_WITHOUT_TAXES_NULLABLE)
	private BigDecimal priceWithoutTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PRICE_INCLUDING_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.PRICE_INCLUDING_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.PRICE_INCLUDING_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PRICE_INCLUDING_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PRICE_INCLUDING_TAXES_NULLABLE)
	private BigDecimal priceIncludingTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_NULLABLE)
	private BigDecimal b2bDiscount;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_WITHOUT_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_WITHOUT_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_WITHOUT_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_WITHOUT_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_WITHOUT_TAXES_NULLABLE)
	private BigDecimal b2bDiscountWithoutTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_INCLUDING_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_INCLUDING_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_INCLUDING_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_INCLUDING_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.B2B_DISCOUNT_INCLUDING_TAXES_NULLABLE)
	private BigDecimal b2bDiscountIncludingTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_NULLABLE)
	private BigDecimal globalDiscount;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_WITHOUT_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_WITHOUT_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_WITHOUT_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_WITHOUT_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_WITHOUT_TAXES_NULLABLE)
	private BigDecimal globalDiscountWithoutTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_INCLUDING_TAXES_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_INCLUDING_TAXES_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_INCLUDING_TAXES_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_INCLUDING_TAXES_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.GLOBAL_DISCOUNT_INCLUDING_TAXES_NULLABLE)
	private BigDecimal globalDiscountIncludingTaxes;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.BENEFITS_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.BENEFITS_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.BENEFITS_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.BENEFITS_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.BENEFITS_NULLABLE)
	private BigDecimal benefits;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CAR_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.CAR_DISCOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.CAR_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CAR_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CAR_DISCOUNT_NULLABLE)
	private BigDecimal carDiscount;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_NULLABLE)
	private BigDecimal cataloguePrice;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_NULLABLE)
	private BigDecimal cataloguePriceIncludingVat;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_NULLABLE)
	private BigDecimal invoiceAmount;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_NULLABLE)
	private BigDecimal invoiceAmountIncludingVat;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CAR_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.CAR_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CAR_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CAR_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.CAR_LENGTH)
	private String car;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CAF_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.CAF_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CAF_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CAF_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.CAF_LENGTH)
	private String caf;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.VIN_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.VIN_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.VIN_LENGTH)
	private String vin;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.VEHICLE_STATUS_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.VEHICLE_STATUS_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.VEHICLE_STATUS_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.VEHICLE_STATUS_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.VEHICLE_STATUS_LENGTH)
	private String vehicleStatus;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	private String carModelVersionCode;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_NUMBER_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_NUMBER_LENGTH)
	private String registrationNumber;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.REGISTRATION_DATE_NULLABLE)
	private Date registrationDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.PRODUCTION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.PRODUCTION_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.PRODUCTION_DATE_NULLABLE)
	private Date productionDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SALES_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.SALES_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SALES_DATE_NULLABLE)
	private Date salesDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SALES_CANCELLATION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.SALES_CANCELLATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SALES_CANCELLATION_DATE_NULLABLE)
	private Date salesCancellationDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.ANNOUNCED_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.ANNOUNCED_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.ANNOUNCED_DELIVERY_DATE_NULLABLE)
	private Date announcedDeliveryDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EXPECTED_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.EXPECTED_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EXPECTED_DELIVERY_DATE_NULLABLE)
	private Date expectedDeliveryDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DEAL_CREATE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.DEAL_CREATE_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DEAL_CREATE_DATE_NULLABLE)
	private Date dealCreateDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.WARRANTY_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.WARRANTY_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.WARRANTY_VALID_SINCE_NULLABLE)
	private Date warrantyValidSince;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.ARCAD_ACTOR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.ARCAD_ACTOR_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.ARCAD_ACTOR_CODE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.ARCAD_ACTOR_CODE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.ARCAD_ACTOR_CODE_LENGTH)
	private String arcadActorCode;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.C1ST_CUSTOMER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CUSTOMER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CUSTOMER_IDENT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CUSTOMER_IDENT_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.C1ST_CUSTOMER_IDENT_LENGTH)
	private String c1stCustomerIdent;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	private String businessCustomerNumber;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SALESMAN_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.SALESMAN_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.SALESMAN_IDENT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SALESMAN_IDENT_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.SALESMAN_IDENT_LENGTH)
	private String salesmanIdent;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.COUNTERMARK_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.COUNTERMARK_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.COUNTERMARK_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.COUNTERMARK_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.COUNTERMARK_LENGTH)
	private String countermark;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.TENANT_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.TENANT_TYPE_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.TENANT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.TENANT_TYPE_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.TENANT_TYPE_LENGTH)
	private String tenantType;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CONTACT_COMPANY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_COMPANY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_COMPANY_NAME_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_COMPANY_NAME_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_COMPANY_NAME_LENGTH)
	private String contactCompanyName;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CONTACT_TVA_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_TVA_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_TVA_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_TVA_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_TVA_LENGTH)
	private String contactTva;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CONTACT_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO contactCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO contactProtocol;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO contactProtocolCarModel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_COMPANY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_COMPANY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_COMPANY_NAME_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_COMPANY_NAME_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_COMPANY_NAME_LENGTH)
	private String rContactCompanyName;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_TVA_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_TVA_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_TVA_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_TVA_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_TVA_LENGTH)
	private String rContactTva;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO rContactCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO rContactProtocol;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.R_CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO rContactProtocolCarModel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_RRDI_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_RRDI_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_RRDI_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_RRDI_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_RRDI_LENGTH)
	private String directCustomerRrdi;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO directCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO directProtocol;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO directProtocolCarModel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_RRDI_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_RRDI_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_RRDI_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_RRDI_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_RRDI_LENGTH)
	private String directLeaserCustomerRrdi;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO directLeaserCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO directLeaserProtocol;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.DIRECT_LEASER_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO directLeaserProtocolCarModel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_RRDI_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_RRDI_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_RRDI_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_RRDI_NULLABLE, length = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_RRDI_LENGTH)
	private String subscriberDirectCustomerRrdi;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO subscriberDirectCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO subscriberDirectProtocol;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO subscriberDirectProtocolCarModel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO effectiveCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_LEASER_CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_LEASER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_LEASER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_LEASER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO effectiveLeaserCustomer;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO effectiveProtocol;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO effectiveProtocolCarModel;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_DELIVERY_DATE_NULLABLE)
	private Date effectiveDeliveryDate;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_INVOICE_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_INVOICE_AMOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_INVOICE_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_INVOICE_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_INVOICE_AMOUNT_NULLABLE)
	private BigDecimal effectiveInvoiceAmount;

	@Nullable(BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CATALOGUE_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CATALOGUE_PRICE_PRECISION, scale = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CATALOGUE_PRICE_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CATALOGUE_PRICE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_ENTITY.EFFECTIVE_CATALOGUE_PRICE_NULLABLE)
	private BigDecimal effectiveCataloguePrice;

	@OneToMany(mappedBy = BCcgEntityMetadata.SALE_CAR_MODEL_OPTION_EO.SALE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSaleCarModelOptionEO> saleCarModelOptionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_SALE_EVALUATION_EO.SALE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusSaleEvaluationEO> bonusSaleEvaluationCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcSaleEO}
	 */
	public BCcSaleEO() {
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
	 * @return the marketMandant
	 */
	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the leaserCustomer
	 */
	public BCcCustomerEO getLeaserCustomer() {
		return leaserCustomer;
	}

	/**
	 * @param aLeaserCustomer the leaserCustomer
	 */
	public void setLeaserCustomer(BCcCustomerEO aLeaserCustomer) {
		leaserCustomer = aLeaserCustomer;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the protocolCarModel
	 */
	public BCcProtocolCarModelEO getProtocolCarModel() {
		return protocolCarModel;
	}

	/**
	 * @param aProtocolCarModel the protocolCarModel
	 */
	public void setProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModel) {
		protocolCarModel = aProtocolCarModel;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @param aOrderNumber the orderNumber
	 */
	public void setOrderNumber(String aOrderNumber) {
		orderNumber = aOrderNumber;
	}

	/**
	 * @return the leaser order number
	 */
	public String getLeaserOrderNumber() {
		return leaserOrderNumber;
	}

	/**
	 * @param aLeaserOrderNumber the leaser order number
	 */
	public void setLeaserOrderNumber(String aLeaserOrderNumber) {
		leaserOrderNumber = aLeaserOrderNumber;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @param aOrderDate the orderDate
	 */
	public void setOrderDate(Date aOrderDate) {
		orderDate = aOrderDate;
	}

	/**
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @param aProtocolCode the protocolCode
	 */
	public void setProtocolCode(String aProtocolCode) {
		protocolCode = aProtocolCode;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the promoCode1
	 */
	public String getPromoCode1() {
		return promoCode1;
	}

	/**
	 * @param aPromoCode1 the promoCode1
	 */
	public void setPromoCode1(String aPromoCode1) {
		promoCode1 = aPromoCode1;
	}

	/**
	 * @return the promoCode2
	 */
	public String getPromoCode2() {
		return promoCode2;
	}

	/**
	 * @param aPromoCode2 the promoCode2
	 */
	public void setPromoCode2(String aPromoCode2) {
		promoCode2 = aPromoCode2;
	}

	/**
	 * @return the c1st channel
	 */
	public String getC1stChannel() {
		return c1stChannel;
	}

	/**
	 * @param aC1stChannel the c1st channel
	 */
	public void setC1stChannel(String aC1stChannel) {
		c1stChannel = aC1stChannel;
	}

	/**
	 * @return the channel
	 */
	public String getChannel() {
		return channel;
	}

	/**
	 * @param aChannel the channel
	 */
	public void setChannel(String aChannel) {
		channel = aChannel;
	}

	/**
	 * @return the subChannel
	 */
	public String getSubChannel() {
		return subChannel;
	}

	/**
	 * @param aSubChannel the subChannel
	 */
	public void setSubChannel(String aSubChannel) {
		subChannel = aSubChannel;
	}

	/**
	 * @return the subSubChannel
	 */
	public String getSubSubChannel() {
		return subSubChannel;
	}

	/**
	 * @param aSubSubChannel the subSubChannel
	 */
	public void setSubSubChannel(String aSubSubChannel) {
		subSubChannel = aSubSubChannel;
	}

	/**
	 * @return the dealNumber
	 */
	public String getDealNumber() {
		return dealNumber;
	}

	/**
	 * @param aDealNumber the dealNumber
	 */
	public void setDealNumber(String aDealNumber) {
		dealNumber = aDealNumber;
	}

	/**
	 * @return the deal line number
	 */
	public String getDealLineNumber() {
		return dealLineNumber;
	}

	/**
	 * @param aDealLineNumber the deal line number
	 */
	public void setDealLineNumber(String aDealLineNumber) {
		dealLineNumber = aDealLineNumber;
	}

	/**
	 * @return the deal line ident
	 */
	public String getDealLineIdent() {
		return dealLineIdent;
	}

	/**
	 * @param aDealLineIdent the deal line ident
	 */
	public void setDealLineIdent(String aDealLineIdent) {
		dealLineIdent = aDealLineIdent;
	}

	/**
	 * @return the buybackType
	 */
	public String getBuybackType() {
		return buybackType;
	}

	/**
	 * @param aBuybackType the buybackType
	 */
	public void setBuybackType(String aBuybackType) {
		buybackType = aBuybackType;
	}

	/**
	 * @return the buyback type name
	 */
	public String getBuybackTypeName() {
		return buybackTypeName;
	}

	/**
	 * @param aBuybackTypeName the buyback type name
	 */
	public void setBuybackTypeName(String aBuybackTypeName) {
		buybackTypeName = aBuybackTypeName;
	}

	/**
	 * @return the fleet code
	 */
	public String getFleetCode() {
		return fleetCode;
	}

	/**
	 * @param aFleetCode the fleet code
	 */
	public void setFleetCode(String aFleetCode) {
		fleetCode = aFleetCode;
	}

	/**
	 * @return the payment method code
	 */
	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	/**
	 * @param aPaymentMethodCode the payment method code
	 */
	public void setPaymentMethodCode(String aPaymentMethodCode) {
		paymentMethodCode = aPaymentMethodCode;
	}

	/**
	 * @return the promotional operation 1
	 */
	public String getPromotionalOperation1() {
		return promotionalOperation1;
	}

	/**
	 * @param aPromotionalOperation1 the promotional operation 1
	 */
	public void setPromotionalOperation1(String aPromotionalOperation1) {
		promotionalOperation1 = aPromotionalOperation1;
	}

	/**
	 * @return the promotional operation 2
	 */
	public String getPromotionalOperation2() {
		return promotionalOperation2;
	}

	/**
	 * @param aPromotionalOperation2 the promotional operation 2
	 */
	public void setPromotionalOperation2(String aPromotionalOperation2) {
		promotionalOperation2 = aPromotionalOperation2;
	}

	/**
	 * @return the promotional operation 3
	 */
	public String getPromotionalOperation3() {
		return promotionalOperation3;
	}

	/**
	 * @param aPromotionalOperation3 the promotional operation 3
	 */
	public void setPromotionalOperation3(String aPromotionalOperation3) {
		promotionalOperation3 = aPromotionalOperation3;
	}

	/**
	 * @return the promotional operation 4
	 */
	public String getPromotionalOperation4() {
		return promotionalOperation4;
	}

	/**
	 * @param aPromotionalOperation4 the promotional operation 4
	 */
	public void setPromotionalOperation4(String aPromotionalOperation4) {
		promotionalOperation4 = aPromotionalOperation4;
	}

	/**
	 * @return the promotional operation 5
	 */
	public String getPromotionalOperation5() {
		return promotionalOperation5;
	}

	/**
	 * @param aPromotionalOperation5 the promotional operation 5
	 */
	public void setPromotionalOperation5(String aPromotionalOperation5) {
		promotionalOperation5 = aPromotionalOperation5;
	}

	/**
	 * @return the financing company code
	 */
	public String getFinancingCompanyCode() {
		return financingCompanyCode;
	}

	/**
	 * @param aFinancingCompanyCode the financing company code
	 */
	public void setFinancingCompanyCode(String aFinancingCompanyCode) {
		financingCompanyCode = aFinancingCompanyCode;
	}

	/**
	 * @return the net price without taxes
	 */
	public BigDecimal getNetPriceWithoutTaxes() {
		return netPriceWithoutTaxes;
	}

	/**
	 * @param aNetPriceWithoutTaxes the net price without taxes
	 */
	public void setNetPriceWithoutTaxes(BigDecimal aNetPriceWithoutTaxes) {
		netPriceWithoutTaxes = aNetPriceWithoutTaxes;
	}

	/**
	 * @return the net price including taxes
	 */
	public BigDecimal getNetPriceIncludingTaxes() {
		return netPriceIncludingTaxes;
	}

	/**
	 * @param aNetPriceIncludingTaxes the net price including taxes
	 */
	public void setNetPriceIncludingTaxes(BigDecimal aNetPriceIncludingTaxes) {
		netPriceIncludingTaxes = aNetPriceIncludingTaxes;
	}

	/**
	 * @return the price without taxes
	 */
	public BigDecimal getPriceWithoutTaxes() {
		return priceWithoutTaxes;
	}

	/**
	 * @param aPriceWithoutTaxes the price without taxes
	 */
	public void setPriceWithoutTaxes(BigDecimal aPriceWithoutTaxes) {
		priceWithoutTaxes = aPriceWithoutTaxes;
	}

	/**
	 * @return yhe price including taxes
	 */
	public BigDecimal getPriceIncludingTaxes() {
		return priceIncludingTaxes;
	}

	/**
	 * @param aPriceIncludingTaxes the price including taxes
	 */
	public void setPriceIncludingTaxes(BigDecimal aPriceIncludingTaxes) {
		priceIncludingTaxes = aPriceIncludingTaxes;
	}

	/**
	 * @return the b2bDiscount
	 */
	public BigDecimal getB2bDiscount() {
		return b2bDiscount;
	}

	/**
	 * @param aB2bDiscount the b2bDiscount
	 */
	public void setB2bDiscount(BigDecimal aB2bDiscount) {
		b2bDiscount = aB2bDiscount;
	}

	/**
	 * @return the b2b discount without taxes
	 */
	public BigDecimal getB2bDiscountWithoutTaxes() {
		return b2bDiscountWithoutTaxes;
	}

	/**
	 * @param aB2bDiscountWithoutTaxes the b2b discount without taxes
	 */
	public void setB2bDiscountWithoutTaxes(BigDecimal aB2bDiscountWithoutTaxes) {
		b2bDiscountWithoutTaxes = aB2bDiscountWithoutTaxes;
	}

	/**
	 * @return the
	 */
	public BigDecimal getB2bDiscountIncludingTaxes() {
		return b2bDiscountIncludingTaxes;
	}

	/**
	 * @param aB2bDiscountIncludingTaxes the b2b discount including taxes
	 */
	public void setB2bDiscountIncludingTaxes(BigDecimal aB2bDiscountIncludingTaxes) {
		b2bDiscountIncludingTaxes = aB2bDiscountIncludingTaxes;
	}

	/**
	 * @return teh global discount
	 */
	public BigDecimal getGlobalDiscount() {
		return globalDiscount;
	}

	/**
	 * @param aGlobalDiscount the global discount
	 */
	public void setGlobalDiscount(BigDecimal aGlobalDiscount) {
		globalDiscount = aGlobalDiscount;
	}

	/**
	 * @return the global discount without taxes
	 */
	public BigDecimal getGlobalDiscountWithoutTaxes() {
		return globalDiscountWithoutTaxes;
	}

	/**
	 * @param aGlobalDiscountWithoutTaxes the global discount without taxes
	 */
	public void setGlobalDiscountWithoutTaxes(BigDecimal aGlobalDiscountWithoutTaxes) {
		globalDiscountWithoutTaxes = aGlobalDiscountWithoutTaxes;
	}

	/**
	 * @return the global discount including taxes
	 */
	public BigDecimal getGlobalDiscountIncludingTaxes() {
		return globalDiscountIncludingTaxes;
	}

	/**
	 * @param aGlobalDiscountIncludingTaxes the global discount including taxes
	 */
	public void setGlobalDiscountIncludingTaxes(BigDecimal aGlobalDiscountIncludingTaxes) {
		globalDiscountIncludingTaxes = aGlobalDiscountIncludingTaxes;
	}

	/**
	 * @return the benefits
	 */
	public BigDecimal getBenefits() {
		return benefits;
	}

	/**
	 * @param aBenefits the benefits
	 */
	public void setBenefits(BigDecimal aBenefits) {
		benefits = aBenefits;
	}

	/**
	 * @return the carDiscount
	 */
	public BigDecimal getCarDiscount() {
		return carDiscount;
	}

	/**
	 * @param aCarDiscount the carDiscount
	 */
	public void setCarDiscount(BigDecimal aCarDiscount) {
		carDiscount = aCarDiscount;
	}

	/**
	 * @return the cataloguePrice
	 */
	public BigDecimal getCataloguePrice() {
		return cataloguePrice;
	}

	/**
	 * @param aCataloguePrice the cataloguePrice
	 */
	public void setCataloguePrice(BigDecimal aCataloguePrice) {
		cataloguePrice = aCataloguePrice;
	}

	/**
	 * @return the cataloguePriceIncludingVat
	 */
	public BigDecimal getCataloguePriceIncludingVat() {
		return cataloguePriceIncludingVat;
	}

	/**
	 * @param aCataloguePriceIncludingVat the cataloguePriceIncludingVat
	 */
	public void setCataloguePriceIncludingVat(BigDecimal aCataloguePriceIncludingVat) {
		cataloguePriceIncludingVat = aCataloguePriceIncludingVat;
	}

	/**
	 * @return the invoiceAmount
	 */
	public BigDecimal getInvoiceAmount() {
		return invoiceAmount;
	}

	/**
	 * @param aInvoiceAmount the invoiceAmount
	 */
	public void setInvoiceAmount(BigDecimal aInvoiceAmount) {
		invoiceAmount = aInvoiceAmount;
	}

	/**
	 * @return the invoiceAmountIncludingVat
	 */
	public BigDecimal getInvoiceAmountIncludingVat() {
		return invoiceAmountIncludingVat;
	}

	/**
	 * @param aInvoiceAmountIncludingVat the invoiceAmountIncludingVat
	 */
	public void setInvoiceAmountIncludingVat(BigDecimal aInvoiceAmountIncludingVat) {
		invoiceAmountIncludingVat = aInvoiceAmountIncludingVat;
	}

	/**
	 * @return the car
	 */
	public String getCar() {
		return car;
	}

	/**
	 * @param aCar the car
	 */
	public void setCar(String aCar) {
		car = aCar;
	}

	/**
	 * @return the caf
	 */
	public String getCaf() {
		return caf;
	}

	/**
	 * @param aCaf the caf
	 */
	public void setCaf(String aCaf) {
		caf = aCaf;
	}

	/**
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @param aVin the vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @return the vehicle status
	 */
	public String getVehicleStatus() {
		return vehicleStatus;
	}

	/**
	 * @param aVehicleStatus the vehicle status
	 */
	public void setVehicleStatus(String aVehicleStatus) {
		vehicleStatus = aVehicleStatus;
	}

	/**
	 * @return the carModelVersionCode
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * @param aCarModelVersionCode the carModelVersionCode
	 */
	public void setCarModelVersionCode(String aCarModelVersionCode) {
		carModelVersionCode = aCarModelVersionCode;
	}

	/**
	 * @return the registrationNumber
	 */
	public String getRegistrationNumber() {
		return registrationNumber;
	}

	/**
	 * @param aRegistrationNumber the registrationNumber
	 */
	public void setRegistrationNumber(String aRegistrationNumber) {
		registrationNumber = aRegistrationNumber;
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @param aRegistrationDate the registrationDate
	 */
	public void setRegistrationDate(Date aRegistrationDate) {
		registrationDate = aRegistrationDate;
	}

	/**
	 * @return the productionDate
	 */
	public Date getProductionDate() {
		return productionDate;
	}

	/**
	 * @param aProductionDate the productionDate
	 */
	public void setProductionDate(Date aProductionDate) {
		productionDate = aProductionDate;
	}

	/**
	 * @return the salesDate
	 */
	public Date getSalesDate() {
		return salesDate;
	}

	/**
	 * @param aSalesDate the salesDate
	 */
	public void setSalesDate(Date aSalesDate) {
		salesDate = aSalesDate;
	}

	/**
	 * @return the salesCancellationDate
	 */
	public Date getSalesCancellationDate() {
		return salesCancellationDate;
	}

	/**
	 * @param aSalesCancellationDate the salesCancellationDate
	 */
	public void setSalesCancellationDate(Date aSalesCancellationDate) {
		salesCancellationDate = aSalesCancellationDate;
	}

	/**
	 * @return the announced delivery date
	 */
	public Date getAnnouncedDeliveryDate() {
		return announcedDeliveryDate;
	}

	/**
	 * @param aAnnouncedDeliveryDate the announced delivery date
	 */
	public void setAnnouncedDeliveryDate(Date aAnnouncedDeliveryDate) {
		announcedDeliveryDate = aAnnouncedDeliveryDate;
	}

	/**
	 * @return the expected delivery date
	 */
	public Date getExpectedDeliveryDate() {
		return expectedDeliveryDate;
	}

	/**
	 * @param aExpectedDeliveryDate the expected delivery date
	 */
	public void setExpectedDeliveryDate(Date aExpectedDeliveryDate) {
		expectedDeliveryDate = aExpectedDeliveryDate;
	}

	/**
	 * @return the deal create date
	 */
	public Date getDealCreateDate() {
		return dealCreateDate;
	}

	/**
	 * @param aDealCreateDate the deal create date
	 */
	public void setDealCreateDate(Date aDealCreateDate) {
		dealCreateDate = aDealCreateDate;
	}

	/**
	 * @return the warranty valid since
	 */
	public Date getWarrantyValidSince() {
		return warrantyValidSince;
	}

	/**
	 * @param aWarrantyValidSince the warranty valid since
	 */
	public void setWarrantyValidSince(Date aWarrantyValidSince) {
		warrantyValidSince = aWarrantyValidSince;
	}

	/**
	 * @return the arcad actor code
	 */
	public String getArcadActorCode() {
		return arcadActorCode;
	}

	/**
	 * @param aArcadActorCode the arcad actor code
	 */
	public void setArcadActorCode(String aArcadActorCode) {
		arcadActorCode = aArcadActorCode;
	}

	/**
	 * @return the c1st customer ident
	 */
	public String getC1stCustomerIdent() {
		return c1stCustomerIdent;
	}

	/**
	 * @param aC1stCustomerIdent the c1st customer ident
	 */
	public void setC1stCustomerIdent(String aC1stCustomerIdent) {
		c1stCustomerIdent = aC1stCustomerIdent;
	}

	/**
	 * @return the business customer number
	 */
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @param aBusinessCustomerNumber the business customer number
	 */
	public void setBusinessCustomerNumber(String aBusinessCustomerNumber) {
		businessCustomerNumber = aBusinessCustomerNumber;
	}

	/**
	 * @return the sales ident
	 */
	public String getSalesmanIdent() {
		return salesmanIdent;
	}

	/**
	 * @param aSalesmanIdent the sales ident
	 */
	public void setSalesmanIdent(String aSalesmanIdent) {
		salesmanIdent = aSalesmanIdent;
	}

	/**
	 * @return the countermark
	 */
	public String getCountermark() {
		return countermark;
	}

	/**
	 * @param aCountermark the countermark
	 */
	public void setCountermark(String aCountermark) {
		countermark = aCountermark;
	}

	/**
	 * @return the tenant type
	 */
	public String getTenantType() {
		return tenantType;
	}

	/**
	 * @param aTenantType the tenant type
	 */
	public void setTenantType(String aTenantType) {
		tenantType = aTenantType;
	}

	/**
	 * @return the contactCompanyName
	 */
	public String getContactCompanyName() {
		return contactCompanyName;
	}

	/**
	 * @param aContactCompanyName the contactCompanyName
	 */
	public void setContactCompanyName(String aContactCompanyName) {
		contactCompanyName = aContactCompanyName;
	}

	/**
	 * @return the contactTva
	 */
	public String getContactTva() {
		return contactTva;
	}

	/**
	 * @param aContactTva the contactTva
	 */
	public void setContactTva(String aContactTva) {
		contactTva = aContactTva;
	}

	/**
	 * @return the contactCustomer
	 */
	public BCcCustomerEO getContactCustomer() {
		return contactCustomer;
	}

	/**
	 * @param aContactCustomer the contactCustomer
	 */
	public void setContactCustomer(BCcCustomerEO aContactCustomer) {
		contactCustomer = aContactCustomer;
	}

	/**
	 * @return the contactProtocol
	 */
	public BCcProtocolEO getContactProtocol() {
		return contactProtocol;
	}

	/**
	 * @param aContactProtocol the contactProtocol
	 */
	public void setContactProtocol(BCcProtocolEO aContactProtocol) {
		contactProtocol = aContactProtocol;
	}

	/**
	 * @return the contactProtocolCarModel
	 */
	public BCcProtocolCarModelEO getContactProtocolCarModel() {
		return contactProtocolCarModel;
	}

	/**
	 * @param aContactProtocolCarModel the contactProtocolCarModel
	 */
	public void setContactProtocolCarModel(BCcProtocolCarModelEO aContactProtocolCarModel) {
		contactProtocolCarModel = aContactProtocolCarModel;
	}

	/**
	 * @return the rContactCompanyName
	 */
	public String getRContactCompanyName() {
		return rContactCompanyName;
	}

	/**
	 * @param aRContactCompanyName the rContactCompanyName
	 */
	public void setRContactCompanyName(String aRContactCompanyName) {
		rContactCompanyName = aRContactCompanyName;
	}

	/**
	 * @return the rContactTva
	 */
	public String getRContactTva() {
		return rContactTva;
	}

	/**
	 * @param aRContactTva the rContactTva
	 */
	public void setRContactTva(String aRContactTva) {
		rContactTva = aRContactTva;
	}

	/**
	 * @return the rContactCustomer
	 */
	public BCcCustomerEO getRContactCustomer() {
		return rContactCustomer;
	}

	/**
	 * @param aRContactCustomer the rContactCustomer
	 */
	public void setRContactCustomer(BCcCustomerEO aRContactCustomer) {
		rContactCustomer = aRContactCustomer;
	}

	/**
	 * @return the rContactProtocol
	 */
	public BCcProtocolEO getRContactProtocol() {
		return rContactProtocol;
	}

	/**
	 * @param aRContactProtocol the rContactProtocol
	 */
	public void setRContactProtocol(BCcProtocolEO aRContactProtocol) {
		rContactProtocol = aRContactProtocol;
	}

	/**
	 * @return the rContactProtocolCarModel
	 */
	public BCcProtocolCarModelEO getRContactProtocolCarModel() {
		return rContactProtocolCarModel;
	}

	/**
	 * @param aRContactProtocolCarModel the rContactProtocolCarModel
	 */
	public void setRContactProtocolCarModel(BCcProtocolCarModelEO aRContactProtocolCarModel) {
		rContactProtocolCarModel = aRContactProtocolCarModel;
	}

	/**
	 * @return the directCustomerRrdi
	 */
	public String getDirectCustomerRrdi() {
		return directCustomerRrdi;
	}

	/**
	 * @param aDirectCustomerRrdi the directCustomerRrdi
	 */
	public void setDirectCustomerRrdi(String aDirectCustomerRrdi) {
		directCustomerRrdi = aDirectCustomerRrdi;
	}

	/**
	 * @return the directCustomer
	 */
	public BCcCustomerEO getDirectCustomer() {
		return directCustomer;
	}

	/**
	 * @param aDirectCustomer the directCustomer
	 */
	public void setDirectCustomer(BCcCustomerEO aDirectCustomer) {
		directCustomer = aDirectCustomer;
	}

	/**
	 * @return the directProtocol
	 */
	public BCcProtocolEO getDirectProtocol() {
		return directProtocol;
	}

	/**
	 * @param aDirectProtocol the directProtocol
	 */
	public void setDirectProtocol(BCcProtocolEO aDirectProtocol) {
		directProtocol = aDirectProtocol;
	}

	/**
	 * @return the directProtocolCarModel
	 */
	public BCcProtocolCarModelEO getDirectProtocolCarModel() {
		return directProtocolCarModel;
	}

	/**
	 * @param aDirectProtocolCarModel the directProtocolCarModel
	 */
	public void setDirectProtocolCarModel(BCcProtocolCarModelEO aDirectProtocolCarModel) {
		directProtocolCarModel = aDirectProtocolCarModel;
	}

	/**
	 * @return the directLeaserCustomerRrdi
	 */
	public String getDirectLeaserCustomerRrdi() {
		return directLeaserCustomerRrdi;
	}

	/**
	 * @param aDirectLeaserCustomerRrdi the directLeaserCustomerRrdi
	 */
	public void setDirectLeaserCustomerRrdi(String aDirectLeaserCustomerRrdi) {
		directLeaserCustomerRrdi = aDirectLeaserCustomerRrdi;
	}

	/**
	 * @return the directLeaserCustomer
	 */
	public BCcCustomerEO getDirectLeaserCustomer() {
		return directLeaserCustomer;
	}

	/**
	 * @param aDirectLeaserCustomer the directLeaserCustomer
	 */
	public void setDirectLeaserCustomer(BCcCustomerEO aDirectLeaserCustomer) {
		directLeaserCustomer = aDirectLeaserCustomer;
	}

	/**
	 * @return the directLeaserProtocol
	 */
	public BCcProtocolEO getDirectLeaserProtocol() {
		return directLeaserProtocol;
	}

	/**
	 * @param aDirectLeaserProtocol the directLeaserProtocol
	 */
	public void setDirectLeaserProtocol(BCcProtocolEO aDirectLeaserProtocol) {
		directLeaserProtocol = aDirectLeaserProtocol;
	}

	/**
	 * @return the directLeaserProtocolCarModel
	 */
	public BCcProtocolCarModelEO getDirectLeaserProtocolCarModel() {
		return directLeaserProtocolCarModel;
	}

	/**
	 * @param aDirectLeaserProtocolCarModel the directLeaserProtocolCarModel
	 */
	public void setDirectLeaserProtocolCarModel(BCcProtocolCarModelEO aDirectLeaserProtocolCarModel) {
		directLeaserProtocolCarModel = aDirectLeaserProtocolCarModel;
	}

	/**
	 * @return the subscriberDirectCustomerRrdi
	 */
	public String getSubscriberDirectCustomerRrdi() {
		return subscriberDirectCustomerRrdi;
	}

	/**
	 * @param aSubscriberDirectCustomerRrdi the subscriberDirectCustomerRrdi
	 */
	public void setSubscriberDirectCustomerRrdi(String aSubscriberDirectCustomerRrdi) {
		subscriberDirectCustomerRrdi = aSubscriberDirectCustomerRrdi;
	}

	/**
	 * @return the subscriberDirectCustomer
	 */
	public BCcCustomerEO getSubscriberDirectCustomer() {
		return subscriberDirectCustomer;
	}

	/**
	 * @param aSubscriberDirectCustomer the subscriberDirectCustomer
	 */
	public void setSubscriberDirectCustomer(BCcCustomerEO aSubscriberDirectCustomer) {
		subscriberDirectCustomer = aSubscriberDirectCustomer;
	}

	/**
	 * @return the subscriberDirectProtocol
	 */
	public BCcProtocolEO getSubscriberDirectProtocol() {
		return subscriberDirectProtocol;
	}

	/**
	 * @param aSubscriberDirectProtocol the subscriberDirectProtocol
	 */
	public void setSubscriberDirectProtocol(BCcProtocolEO aSubscriberDirectProtocol) {
		subscriberDirectProtocol = aSubscriberDirectProtocol;
	}

	/**
	 * @return the subscriberDirectProtocolCarModel
	 */
	public BCcProtocolCarModelEO getSubscriberDirectProtocolCarModel() {
		return subscriberDirectProtocolCarModel;
	}

	/**
	 * @param aSubscriberDirectProtocolCarModel the subscriberDirectProtocolCarModel
	 */
	public void setSubscriberDirectProtocolCarModel(BCcProtocolCarModelEO aSubscriberDirectProtocolCarModel) {
		subscriberDirectProtocolCarModel = aSubscriberDirectProtocolCarModel;
	}

	/**
	 * @return the effective customer
	 */
	public BCcCustomerEO getEffectiveCustomer() {
		return effectiveCustomer;
	}

	/**
	 * @param aEffectiveCustomer the effectiveCustomer
	 */
	public void setEffectiveCustomer(BCcCustomerEO aEffectiveCustomer) {
		effectiveCustomer = aEffectiveCustomer;
	}

	/**
	 * @return effective leaser customer
	 */
	public BCcCustomerEO getEffectiveLeaserCustomer() {
		return effectiveLeaserCustomer;
	}

	/**
	 * @param aEffectiveLeaserCustomer effective leaser customer
	 */
	public void setEffectiveLeaserCustomer(BCcCustomerEO aEffectiveLeaserCustomer) {
		effectiveLeaserCustomer = aEffectiveLeaserCustomer;
	}

	/**
	 * @return the effectiveProtocol
	 */
	public BCcProtocolEO getEffectiveProtocol() {
		return effectiveProtocol;
	}

	/**
	 * @param aEffectiveProtocol the effectiveProtocol
	 */
	public void setEffectiveProtocol(BCcProtocolEO aEffectiveProtocol) {
		effectiveProtocol = aEffectiveProtocol;
	}

	/**
	 * @return the effectiveProtocolCarModel
	 */
	public BCcProtocolCarModelEO getEffectiveProtocolCarModel() {
		return effectiveProtocolCarModel;
	}

	/**
	 * @param aEffectiveProtocolCarModel the effectiveProtocolCarModel
	 */
	public void setEffectiveProtocolCarModel(BCcProtocolCarModelEO aEffectiveProtocolCarModel) {
		effectiveProtocolCarModel = aEffectiveProtocolCarModel;
	}

	/**
	 * @return the effectiveDeliveryDate
	 */
	public Date getEffectiveDeliveryDate() {
		return effectiveDeliveryDate;
	}

	/**
	 * @param aEffectiveDeliveryDate the effectiveDeliveryDate
	 */
	public void setEffectiveDeliveryDate(Date aEffectiveDeliveryDate) {
		effectiveDeliveryDate = aEffectiveDeliveryDate;
	}

	/**
	 * @return effective invoice amount
	 */
	public BigDecimal getEffectiveInvoiceAmount() {
		return effectiveInvoiceAmount;
	}

	/**
	 * @param aEffectiveInvoiceAmount effective invoice amount
	 */
	public void setEffectiveInvoiceAmount(BigDecimal aEffectiveInvoiceAmount) {
		effectiveInvoiceAmount = aEffectiveInvoiceAmount;
	}

	/**
	 * @return effective catalogue price
	 */
	public BigDecimal getEffectiveCataloguePrice() {
		return effectiveCataloguePrice;
	}

	/**
	 * @param aEffectiveCataloguePrice effective catalogue price
	 */
	public void setEffectiveCataloguePrice(BigDecimal aEffectiveCataloguePrice) {
		effectiveCataloguePrice = aEffectiveCataloguePrice;
	}

	/**
	 * @return car model option
	 */
	public Collection<BCcSaleCarModelOptionEO> getSaleCarModelOptionCollection() {
		return saleCarModelOptionCollection;
	}

	/**
	 * @return bonus sale evaluation collection
	 */
	public Collection<BCcBonusSaleEvaluationEO> getBonusSaleEvaluationCollection() {
		return bonusSaleEvaluationCollection;
	}
}
