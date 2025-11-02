package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalReportItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Report Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2022 15:02
 */
public interface BCiFinancialApprovalReportItemOTO extends BCiOutputDataObject {

	/**
	 * Gets financial approval code
	 *
	 * @return financial approval code
	 */
	String getFinancialApprovalCode();

	/**
	 * Gets financial approval url
	 *
	 * @return financial approval url
	 */
	String getFinancialApprovalUrl();

	/**
	 * Gets created at
	 *
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * Gets market name
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets mandant name
	 *
	 * @return mandant name
	 */
	String getMandantName();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * Gets financial approval state
	 *
	 * @return financial approval state
	 */
	BCnFinancialApprovalState getFinancialApprovalState();

	/**
	 * Gets protocol code
	 *
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * Gets protocol owner name
	 *
	 * @return protocol owner name
	 */
	String getProtocolOwnerName();

	/**
	 * Gets requester name
	 *
	 * @return requester name
	 */
	String getRequesterName();

	/**
	 * Gets requester company department
	 *
	 * @return requester company department
	 */
	String getRequesterCompanyDepartment();

	/**
	 * Gets requester telephone
	 *
	 * @return requester telephone
	 */
	String getRequesterTelephone();

	/**
	 * Gets requester site
	 *
	 * @return requester site
	 */
	String getRequesterSite();

	/**
	 * Gets profitability study code
	 *
	 * @return profitability study code
	 */
	String getProfitabilityStudyCode();

	/**
	 * Gets profitability study create at
	 *
	 * @return profitability study create at
	 */
	Date getProfitabilityStudyCreateAt();

	/**
	 * Gets total car count
	 *
	 * @return total car count
	 */
	Integer getTotalCarCount();

	/**
	 * Gets requested total car count
	 *
	 * @return requested total car count
	 */
	Integer getRequestedTotalCarCount();

	/**
	 * Gets ice car count
	 *
	 * @return ice car count
	 */
	Integer getIceCarCount();

	/**
	 * Gets bev percentage
	 *
	 * @return bev percentage
	 */
	BigDecimal getBevPercentage();

	/**
	 * Gets bev car count
	 *
	 * @return bev car count
	 */
	Integer getBevCarCount();

	/**
	 * Gets phev percentage
	 *
	 * @return phev percentage
	 */
	BigDecimal getPhevPercentage();

	/**
	 * Gets phev car count
	 *
	 * @return phev car count
	 */
	Integer getPhevCarCount();

	/**
	 * Gets gross profit per car
	 *
	 * @return gross profit per car
	 */
	BigDecimal getGrossProfitPerCar();

	/**
	 * Gets gross profit gap
	 *
	 * @return gross profit gap
	 */
	BigDecimal getGrossProfitGap();

	/**
	 * Gets profit ratio
	 *
	 * @return profit ratio
	 */
	BigDecimal getProfitRatio();

	/**
	 * Gets co 2 ice
	 *
	 * @return co 2 ice
	 */
	BigDecimal getCo2Ice();

	/**
	 * Gets exchange rate
	 *
	 * @return exchange rate
	 */
	BigDecimal getExchangeRate();

	/**
	 * Gets market type
	 *
	 * @return market type
	 */
	BCnFinancialApprovalMarketType getMarketType();

	/**
	 * Gets sales type
	 *
	 * @return sales type
	 */
	BCnFinancialApprovalSalesType getSalesType();

	/**
	 * Gets customer name
	 *
	 * @return customer name
	 */
	String getCustomerName();

	/**
	 * Gets customer code
	 *
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * Gets customer national ident
	 *
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer category name
	 *
	 * @return customer category name
	 */
	String getFinancialApprovalCustomerCategoryName();

	/**
	 * Gets financial approval type name
	 *
	 * @return financial approval type name
	 */
	String getFinancialApprovalTypeName();

	/**
	 * Gets financial approval authorization rule names
	 *
	 * @return financial approval authorization rule names
	 */
	String getFinancialApprovalAuthorizationRuleNames();

	/**
	 * Gets customer utilization type
	 *
	 * @return customer utilization type
	 */
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * Gets financing type
	 *
	 * @return financing type
	 */
	BCnProtocolFinancingType getFinancingType();

	/**
	 * Gets additional f 2 m margin
	 *
	 * @return additional f 2 m margin
	 */
	BigDecimal getAdditionalF2mMargin();

	/**
	 * Gets buy back type
	 *
	 * @return buy back type
	 */
	BCnFinancialApprovalBuybackType getBuybackType();

	/**
	 * Gets maximal mileage
	 *
	 * @return maximal mileage
	 */
	Integer getMaximalMileage();

	/**
	 * Gets minimal retention
	 *
	 * @return minimal retention
	 */
	Integer getMinimalRetention();

	/**
	 * Gets scheduled delivery since
	 *
	 * @return scheduled delivery since
	 */
	Date getScheduledDeliverySince();

	/**
	 * Gets scheduled delivery until
	 *
	 * @return scheduled delivery until
	 */
	Date getScheduledDeliveryUntil();

	/**
	 * Gets envisaged return since
	 *
	 * @return envisaged return since
	 */
	Date getEnvisagedReturnSince();

	/**
	 * Gets envisaged return until
	 *
	 * @return envisaged return until
	 */
	Date getEnvisagedReturnUntil();

	/**
	 * Gets average monthly holding cost
	 *
	 * @return average monthly holding cost
	 */
	BigDecimal getAverageMonthlyHoldingCost();

	/**
	 * Gets is late payment penalty
	 *
	 * @return is late payment penalty
	 */
	Boolean getIsLatePaymentPenalty();

	/**
	 * Gets is payment terms
	 *
	 * @return is payment terms
	 */
	Boolean getIsPaymentTerms();

	/**
	 * Gets payment terms in days
	 *
	 * @return payment terms in days
	 */
	Integer getPaymentTermLeadTimeInDays();

	/**
	 * Gets price guarantee in months
	 *
	 * @return price guarantee in months
	 */
	Integer getPriceGuaranteeInMonths();

	/**
	 * Gets discount guarantee in months
	 *
	 * @return discount guarantee in months
	 */
	Integer getDiscountGuaranteeInMonths();

	/**
	 * Gets is forced central validation
	 *
	 * @return is forced central validation
	 */
	Boolean getIsForcedInternationalValidation();

	/**
	 * Gets is central validation
	 *
	 * @return is central validation
	 */
	Boolean getIsInternationalValidation();

	/**
	 * Gets is international corporate account
	 *
	 * @return is international corporate account
	 */
	Boolean getIsInternationalCorporateAccount();

	/**
	 * Gets is international ltr account
	 *
	 * @return is international ltr account
	 */
	Boolean getIsInternationalLtrAccount();

	/**
	 * Gets is delivered from inventory
	 *
	 * @return is delivered from inventory
	 */
	Boolean getIsDeliveredFromInventory();

	/**
	 * Gets is decrease of cars
	 *
	 * @return is decrease of cars
	 */
	Boolean getIsDecreaseOfCars();

	/**
	 * Gets total customer inventory
	 *
	 * @return total customer inventory
	 */
	Integer getTotalCustomerInventory();

	/**
	 * Gets brand share ratio
	 *
	 * @return brand share ratio
	 */
	BigDecimal getBrandShareRatio();

	/**
	 * Gets comments
	 *
	 * @return comments
	 */
	String getComments();

	/**
	 * Gets currency symbol
	 *
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * Gets distance unit type
	 *
	 * @return distance unit type
	 */
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * Gets zip and city
	 *
	 * @return zip and city
	 */
	String getZipAndCity();

	/**
	 * Gets proposed segment name list
	 *
	 * @return proposed segment name list
	 */
	List<String> getFinancialApprovalCarSegmentNameList();

	/**
	 * Gets financial approval report authorization item list
	 *
	 * @return financial approval report authorization item list
	 */
	List<BCiFinancialApprovalReportAuthorizationItemOTO> getFinancialApprovalReportAuthorizationItemList();

}
