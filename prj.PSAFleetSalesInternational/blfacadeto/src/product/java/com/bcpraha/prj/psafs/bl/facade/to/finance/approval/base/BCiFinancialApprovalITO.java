package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalITO}
 * </p>
 * <p>
 * Description: Financial Approval ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.04.2022 16:58
 */
@BlTO
@PlTO
public interface BCiFinancialApprovalITO extends BCiInputDataObject {

	/**
	 * @return mandant id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * @return the responsible user
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCcDataId getResponsibleUserId();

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
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.REQUESTED_TOTAL_CAR_COUNT_NULLABLE)
	Integer getRequestedTotalCarCount();

	/**
	 * @return the bev percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_NULLABLE)
	BigDecimal getBevPercentage();

	/**
	 * @return the phev percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_NULLABLE)
	BigDecimal getPhevPercentage();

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
	 * @return the financial approval customer category id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	BCcDataId getFinancialApprovalCustomerCategoryId();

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
	 * @return the payment terms in days
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_NULLABLE)
	Integer getPaymentTermLeadTimeInDays();

	/**
	 * @return payment term lead time type name
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH)
	String getPaymentTermLeadTimeTypeName();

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
	boolean getIsInternationalCorporateCustomer();

	/**
	 * @return is international long term leaser
	 */
	boolean getIsInternationalLongTermLeaser();

	/**
	 * @return the financial approval car segment id list
	 */
	@Nullable(false)
	List<BCcDataId> getFinancialApprovalCarSegmentIdList();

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
	boolean getIsLatePaymentPenalty();

	/**
	 * @return is payment terms
	 */
	boolean getIsPaymentTerms();

	/**
	 * @return the market type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_TYPE_NULLABLE)
	BCnFinancialApprovalMarketType getMarketType();

	/**
	 * @return is delivered from inventory
	 */
	boolean getIsDeliveredFromInventory();

	/**
	 * @return is decrease of cars
	 */
	boolean getIsDecreaseOfCars();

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
	 * @return document list
	 */
	@Valid
	List<BCiFinancialApprovalDocumentITO> getDocumentList();
}
