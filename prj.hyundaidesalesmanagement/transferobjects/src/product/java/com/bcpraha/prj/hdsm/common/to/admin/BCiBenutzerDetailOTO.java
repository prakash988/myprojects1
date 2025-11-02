package com.bcpraha.prj.hdsm.common.to.admin;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;
import com.bcpraha.prj.hdsm.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBenutzerDetailOTO}
 * </p>
 * <p>
 * Description: User detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 14.01.2019 13:39
 */
@PlTO
public interface BCiBenutzerDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.USER_ID_NULLABLE)
	Long getIdBenutzer();

	/**
	 * Gets identifier of the SSO user (SSO_GUID)
	 *
	 * @return identifier of the user
	 */
	@Nullable(value = true)
	String getSsoBenutzerIdent();

	/**
	 * Gets user name of the user
	 *
	 * @return user name of the user
	 */
	@Nullable(value = true)
	String getSsoBenutzerName();

	/**
	 * Gets SSO account created date
	 *
	 * @return date of user account creation from the SSO service
	 */
	Date getSsoBenutzerErstellungDatum();

	/**
	 * Gets last changed date
	 *
	 * @return date of last changed of user account from the SSO service
	 */
	Date getSsoBenutzerAenderungDatum();

	/**
	 * Gets haendler number
	 *
	 * @return haendler number
	 */
	@Nullable(value = true)
	String getHaendlerNummer();

	/**
	 * Dealer type name
	 *
	 * @return haendler type name
	 */
	@Nullable(value = true)
	String getHaendlerArt();

	/**
	 * Gets information if haendler is active
	 *
	 * @return if <b>true</b> then user is active else inactive
	 */
	@Nullable(value = true)
	Boolean getIstHaendlerAktiv();

	/**
	 * Gets job description
	 *
	 * @return job description
	 */
	@Nullable(value = true)
	String getFunktionBezeichnung();

	/**
	 * Gets job name
	 *
	 * @return job name
	 */
	@Nullable(value = true)
	Integer getFunktionCode();

	/**
	 * Gets haendler name
	 *
	 * @return haendler name
	 */
	@Nullable(value = true)
	String getHaendlerName();

	/**
	 * Gets haendler city
	 *
	 * @return haendler city
	 */
	@Nullable(value = true)
	String getHaendlerOrt();

	/**
	 * Gets main haendler number
	 *
	 * @return main haendler number
	 */
	@Nullable(value = true)
	String getHauptHaendlerNummer();

	/**
	 * Gets main haendler number
	 *
	 * @return main haendler number
	 */
	@Nullable(value = true)
	String getHauptHaendlerName();

	/**
	 * Gets first name
	 *
	 * @return user's first name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	String getVorname();

	/**
	 * Gets last name
	 *
	 * @return user's last name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	String getNachname();

	/**
	 * Gets email
	 *
	 * @return user's email
	 */
	@Nullable(value = true)
	String getEmail();

	/**
	 * Gets phone number
	 *
	 * @return phone number from SSO web service
	 */
	@Nullable(value = true)
	String getPhone();

	/**
	 * Gets list of SSo roles
	 *
	 * @return list of SSO roles
	 */
	@Nullable(value = true)
	String getSsoBenutzerRolle();

	/**
	 * Gets user roles
	 *
	 * @return list of user roles
	 */
	@Valid
	@Nullable(value = true)
	List<BCiKeyValueOTO<String, String>> getBenutzerRolleList();

	/**
	 * Gets list of regions
	 *
	 * @return List of regions defined for users with role "RGK" - delimited by semicolon
	 */
	@Valid
	@Nullable(value = true)
	List<BCiRegionOTO> getBenutzerRegionList();

	/**
	 * Gets list of districts
	 *
	 * @return List of districts defined for users with role "DL" - delimited by semicolon
	 */
	@Valid
	@Nullable(value = true)
	List<BCiDistriktOTO> getBenutzerDistriktList();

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
	String getChangedByUserName();

	/**
	 * Gets last login
	 *
	 * @return last login date
	 */
	Date getLetzterLogin();

	/* Action permissions */

	/**
	 * Indicates whether user can be modified or not
	 *
	 * @return permission level for the user modification
	 */
	BCnPermissionLevel getBenutzerModificationPermissionLevel();

}
