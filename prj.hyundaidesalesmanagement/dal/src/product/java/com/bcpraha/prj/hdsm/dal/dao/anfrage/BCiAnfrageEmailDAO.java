package com.bcpraha.prj.hdsm.dal.dao.anfrage;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiAbstractCommonCriteriaDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEmailBenachrichtEO;

/**
 * <p>
 * Title: {@link BCiAnfrageEmailDAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author hp
 * @date 22-08-2023 12:55
 */
public interface BCiAnfrageEmailDAO extends BCiAbstractCommonCriteriaDAO {
	/**
	 * Save Kulanz email notification in the database
	 *
	 * @param aEmailEntity email entity to be persisted
	 */
	void insertKulanzEmailEntity(BCcKulanzEmailBenachrichtEO aEmailEntity);

	/**
	 * Remove all {@link BCcKulanzEmailBenachrichtEO} that correspond with the given parameters
	 *
	 * @param aEmail user email
	 * @param aKulanz Kulanz entity
	 */
	void deleteOldKulanzEmailEntity(String aEmail, BCcKulanzEO aKulanz);

	/**
	 * @param aEmail email of the user
	 * @return list of notifications to be sent
	 */
	List<BCcKulanzEmailBenachrichtEO> getKulanzEmailBenachrichtigungList(String aEmail);

	/**
	 * Remove all {@link BCcKulanzEmailBenachrichtEO} that correspond with the given parameter
	 *
	 * @param aEmail email address for which the notifications should be removed
	 */
	void deleteKulanzEmailNotification(String aEmail);
}
