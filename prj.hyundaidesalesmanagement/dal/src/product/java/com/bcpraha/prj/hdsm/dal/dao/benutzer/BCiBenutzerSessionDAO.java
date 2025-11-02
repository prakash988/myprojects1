package com.bcpraha.prj.hdsm.dal.dao.benutzer;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerSessionEO;

/**
 * <p>
 * Title: {@link BCiBenutzerSessionDAO}
 * </p>
 * <p>
 * Description: Benutzer session Data Access Object interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 15.05 14:50:59
 */
public interface BCiBenutzerSessionDAO extends BCiCommonDAO {

	/**
	 * Finds user session
	 *
	 * @param aBenutzerSessionId The identifier of the user session
	 * @return user session
	 */
	BCcBenutzerSessionEO findBenutzerSession(Long aBenutzerSessionId);

	/**
	 * Gets the user session
	 *
	 * @param aBenutzerSessionId The identifier of the user session
	 * @return the user session
	 */
	BCcBenutzerSessionEO getBenutzerSession(Long aBenutzerSessionId);

	/**
	 * Inserts user session
	 *
	 * @param aBenutzerSessionEO user session EO
	 * @return inserted EO
	 */
	BCcBenutzerSessionEO insertBenutzerSession(BCcBenutzerSessionEO aBenutzerSessionEO);

	/**
	 * Deletes user session
	 *
	 * @param aBenutzerSessionEO user session EO
	 */
	void deleteBenutzerSession(BCcBenutzerSessionEO aBenutzerSessionEO);

	/**
	 * Gets the list of user sessions of the given user
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @return the list of user sessions
	 */
	List<BCcBenutzerSessionEO> getBenutzerSessionList(Long aIdBenutzer);

	/**
	 * Gets the last user sessions of the given user
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @return the last user sessions
	 */
	BCcBenutzerSessionEO getLastBenutzerSession(Long aIdBenutzer);

}
