package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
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
 * Title: {@link BCiFadFinancialApproval}
 * </p>
 * <p>
 * Description: BCiFtFinancialApproval
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.12.2022 11:36
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFadFinancialApproval {

	String BIG_DECIMAL_METADATA = "##0.00";

	/**
	 * Gets FinancialApprovalCodeAndRoleNumber.
	 *
	 * @return the FinancialApprovalCodeAndRoleNumber
	 */
	@CSVColumnMapping(names = "FAW ID and Role", ord = 1)
	String getFinancialApprovalCodeAndRoleNumber();

	/**
	 * Gets FinancialApprovalCode.
	 *
	 * @return the FinancialApprovalCode
	 */
	@CSVColumnMapping(names = "FAW ID", ord = 2)
	String getFinancialApprovalCode();

	/**
	 * Gets FinancialApprovalUrl.
	 *
	 * @return the FinancialApprovalUrl
	 */
	@CSVColumnMapping(names = "FAW URL", ord = 3)
	String getFinancialApprovalUrl();

	/**
	 * Gets CustomerCode.
	 *
	 * @return the CustomerCode
	 */
	@CSVColumnMapping(names = "Fleet ID", ord = 4)
	String getCustomerCode();

	/**
	 * Gets CustomerName.
	 *
	 * @return the CustomerName
	 */
	@CSVColumnMapping(names = "Client", ord = 5)
	String getCustomerName();

	/**
	 * Gets ZipAndCity.
	 *
	 * @return the ZipAndCity
	 */
	@CSVColumnMapping(names = "ZIP City", ord = 6)
	String getZipAndCity();

	/**
	 * Gets CustomerNationalIdent.
	 *
	 * @return the CustomerNationalIdent
	 */
	@CSVColumnMapping(names = "National ID", ord = 7)
	String getCustomerNationalIdent();

	/**
	 * Gets CreatedAt.
	 *
	 * @return the CreatedAt
	 */
	@CSVColumnMapping(names = "Creation Date", ord = 8, metadata = "YYYY-MM-dd")
	Date getCreatedAt();

	/**
	 * Gets MarketName.
	 *
	 * @return the MarketName
	 */
	@CSVColumnMapping(names = "Market", ord = 9)
	String getCountryIso2Code();

	/**
	 * Gets ProtocolCode.
	 *
	 * @return the ProtocolCode
	 */
	@CSVColumnMapping(names = "Protocol ID", ord = 10)
	String getProtocolCode();

	/**
	 * Gets ProfitabilityStudyCreateAt.
	 *
	 * @return the ProfitabilityStudyCreateAt
	 */
	@CSVColumnMapping(names = "Issue date", ord = 11, metadata = "YYYY-MM-dd")
	Date getProfitabilityStudyCreateAt();

	/**
	 * Gets FinancialApprovalState.
	 *
	 * @return the FinancialApprovalState
	 */
	@CSVColumnMapping(names = "Status", ord = 12)
	BCnFinancialApprovalState getFinancialApprovalState();

	/**
	 * Gets ProtocolOwnerName.
	 *
	 * @return the ProtocolOwnerName
	 */
	@CSVColumnMapping(names = "Protocol owner", ord = 13)
	String getProtocolOwnerName();

	/**
	 * Gets RequesterName.
	 *
	 * @return the RequesterName
	 */
	@CSVColumnMapping(names = "Responsible", ord = 14)
	String getRequesterName();

	/**
	 * Gets CarUtilizationType.
	 *
	 * @return the CarUtilizationType
	 */
	@CSVColumnMapping(names = "Affected car category", ord = 15)
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * Gets FinancialApprovalTypeName.
	 *
	 * @return the FinancialApprovalTypeName
	 */
	@CSVColumnMapping(names = "Financial approval type", ord = 16)
	String getFinancialApprovalTypeName();

	/**
	 * Gets FinancialApprovalAuthorizationRuleNames.
	 *
	 * @return the FinancialApprovalAuthorizationRuleNames
	 */
	@CSVColumnMapping(names = "Matching Headquater criteria", ord = 17)
	String getFinancialApprovalAuthorizationRuleNames();

	/**
	 * Gets MandantName.
	 *
	 * @return the MandantName
	 */
	@CSVColumnMapping(names = "Brand", ord = 18)
	String getMandantName();

	/**
	 * Gets RequesterCompanyDepartment.
	 *
	 * @return the RequesterCompanyDepartment
	 */
	@CSVColumnMapping(names = "Requester Company Department", ord = 19)
	String getRequesterCompanyDepartment();

	/**
	 * Gets RequesterTelephone.
	 *
	 * @return the RequesterTelephone
	 */
	@CSVColumnMapping(names = "Requester Telephone No", ord = 20)
	String getRequesterTelephone();

	/**
	 * Gets RequesterSite.
	 *
	 * @return the RequesterSite
	 */
	@CSVColumnMapping(names = "Requester Site", ord = 21)
	String getRequesterSite();

	/**
	 * Gets currency iso 3 code.
	 *
	 * @return the currency iso 3 code
	 */
	@CSVColumnMapping(names = "Currency", ord = 22)
	String getCurrencyIso3Code();

	/**
	 * Gets ProfitabilityStudyCode.
	 *
	 * @return the ProfitabilityStudyCode
	 */
	@CSVColumnMapping(names = "Rentability study ID", ord = 23)
	String getProfitabilityStudyCode();

	/**
	 * Gets TotalCarCount.
	 *
	 * @return the TotalCarCount
	 */
	@CSVColumnMapping(names = "Total no of units", ord = 24)
	Integer getTotalCarCount();

	/**
	 * Gets RequestedTotalCarCount.
	 *
	 * @return the RequestedTotalCarCount
	 */
	@CSVColumnMapping(names = "No. of units in conditions request", ord = 25)
	Integer getRequestedTotalCarCount();

	/**
	 * Gets IceCarCount.
	 *
	 * @return the IceCarCount
	 */
	@CSVColumnMapping(names = "ICE no of units", ord = 26)
	Integer getIceCarCount();

	/**
	 * Gets BevPercentage.
	 *
	 * @return the BevPercentage
	 */
	@CSVColumnMapping(names = "BEV percentage", ord = 27, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getBevPercentage();

	/**
	 * Gets BevCarCount.
	 *
	 * @return the BevCarCount
	 */
	@CSVColumnMapping(names = "BEV no of units", ord = 28)
	Integer getBevCarCount();

	/**
	 * Gets PhevPercentage.
	 *
	 * @return the PhevPercentage
	 */
	@CSVColumnMapping(names = "PHEV percentage", ord = 29, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getPhevPercentage();

	/**
	 * Gets PhevCarCount.
	 *
	 * @return the PhevCarCount
	 */
	@CSVColumnMapping(names = "PHEV no of units", ord = 30)
	Integer getPhevCarCount();

	/**
	 * Gets GrossProfitPerCar.
	 *
	 * @return the GrossProfitPerCar
	 */
	@CSVColumnMapping(names = "Group RBCV per Unit", ord = 31, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getGrossProfitPerCar();

	/**
	 * Gets ProfitRatio.
	 *
	 * @return the ProfitRatio
	 */
	@CSVColumnMapping(names = "RBCV on Targeted RBCV percentage", ord = 32, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getProfitRatio();

	/**
	 * Gets GrossProfitGap.
	 *
	 * @return the GrossProfitGap
	 */
	@CSVColumnMapping(names = "Gap versus GCRV target", ord = 33, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getGrossProfitGap();

	/**
	 * Gets Co2Ice.
	 *
	 * @return the Co2Ice
	 */
	@CSVColumnMapping(names = "CO2 ICE", ord = 34, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getCo2Ice();

	/**
	 * Gets FinancialApprovalCustomerCategoryName.
	 *
	 * @return the FinancialApprovalCustomerCategoryName
	 */
	@CSVColumnMapping(names = "Customer Category", ord = 35)
	String getFinancialApprovalCustomerCategoryName();

	/**
	 * Gets SalesType.
	 *
	 * @return the SalesType
	 */
	@CSVColumnMapping(names = "Sales type", ord = 36)
	BCnFinancialApprovalSalesType getSalesType();

	/**
	 * Gets FinancingType.
	 *
	 * @return the FinancingType
	 */
	@CSVColumnMapping(names = "F2M Status", ord = 37)
	BCnProtocolFinancingType getFinancingType();

	/**
	 * Gets AdditionalF2mMargin.
	 *
	 * @return the AdditionalF2mMargin
	 */
	@CSVColumnMapping(names = "Additional F2ML margin", ord = 38, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getAdditionalF2mMargin();

	/**
	 * Gets IsForcedInternationalValidation.
	 *
	 * @return the IsForcedInternationalValidation
	 */
	@CSVColumnMapping(names = "Forced Central validation", ord = 39)
	Boolean getIsForcedInternationalValidation();

	/**
	 * Gets PaymentTermsInDays.
	 *
	 * @return the PaymentTermsInDays
	 */
	@CSVColumnMapping(names = "Payment terms in days", ord = 40)
	Integer getPaymentTermLeadTimeInDays();

	/**
	 * Gets PriceGuaranteeInMonths.
	 *
	 * @return the PriceGuaranteeInMonths
	 */
	@CSVColumnMapping(names = "Price guarantee in months", ord = 41)
	Integer getPriceGuaranteeInMonths();

	/**
	 * Gets DiscountGuaranteeInMonths.
	 *
	 * @return the DiscountGuaranteeInMonths
	 */
	@CSVColumnMapping(names = "Discount guarantee in months", ord = 42)
	Integer getDiscountGuaranteeInMonths();

	/**
	 * Gets ScheduledDeliverySince.
	 *
	 * @return the ScheduledDeliverySince
	 */
	@CSVColumnMapping(names = "Delivery schedule from", ord = 43, metadata = "YYYY-MM-dd")
	Date getScheduledDeliverySince();

	/**
	 * Gets ScheduledDeliveryUntil.
	 *
	 * @return the ScheduledDeliveryUntil
	 */
	@CSVColumnMapping(names = "Delivery schedule till", ord = 44, metadata = "YYYY-MM-dd")
	Date getScheduledDeliveryUntil();

	/**
	 * Gets IsInternationalCorporateAccount.
	 *
	 * @return the IsInternationalCorporateAccount
	 */
	@CSVColumnMapping(names = "International Corporate account", ord = 45)
	Boolean getIsInternationalCorporateAccount();

	/**
	 * Gets IsInternationalLtrAccount.
	 *
	 * @return the IsInternationalLtrAccount
	 */
	@CSVColumnMapping(names = "International LTR account", ord = 46)
	Boolean getIsInternationalLtrAccount();

	/**
	 * Gets FinancialApprovalCarSegmentNames.
	 *
	 * @return the FinancialApprovalCarSegmentNames
	 */
	@CSVColumnMapping(names = "Proposed segment TREE", ord = 47)
	String getFinancialApprovalCarSegmentNames();

	/**
	 * Gets exchange rate.
	 *
	 * @return the exchange rate
	 */
	@CSVColumnMapping(names = "Exchange rate", ord = 48, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getExchangeRate();

	/**
	 * Gets BuybackType.
	 *
	 * @return the BuybackType
	 */
	@CSVColumnMapping(names = "Buy Back", ord = 49)
	BCnFinancialApprovalBuybackType getBuybackType();

	/**
	 * Gets AverageMonthlyHoldingCost.
	 *
	 * @return the AverageMonthlyHoldingCost
	 */
	@CSVColumnMapping(names = "Avg Monthly holding cost", ord = 50, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getAverageMonthlyHoldingCost();

	/**
	 * Gets EnvisagedReturnSince.
	 *
	 * @return the EnvisagedReturnSince
	 */
	@CSVColumnMapping(names = "Envisaged return from", ord = 51, metadata = "YYYY-MM-dd")
	Date getEnvisagedReturnSince();

	/**
	 * Gets EnvisagedReturnUntil.
	 *
	 * @return the EnvisagedReturnUntil
	 */
	@CSVColumnMapping(names = "Envisaged return till", ord = 52, metadata = "YYYY-MM-dd")
	Date getEnvisagedReturnUntil();

	/**
	 * Gets MaximalMileage.
	 *
	 * @return the MaximalMileage
	 */
	@CSVColumnMapping(names = "Max milage", ord = 53)
	Integer getMaximalMileage();

	/**
	 * Gets distance unit type.
	 *
	 * @return the distance unit type
	 */
	@CSVColumnMapping(names = "Max milage units", ord = 54)
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * Gets MinimalRetention.
	 *
	 * @return the MinimalRetention
	 */
	@CSVColumnMapping(names = "Min retention in months", ord = 55)
	Integer getMinimalRetention();

	/**
	 * Gets IsLatePaymentPenalty.
	 *
	 * @return the IsLatePaymentPenalty
	 */
	@CSVColumnMapping(names = "Late payment penalty", ord = 56)
	Boolean getIsLatePaymentPenalty();

	/**
	 * Gets IsPaymentTerms.
	 *
	 * @return the IsPaymentTerms
	 */
	@CSVColumnMapping(names = "Payment terms", ord = 57)
	Boolean getIsPaymentTerms();

	/**
	 * Gets MarketType.
	 *
	 * @return the MarketType
	 */
	@CSVColumnMapping(names = "Type of market", ord = 58)
	BCnFinancialApprovalMarketType getMarketType();

	/**
	 * Gets IsDeliveredFromInventory.
	 *
	 * @return the IsDeliveredFromInventory
	 */
	@CSVColumnMapping(names = "Cars delivered from inventory", ord = 59)
	Boolean getIsDeliveredFromInventory();

	/**
	 * Gets IsDecreaseOfCars.
	 *
	 * @return the IsDecreaseOfCars
	 */
	@CSVColumnMapping(names = "Decrease of cars 180 days", ord = 60)
	Boolean getIsDecreaseOfCars();

	/**
	 * Gets TotalCustomerInventory.
	 *
	 * @return the TotalCustomerInventory
	 */
	@CSVColumnMapping(names = "Total customer inventory", ord = 61)
	Integer getTotalCustomerInventory();

	/**
	 * Gets BrandShareRatio.
	 *
	 * @return the BrandShareRatio
	 */
	@CSVColumnMapping(names = "Share per brand percentage", ord = 62, metadata = BIG_DECIMAL_METADATA)
	BigDecimal getBrandShareRatio();

	/**
	 * Gets Comments.
	 *
	 * @return the Comments
	 */
	@CSVColumnMapping(names = "Comments", ord = 63)
	String getComments();

	/**
	 * Gets IsInternationalValidation.
	 *
	 * @return the IsInternationalValidation
	 */
	@CSVColumnMapping(names = "Central validation", ord = 64)
	Boolean getIsInternationalValidation();

	/**
	 * @return historic data
	 */
	@CSVColumnMapping(names = "Historic FAW data", ord = 65)
	String getHistoricAttributes();

	/**
	 * @return financial approval creation type code
	 */
	@CSVColumnMapping(names = "FAW creation status", ord = 66)
	String getFinancialApprovalCreationTypeCode();

	/**
	 * Gets RoleNumber.
	 *
	 * @return the RoleNumber
	 */
	@CSVColumnMapping(names = "Role Number", ord = 67)
	String getRoleNumber();

	/**
	 * Gets AuthorizationRanking.
	 *
	 * @return the AuthorizationRanking
	 */
	@CSVColumnMapping(names = "Authorization ranking", ord = 68)
	Integer getAuthorizationRanking();

	/**
	 * Gets AuthorizationGroupName.
	 *
	 * @return the AuthorizationGroupName
	 */
	@CSVColumnMapping(names = "Role Name", ord = 69)
	String getAuthorizationGroupName();

	/**
	 * Gets AuthorizationLevel.
	 *
	 * @return the AuthorizationLevel
	 */
	@CSVColumnMapping(names = "National Level", ord = 70)
	BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel();

	/**
	 * Gets AuthorizationType.
	 *
	 * @return the AuthorizationType
	 */
	@CSVColumnMapping(names = "Type", ord = 71)
	BCnFinancialApprovalAuthorizationType getAuthorizationType();

	/**
	 * Gets AuthorizationState.
	 *
	 * @return the AuthorizationState
	 */
	@CSVColumnMapping(names = "Feedback", ord = 72)
	BCnFinancialApprovalAuthorizationState getAuthorizationState();

	/**
	 * Gets FirstName.
	 *
	 * @return the FirstName
	 */
	@CSVColumnMapping(names = "User Name", ord = 73)
	String getFirstName();

	/**
	 * Gets LastName.
	 *
	 * @return the LastName
	 */
	@CSVColumnMapping(names = "Surname", ord = 74)
	String getLastName();

	/**
	 * Gets ValidationStartDate.
	 *
	 * @return the ValidationStartDate
	 */
	@CSVColumnMapping(names = "Informed", ord = 75, metadata = "YYYY-MM-dd")
	Date getValidationStartDate();

	/**
	 * Gets Comment.
	 *
	 * @return the Comment
	 */
	@CSVColumnMapping(names = "Comment", ord = 76)
	String getComment();

	/**
	 * Gets UserCode.
	 *
	 * @return the UserCode
	 */
	@CSVColumnMapping(names = "User ID", ord = 77)
	String getUserCode();

	/**
	 * Gets TimeToConfirm.
	 *
	 * @return the TimeToConfirm
	 */
	@CSVColumnMapping(names = "Time to confirm", ord = 78)
	String getTimeToConfirm();

}
