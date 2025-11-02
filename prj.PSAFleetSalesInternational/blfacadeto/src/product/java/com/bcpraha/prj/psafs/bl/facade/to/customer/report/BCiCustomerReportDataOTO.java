package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import java.util.List;

import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportDataOTO;

/**
 * <p>
 * Title: {@link BCiCustomerReportDataOTO}
 * </p>
 * <p>
 * Description: The customer report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.05.2021 9:47
 */
public interface BCiCustomerReportDataOTO extends BCiCommonLocalizedReportDataOTO {

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the street number
	 */
	String getStreetNumber();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the country
	 */
	String getCountry();

	/**
	 * @return customer address 1
	 */
	String getCustomerAddress1();

	/**
	 * @return customer address 2
	 */
	String getCustomerAddress2();

	/**
	 * @return the phone
	 */
	String getPhone();

	/**
	 * @return the www
	 */
	String getWww();

	/**
	 * @return the current date
	 */
	String getCurrentDate();

	/**
	 * @return a salutation for the main customer person
	 */
	String getMainCustomerPersonSalutation();

	/**
	 * @return a first name for the main customer person
	 */
	String getMainCustomerPersonFirstName();

	/**
	 * @return a last name for the main customer person
	 */
	String getMainCustomerPersonLastName();

	/**
	 * @return a email for the main customer person
	 */
	String getMainCustomerPersonEmail();

	/**
	 * @return a phone for the main customer person
	 */
	String getMainCustomerPersonPhone();

	/**
	 * @return a fax for the main customer person
	 */
	String getMainCustomerPersonFax();

	/**
	 * @return a job name for the main customer person
	 */
	String getMainCustomerPersonJobName();

	/**
	 * @return a name for the owner user
	 */
	String getOwnerUserName();

	/**
	 * @return a phone for the owner user
	 */
	String getOwnerUserPhone();

	/**
	 * @return a email for the owner user
	 */
	String getOwnerUserEmail();

	/**
	 * @return contains subsidiaries
	 */
	Boolean getContainsCustomerSubsidiaries();

	/**
	 * @return contains protocols
	 */
	Boolean getContainsProtocols();

	/**
	 * @return contains any benefit
	 */
	Boolean getContainsBenefit();

	/**
	 * @return contains bonuses
	 */
	Boolean getContainsBonuses();

	/**
	 * @return the formatted protocol filter valid since date
	 */
	String getProtocolFilterValidSinceValue();

	/**
	 * @return the formatted protocol filter valid until date
	 */
	String getProtocolFilterValidUntilValue();

	/**
	 * @return is validity period filter used for car models
	 */
	Boolean getIsValidityPeriodFilterUsedForCarModels();

	/**
	 * @return customer person list
	 */
	List<BCiCustomerPersonReportItemOTO> getCustomerPersonList();

	/**
	 * @return customer dvla code list
	 */
	List<String> getCustomerDvlaCodeList();

	/**
	 * @return customer protocol list
	 */
	List<BCiCustomerProtocolReportItemOTO> getCustomerProtocolList();
}
