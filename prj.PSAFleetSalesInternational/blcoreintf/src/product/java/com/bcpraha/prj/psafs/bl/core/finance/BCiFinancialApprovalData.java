package com.bcpraha.prj.psafs.bl.core.finance;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalData}
 * </p>
 * <p>
 * Description: Financial approval data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.06.2022 19:33
 */
public interface BCiFinancialApprovalData {

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return market mandant id
	 */
	BCcDataId getMarketMandantId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return profitability study id
	 */
	BCcDataId getProfitabilityStudyId();

	/**
	 * @return the profitability study code
	 */
	String getProfitabilityStudyCode();

	/**
	 * @return currency
	 */
	BCcDataId getCurrencyId();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * @return the total car count
	 */
	Integer getTotalCarCount();

	/**
	 * @return the ice car count
	 */
	Integer getIceCarCount();

	/**
	 * @return bev percentage
	 */
	BigDecimal getBevPercentage();

	/**
	 * @return the bev car count
	 */
	Integer getBevCarCount();

	/**
	 * @return phev percentage
	 */
	BigDecimal getPhevPercentage();

	/**
	 * @return the phev car count
	 */
	Integer getPhevCarCount();

	/**
	 * @return the gross profit per car
	 */
	BigDecimal getGrossProfitPerCar();

	/**
	 * @return the gross profit ratio
	 */
	BigDecimal getGrossProfitRatio();

	/**
	 * @return the gross profit gap
	 */
	BigDecimal getGrossProfitGap();

	/**
	 * @return the exchange rate
	 */
	BigDecimal getExchangeRate();

	/**
	 * Gets deal sheet document id
	 *
	 * @return deal sheet document id
	 */
	BCcDataId getDealSheetDocumentId();

	/**
	 * @return the financial approval customer category
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * @return sales type
	 */
	BCnFinancialApprovalSalesType getSalesType();

	/**
	 * @return the financingType
	 */
	BCnProtocolFinancingType getFinancingType();

	/**
	 * @return the buyback type
	 */
	BCnFinancialApprovalBuybackType getBuybackType();

	/**
	 * @return car utilization type
	 */
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * @return car segment id list
	 */
	List<BCcDataId> getCarSegmentIdList();

	/**
	 * @return payment term lead time type id
	 */
	BCcDataId getPaymentTermLeadTimeTypeId();

	/**
	 * @return payment term lead time id
	 */
	BCcDataId getPaymentTermLeadTimeId();

	/**
	 * @return payment term lead time in days
	 */
	Integer getPaymentTermsInDays();
}
