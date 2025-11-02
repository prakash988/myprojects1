package com.bcpraha.prj.psafs.bl.core.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceBundleEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;

/**
 * <p>
 * Title: {@link BCcLocalizationCoreService}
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
 * @date 30.05.2023 15:41
 */
@Service
public class BCcLocalizationCoreService extends BCcCommonCoreService implements BCiLocalizationCoreService {

	@Autowired
	private BCcDatabaseLocalizationCache databaseLocalizationCache;

	@Override
	public BCcDataId createResourceKey(BCiSessionUser aSessionUser, BCcDataId aContextEntityId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcResourceBundleEO resourceBundleEO = resourceDAO.getDynamicDataResourceBundle();

		BCcResourceKeyEO resourceKeyEO = new BCcResourceKeyEO();
		resourceKeyEO.setResourceKeyCode(aContextEntityId.toString());
		resourceKeyEO.setResourceKeyName(aContextEntityId.toString());
		resourceKeyEO.setResourceBundle(resourceBundleEO);

		resourceDAO.insertResourceKey(resourceKeyEO);

		return resourceKeyEO.getResourceKeyId();
	}

	@Override
	public void clearDatabaseLocalizationCache(BCcDataId aResourceKeyId, BCcDataId aLocaleId) {

//		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
//		BCcLocaleEO localeEO = systemDAO.getLocale(aLocaleId, LockMode.NONE);
//
//	databaseLocalizationCache.evictCacheLocalizedValue(aResourceKeyId, BCsCommonDaoUtils.resolveLocale(localeEO));
		databaseLocalizationCache.evictCache();
	}

	@Override
	public void clearDatabaseLocalizationCache() {
		databaseLocalizationCache.evictCache();
	}
}
