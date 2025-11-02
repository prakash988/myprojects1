package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiC1stCustomerUpdateRequestITO}
 * </p>
 * <p>
 * Description: C1st Customer Update Request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2022 11:08
 */
public interface BCiC1stCustomerUpdateRequestITO extends BCiC1stCommonUpdateRequestITO, BCiInputDataObject {

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer brand rrdi codes.
	 *
	 * @return the customer brand rrdi codes
	 */
	Map<BCnMandant, String> getCustomerBrandRrdiCodes();

	/**
	 * Gets market code.
	 *
	 * @return the market code
	 */
	String getMarketCode();

	/**
	 * Gets customer legal name.
	 *
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * Gets customer commercial name.
	 *
	 * @return the customer commercial name
	 */
	String getCustomerCommercialName();

	/**
	 * Gets c 1 st customer code.
	 *
	 * @return the c 1 st customer code
	 */
	String getC1stCustomerCode();

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * Is leaser boolean.
	 *
	 * @return the boolean
	 */
	boolean isLeaser();

	/**
	 * Gets customer leaser type.
	 *
	 * @return the customer leaser type
	 */
	BCnCustomerLeaserType getCustomerLeaserType();

	/**
	 * Gets customer care type.
	 *
	 * @return the customer care type
	 */
	BCnCustomerCareType getCustomerCareType();

	/**
	 * Gets master customer code.
	 *
	 * @return the master customer code
	 */
	String getMasterCustomerCode();

	/**
	 * Gets slave customer code list.
	 *
	 * @return the slave customer code list
	 */
	List<String> getSlaveCustomerCodeList();

	/**
	 * Gets customer relation type.
	 *
	 * @return the customer relation type
	 */
	BCnCustomerRelationType getCustomerRelationType();

	/**
	 * Gets customer business type.
	 *
	 * @return the customer business type
	 */
	String getCustomerBusinessType();

	/**
	 * Gets national turnover.
	 *
	 * @return the national turnover
	 */
	BigDecimal getNationalTurnover();

	/**
	 * Gets customer portfolio data.
	 *
	 * @return the customer portfolio data
	 */
	String getCustomerPortfolioData();

	/**
	 * Gets brand last protocol remaining days.
	 *
	 * @return the brand last protocol remaining days
	 */
	Map<BCnMandant, Integer> getBrandLastProtocolRemainingDays();

	/**
	 * Gets customer portfolio name.
	 *
	 * @return the customer portfolio name
	 */
	String getCustomerPortfolioName();

}
