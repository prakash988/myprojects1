package com.bcpraha.prj.hdsm.dal.dao.system;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcUserSystemMessageEO;

/**
 * <p>
 * Title: {@link BCiSystemDAO}
 * </p>
 * <p>
 * Description: System DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky, Stefan Felber
 * @version $Rev: 4630 $
 * @date 10.2.2013 14:47:03
 */
public interface BCiSystemDAO extends BCiCommonDAO {

	/**
	 * Gets system message
	 *
	 * @param aSystemMessageId Identifier of the system message
	 * @return system message
	 */
	BCcSystemMessageEO getSystemMessage(Long aSystemMessageId);

	/**
	 * Finds system message for the user
	 *
	 * @param aSystemMessageId Identifier of the system message
	 * @param aIdBenutzer Identifier of the user
	 * @return user system message or <code>null</code>
	 */
	BCcUserSystemMessageEO findUserSystemMessage(Long aSystemMessageId, Long aIdBenutzer);

	/**
	 * Gets the list of system messages
	 *
	 * @param aMandantId the identifier of mandant
	 * @param aActive the activity flag
	 * @return the list of system messages
	 */
	List<BCcSystemMessageEO> getSystemMessageList(Long aMandantId, Boolean aActive);

	/**
	 * Inserts user system message
	 *
	 * @param aBenutzerSystemMessageEO user system message
	 * @return inserted EO
	 */
	BCcUserSystemMessageEO insertUserSystemMessage(BCcUserSystemMessageEO aBenutzerSystemMessageEO);

	/**
	 * Deletes user system message
	 *
	 * @param aUserSystemMessageEO user system message
	 */
	void deleteUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO);

}
