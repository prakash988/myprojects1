package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.List;
import java.util.Map;

import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageEmailNotificationType;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEmailBenachrichtEO;

/**
 * <p>
 * Title: {@link BCiAnfrageEmailCore}
 * </p>
 * <p>
 * Description: Anfrage core interface methods
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author hp
 * @date 22-08-2023 12:35
 */
public interface BCiAnfrageEmailCore {


	/**
	 * Save Kulanz email notification in the database
	 *
	 * @param aEmailEntity email entity to be persisted
	 */
	void saveKulanzEmailEntity(final BCcKulanzEmailBenachrichtEO aEmailEntity);

	/**
	 * @param aEmail email of the user
	 * @return map of notifications to the given notification type
	 */
	Map<BCnAnfrageEmailNotificationType, List<BCcKulanzEmailBenachrichtEO>> getKulanzEmailBenachrichtigungList(final String aEmail);

	/**
	 * @param aKulanzEntity Kulanz entity
	 * @return map with parameters to be replaced in message subject and body parts (key->value)
	 */
	Map<String, Object> initializeParamMap(final BCcKulanzEO aKulanzEntity);

	/**
	 * Remove all {@link BCcKulanzEmailBenachrichtEO} that correspond with the given parameter
	 *
	 * @param aEmail email address for which the notifications should be removed
	 */
	void deleteKulanzEmailNotification(final String aEmail);
}
