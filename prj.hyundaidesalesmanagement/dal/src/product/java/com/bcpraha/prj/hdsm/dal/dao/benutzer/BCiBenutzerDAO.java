package com.bcpraha.prj.hdsm.dal.dao.benutzer;
import java.util.List;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnSsoBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerSsoRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoRolleEO;

/**
 * <p>
 * Title: {@link BCiBenutzerDAO}
 * </p>
 * <p>
 * Description: Benutzer Data Access Object interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 15.05 13:57:47
 */
public interface BCiBenutzerDAO extends BCiCommonDAO {

	/**
	 * Gets user according to the user identifier
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @return User
	 */
	BCcBenutzerEO getBenutzer(Long aIdBenutzer);

	/**
	 * Finds an user according to the login name
	 *
	 * @param aLoginName Login name
	 * @param aCaseInsensitive Search mode
	 * @return Found user or <code>null</code>
	 */
	BCcBenutzerEO findBenutzer(String aLoginName, boolean aCaseInsensitive);

	/**
	 * Insert a Benutzer
	 *
	 * @param aBCcBenutzerEO Benutzer EO
	 * @return Benutzer EO
	 */
	BCcBenutzerEO insertBenutzer(BCcBenutzerEO aBCcBenutzerEO);

	/**
	 * Get list of currently filtered user and total count of available users.
	 *
	 * @param aDataFilter data filter
	 * @return user data list
	 */
	List<BCiBenutzerBrowseViewItemOTO> getBenutzerItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of currently filtered count users.
	 *
	 * @param aDataFilter data filter
	 * @return user data list
	 */
	Long getBenutzerItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets user role definition
	 *
	 * @param aBenutzerRolle User role
	 * @return user role definition
	 */
	BCcRolleEO getBenutzerRolleDefinition(BCnBenutzerRolle aBenutzerRolle);

	/**
	 * Gets list of user role definitions
	 *
	 * @return user role definition
	 */
	List<BCcRolleEO> getBenutzerRolleDefinition();

	/**
	 * @param aBenutzerRoleCodes list of user role codes
	 * @return list of items for the combo (e.g. Empfaenger-Liste)
	 */
	List<BCiCommonLongAndStringOTO> getBenutzerRolleList4Combo(BCnBenutzerRolle[] aBenutzerRoleCodes);

	/**
	 * Get Benutzer rolle by Benutzer rolle enum
	 *
	 * @param aBenutzerRolle Benutzer rolle enum
	 * @return Benutzer rolle
	 */
	BCcRolleEO getBenutzerRolle(BCnBenutzerRolle aBenutzerRolle);

	/**
	 * Gets user role for user by specific Mandant
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @param aMandantId Identifier of the Mandant
	 * @return user role
	 */
	BCcBenutzerRolleEO findBenutzerRolle(Long aIdBenutzer, Long aMandantId);

	/**
	 * Inserts user role
	 *
	 * @param aBenutzerRolle user role EO
	 * @return inserted EO
	 */
	BCcBenutzerRolleEO insertBenutzerRolle(BCcBenutzerRolleEO aBenutzerRolle);

	/**
	 * Deletes user role EO
	 *
	 * @param aUserRoleEO user role EO
	 */
	void deleteBenutzerRolle(BCcBenutzerRolleEO aUserRoleEO);

	/////////////////////////////////////////////////////////////////////////////
	// SSO Benutzer
	/////////////////////////////////////////////////////////////////////////////

	/**
	 * Get SSO Benutzer by ID
	 *
	 * @param aSsoBenutzerId SSO Benutzer ID
	 * @return SSO Benutzer
	 */
	BCcSsoBenutzerEO getSsoBenutzer(Long aSsoBenutzerId);

	/**
	 * Find Benutzer by his username (GUID-HAENDLERNUMMER)
	 *
	 * @param aSsoBenutzerUniqueId username (GUID-HAENDLERNUMMER)
	 * @return SSO Benutzer EO
	 */
	BCcSsoBenutzerEO findSsoBenutzer(String aSsoBenutzerUniqueId);

	/**
	 * Get external user for user id
	 *
	 * @param aIdBenutzer User ID
	 * @return external user
	 */
	BCcSsoBenutzerEO getExternalSsoBenutzerForBenutzer(Long aIdBenutzer);

	/**
	 * Insert SSO Benutzer
	 *
	 * @param aSsoBenutzerEO SSO Benutzer EO
	 * @return SSO Benutzer EO
	 */
	BCcSsoBenutzerEO insertSsoBenutzer(BCcSsoBenutzerEO aSsoBenutzerEO);

	/**
	 * Get SSO Benutzer rolle by SSO rolle
	 *
	 * @param aSsoRolleEO SSO rolle
	 * @param aSsoBenutzer SSO Benutzer
	 * @return SSO Benutzer rolle
	 */
	BCcSsoBenutzerSsoRolleEO getSsoBenutzerRolle(BCcSsoRolleEO aSsoRolleEO, BCcSsoBenutzerEO aSsoBenutzer);

	/**
	 * Insert SSO Benutzer rolle
	 *
	 * @param aSsoBenutzerRolleEO SSO Benutzer rolle
	 * @return SSO Benutzer rolle
	 */
	BCcSsoBenutzerSsoRolleEO insertSsoBenutzerRolle(BCcSsoBenutzerSsoRolleEO aSsoBenutzerRolleEO);

	/**
	 * Delete SSO Benutzer rolle
	 *
	 * @param aSsoBenutzerRolle SSO Benutzer rolle to be deleted
	 */
	void deleteSsoBenutzerRolle(BCcSsoBenutzerSsoRolleEO aSsoBenutzerRolle);

	/**
	 * Gets SSO rolle by SSO Benutzer rolle enum
	 *
	 * @param aSsoBenutzerRolle SSO Benutzer rolle enum
	 * @return SSO Benutzer rolle EO
	 */
	BCcSsoRolleEO getSsoRolle(BCnSsoBenutzerRolle aSsoBenutzerRolle);

	/**
	 * Get SSO rolle by SSO Benutzer ID rolle
	 *
	 * @param aSsoBenutzerIdRolle SSO Benutzer ID rolle
	 * @return SSO Benutzer rolle EO
	 */
	BCcSsoRolleEO getSsoRolle(Long aSsoBenutzerIdRolle);

	/**
	 * Gets SSO rollen for Benutzer
	 *
	 * @param aSsoBenutzerId SSO Benutzer id
	 * @return List of {@link BCcSsoBenutzerEO}
	 */
	List<BCcSsoRolleEO> getSsoRollenForSsoBenutzer(Long aSsoBenutzerId);

	/**
	 * Insert SSO rolle
	 *
	 * @param aSsoRolleEO SSO rolle
	 * @return SSO rolle
	 */
	BCcSsoRolleEO insertSsoRolle(BCcSsoRolleEO aSsoRolleEO);

	/**
	 * @param aIdRegion id region
	 * @return list of emails for regionalleitner
	 */
	List<String> getRegionalleiterEmailList(Long aIdRegion);

	/**
	 * @param aIdDistrikt id distrikt
	 * @return list of emails for distriktleiter
	 */
	List<String> getDistriktleiterEmailList(Long aIdDistrikt);

	/**
	 * @return list of workflow user groups (at the moment used for filter in browse Antrag view).
	 */
	List<BCiCommonLongAndStringOTO> getListOfWorkflowBenutzerGrpIdAndName();

	/**
	 * @return list of items for the combo (e.g. Empfaenger-Liste)
	 */
	List<BCiCommonLongAndStringOTO> getBenutzerGrpList4Combo(List<BCnBenutzerRolle> aBenutzerRolleList);

	/**
	 * @param aIdBenutzerGrp the unique identifier of the user group
	 * @return entity object with user group
	 */
	BCcRolleEO getBenutzerGrp(final Long aIdBenutzerGrp);

	/**
	 * @param aRolle role  (e.g. {@link BCnBenutzerRolle} )
	 * @return entity object with user group
	 */
	BCcRolleEO getBenutzerGrp(BCnBenutzerRolle aRolle);
}
