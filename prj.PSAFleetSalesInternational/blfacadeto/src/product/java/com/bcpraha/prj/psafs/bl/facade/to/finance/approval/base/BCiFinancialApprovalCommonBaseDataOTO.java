package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalCommonBaseDataOTO}
 * </p>
 * <p>
 * Description: Financial approval common base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 9:47
 */
public interface BCiFinancialApprovalCommonBaseDataOTO extends BCiMarketMandantContextAwareOTO, BCiOutputDataObject {

	/**
	 * @return the financial approval state
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_STATE_NULLABLE)
	BCnFinancialApprovalState getFinancialApprovalState();

	/**
	 * @return the responsible user
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/**
	 * @return the profitability study code
	 */
	@Nullable(false)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_CODE_LENGTH)
	String getProfitabilityStudyCode();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * @return the profitability study code
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	Integer getTotalCarCount();

	/**
	 * @return total car count
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	Integer getRequestedTotalCarCount();

	/**
	 * @return the bev percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ICE_CAR_COUNT_NULLABLE)
	Integer getIceCarCount();

	/**
	 * @return the bev percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_NULLABLE)
	BigDecimal getBevPercentage();

	/**
	 * @return the bev car count
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_CAR_COUNT_NULLABLE)
	Integer getBevCarCount();

	/**
	 * @return the phev percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_NULLABLE)
	BigDecimal getPhevPercentage();

	/**
	 * @return the phev car count
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_CAR_COUNT_NULLABLE)
	Integer getPhevCarCount();

	/**
	 * @return the gross profit per car
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_NULLABLE)
	BigDecimal getGrossProfitPerCar();

	/**
	 * @return the gross profit ratio
	 */
	@Min(BCsCommonConsts.MINIMAL_FINANCIAL_APPROVAL_GROSS_PROFIT_RATIO)
	@Max(BCsCommonConsts.MAXIMAL_FINANCIAL_APPROVAL_GROSS_PROFIT_RATIO)
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_NULLABLE)
	BigDecimal getGrossProfitRatio();

	/**
	 * @return the gross profit gap
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_NULLABLE)
	BigDecimal getGrossProfitGap();

	/**
	 * @return the CO2Ice
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CO2_ICE_NULLABLE)
	BigDecimal getCo2Ice();

	/**
	 * @return the financial approval customer category
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getFinancialApprovalCustomerCategory();

	/**
	 * @return the sales type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SALES_TYPE_NULLABLE)
	BCnFinancialApprovalSalesType getSalesType();

	/**
	 * @return is financing type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCING_TYPE_NULLABLE)
	BCnProtocolFinancingType getFinancingType();

	/**
	 * @return the additional free to move margin
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_NULLABLE)
	BigDecimal getAdditionalF2mMargin();

	/**
	 * @return is forced international validation
	 */
	boolean getIsForcedInternationalValidation();

	/**
	 * @return payment term lead time type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPaymentTermLeadTimeType();

	/**
	 * @return payment term lead time
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, Integer> getPaymentTermLeadTime();

	/**
	 * @return the payment term lead time type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH)
	String getPaymentTermLeadTimeTypeName();

	/**
	 * @return the payment terms in days
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_NULLABLE)
	Integer getPaymentTermLeadTimeInDays();

	/**
	 * @return the price guarantee in months
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PRICE_GUARANTEE_IN_MONTHS_NULLABLE)
	Integer getPriceGuaranteeInMonths();

	/**
	 * @return the discount guarantee in months
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.DISCOUNT_GUARANTEE_IN_MONTHS_NULLABLE)
	Integer getDiscountGuaranteeInMonths();

	/**
	 * @return the scheduled delivery since
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_SINCE_NULLABLE)
	Date getScheduledDeliverySince();

	/**
	 * @return the scheduled delivery until
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_UNTIL_NULLABLE)
	Date getScheduledDeliveryUntil();

	/**
	 * @return is international corporate customer
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_CORPORATE_CUSTOMER_NULLABLE)
	Boolean getIsInternationalCorporateCustomer();

	/**
	 * @return is international long term leaser
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_LONG_TERM_LEASER_NULLABLE)
	Boolean getIsInternationalLongTermLeaser();

	/**
	 * @return the financial approval car segment list
	 */
	@Valid
	@Nullable(false)
	List<BCiKeyValueOTO<BCcDataId, String>> getFinancialApprovalCarSegmentList();

	/**
	 * @return the exchange rate
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_NULLABLE)
	BigDecimal getExchangeRate();

	/**
	 * @return the buyback type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BUYBACK_TYPE_NULLABLE)
	BCnFinancialApprovalBuybackType getBuybackType();

	/**
	 * @return the get average monthly holding cost
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_NULLABLE)
	BigDecimal getAverageMonthlyHoldingCost();

	/**
	 * @return the envisaged return since
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_SINCE_NULLABLE)
	Date getEnvisagedReturnSince();

	/**
	 * @return the envisaged return until
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_UNTIL_NULLABLE)
	Date getEnvisagedReturnUntil();

	/**
	 * @return the maximal mileage
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MAXIMAL_MILEAGE_NULLABLE)
	Integer getMaximalMileage();

	/**
	 * @return the minimal retention in months
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_NULLABLE)
	Integer getMinimalRetentionInMonths();

	/**
	 * @return is late payment penalty
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_LATE_PAYMENT_PENALTY_NULLABLE)
	Boolean getIsLatePaymentPenalty();

	/**
	 * @return is payment terms
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_PAYMENT_TERMS_NULLABLE)
	Boolean getIsPaymentTerms();

	/**
	 * @return the market type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_TYPE_NULLABLE)
	BCnFinancialApprovalMarketType getMarketType();

	/**
	 * @return is delivered from inventory
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DELIVERED_FROM_INVENTORY_NULLABLE)
	Boolean getIsDeliveredFromInventory();

	/**
	 * @return is decrease of cars
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DECREASE_OF_CARS_NULLABLE)
	Boolean getIsDecreaseOfCars();

	/**
	 * @return the total customer inventory
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CUSTOMER_INVENTORY_NULLABLE)
	Integer getTotalCustomerInventory();

	/**
	 * @return the share per brand in percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SHARE_PER_BRAND_IN_PERCENTAGE_NULLABLE)
	BigDecimal getSharePerBrandInPercentage();

	/**
	 * @return comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the currency symbol
	 */
	@Nullable(false)
	String getCurrencySymbol();

	/**
	 * @return exchange currency symbol
	 */
	@Nullable(false)
	String getExchangeCurrencySymbol();

	/**
	 * @return distance unit type
	 */
	@Nullable(false)
	BCnDistanceUnitType getDistanceUnitType();
}
