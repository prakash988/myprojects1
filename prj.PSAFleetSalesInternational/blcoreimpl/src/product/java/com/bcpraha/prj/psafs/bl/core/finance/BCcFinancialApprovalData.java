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
 * Title: {@link BCcFinancialApprovalData}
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
 * @date 16.06.2022 19:34
 */
public class BCcFinancialApprovalData implements BCiFinancialApprovalData {

	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final BCcDataId protocolRequestId;
	private final BCcDataId marketMandantId;
	private final BCcDataId profitabilityStudyId;
	private final String profitabilityStudyCode;
	private final BCcDataId currencyId;
	private final boolean isConfidential;
	private final Integer totalCarCount;
	private final Integer iceCarCount;
	private final BigDecimal bevPercentage;
	private final Integer bevCarCount;
	private final BigDecimal phevPercentage;
	private final Integer phevCarCount;
	private final BigDecimal grossProfitPerCar;
	private final BigDecimal grossProfitRatio;
	private final BigDecimal grossProfitGap;
	private final BigDecimal exchangeRate;
	private final BCcDataId dealSheetDocumentId;
	private final BCcDataId customerCategoryId;
	private final BCnFinancialApprovalSalesType salesType;
	private final BCnProtocolFinancingType financingType;
	private final BCnFinancialApprovalBuybackType buybackType;
	private final BCnFinancialApprovalTypeCarUtilizationType carUtilizationType;
	private final List<BCcDataId> carSegmentIdList;
	private final BCcDataId paymentTermLeadTimeTypeId;
	private final BCcDataId paymentTermLeadTimeId;
	private final Integer paymentTermsInDays;

	BCcFinancialApprovalData(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aMarketMandantId,
			BCcDataId aProfitabilityStudyId,
			String aProfitabilityStudyCode,
			BCcDataId aCurrencyId,
			boolean aIsConfidential,
			Integer aTotalCarCount,
			Integer aIceCarCount,
			BigDecimal aBevPercentage,
			Integer aBevCarCount,
			BigDecimal aPhevPercentage,
			Integer aPhevCarCount,
			BigDecimal aGrossProfitPerCar,
			BigDecimal aGrossProfitRatio,
			BigDecimal aGrossProfitGap,
			BigDecimal aExchangeRate,
			BCcDataId aDealSheetDocumentId,
			BCcDataId aCustomerCategoryId,
			BCnFinancialApprovalSalesType aSalesType,
			BCnProtocolFinancingType aFinancingType,
			BCnFinancialApprovalBuybackType aBuybackType,
			BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType,
			List<BCcDataId> aCarSegmentIdList,
			BCcDataId aPaymentTermLeadTimeTypeId,
			BCcDataId aPaymentTermLeadTimeId,
			Integer aPaymentTermsInDays) {
		customerId = aCustomerId;
		protocolId = aProtocolId;
		protocolRequestId = aProtocolRequestId;
		marketMandantId = aMarketMandantId;
		profitabilityStudyId = aProfitabilityStudyId;
		profitabilityStudyCode = aProfitabilityStudyCode;
		currencyId = aCurrencyId;
		isConfidential = aIsConfidential;
		totalCarCount = aTotalCarCount;
		iceCarCount = aIceCarCount;
		bevPercentage = aBevPercentage;
		bevCarCount = aBevCarCount;
		phevPercentage = aPhevPercentage;
		phevCarCount = aPhevCarCount;
		grossProfitPerCar = aGrossProfitPerCar;
		grossProfitRatio = aGrossProfitRatio;
		grossProfitGap = aGrossProfitGap;
		exchangeRate = aExchangeRate;
		dealSheetDocumentId = aDealSheetDocumentId;
		customerCategoryId = aCustomerCategoryId;
		salesType = aSalesType;
		financingType = aFinancingType;
		buybackType = aBuybackType;
		carUtilizationType = aCarUtilizationType;
		carSegmentIdList = aCarSegmentIdList;
		paymentTermLeadTimeTypeId = aPaymentTermLeadTimeTypeId;
		paymentTermLeadTimeId = aPaymentTermLeadTimeId;
		paymentTermsInDays = aPaymentTermsInDays;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	@Override
	public BCcDataId getProfitabilityStudyId() {
		return profitabilityStudyId;
	}

	@Override
	public String getProfitabilityStudyCode() {
		return profitabilityStudyCode;
	}

	@Override
	public BCcDataId getCurrencyId() {
		return currencyId;
	}

	@Override
	public boolean isConfidential() {
		return isConfidential;
	}

	@Override
	public Integer getTotalCarCount() {
		return totalCarCount;
	}

	@Override
	public Integer getIceCarCount() {
		return iceCarCount;
	}

	@Override
	public BigDecimal getBevPercentage() {
		return bevPercentage;
	}

	@Override
	public Integer getBevCarCount() {
		return bevCarCount;
	}

	@Override
	public BigDecimal getPhevPercentage() {
		return phevPercentage;
	}

	@Override
	public Integer getPhevCarCount() {
		return phevCarCount;
	}

	@Override
	public BigDecimal getGrossProfitPerCar() {
		return grossProfitPerCar;
	}

	@Override
	public BigDecimal getGrossProfitRatio() {
		return grossProfitRatio;
	}

	@Override
	public BigDecimal getGrossProfitGap() {
		return grossProfitGap;
	}

	@Override
	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	@Override
	public BCcDataId getDealSheetDocumentId() {
		return dealSheetDocumentId;
	}

	@Override
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	@Override
	public BCnFinancialApprovalSalesType getSalesType() {
		return salesType;
	}

	@Override
	public BCnProtocolFinancingType getFinancingType() {
		return financingType;
	}

	@Override
	public BCnFinancialApprovalBuybackType getBuybackType() {
		return buybackType;
	}

	@Override
	public BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	@Override
	public List<BCcDataId> getCarSegmentIdList() {
		return carSegmentIdList;
	}

	@Override
	public BCcDataId getPaymentTermLeadTimeTypeId() {
		return paymentTermLeadTimeTypeId;
	}

	@Override
	public BCcDataId getPaymentTermLeadTimeId() {
		return paymentTermLeadTimeId;
	}

	@Override
	public Integer getPaymentTermsInDays() {
		return paymentTermsInDays;
	}
}