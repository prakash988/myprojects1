package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiExternalC1stCustomerDataOTO}
 * </p>
 * <p>
 * Description: External c1st customer data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2022 11:10
 */
public interface BCiExternalC1stCustomerDataOTO extends BCiOutputDataObject {

	/**
	 * Gets external customer ident.
	 *
	 * @return the external customer ident
	 */
	String getExternalCustomerIdent();

	/**
	 * @return market code
	 */
	String getMarketCode();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the customer national ident
	 */
	String getCustomerVatIdent();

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
	 * Gets www.
	 *
	 * @return the www
	 */
	String getWww();

	/**
	 * Gets email.
	 *
	 * @return the email
	 */
	String getEmail();

	/**
	 * Gets phone.
	 *
	 * @return the phone
	 */
	String getPhone();

	/**
	 * Gets fax.
	 *
	 * @return the fax
	 */
	String getFax();

	/**
	 * Gets street and number.
	 *
	 * @return the street and number
	 */
	String getStreetAndNumber();

	/**
	 * Gets city.
	 *
	 * @return the city
	 */
	String getCity();

	/**
	 * Gets zip code.
	 *
	 * @return the zip code
	 */
	String getZip();

	/**
	 * Gets province.
	 *
	 * @return the province
	 */
	String getProvince();

	/**
	 * Gets country iso 2 code.
	 *
	 * @return the country iso 2 code
	 */
	String getCountryIso2Code();

	/**
	 * Gets customer person list.
	 *
	 * @return customer person list
	 */
	List<BCiExternalC1stCustomerPersonDataOTO> getCustomerPersonList();

}
