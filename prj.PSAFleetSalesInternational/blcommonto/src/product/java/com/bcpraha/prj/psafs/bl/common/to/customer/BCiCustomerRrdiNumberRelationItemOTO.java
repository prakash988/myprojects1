package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>Title: {@link BCiCustomerRrdiNumberRelationItemOTO}</p>
 * <p>Description: Customer RRDI number item OTO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 22.10.2020 23:33:10
 */

@PlTO(idProperty = "customerRrdiNumberId")
@BlTO
public interface BCiCustomerRrdiNumberRelationItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customer RRDI number id
	 */
	BCcDataId getCustomerRrdiNumberId();

	/**
	 * @return the mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return the active
	 */
	boolean isActive();

	/**
	 * @return the rrdiNumber
	 */
	String getRrdiNumber();

	/**
	 * @return indicates whether the RRDI number is shared
	 */
	boolean isRrdiNumberShared();

	/**
	 * @return the commercialName
	 */
	String getCommercialName();

	/**
	 * @return the companyName
	 */
	String getCompanyName();

	/**
	 * @return the shortName
	 */
	String getShortName();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the location
	 */
	String getLocation();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the province
	 */
	String getProvince();

	/**
	 * @return the countryCode
	 */
	String getCountryCode();

	/**
	 * @return the countryName
	 */
	String getCountryName();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the phone
	 */
	String getPhone();

	/**
	 * @return the fax
	 */
	String getFax();

	/**
	 * @return the actorTypeCode
	 */
	String getActorTypeCode();

	/**
	 * @return the rrdiCreatedAt
	 */
	Date getRrdiCreatedAt();

	/**
	 * @return the rrdiTerminatedAt
	 */
	Date getRrdiTerminatedAt();

	/**
	 * @return the createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return the createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return the deactivatedByUserName
	 */
	String getDeactivatedByUserName();

	/**
	 * @return the deactivatedAt
	 */
	Date getDeactivatedAt();

	/**
	 * @return the newCarsActivities
	 */
	Boolean getNewCarsActivities();

	/**
	 * @return the newCarsActivitiesValidSince
	 */
	Date getNewCarsActivitiesValidSince();

	/**
	 * @return the newCarsActivitiesValidUntil
	 */
	Date getNewCarsActivitiesValidUntil();

	/**
	 * @return the newCarsActivitiesTerminatedAt
	 */
	Date getNewCarsActivitiesTerminatedAt();

	/**
	 * @return the languageCode
	 */
	String getLanguageCode();

	/**
	 * @return the contactPersonName
	 */
	String getContactPersonName();

	/**
	 * @return the fiscalCode
	 */
	String getFiscalCode();

	/**
	 * @return the sirenCode
	 */
	String getSirenCode();

	/**
	 * @return the taxCode
	 */
	String getTaxCode();

}
