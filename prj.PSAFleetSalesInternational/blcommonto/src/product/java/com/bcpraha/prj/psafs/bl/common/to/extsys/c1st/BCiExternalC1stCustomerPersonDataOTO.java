package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiExternalC1stCustomerPersonDataOTO}
 * </p>
 * <p>
 * Description: External c1st customer person data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2022 11:13
 */
public interface BCiExternalC1stCustomerPersonDataOTO extends BCiOutputDataObject {

	/**
	 * Gets external person ident.
	 *
	 * @return the external person ident
	 */
	String getExternalPersonIdent();

	/**
	 * Gets salutation.
	 *
	 * @return the salutation
	 */
	String getSalutation();

	/**
	 * Gets title.
	 *
	 * @return the title
	 */
	String getTitle();

	/**
	 * Gets first name.
	 *
	 * @return the first name
	 */
	String getFirstName();

	/**
	 * Gets last name.
	 *
	 * @return the last name
	 */
	String getLastName();

	/**
	 * Gets street name.
	 *
	 * @return the street name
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
	 * Gets country.
	 *
	 * @return the country
	 */
	String getCountryIso2Code();

	/**
	 * @return the business phone
	 */
	String getBusinessPhone();

	/**
	 * @return the private phone
	 */
	String getPrivatePhone();

	/**
	 * @return the mobile
	 */
	String getMobile();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return job name
	 */
	String getJobName();

	/**
	 * @return the active
	 */
	boolean isActive();

	/**
	 * @return is main
	 */
	boolean isMain();

}
