package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiC1stCustomerPerson}
 * </p>
 * <p>
 * Description: c1st customer person
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:57
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiC1stCustomerPerson {

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "Account-ID_id", ord = 1)
	String getCustomerCode();

	/**
	 * Gets salutation name.
	 *
	 * @return the salutation name
	 */
	@CSVColumnMapping(names = "salutation_code", ord = 2)
	String getSalutationName();

	/**
	 * Gets first name.
	 *
	 * @return the first name
	 */
	@CSVColumnMapping(names = "first_name", ord = 3)
	String getFirstName();

	/**
	 * Gets last name.
	 *
	 * @return the last name
	 */
	@CSVColumnMapping(names = "last_name", ord = 4)
	String getLastName();

	/**
	 * Gets position.
	 *
	 * @return the position
	 */
	@CSVColumnMapping(names = "position", ord = 5)
	String getJobName();

	/**
	 * Gets mobile.
	 *
	 * @return the mobile
	 */
	@CSVColumnMapping(names = "cell_phone", ord = 6)
	String getMobile();

	/**
	 * Gets email.
	 *
	 * @return the email
	 */
	@CSVColumnMapping(names = "email", ord = 7)
	String getEmail();

	/**
	 * Gets business phone.
	 *
	 * @return the business phone
	 */
	@CSVColumnMapping(names = "business_phone", ord = 8)
	String getBusinessPhone();

	/**
	 * Gets fax.
	 *
	 * @return the fax
	 */
	@CSVColumnMapping(names = "fax", ord = 9)
	String getFax();

	/**
	 * Gets street.
	 *
	 * @return the street
	 */
	@CSVColumnMapping(names = "street", ord = 10)
	String getStreet();

	/**
	 * Gets street number.
	 *
	 * @return the street number
	 */
	@CSVColumnMapping(names = "street_number", ord = 11)
	String getStreetNumber();

	/**
	 * Gets city.
	 *
	 * @return the city
	 */
	@CSVColumnMapping(names = "city", ord = 12)
	String getCity();

	/**
	 * Gets zip.
	 *
	 * @return the zip
	 */
	@CSVColumnMapping(names = "zip", ord = 13)
	String getZip();

	/**
	 * Gets country name.
	 *
	 * @return the country name
	 */
	@CSVColumnMapping(names = "country", ord = 14)
	String getCountryName();

	/**
	 * Gets is main.
	 *
	 * @return the is main
	 */
	@CSVColumnMapping(names = "is main", ord = 15)
	Boolean getIsMain();

	/**
	 * Gets changed date.
	 *
	 * @return the changed date
	 */
	@CSVColumnMapping(names = "last Update", ord = 16, metadata = "dd.MM.yyyy")
	Date getChangeDate();

	/**
	 * Gets assistant phone.
	 *
	 * @return the assistant phone
	 */
	@CSVColumnMapping(names = "Phone of Assistent", ord = 17)
	String getSecretaryCustomerPersonBusinessPhone();
}
