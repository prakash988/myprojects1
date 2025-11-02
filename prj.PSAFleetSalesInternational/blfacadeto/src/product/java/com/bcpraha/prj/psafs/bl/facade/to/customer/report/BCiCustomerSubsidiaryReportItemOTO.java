package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryReportItemOTO}
 * </p>
 * <p>
 * Description: customer subsidiary report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.03.2022 13:28
 */
public interface BCiCustomerSubsidiaryReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the legal name of customer
	 */
	String getCustomerLegalName();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the street number
	 */
	String getStreetNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the customer relation valid since
	 */
	String getCustomerRelationValidSince();
}
