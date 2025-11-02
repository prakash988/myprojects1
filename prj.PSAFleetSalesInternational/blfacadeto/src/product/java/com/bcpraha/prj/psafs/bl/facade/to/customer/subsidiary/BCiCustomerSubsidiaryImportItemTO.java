package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryImportItemTO}
 * </p>
 * <p>
 * Description: Customer subsidiary import item TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 11:42
 */
@BlTO
public interface BCiCustomerSubsidiaryImportItemTO extends BCiInputDataObject, BCiOutputDataObject {

	/**
	 * Gets customer national ident.
	 *
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer vat ident
	 */
	String getCustomerVatIdent();

	/**
	 * Gets customer legal name.
	 *
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * Gets street.
	 *
	 * @return the street
	 */
	String getStreet();

	/**
	 * Gets street number.
	 *
	 * @return the street number
	 */
	String getStreetNumber();

	/**
	 * Gets customer address 1.
	 *
	 * @return the customer address 1
	 */
	String getCustomerAddress1();

	/**
	 * Gets city.
	 *
	 * @return the city
	 */
	String getCity();

	/**
	 * Gets zip.
	 *
	 * @return the zip
	 */
	String getZip();

	/**
	 * Gets phone.
	 *
	 * @return the phone
	 */
	String getPhone();

	/**
	 * Gets www.
	 *
	 * @return the www
	 */
	String getWww();

	/**
	 * Gets contact person first name.
	 *
	 * @return the contact person first name
	 */
	String getContactPersonFirstName();

	/**
	 * Gets contact person last name.
	 *
	 * @return the contact person last name
	 */
	String getContactPersonLastName();

	/**
	 * Gets contact person phone.
	 *
	 * @return the contact person phone
	 */
	String getContactPersonPhone();

	/**
	 * Gets contact person email.
	 *
	 * @return the contact person email
	 */
	String getContactPersonEmail();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid since value.
	 *
	 * @return the valid since value
	 */
	String getValidSinceValue();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * Gets valid until value.
	 *
	 * @return the valid until value
	 */
	String getValidUntilValue();

	/**
	 * Gets customer subsidiary import error.
	 *
	 * @return customer subsidiary import error
	 */
	BCiCustomerSubsidiaryImportErrorTO getCustomerSubsidiaryImportError();

}
