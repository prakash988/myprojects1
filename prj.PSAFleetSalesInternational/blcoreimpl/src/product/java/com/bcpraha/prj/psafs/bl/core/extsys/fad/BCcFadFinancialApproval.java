package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;

/**
 * <p>
 * Title: {@link BCcFadFinancialApproval}
 * </p>
 * <p>
 * Description: BCcFtFinancialApproval
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.12.2022 12:50
 */
public class BCcFadFinancialApproval implements BCiFadFinancialApproval {

	private String financialApprovalCodeAndRoleNumber;
	private String financialApprovalCode;
	private String financialApprovalUrl;
	private String customerCode;
	private String customerNationalIdent;
	private Date createdAt;
	private String countryIso2Code;
	private String mandantName;
	private BCnFinancialApprovalState financialApprovalState;
	private String protocolCode;
	private Date profitabilityStudyCreateAt;
	private String protocolOwnerName;
	private String requesterName;
	private BCnFinancialApprovalTypeCarUtilizationType carUtilizationType;
	private String financialApprovalTypeName;
	private String financialApprovalAuthorizationRuleNames;
	private String requesterCompanyDepartment;
	private String requesterTelephone;
	private String requesterSite;
	private String profitabilityStudyCode;
	private Integer totalCarCount;
	private Integer requestedTotalCarCount;
	private Integer iceCarCount;
	private BigDecimal bevPercentage;
	private Integer bevCarCount;
	private BigDecimal phevPercentage;
	private Integer phevCarCount;
	private BigDecimal grossProfitPerCar;
	private BigDecimal profitRatio;
	private BigDecimal grossProfitGap;
	private BigDecimal co2Ice;
	private BCnFinancialApprovalMarketType marketType;
	private BCnFinancialApprovalSalesType salesType;
	private String customerName;
	private String zipAndCity;
	private String financialApprovalCustomerCategoryName;
	private BCnProtocolFinancingType financingType;
	private BigDecimal additionalF2mMargin;
	private BCnFinancialApprovalBuybackType buybackType;
	private Integer maximalMileage;
	private Integer minimalRetention;
	private Date scheduledDeliverySince;
	private Date scheduledDeliveryUntil;
	private Date envisagedReturnSince;
	private Date envisagedReturnUntil;
	private BigDecimal averageMonthlyHoldingCost;
	private Boolean isLatePaymentPenalty;
	private Boolean isPaymentTerms;
	private Integer paymentTermLeadTimeInDays;
	private Integer priceGuaranteeInMonths;
	private Integer discountGuaranteeInMonths;
	private Boolean isForcedInternationalValidation;
	private Boolean isInternationalValidation;
	private Boolean isInternationalCorporateAccount;
	private Boolean isInternationalLtrAccount;
	private String financialApprovalCarSegmentNames;
	private Boolean isDeliveredFromInventory;
	private Boolean isDecreaseOfCars;
	private Integer totalCustomerInventory;
	private BigDecimal brandShareRatio;
	private String comments;
	private String roleNumber;
	private String authorizationGroupName;
	private Integer authorizationRanking;
	private String firstName;
	private String lastName;
	private String userCode;
	private BCnFinancialApprovalAuthorizationLevel authorizationLevel;
	private BCnFinancialApprovalAuthorizationType authorizationType;
	private Date validationStartDate;
	private String timeToConfirm;
	private BCnFinancialApprovalAuthorizationState authorizationState;
	private String comment;
	private String currencyIso3Code;
	private BigDecimal exchangeRate;
	private BCnDistanceUnitType distanceUnitType;
	private String historicAttributes;
	private String financialApprovalCreationTypeCode;

	/**
	 * @return the financialApprovalCodeAndRoleNumber
	 */
	@Override
	public String getFinancialApprovalCodeAndRoleNumber() {
		return financialApprovalCodeAndRoleNumber;
	}

	/**
	 * @param aFinancialApprovalCodeAndRoleNumber the financialApprovalCodeAndRoleNumber
	 */
	public void setFinancialApprovalCodeAndRoleNumber(String aFinancialApprovalCodeAndRoleNumber) {
		financialApprovalCodeAndRoleNumber = aFinancialApprovalCodeAndRoleNumber;
	}

	/**
	 * @return the financialApprovalCode
	 */
	@Override
	public String getFinancialApprovalCode() {
		return financialApprovalCode;
	}

	/**
	 * @param aFinancialApprovalCode the financialApprovalCode
	 */
	public void setFinancialApprovalCode(String aFinancialApprovalCode) {
		financialApprovalCode = aFinancialApprovalCode;
	}

	/**
	 * @return the financialApprovalUrl
	 */
	@Override
	public String getFinancialApprovalUrl() {
		return financialApprovalUrl;
	}

	/**
	 * @param aFinancialApprovalUrl the financialApprovalUrl
	 */
	public void setFinancialApprovalUrl(String aFinancialApprovalUrl) {
		financialApprovalUrl = aFinancialApprovalUrl;
	}

	/**
	 * @return the customerCode
	 */
	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customerCode
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	/**
	 * @return the customerNationalIdent
	 */
	@Override
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @param aCustomerNationalIdent the customerNationalIdent
	 */
	public void setCustomerNationalIdent(String aCustomerNationalIdent) {
		customerNationalIdent = aCustomerNationalIdent;
	}

	/**
	 * @return the createdAt
	 */
	@Override
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the marketName
	 */
	@Override
	public String getCountryIso2Code() {
		return countryIso2Code;
	}

	/**
	 * @param aCountryIso2Code the marketName
	 */
	public void setCountryIso2Code(String aCountryIso2Code) {
		countryIso2Code = aCountryIso2Code;
	}

	/**
	 * @return the mandantName
	 */
	@Override
	public String getMandantName() {
		return mandantName;
	}

	/**
	 * @param aMandantName the mandantName
	 */
	public void setMandantName(String aMandantName) {
		mandantName = aMandantName;
	}

	/**
	 * @return the financialApprovalState
	 */
	@Override
	public BCnFinancialApprovalState getFinancialApprovalState() {
		return financialApprovalState;
	}

	/**
	 * @param aFinancialApprovalState the financialApprovalState
	 */
	public void setFinancialApprovalState(BCnFinancialApprovalState aFinancialApprovalState) {
		financialApprovalState = aFinancialApprovalState;
	}

	/**
	 * @return the protocolCode
	 */
	@Override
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
	 * @return the profitabilityStudyCreateAt
	 */
	@Override
	public Date getProfitabilityStudyCreateAt() {
		return profitabilityStudyCreateAt;
	}

	/**
	 * @param aProfitabilityStudyCreateAt the profitabilityStudyCreateAt
	 */
	public void setProfitabilityStudyCreateAt(Date aProfitabilityStudyCreateAt) {
		profitabilityStudyCreateAt = aProfitabilityStudyCreateAt;
	}

	/**
	 * @return the protocolOwnerName
	 */
	@Override
	public String getProtocolOwnerName() {
		return protocolOwnerName;
	}

	/**
	 * @param aProtocolOwnerName the protocolOwnerName
	 */
	public void setProtocolOwnerName(String aProtocolOwnerName) {
		protocolOwnerName = aProtocolOwnerName;
	}

	/**
	 * @return the requesterName
	 */
	@Override
	public String getRequesterName() {
		return requesterName;
	}

	/**
	 * @param aRequesterName the requesterName
	 */
	public void setRequesterName(String aRequesterName) {
		requesterName = aRequesterName;
	}

	/**
	 * @return the carUtilizationType
	 */
	@Override
	public BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * @param aCarUtilizationType the carUtilizationType
	 */
	public void setCarUtilizationType(BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
	}

	/**
	 * @return the financialApprovalTypeName
	 */
	@Override
	public String getFinancialApprovalTypeName() {
		return financialApprovalTypeName;
	}

	/**
	 * @param aFinancialApprovalTypeName the financialApprovalTypeName
	 */
	public void setFinancialApprovalTypeName(String aFinancialApprovalTypeName) {
		financialApprovalTypeName = aFinancialApprovalTypeName;
	}

	/**
	 * @return the financialApprovalAuthorizationRuleNames
	 */
	@Override
	public String getFinancialApprovalAuthorizationRuleNames() {
		return financialApprovalAuthorizationRuleNames;
	}

	/**
	 * @param aFinancialApprovalAuthorizationRuleNames the financialApprovalAuthorizationRuleNames
	 */
	public void setFinancialApprovalAuthorizationRuleNames(String aFinancialApprovalAuthorizationRuleNames) {
		financialApprovalAuthorizationRuleNames = aFinancialApprovalAuthorizationRuleNames;
	}

	/**
	 * @return the requesterCompanyDepartment
	 */
	@Override
	public String getRequesterCompanyDepartment() {
		return requesterCompanyDepartment;
	}

	/**
	 * @param aRequesterCompanyDepartment the requesterCompanyDepartment
	 */
	public void setRequesterCompanyDepartment(String aRequesterCompanyDepartment) {
		requesterCompanyDepartment = aRequesterCompanyDepartment;
	}

	/**
	 * @return the requesterTelephone
	 */
	@Override
	public String getRequesterTelephone() {
		return requesterTelephone;
	}

	/**
	 * @param aRequesterTelephone the requesterTelephone
	 */
	public void setRequesterTelephone(String aRequesterTelephone) {
		requesterTelephone = aRequesterTelephone;
	}

	/**
	 * @return the requesterSite
	 */
	@Override
	public String getRequesterSite() {
		return requesterSite;
	}

	/**
	 * @param aRequesterSite the requesterSite
	 */
	public void setRequesterSite(String aRequesterSite) {
		requesterSite = aRequesterSite;
	}

	/**
	 * @return the profitabilityStudyCode
	 */
	@Override
	public String getProfitabilityStudyCode() {
		return profitabilityStudyCode;
	}

	/**
	 * @param aProfitabilityStudyCode the profitabilityStudyCode
	 */
	public void setProfitabilityStudyCode(String aProfitabilityStudyCode) {
		profitabilityStudyCode = aProfitabilityStudyCode;
	}

	/**
	 * @return the totalCarCount
	 */
	@Override
	public Integer getTotalCarCount() {
		return totalCarCount;
	}

	/**
	 * @param aTotalCarCount the totalCarCount
	 */
	public void setTotalCarCount(Integer aTotalCarCount) {
		totalCarCount = aTotalCarCount;
	}

	/**
	 * @return the requestedTotalCarCount
	 */
	@Override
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
	 * @return the iceCarCount
	 */
	@Override
	public Integer getIceCarCount() {
		return iceCarCount;
	}

	/**
	 * @param aIceCarCount the iceCarCount
	 */
	public void setIceCarCount(Integer aIceCarCount) {
		iceCarCount = aIceCarCount;
	}

	/**
	 * @return the bevPercentage
	 */
	@Override
	public BigDecimal getBevPercentage() {
		return bevPercentage;
	}

	/**
	 * @param aBevPercentage the bevPercentage
	 */
	public void setBevPercentage(BigDecimal aBevPercentage) {
		bevPercentage = aBevPercentage;
	}

	/**
	 * @return the bevCarCount
	 */
	@Override
	public Integer getBevCarCount() {
		return bevCarCount;
	}

	/**
	 * @param aBevCarCount the bevCarCount
	 */
	public void setBevCarCount(Integer aBevCarCount) {
		bevCarCount = aBevCarCount;
	}

	/**
	 * @return the phevPercentage
	 */
	@Override
	public BigDecimal getPhevPercentage() {
		return phevPercentage;
	}

	/**
	 * @param aPhevPercentage the phevPercentage
	 */
	public void setPhevPercentage(BigDecimal aPhevPercentage) {
		phevPercentage = aPhevPercentage;
	}

	/**
	 * @return the phevCarCount
	 */
	@Override
	public Integer getPhevCarCount() {
		return phevCarCount;
	}

	/**
	 * @param aPhevCarCount the phevCarCount
	 */
	public void setPhevCarCount(Integer aPhevCarCount) {
		phevCarCount = aPhevCarCount;
	}

	/**
	 * @return the grossProfitPerCar
	 */
	@Override
	public BigDecimal getGrossProfitPerCar() {
		return grossProfitPerCar;
	}

	/**
	 * @param aGrossProfitPerCar the grossProfitPerCar
	 */
	public void setGrossProfitPerCar(BigDecimal aGrossProfitPerCar) {
		grossProfitPerCar = aGrossProfitPerCar;
	}

	/**
	 * @return the profitRatio
	 */
	@Override
	public BigDecimal getProfitRatio() {
		return profitRatio;
	}

	/**
	 * @param aProfitRatio the profitRatio
	 */
	public void setProfitRatio(BigDecimal aProfitRatio) {
		profitRatio = aProfitRatio;
	}

	/**
	 * @return the grossProfitGap
	 */
	@Override
	public BigDecimal getGrossProfitGap() {
		return grossProfitGap;
	}

	/**
	 * @param aGrossProfitGap the grossProfitGap
	 */
	public void setGrossProfitGap(BigDecimal aGrossProfitGap) {
		grossProfitGap = aGrossProfitGap;
	}

	/**
	 * @return the co2Ice
	 */
	@Override
	public BigDecimal getCo2Ice() {
		return co2Ice;
	}

	/**
	 * @param aCo2Ice the co2Ice
	 */
	public void setCo2Ice(BigDecimal aCo2Ice) {
		co2Ice = aCo2Ice;
	}

	/**
	 * @return the marketType
	 */
	@Override
	public BCnFinancialApprovalMarketType getMarketType() {
		return marketType;
	}

	/**
	 * @param aMarketType the marketType
	 */
	public void setMarketType(BCnFinancialApprovalMarketType aMarketType) {
		marketType = aMarketType;
	}

	/**
	 * @return the salesType
	 */
	@Override
	public BCnFinancialApprovalSalesType getSalesType() {
		return salesType;
	}

	/**
	 * @param aSalesType the salesType
	 */
	public void setSalesType(BCnFinancialApprovalSalesType aSalesType) {
		salesType = aSalesType;
	}

	/**
	 * @return the customerName
	 */
	@Override
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @param aCustomerName the customerName
	 */
	public void setCustomerName(String aCustomerName) {
		customerName = aCustomerName;
	}

	/**
	 * @return the zipAndCity
	 */
	@Override
	public String getZipAndCity() {
		return zipAndCity;
	}

	/**
	 * @param aZipAndCity the zipAndCity
	 */
	public void setZipAndCity(String aZipAndCity) {
		zipAndCity = aZipAndCity;
	}

	/**
	 * @return the financialApprovalCustomerCategoryName
	 */
	@Override
	public String getFinancialApprovalCustomerCategoryName() {
		return financialApprovalCustomerCategoryName;
	}

	/**
	 * @param aFinancialApprovalCustomerCategoryName the financialApprovalCustomerCategoryName
	 */
	public void setFinancialApprovalCustomerCategoryName(String aFinancialApprovalCustomerCategoryName) {
		financialApprovalCustomerCategoryName = aFinancialApprovalCustomerCategoryName;
	}

	/**
	 * @return the financingType
	 */
	@Override
	public BCnProtocolFinancingType getFinancingType() {
		return financingType;
	}

	/**
	 * @param aFinancingType the financingType
	 */
	public void setFinancingType(BCnProtocolFinancingType aFinancingType) {
		financingType = aFinancingType;
	}

	/**
	 * @return the additionalF2mMargin
	 */
	@Override
	public BigDecimal getAdditionalF2mMargin() {
		return additionalF2mMargin;
	}

	/**
	 * @param aAdditionalF2mMargin the additionalF2mMargin
	 */
	public void setAdditionalF2mMargin(BigDecimal aAdditionalF2mMargin) {
		additionalF2mMargin = aAdditionalF2mMargin;
	}

	/**
	 * @return the buybackType
	 */
	@Override
	public BCnFinancialApprovalBuybackType getBuybackType() {
		return buybackType;
	}

	/**
	 * @param aBuybackType the buybackType
	 */
	public void setBuybackType(BCnFinancialApprovalBuybackType aBuybackType) {
		buybackType = aBuybackType;
	}

	/**
	 * @return the maximalMileage
	 */
	@Override
	public Integer getMaximalMileage() {
		return maximalMileage;
	}

	/**
	 * @param aMaximalMileage the maximalMileage
	 */
	public void setMaximalMileage(Integer aMaximalMileage) {
		maximalMileage = aMaximalMileage;
	}

	/**
	 * @return the minimalRetention
	 */
	@Override
	public Integer getMinimalRetention() {
		return minimalRetention;
	}

	/**
	 * @param aMinimalRetention the minimalRetention
	 */
	public void setMinimalRetention(Integer aMinimalRetention) {
		minimalRetention = aMinimalRetention;
	}

	/**
	 * @return the scheduledDeliverySince
	 */
	@Override
	public Date getScheduledDeliverySince() {
		return scheduledDeliverySince;
	}

	/**
	 * @param aScheduledDeliverySince the scheduledDeliverySince
	 */
	public void setScheduledDeliverySince(Date aScheduledDeliverySince) {
		scheduledDeliverySince = aScheduledDeliverySince;
	}

	/**
	 * @return the scheduledDeliveryUntil
	 */
	@Override
	public Date getScheduledDeliveryUntil() {
		return scheduledDeliveryUntil;
	}

	/**
	 * @param aScheduledDeliveryUntil the scheduledDeliveryUntil
	 */
	public void setScheduledDeliveryUntil(Date aScheduledDeliveryUntil) {
		scheduledDeliveryUntil = aScheduledDeliveryUntil;
	}

	/**
	 * @return the envisagedReturnSince
	 */
	@Override
	public Date getEnvisagedReturnSince() {
		return envisagedReturnSince;
	}

	/**
	 * @param aEnvisagedReturnSince the envisagedReturnSince
	 */
	public void setEnvisagedReturnSince(Date aEnvisagedReturnSince) {
		envisagedReturnSince = aEnvisagedReturnSince;
	}

	/**
	 * @return the envisagedReturnUntil
	 */
	@Override
	public Date getEnvisagedReturnUntil() {
		return envisagedReturnUntil;
	}

	/**
	 * @param aEnvisagedReturnUntil the envisagedReturnUntil
	 */
	public void setEnvisagedReturnUntil(Date aEnvisagedReturnUntil) {
		envisagedReturnUntil = aEnvisagedReturnUntil;
	}

	/**
	 * @return the averageMonthlyHoldingCost
	 */
	@Override
	public BigDecimal getAverageMonthlyHoldingCost() {
		return averageMonthlyHoldingCost;
	}

	/**
	 * @param aAverageMonthlyHoldingCost the averageMonthlyHoldingCost
	 */
	public void setAverageMonthlyHoldingCost(BigDecimal aAverageMonthlyHoldingCost) {
		averageMonthlyHoldingCost = aAverageMonthlyHoldingCost;
	}

	/**
	 * @return the latePaymentPenalty
	 */
	@Override
	public Boolean getIsLatePaymentPenalty() {
		return isLatePaymentPenalty;
	}

	/**
	 * @param aLatePaymentPenalty the latePaymentPenalty
	 */
	public void setIsLatePaymentPenalty(Boolean aLatePaymentPenalty) {
		isLatePaymentPenalty = aLatePaymentPenalty;
	}

	/**
	 * @return the paymentTerms
	 */
	@Override
	public Boolean getIsPaymentTerms() {
		return isPaymentTerms;
	}

	/**
	 * @param aPaymentTerms the paymentTerms
	 */
	public void setIsPaymentTerms(Boolean aPaymentTerms) {
		isPaymentTerms = aPaymentTerms;
	}

	/**
	 * @return the paymentTermsInDays
	 */
	@Override
	public Integer getPaymentTermLeadTimeInDays() {
		return paymentTermLeadTimeInDays;
	}

	/**
	 * @param aPaymentTermLeadTimeInDays the paymentTermsInDays
	 */
	public void setPaymentTermLeadTimeInDays(Integer aPaymentTermLeadTimeInDays) {
		paymentTermLeadTimeInDays = aPaymentTermLeadTimeInDays;
	}

	/**
	 * @return the priceGuaranteeInMonths
	 */
	@Override
	public Integer getPriceGuaranteeInMonths() {
		return priceGuaranteeInMonths;
	}

	/**
	 * @param aPriceGuaranteeInMonths the priceGuaranteeInMonths
	 */
	public void setPriceGuaranteeInMonths(Integer aPriceGuaranteeInMonths) {
		priceGuaranteeInMonths = aPriceGuaranteeInMonths;
	}

	/**
	 * @return the discountGuaranteeInMonths
	 */
	@Override
	public Integer getDiscountGuaranteeInMonths() {
		return discountGuaranteeInMonths;
	}

	/**
	 * @param aDiscountGuaranteeInMonths the discountGuaranteeInMonths
	 */
	public void setDiscountGuaranteeInMonths(Integer aDiscountGuaranteeInMonths) {
		discountGuaranteeInMonths = aDiscountGuaranteeInMonths;
	}

	/**
	 * @return the forcedInternationalValidation
	 */
	@Override
	public Boolean getIsForcedInternationalValidation() {
		return isForcedInternationalValidation;
	}

	/**
	 * @param aForcedInternationalValidation the forcedInternationalValidation
	 */
	public void setIsForcedInternationalValidation(Boolean aForcedInternationalValidation) {
		isForcedInternationalValidation = aForcedInternationalValidation;
	}

	/**
	 * @return the internationalValidation
	 */
	@Override
	public Boolean getIsInternationalValidation() {
		return isInternationalValidation;
	}

	/**
	 * @param aInternationalValidation the internationalValidation
	 */
	public void setIsInternationalValidation(Boolean aInternationalValidation) {
		isInternationalValidation = aInternationalValidation;
	}

	/**
	 * @return the internationalCorporateAccount
	 */
	@Override
	public Boolean getIsInternationalCorporateAccount() {
		return isInternationalCorporateAccount;
	}

	/**
	 * @param aInternationalCorporateAccount the internationalCorporateAccount
	 */
	public void setIsInternationalCorporateAccount(Boolean aInternationalCorporateAccount) {
		isInternationalCorporateAccount = aInternationalCorporateAccount;
	}

	/**
	 * @return the internationalLtrAccount
	 */
	@Override
	public Boolean getIsInternationalLtrAccount() {
		return isInternationalLtrAccount;
	}

	/**
	 * @param aInternationalLtrAccount the internationalLtrAccount
	 */
	public void setIsInternationalLtrAccount(Boolean aInternationalLtrAccount) {
		isInternationalLtrAccount = aInternationalLtrAccount;
	}

	/**
	 * @return the financialApprovalCarSegmentNames
	 */
	@Override
	public String getFinancialApprovalCarSegmentNames() {
		return financialApprovalCarSegmentNames;
	}

	/**
	 * @param aFinancialApprovalCarSegmentNames the financialApprovalCarSegmentNames
	 */
	public void setFinancialApprovalCarSegmentNames(String aFinancialApprovalCarSegmentNames) {
		financialApprovalCarSegmentNames = aFinancialApprovalCarSegmentNames;
	}

	/**
	 * @return the deliveredFromInventory
	 */
	@Override
	public Boolean getIsDeliveredFromInventory() {
		return isDeliveredFromInventory;
	}

	/**
	 * @param aDeliveredFromInventory the deliveredFromInventory
	 */
	public void setIsDeliveredFromInventory(Boolean aDeliveredFromInventory) {
		isDeliveredFromInventory = aDeliveredFromInventory;
	}

	/**
	 * @return the decreaseOfCars
	 */
	@Override
	public Boolean getIsDecreaseOfCars() {
		return isDecreaseOfCars;
	}

	/**
	 * @param aDecreaseOfCars the decreaseOfCars
	 */
	public void setIsDecreaseOfCars(Boolean aDecreaseOfCars) {
		isDecreaseOfCars = aDecreaseOfCars;
	}

	/**
	 * @return the totalCustomerInventory
	 */
	@Override
	public Integer getTotalCustomerInventory() {
		return totalCustomerInventory;
	}

	/**
	 * @param aTotalCustomerInventory the totalCustomerInventory
	 */
	public void setTotalCustomerInventory(Integer aTotalCustomerInventory) {
		totalCustomerInventory = aTotalCustomerInventory;
	}

	/**
	 * @return the brandShareRatio
	 */
	@Override
	public BigDecimal getBrandShareRatio() {
		return brandShareRatio;
	}

	/**
	 * @param aBrandShareRatio the brandShareRatio
	 */
	public void setBrandShareRatio(BigDecimal aBrandShareRatio) {
		brandShareRatio = aBrandShareRatio;
	}

	/**
	 * @return the comments
	 */
	@Override
	public String getComments() {
		return comments;
	}

	/**
	 * @param aComments the comments
	 */
	public void setComments(String aComments) {
		comments = aComments;
	}

	@Override
	public String getHistoricAttributes() {
		return historicAttributes;
	}

	/**
	 * @param aHistoricAttributes historic attributes
	 */
	public void setHistoricAttributes(String aHistoricAttributes) {
		historicAttributes = aHistoricAttributes;
	}

	@Override
	public String getFinancialApprovalCreationTypeCode() {
		return financialApprovalCreationTypeCode;
	}

	/**
	 * @param aFinancialApprovalCreationTypeCode creation type code
	 */
	public void setFinancialApprovalCreationTypeCode(String aFinancialApprovalCreationTypeCode) {
		financialApprovalCreationTypeCode = aFinancialApprovalCreationTypeCode;
	}

	/**
	 * @return the roleNumber
	 */
	@Override
	public String getRoleNumber() {
		return roleNumber;
	}

	/**
	 * @param aRoleNumber the roleNumber
	 */
	public void setRoleNumber(String aRoleNumber) {
		roleNumber = aRoleNumber;
	}

	/**
	 * @return the authorizationGroupName
	 */
	@Override
	public String getAuthorizationGroupName() {
		return authorizationGroupName;
	}

	/**
	 * @param aAuthorizationGroupName the authorizationGroupName
	 */
	public void setAuthorizationGroupName(String aAuthorizationGroupName) {
		authorizationGroupName = aAuthorizationGroupName;
	}

	/**
	 * @return the authorizationRanking
	 */
	@Override
	public Integer getAuthorizationRanking() {
		return authorizationRanking;
	}

	/**
	 * @param aAuthorizationRanking the authorizationRanking
	 */
	public void setAuthorizationRanking(Integer aAuthorizationRanking) {
		authorizationRanking = aAuthorizationRanking;
	}

	/**
	 * @return the firstName
	 */
	@Override
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the firstName
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	/**
	 * @return the lastName
	 */
	@Override
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param aLastName the lastName
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
	}

	/**
	 * @return the userCode
	 */
	@Override
	public String getUserCode() {
		return userCode;
	}

	/**
	 * @param aUserCode the userCode
	 */
	public void setUserCode(String aUserCode) {
		userCode = aUserCode;
	}

	/**
	 * @return the authorizationLevel
	 */
	@Override
	public BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel() {
		return authorizationLevel;
	}

	/**
	 * @param aAuthorizationLevel the authorizationLevel
	 */
	public void setAuthorizationLevel(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {
		authorizationLevel = aAuthorizationLevel;
	}

	/**
	 * @return the authorizationType
	 */
	@Override
	public BCnFinancialApprovalAuthorizationType getAuthorizationType() {
		return authorizationType;
	}

	/**
	 * @param aAuthorizationType the authorizationType
	 */
	public void setAuthorizationType(BCnFinancialApprovalAuthorizationType aAuthorizationType) {
		authorizationType = aAuthorizationType;
	}

	/**
	 * @return the validationStartDate
	 */
	@Override
	public Date getValidationStartDate() {
		return validationStartDate;
	}

	/**
	 * @param aValidationStartDate the validationStartDate
	 */
	public void setValidationStartDate(Date aValidationStartDate) {
		validationStartDate = aValidationStartDate;
	}

	/**
	 * @return the timeToConfirm
	 */
	@Override
	public String getTimeToConfirm() {
		return timeToConfirm;
	}

	/**
	 * @param aTimeToConfirm the timeToConfirm
	 */
	public void setTimeToConfirm(String aTimeToConfirm) {
		timeToConfirm = aTimeToConfirm;
	}

	/**
	 * @return the authorizationState
	 */
	@Override
	public BCnFinancialApprovalAuthorizationState getAuthorizationState() {
		return authorizationState;
	}

	/**
	 * @param aAuthorizationState the authorizationState
	 */
	public void setAuthorizationState(BCnFinancialApprovalAuthorizationState aAuthorizationState) {
		authorizationState = aAuthorizationState;
	}

	/**
	 * @return the comment
	 */
	@Override
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	@Override
	public String getCurrencyIso3Code() {
		return currencyIso3Code;
	}

	/**
	 * @param aCurrencyIso3Code currency iso3 code
	 */
	public void setCurrencyIso3Code(String aCurrencyIso3Code) {
		currencyIso3Code = aCurrencyIso3Code;
	}

	@Override
	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	/**
	 * @param aExchangeRate exchange rate
	 */
	public void setExchangeRate(BigDecimal aExchangeRate) {
		exchangeRate = aExchangeRate;
	}

	@Override
	public BCnDistanceUnitType getDistanceUnitType() {
		return distanceUnitType;
	}

	/**
	 * @param aDistanceUnitType distance unit type
	 */
	public void setDistanceUnitType(BCnDistanceUnitType aDistanceUnitType) {
		distanceUnitType = aDistanceUnitType;
	}
}
