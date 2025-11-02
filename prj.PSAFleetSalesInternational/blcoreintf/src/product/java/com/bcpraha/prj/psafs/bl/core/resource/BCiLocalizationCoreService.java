package com.bcpraha.prj.psafs.bl.core.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiLocalizationCoreService}
 * </p>
 * <p>
 * Description: Localization core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 15:39
 */
public interface BCiLocalizationCoreService {

	/**
	 * @param aSessionUser session user
	 * @param aContextEntityId context entity id
	 * @return resource key
	 */
	BCcDataId createResourceKey(BCiSessionUser aSessionUser, BCcDataId aContextEntityId);

	/**
	 * Clears cached localized value
	 *
	 * @param aResourceKeyId resource key id
	 * @param aLocaleId locale id
	 */
	void clearDatabaseLocalizationCache(BCcDataId aResourceKeyId, BCcDataId aLocaleId);

	/**
	 * clear database localization cache
	 */
	void clearDatabaseLocalizationCache();

}
