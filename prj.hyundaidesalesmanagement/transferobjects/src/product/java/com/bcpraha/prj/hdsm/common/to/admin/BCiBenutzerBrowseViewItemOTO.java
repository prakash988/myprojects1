package com.bcpraha.prj.hdsm.common.to.admin;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBenutzerBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: User item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 14.01.2019 9:00
 */

@PlTO(idProperty = "idBenutzer")
@BlTO
public interface BCiBenutzerBrowseViewItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.USER_ID_NULLABLE)
	Long getIdBenutzer();

	/**
	 * Gets identifier of the SSO user
	 *
	 * @return identifier of the user
	 */
	String getSsoBenutzerIdent();

	/**
	 * Gets user name of the user
	 *
	 * @return user name of the user
	 */
	String getSsoBenutzerName();

	/**
	 * Gets SSO account created date
	 *
	 * @return date of user account creation from the SSO service
	 */

	Date getSsoErstellungDatum();

	/**
	 * Gets last changed date
	 *
	 * @return date of last changed of user account from the SSO service
	 */
	Date getSsoAenderungDatum();

	/**
	 * Gets haendler number
	 *
	 * @return haendler number
	 */
	String getHaendlerNummer();

	/**
	 * Dealer type name
	 *
	 * @return haendler type name
	 */
	String getHaendlerArtBezeichnung();

	/**
	 * Gets information if haendler is active
	 *
	 * @return if <b>true</b> then user is active else inactive
	 */
	Boolean getHaendlerAktiv();

	/**
	 * Gets haendler name
	 *
	 * @return haendler name
	 */
	String getHaendlerName();

	/**
	 * Gets haendler city
	 *
	 * @return haendler city
	 */
	String getHaendlerOrt();

	/**
	 * Gets main haendler number
	 *
	 * @return main haendler number
	 */
	String getHauptHaendlerNummer();

	/**
	 * Gets main haendler number
	 *
	 * @return main haendler number
	 */
	String getHauptHaendlerName();

	/**
	 * Gets job name
	 *
	 * @return job name of user from the SSO web service
	 */
	@Nullable(value = true)
	Integer getFunktionCode();

	/**
	 * Gets job description
	 *
	 * @return job description from the SSO web service
	 */
	@Nullable(value = true)
	String getFunktionBezeichnung();

	/**
	 * Gets first name
	 *
	 * @return user's first name
	 */
	String getNachname();

	/**
	 * Gets last name
	 *
	 * @return user's last name
	 */
	String getVorname();

	/**
	 * Gets email
	 *
	 * @return user's email
	 */
	String getEmail();

	/**
	 * Gets phone number
	 *
	 * @return phone number from SSO web service
	 */
	@Nullable(value = true)
	String getPhone();

	/**
	 * Gets user roles
	 *
	 * @return concatenation of the names of the roles assigned to the user in th SMS
	 */
	String getBenutzerRollen();

	/**
	 * Gets SSO user roles
	 *
	 * @return concatenation of the all roles from SSO web service
	 */
	String getSsoBenutzerRollen();

	/**
	 * Gets regions
	 *
	 * @return array of regions defined for users with role "RGK" - delimited by semicolon
	 */
	String getRegionList();

	/**
	 * Gets districts
	 *
	 * @return array of districts defined for users with role "DL" - delimited by semicolon
	 */
	String getDistriktList();

	/**
	 * Gets SMS user account creation date
	 *
	 * @return creation date of the user in the SMS user table
	 */
	Date getAngelegtAm();

	/**
	 * Gets last change date
	 *
	 * @return last change date of the user in the SMS user table
	 */
	Date getGeaendertAm();

	/**
	 * Gets changed by user
	 *
	 * @return the last person/user who modified the user in user table
	 */
	@Nullable(value = true)
	String getChangedByUserName();

	/**
	 * Gets last login
	 *
	 * @return last login date
	 */
	Date getLetzterLogin();
}
