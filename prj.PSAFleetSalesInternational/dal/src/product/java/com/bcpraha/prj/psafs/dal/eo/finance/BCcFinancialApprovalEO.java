package com.bcpraha.prj.psafs.dal.eo.finance;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalBuybackTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalCancellationReasonEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalMarketTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiConfidentialAwareEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEO}
 * </p>
 * <p>
 * Description: Financial Approval EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23.05.2022 3:12
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO, BCiDataOriginDependentEO,
		BCiConfidentialAwareEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_MARKET_MANDANT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_MARKET_MANDANT_CODE_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_MARKET_MANDANT_CODE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_MARKET_MANDANT_CODE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_MARKET_MANDANT_CODE_LENGTH)
	private String externalMarketMandantCode;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE)
	private BCcProfitabilityStudyEO profitabilityStudy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_CODE_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_CODE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_CODE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_CODE_LENGTH)
	private String profitabilityStudyCode;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersion;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	private BCcUserEO responsibleUser;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CODE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CODE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CODE_LENGTH)
	private String financialApprovalCode;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_STATE_NULLABLE)
	@Type(type = BCcFinancialApprovalStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_STATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_STATE_NULLABLE)
	private BCnFinancialApprovalState financialApprovalState;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CANCELLATION_REASON_NULLABLE)
	@Type(type = BCcFinancialApprovalCancellationReasonEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CANCELLATION_REASON_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CANCELLATION_REASON_NULLABLE)
	private BCnFinancialApprovalCancellationReason cancellationReason;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ORIGIN_TYPE_NULLABLE)
	private BCnDataOriginType originType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	private Boolean isConfidential;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CURRENCY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CURRENCY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CURRENCY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CURRENCY_ID_NULLABLE)
	private BCcCurrencyEO currency;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	private Integer totalCarCount;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.REQUESTED_TOTAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.REQUESTED_TOTAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.REQUESTED_TOTAL_CAR_COUNT_NULLABLE)
	private Integer requestedTotalCarCount;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ICE_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ICE_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ICE_CAR_COUNT_NULLABLE)
	private Integer iceCarCount;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_NULLABLE)
	private BigDecimal bevPercentage;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_CAR_COUNT_NULLABLE)
	private Integer bevCarCount;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_NULLABLE)
	private BigDecimal phevPercentage;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_CAR_COUNT_NULLABLE)
	private Integer phevCarCount;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_NULLABLE)
	private BigDecimal grossProfitPerCar;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_NULLABLE)
	private BigDecimal grossProfitRatio;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_NULLABLE)
	private BigDecimal grossProfitGap;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_NULLABLE)
	private BigDecimal exchangeRate;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CO2_ICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CO2_ICE_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CO2_ICE_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CO2_ICE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CO2_ICE_NULLABLE)
	private BigDecimal co2Ice;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategory;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SALES_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SALES_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SALES_TYPE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SALES_TYPE_LENGTH)
	private BCnFinancialApprovalSalesType salesType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType financingType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_NULLABLE)
	private BigDecimal additionalF2mMargin;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_FORCED_INTERNATIONAL_VALIDATION_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_FORCED_INTERNATIONAL_VALIDATION_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_FORCED_INTERNATIONAL_VALIDATION_NULLABLE)
	private boolean isForcedInternationalValidation;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_VALIDATION_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_VALIDATION_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_VALIDATION_NULLABLE)
	private boolean isInternationalValidation;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	private BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	private BCcPaymentTermLeadTimeEO paymentTermLeadTime;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH)
	private String paymentTermLeadTimeTypeName;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_NULLABLE)
	private Integer paymentTermLeadTimeInDays;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PRICE_GUARANTEE_IN_MONTHS_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PRICE_GUARANTEE_IN_MONTHS_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PRICE_GUARANTEE_IN_MONTHS_NULLABLE)
	private Integer priceGuaranteeInMonths;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.DISCOUNT_GUARANTEE_IN_MONTHS_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.DISCOUNT_GUARANTEE_IN_MONTHS_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.DISCOUNT_GUARANTEE_IN_MONTHS_NULLABLE)
	private Integer discountGuaranteeInMonths;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_SINCE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_SINCE_NULLABLE)
	private Date scheduledDeliverySince;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_UNTIL_NULLABLE)
	private Date scheduledDeliveryUntil;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_CORPORATE_CUSTOMER_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_CORPORATE_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_CORPORATE_CUSTOMER_NULLABLE)
	private boolean isInternationalCorporateCustomer;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_LONG_TERM_LEASER_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_LONG_TERM_LEASER_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_LONG_TERM_LEASER_NULLABLE)
	private boolean isInternationalLongTermLeaser;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CAR_UTILIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	private BCnFinancialApprovalTypeCarUtilizationType carUtilizationType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BUYBACK_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalBuybackTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BUYBACK_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BUYBACK_TYPE_NULLABLE)
	private BCnFinancialApprovalBuybackType buybackType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_NULLABLE)
	private BigDecimal averageMonthlyHoldingCost;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_SINCE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_SINCE_NULLABLE)
	private Date envisagedReturnSince;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_UNTIL_NULLABLE)
	private Date envisagedReturnUntil;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MAXIMAL_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MAXIMAL_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MAXIMAL_MILEAGE_NULLABLE)
	private Integer maximalMileage;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_NULLABLE)
	private Integer minimalRetentionInMonths;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_LATE_PAYMENT_PENALTY_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_LATE_PAYMENT_PENALTY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_LATE_PAYMENT_PENALTY_NULLABLE)
	private boolean isLatePaymentPenalty;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_PAYMENT_TERMS_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_PAYMENT_TERMS_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_PAYMENT_TERMS_NULLABLE)
	private boolean isPaymentTerms;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalMarketTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_TYPE_NULLABLE)
	private BCnFinancialApprovalMarketType marketType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CUSTOMER_INVENTORY_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CUSTOMER_INVENTORY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CUSTOMER_INVENTORY_NULLABLE)
	private Integer totalCustomerInventory;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SHARE_PER_BRAND_IN_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SHARE_PER_BRAND_IN_PERCENTAGE_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SHARE_PER_BRAND_IN_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SHARE_PER_BRAND_IN_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SHARE_PER_BRAND_IN_PERCENTAGE_NULLABLE)
	private BigDecimal sharePerBrandInPercentage;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DELIVERED_FROM_INVENTORY_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DELIVERED_FROM_INVENTORY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DELIVERED_FROM_INVENTORY_NULLABLE)
	private boolean isDeliveredFromInventory;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DECREASE_OF_CARS_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DECREASE_OF_CARS_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DECREASE_OF_CARS_NULLABLE)
	private boolean isDecreaseOfCars;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.LAST_FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.LAST_FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.LAST_FINANCIAL_APPROVAL_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.LAST_FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	private BCcFinancialApprovalStateHistoryEO lastFinancialApprovalStateHistory;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_EO.FINANCIAL_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalAuthorizationRuleRelationEO> financialApprovalAuthorizationRuleRelationCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_EO.FINANCIAL_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalCarSegmentRelationEO> financialApprovalCarSegmentRelationCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_EO.FINANCIAL_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_EO.RANKING)
	private final Collection<BCcFinancialApprovalAuthorizationRankingGroupEO> financialApprovalAuthorizationRankingGroupCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_DOCUMENT_EO.FINANCIAL_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalDocumentEO> financialApprovalDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_FINANCIAL_APPROVAL_EO.FINANCIAL_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalFinancialApprovalEO> externalFinancialApprovalCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_PROPERTY_EO.FINANCIAL_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalPropertyEO> financialApprovalPropertyCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_STATE_HISTORY_EO.FINANCIAL_APPROVAL, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.FINANCIAL_APPROVAL_STATE_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcFinancialApprovalStateHistoryEO> financialApprovalStateHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcFinancialApprovalEO}
	 */
	public BCcFinancialApprovalEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalId();
	}

	/**
	 * Gets financial approval id.
	 *
	 * @return the financialApprovalId
	 */
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	/**
	 * Gets customer.
	 *
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		if (customer != null) {
			return customer;
		}
		else if (protocol != null) {
			return protocol.getCustomer();
		}
		else if (protocolRequest != null) {
			return protocolRequest.getProtocol().getCustomer();
		}
		else if (profitabilityStudy != null) {
			return profitabilityStudy.getProtocol().getCustomer();
		}
		else { // should never happen
			return null;
		}
	}

	/**
	 * Sets customer.
	 *
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		if (marketMandant != null) {
			return marketMandant;
		}
		else if (protocol != null) {
			return protocol.getMarketMandant();
		}
		else if (protocolRequest != null) {
			return protocolRequest.getProtocol().getMarketMandant();
		}
		else if (profitabilityStudy != null) {
			return profitabilityStudy.getProtocol().getMarketMandant();
		}
		return null;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	@Override
	public BCcMarketEO getMarket() {
		BCcMarketMandantEO marketMandantEO = getMarketMandant();
		if (marketMandantEO != null) {
			return marketMandantEO.getMarket();
		}
		BCcCustomerEO customerEO = getCustomer();
		if (customerEO != null) {
			return customerEO.getMarket();
		}
		return null;
	}

	/**
	 * @return the externalMarketMandantCode
	 */
	public String getExternalMarketMandantCode() {
		return externalMarketMandantCode;
	}

	/**
	 * @param aExternalMarketMandantCode the externalMarketMandantCode
	 */
	public void setExternalMarketMandantCode(String aExternalMarketMandantCode) {
		externalMarketMandantCode = aExternalMarketMandantCode;
	}

	/**
	 * Gets protocol.
	 *
	 * @return protocol protocol
	 */
	public BCcProtocolEO getProtocol() {
		if (protocol != null) {
			return protocol;
		}
		else if (protocolRequest != null) {
			return protocolRequest.getProtocol();
		}
		else if (profitabilityStudy != null) {
			return profitabilityStudy.getProtocol();
		}
		return null;
	}

	/**
	 * Sets protocol.
	 *
	 * @param aProtocol protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * Gets protocol request.
	 *
	 * @return protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		if (protocolRequest != null) {
			return protocolRequest;
		}
		else if (profitabilityStudy != null) {
			return profitabilityStudy.getProtocolRequest();
		}
		return null;
	}

	/**
	 * Sets protocol request.
	 *
	 * @param aProtocolRequest protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * Gets profitability study.
	 *
	 * @return the profitabilityStudy
	 */
	public BCcProfitabilityStudyEO getProfitabilityStudy() {
		return profitabilityStudy;
	}

	/**
	 * Sets profitability study.
	 *
	 * @param aProfitabilityStudy the profitabilityStudy
	 */
	public void setProfitabilityStudy(BCcProfitabilityStudyEO aProfitabilityStudy) {
		profitabilityStudy = aProfitabilityStudy;
	}

	/**
	 * Gets profitability study code.
	 *
	 * @return the profitability study code
	 */
	public String getProfitabilityStudyCode() {
		if (profitabilityStudyCode != null) {
			return profitabilityStudyCode;
		}
		else if (profitabilityStudy != null) {
			return profitabilityStudy.getProfitabilityStudyCode();
		}
		return null;
	}

	/**
	 * Sets profitability study code.
	 *
	 * @param aProfitabilityStudyCode the profitability study code
	 */
	public void setProfitabilityStudyCode(String aProfitabilityStudyCode) {
		profitabilityStudyCode = aProfitabilityStudyCode;
	}

	/**
	 * Gets financial approval type version.
	 *
	 * @return the financialApprovalTypeVersion
	 */
	public BCcFinancialApprovalTypeVersionEO getFinancialApprovalTypeVersion() {
		return financialApprovalTypeVersion;
	}

	/**
	 * Sets financial approval type version.
	 *
	 * @param aFinancialApprovalTypeVersion the financialApprovalTypeVersion
	 */
	public void setFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersion) {
		financialApprovalTypeVersion = aFinancialApprovalTypeVersion;
	}

	/**
	 * Gets responsible user.
	 *
	 * @return the responsibleUser
	 */
	public BCcUserEO getResponsibleUser() {
		return responsibleUser;
	}

	/**
	 * Sets responsible user.
	 *
	 * @param aResponsibleUser the responsibleUser
	 */
	public void setResponsibleUser(BCcUserEO aResponsibleUser) {
		responsibleUser = aResponsibleUser;
	}

	/**
	 * Gets financial approval code.
	 *
	 * @return the financialApprovalCode
	 */
	public String getFinancialApprovalCode() {
		return financialApprovalCode;
	}

	/**
	 * Sets financial approval code.
	 *
	 * @param aFinancialApprovalCode the financialApprovalCode
	 */
	public void setFinancialApprovalCode(String aFinancialApprovalCode) {
		financialApprovalCode = aFinancialApprovalCode;
	}

	/**
	 * Gets financial approval state.
	 *
	 * @return the financialApprovalState
	 */
	public BCnFinancialApprovalState getFinancialApprovalState() {
		return financialApprovalState;
	}

	/**
	 * Sets financial approval state.
	 *
	 * @param aFinancialApprovalState the financialApprovalState
	 */
	public void setFinancialApprovalState(BCnFinancialApprovalState aFinancialApprovalState) {
		financialApprovalState = aFinancialApprovalState;
	}

	/**
	 * @return the cancellationReason
	 */
	public BCnFinancialApprovalCancellationReason getCancellationReason() {
		return cancellationReason;
	}

	/**
	 * @param aCancellationReason the cancellationReason
	 */
	public void setCancellationReason(BCnFinancialApprovalCancellationReason aCancellationReason) {
		cancellationReason = aCancellationReason;
	}

	/**
	 * @return the originType
	 */
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Sets origin type.
	 *
	 * @param aOriginType the originType
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	@Override
	public boolean isConfidential() {
		BCcProtocolEO protocolEO = getProtocol();
		if (protocolEO != null) {
			return protocolEO.isConfidential();
		}
		return Boolean.TRUE.equals(this.isConfidential);
	}

	/**
	 * @param aConfidential the confidential
	 */
	public void setConfidential(Boolean aConfidential) {
		isConfidential = aConfidential;
	}

	/**
	 * Gets currency.
	 *
	 * @return the currency
	 */
	public BCcCurrencyEO getCurrency() {
		return currency;
	}

	/**
	 * Sets currency.
	 *
	 * @param aCurrency the currency
	 */
	public void setCurrency(BCcCurrencyEO aCurrency) {
		currency = aCurrency;
	}

	/**
	 * Gets total car count.
	 *
	 * @return the total car count
	 */
	public Integer getTotalCarCount() {
		return totalCarCount;
	}

	/**
	 * Sets total car count.
	 *
	 * @param aTotalCarCount the total car count
	 */
	public void setTotalCarCount(Integer aTotalCarCount) {
		totalCarCount = aTotalCarCount;
	}

	/**
	 * @return the requestedTotalCarCount
	 */
	public Integer getRequestedTotalCarCount() {
		return requestedTotalCarCount;
	}

	/**
	 * @param aRequestedTotalCarCount the requestedTotalCarCount
	 */
	public void setRequestedTotalCarCount(Integer aRequestedTotalCarCount) {
		requestedTotalCarCount = aRequestedTotalCarCount;
	}

	/**
	 * Gets ice car count.
	 *
	 * @return the ice car count
	 */
	public Integer getIceCarCount() {
		return iceCarCount;
	}

	/**
	 * Sets ice car count.
	 *
	 * @param aIceCarCount the ice car count
	 */
	public void setIceCarCount(Integer aIceCarCount) {
		iceCarCount = aIceCarCount;
	}

	/**
	 * Gets bev percentage.
	 *
	 * @return the bev percentage
	 */
	public BigDecimal getBevPercentage() {
		return bevPercentage;
	}

	/**
	 * Sets bev percentage.
	 *
	 * @param aBevPercentage the bev percentage
	 */
	public void setBevPercentage(BigDecimal aBevPercentage) {
		bevPercentage = aBevPercentage;
	}

	/**
	 * Gets bev car count.
	 *
	 * @return the bev car count
	 */
	public Integer getBevCarCount() {
		return bevCarCount;
	}

	/**
	 * Sets bev car count.
	 *
	 * @param aBevCarCount the bev car count
	 */
	public void setBevCarCount(Integer aBevCarCount) {
		bevCarCount = aBevCarCount;
	}

	/**
	 * Gets phev percentage.
	 *
	 * @return the phev percentage
	 */
	public BigDecimal getPhevPercentage() {
		return phevPercentage;
	}

	/**
	 * Sets phev percentage.
	 *
	 * @param aPhevPercentage the phev percentage
	 */
	public void setPhevPercentage(BigDecimal aPhevPercentage) {
		phevPercentage = aPhevPercentage;
	}

	/**
	 * Gets phev car count.
	 *
	 * @return the phev car count
	 */
	public Integer getPhevCarCount() {
		return phevCarCount;
	}

	/**
	 * Sets phev car count.
	 *
	 * @param aPhevCarCount the phev car count
	 */
	public void setPhevCarCount(Integer aPhevCarCount) {
		phevCarCount = aPhevCarCount;
	}

	/**
	 * Gets gross profit per car.
	 *
	 * @return the gross profit per car
	 */
	public BigDecimal getGrossProfitPerCar() {
		return grossProfitPerCar;
	}

	/**
	 * Sets gross profit per car.
	 *
	 * @param aGrossProfitPerCar the gross profit per car
	 */
	public void setGrossProfitPerCar(BigDecimal aGrossProfitPerCar) {
		grossProfitPerCar = aGrossProfitPerCar;
	}

	/**
	 * Gets gross profit ratio.
	 *
	 * @return the gross profit ratio
	 */
	public BigDecimal getGrossProfitRatio() {
		return grossProfitRatio;
	}

	/**
	 * Sets gross profit ratio.
	 *
	 * @param aGrossProfitRatio the gross profit ratio
	 */
	public void setGrossProfitRatio(BigDecimal aGrossProfitRatio) {
		grossProfitRatio = aGrossProfitRatio;
	}

	/**
	 * Gets gross profit gap.
	 *
	 * @return the grossProfitGap
	 */
	public BigDecimal getGrossProfitGap() {
		return grossProfitGap;
	}

	/**
	 * Sets gross profit gap.
	 *
	 * @param aGrossProfitGap the grossProfitGap
	 */
	public void setGrossProfitGap(BigDecimal aGrossProfitGap) {
		grossProfitGap = aGrossProfitGap;
	}

	/**
	 * Gets exchange rate.
	 *
	 * @return the exchange rate
	 */
	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	/**
	 * Sets exchange rate.
	 *
	 * @param aExchangeRate the exchange rate
	 */
	public void setExchangeRate(BigDecimal aExchangeRate) {
		exchangeRate = aExchangeRate;
	}

	/**
	 * Gets co 2 ice.
	 *
	 * @return the co2 ice
	 */
	public BigDecimal getCo2Ice() {
		return co2Ice;
	}

	/**
	 * Sets co 2 ice.
	 *
	 * @param aCo2Ice the co2 ice
	 */
	public void setCo2Ice(BigDecimal aCo2Ice) {
		co2Ice = aCo2Ice;
	}

	/**
	 * Gets financial approval customer category.
	 *
	 * @return the financial approval customer category
	 */
	public BCcFinancialApprovalCustomerCategoryEO getFinancialApprovalCustomerCategory() {
		return financialApprovalCustomerCategory;
	}

	/**
	 * Sets financial approval customer category.
	 *
	 * @param aFinancialApprovalCustomerCategory the financial approval customer category
	 */
	public void setFinancialApprovalCustomerCategory(BCcFinancialApprovalCustomerCategoryEO aFinancialApprovalCustomerCategory) {
		financialApprovalCustomerCategory = aFinancialApprovalCustomerCategory;
	}

	/**
	 * Gets sales type.
	 *
	 * @return the sales type
	 */
	public BCnFinancialApprovalSalesType getSalesType() {
		return salesType;
	}

	/**
	 * Sets sales type.
	 *
	 * @param aSalesType the sales type
	 */
	public void setSalesType(BCnFinancialApprovalSalesType aSalesType) {
		salesType = aSalesType;
	}

	/**
	 * Gets financing type.
	 *
	 * @return the financingType
	 */
	public BCnProtocolFinancingType getFinancingType() {
		return financingType;
	}

	/**
	 * Sets financing type.
	 *
	 * @param aFinancingType the financingType
	 */
	public void setFinancingType(BCnProtocolFinancingType aFinancingType) {
		financingType = aFinancingType;
	}

	/**
	 * Gets additional f 2 m margin.
	 *
	 * @return thedditional f2m margin
	 */
	public BigDecimal getAdditionalF2mMargin() {
		return additionalF2mMargin;
	}

	/**
	 * Sets additional f 2 m margin.
	 *
	 * @param aAdditionalF2mMargin thedditional f2m margin
	 */
	public void setAdditionalF2mMargin(BigDecimal aAdditionalF2mMargin) {
		additionalF2mMargin = aAdditionalF2mMargin;
	}

	/**
	 * Is forced international validation boolean.
	 *
	 * @return is central validation
	 */
	public boolean isForcedInternationalValidation() {
		return isForcedInternationalValidation;
	}

	/**
	 * Sets forced international validation.
	 *
	 * @param aForcedInternationalValidation is central validation
	 */
	public void setForcedInternationalValidation(boolean aForcedInternationalValidation) {
		isForcedInternationalValidation = aForcedInternationalValidation;
	}

	/**
	 * Is international validation boolean.
	 *
	 * @return the internationalValidation
	 */
	public boolean isInternationalValidation() {
		return isInternationalValidation;
	}

	/**
	 * Sets international validation.
	 *
	 * @param aInternationalValidation the internationalValidation
	 */
	public void setInternationalValidation(boolean aInternationalValidation) {
		isInternationalValidation = aInternationalValidation;
	}

	/**
	 * Gets payment term lead time type.
	 *
	 * @return the payment term lead time type
	 */
	public BCcPaymentTermLeadTimeTypeEO getPaymentTermLeadTimeType() {
		return paymentTermLeadTimeType;
	}

	/**
	 * Sets payment term lead time type.
	 *
	 * @param aPaymentTermLeadTimeType the payment term lead time type
	 */
	public void setPaymentTermLeadTimeType(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeType) {
		paymentTermLeadTimeType = aPaymentTermLeadTimeType;
	}

	/**
	 * Gets payment term lead time.
	 *
	 * @return the payment term lead time
	 */
	public BCcPaymentTermLeadTimeEO getPaymentTermLeadTime() {
		return paymentTermLeadTime;
	}

	/**
	 * Sets payment term lead time.
	 *
	 * @param aPaymentTermLeadTime the payment term lead time
	 */
	public void setPaymentTermLeadTime(BCcPaymentTermLeadTimeEO aPaymentTermLeadTime) {
		paymentTermLeadTime = aPaymentTermLeadTime;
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
	 * Sets payment term lead time type name.
	 *
	 * @param aPaymentTermLeadTimeTypeName the payment term lead time type name
	 */
	public void setPaymentTermLeadTimeTypeName(String aPaymentTermLeadTimeTypeName) {
		paymentTermLeadTimeTypeName = aPaymentTermLeadTimeTypeName;
	}

	/**
	 * Gets payment terms in days.
	 *
	 * @return the payment terms in days
	 */
	public Integer getPaymentTermLeadTimeInDays() {
		return paymentTermLeadTimeInDays;
	}

	/**
	 * Sets payment terms in days.
	 *
	 * @param aPaymentTermLeadTimeInDays the payment terms in days
	 */
	public void setPaymentTermLeadTimeInDays(Integer aPaymentTermLeadTimeInDays) {
		paymentTermLeadTimeInDays = aPaymentTermLeadTimeInDays;
	}

	/**
	 * Gets price guarantee in months.
	 *
	 * @return the price guarantee in months
	 */
	public Integer getPriceGuaranteeInMonths() {
		return priceGuaranteeInMonths;
	}

	/**
	 * Sets price guarantee in months.
	 *
	 * @param aPriceGuaranteeInMonths the price guarantee in months
	 */
	public void setPriceGuaranteeInMonths(Integer aPriceGuaranteeInMonths) {
		priceGuaranteeInMonths = aPriceGuaranteeInMonths;
	}

	/**
	 * Gets discount guarantee in months.
	 *
	 * @return the discount guarantee in months
	 */
	public Integer getDiscountGuaranteeInMonths() {
		return discountGuaranteeInMonths;
	}

	/**
	 * Sets discount guarantee in months.
	 *
	 * @param aDiscountGuaranteeInMonths the discount guarantee in months
	 */
	public void setDiscountGuaranteeInMonths(Integer aDiscountGuaranteeInMonths) {
		discountGuaranteeInMonths = aDiscountGuaranteeInMonths;
	}

	/**
	 * Gets scheduled delivery since.
	 *
	 * @return the scheduled delivery since
	 */
	public Date getScheduledDeliverySince() {
		return scheduledDeliverySince;
	}

	/**
	 * Sets scheduled delivery since.
	 *
	 * @param aScheduledDeliverySince the scheduled delivery since
	 */
	public void setScheduledDeliverySince(Date aScheduledDeliverySince) {
		scheduledDeliverySince = aScheduledDeliverySince;
	}

	/**
	 * Gets scheduled delivery until.
	 *
	 * @return the scheduled delivery until
	 */
	public Date getScheduledDeliveryUntil() {
		return scheduledDeliveryUntil;
	}

	/**
	 * Sets scheduled delivery until.
	 *
	 * @param aScheduledDeliveryUntil the scheduled delivery until
	 */
	public void setScheduledDeliveryUntil(Date aScheduledDeliveryUntil) {
		scheduledDeliveryUntil = aScheduledDeliveryUntil;
	}

	/**
	 * Is international corporate customer boolean.
	 *
	 * @return is international corporate customer
	 */
	public boolean isInternationalCorporateCustomer() {
		return isInternationalCorporateCustomer;
	}

	/**
	 * Sets international corporate customer.
	 *
	 * @param aInternationalCorporateCustomer is international corporate customer
	 */
	public void setInternationalCorporateCustomer(boolean aInternationalCorporateCustomer) {
		isInternationalCorporateCustomer = aInternationalCorporateCustomer;
	}

	/**
	 * Is international long term leaser boolean.
	 *
	 * @return is international long term customer
	 */
	public boolean isInternationalLongTermLeaser() {
		return isInternationalLongTermLeaser;
	}

	/**
	 * Sets international long term leaser.
	 *
	 * @param aInternationalLongTermLeaser is international long term customer
	 */
	public void setInternationalLongTermLeaser(boolean aInternationalLongTermLeaser) {
		isInternationalLongTermLeaser = aInternationalLongTermLeaser;
	}

	/**
	 * Gets car utilization type.
	 *
	 * @return the carUtilizationType
	 */
	public BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * Sets car utilization type.
	 *
	 * @param aCarUtilizationType the carUtilizationType
	 */
	public void setCarUtilizationType(BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
	}

	/**
	 * Gets buyback type.
	 *
	 * @return the buyback type
	 */
	public BCnFinancialApprovalBuybackType getBuybackType() {
		return buybackType;
	}

	/**
	 * Sets buyback type.
	 *
	 * @param aBuybackType the buyback type
	 */
	public void setBuybackType(BCnFinancialApprovalBuybackType aBuybackType) {
		buybackType = aBuybackType;
	}

	/**
	 * Gets average monthly holding cost.
	 *
	 * @return theverage monthly holding const
	 */
	public BigDecimal getAverageMonthlyHoldingCost() {
		return averageMonthlyHoldingCost;
	}

	/**
	 * Sets average monthly holding cost.
	 *
	 * @param aAverageMonthlyHoldingCost theverage monthly holding const
	 */
	public void setAverageMonthlyHoldingCost(BigDecimal aAverageMonthlyHoldingCost) {
		averageMonthlyHoldingCost = aAverageMonthlyHoldingCost;
	}

	/**
	 * Gets envisaged return since.
	 *
	 * @return the envisaged return since
	 */
	public Date getEnvisagedReturnSince() {
		return envisagedReturnSince;
	}

	/**
	 * Sets envisaged return since.
	 *
	 * @param aEnvisagedReturnSince the envisaged return since
	 */
	public void setEnvisagedReturnSince(Date aEnvisagedReturnSince) {
		envisagedReturnSince = aEnvisagedReturnSince;
	}

	/**
	 * Gets envisaged return until.
	 *
	 * @return the envisaged return until
	 */
	public Date getEnvisagedReturnUntil() {
		return envisagedReturnUntil;
	}

	/**
	 * Sets envisaged return until.
	 *
	 * @param aEnvisagedReturnUntil the envisaged return until
	 */
	public void setEnvisagedReturnUntil(Date aEnvisagedReturnUntil) {
		envisagedReturnUntil = aEnvisagedReturnUntil;
	}

	/**
	 * Gets maximal mileage.
	 *
	 * @return the maximal mileage
	 */
	public Integer getMaximalMileage() {
		return maximalMileage;
	}

	/**
	 * Sets maximal mileage.
	 *
	 * @param aMaximalMileage the maximal mileage
	 */
	public void setMaximalMileage(Integer aMaximalMileage) {
		maximalMileage = aMaximalMileage;
	}

	/**
	 * Gets minimal retention in months.
	 *
	 * @return the minimal retention in months
	 */
	public Integer getMinimalRetentionInMonths() {
		return minimalRetentionInMonths;
	}

	/**
	 * Sets minimal retention in months.
	 *
	 * @param aMinimalRetentionInMonths the minimal retention in months
	 */
	public void setMinimalRetentionInMonths(Integer aMinimalRetentionInMonths) {
		minimalRetentionInMonths = aMinimalRetentionInMonths;
	}

	/**
	 * Is late payment penalty boolean.
	 *
	 * @return the late payment penalty
	 */
	public boolean isLatePaymentPenalty() {
		return isLatePaymentPenalty;
	}

	/**
	 * Sets late payment penalty.
	 *
	 * @param aLatePaymentPenalty the late payment penalty
	 */
	public void setLatePaymentPenalty(boolean aLatePaymentPenalty) {
		isLatePaymentPenalty = aLatePaymentPenalty;
	}

	/**
	 * Is payment terms boolean.
	 *
	 * @return is payment terms
	 */
	public boolean isPaymentTerms() {
		return isPaymentTerms;
	}

	/**
	 * Sets payment terms.
	 *
	 * @param aPaymentTerms is payment terms
	 */
	public void setPaymentTerms(boolean aPaymentTerms) {
		isPaymentTerms = aPaymentTerms;
	}

	/**
	 * Gets market type.
	 *
	 * @return the market type
	 */
	public BCnFinancialApprovalMarketType getMarketType() {
		return marketType;
	}

	/**
	 * Sets market type.
	 *
	 * @param aMarketType the market type
	 */
	public void setMarketType(BCnFinancialApprovalMarketType aMarketType) {
		marketType = aMarketType;
	}

	/**
	 * Gets total customer inventory.
	 *
	 * @return the total customer inventory
	 */
	public Integer getTotalCustomerInventory() {
		return totalCustomerInventory;
	}

	/**
	 * Sets total customer inventory.
	 *
	 * @param aTotalCustomerInventory the total customer inventory
	 */
	public void setTotalCustomerInventory(Integer aTotalCustomerInventory) {
		totalCustomerInventory = aTotalCustomerInventory;
	}

	/**
	 * Gets share per brand in percentage.
	 *
	 * @return the share per brand in percentage
	 */
	public BigDecimal getSharePerBrandInPercentage() {
		return sharePerBrandInPercentage;
	}

	/**
	 * Sets share per brand in percentage.
	 *
	 * @param aSharePerBrandInPercentage the share per brand in percentage
	 */
	public void setSharePerBrandInPercentage(BigDecimal aSharePerBrandInPercentage) {
		sharePerBrandInPercentage = aSharePerBrandInPercentage;
	}

	/**
	 * Is delivered from inventory boolean.
	 *
	 * @return is delivered from inventory
	 */
	public boolean isDeliveredFromInventory() {
		return isDeliveredFromInventory;
	}

	/**
	 * Sets delivered from inventory.
	 *
	 * @param aDeliveredFromInventory is delivered from inventory
	 */
	public void setDeliveredFromInventory(boolean aDeliveredFromInventory) {
		isDeliveredFromInventory = aDeliveredFromInventory;
	}

	/**
	 * Is decrease of cars boolean.
	 *
	 * @return is decrease of cars
	 */
	public boolean isDecreaseOfCars() {
		return isDecreaseOfCars;
	}

	/**
	 * Sets decrease of cars.
	 *
	 * @param aDecreaseOfCars is decrease of cars
	 */
	public void setDecreaseOfCars(boolean aDecreaseOfCars) {
		isDecreaseOfCars = aDecreaseOfCars;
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
	 * Sets comment.
	 *
	 * @param aComment comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * Gets created by.
	 *
	 * @return the created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by.
	 *
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the lastFinancialApprovalStateHistory
	 */
	public BCcFinancialApprovalStateHistoryEO getLastFinancialApprovalStateHistory() {
		return lastFinancialApprovalStateHistory;
	}

	/**
	 * @param aLastFinancialApprovalStateHistory the lastfinancialApprovalStateHistory
	 */
	public void setLastFinancialApprovalStateHistory(BCcFinancialApprovalStateHistoryEO aLastFinancialApprovalStateHistory) {
		lastFinancialApprovalStateHistory = aLastFinancialApprovalStateHistory;
	}

	/**
	 * Gets financial approval authorization rule relation collection.
	 *
	 * @return the financialApprovalAuthorizationRuleRelationCollection
	 */
	public Collection<BCcFinancialApprovalAuthorizationRuleRelationEO> getFinancialApprovalAuthorizationRuleRelationCollection() {
		return financialApprovalAuthorizationRuleRelationCollection;
	}

	/**
	 * Gets financial approval car segment relation collection.
	 *
	 * @return the financialApprovalCarSegmentRelationCollection
	 */
	public Collection<BCcFinancialApprovalCarSegmentRelationEO> getFinancialApprovalCarSegmentRelationCollection() {
		return financialApprovalCarSegmentRelationCollection;
	}

	/**
	 * Gets financial approval authorization ranking group collection.
	 *
	 * @return financial approval authorization ranking group collection
	 */
	public Collection<BCcFinancialApprovalAuthorizationRankingGroupEO> getFinancialApprovalAuthorizationRankingGroupCollection() {
		return financialApprovalAuthorizationRankingGroupCollection;
	}

	/**
	 * Gets financial approval document collection.
	 *
	 * @return document collection
	 */
	public Collection<BCcFinancialApprovalDocumentEO> getFinancialApprovalDocumentCollection() {
		return financialApprovalDocumentCollection;
	}

	/**
	 * Gets external financial approval collection.
	 *
	 * @return external financial approval collection
	 */
	public Collection<BCcExternalFinancialApprovalEO> getExternalFinancialApprovalCollection() {
		return externalFinancialApprovalCollection;
	}

	/**
	 * Gets financial approval property collection.
	 *
	 * @return the financialApprovalPropertyCollection
	 */
	public Collection<BCcFinancialApprovalPropertyEO> getFinancialApprovalPropertyCollection() {
		return financialApprovalPropertyCollection;
	}

	/**
	 * @return the financialApprovalStateHistoryCollection
	 */
	public Collection<BCcFinancialApprovalStateHistoryEO> getFinancialApprovalStateHistoryCollection() {
		return financialApprovalStateHistoryCollection;
	}
}
