package com.bcpraha.prj.psafs.bl.core.resource;

import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSystemConfigurationHelper;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcLocalizedValueEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;

/**
 * <p>
 * Title: {@link BCcDatabaseLocalizationCache}
 * </p>
 * <p>
 * Description: Localization db cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2023 11:18
 */
@Component
public class BCcDatabaseLocalizationCache {

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger logger = LoggerFactory.getLogger(BCcDatabaseLocalizationCache.class);

	/**
	 * @param aResourceKeyId resource key id
	 * @param aLocale locale
	 * @return localized value
	 */
	@Cacheable(cacheNames = "localizedValueCache")
	public String resolveLocalizedValue(BCcDataId aResourceKeyId, Locale aLocale) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCcLocaleEO localeEO = systemDAO.getLocale(aLocale);
		if (localeEO == null) {
			return null;
		}

		BCcLocalizedValueEO localizedValueEO = resourceDAO.findLocalizedValue(aResourceKeyId, localeEO.getLocaleId());
		return localizedValueEO != null ? localizedValueEO.getValue() : null;
	}

	/**
	 * @param aResourceKeyId resource key id
	 * @param aLocale locale
	 */
	@CacheEvict(value = { "localizedValueCache" }, allEntries = false)
	public void evictCacheLocalizedValue(BCcDataId aResourceKeyId, Locale aLocale) {
		logger.debug("Cache evicted! [" + aResourceKeyId + "], [" + aLocale + "]!");
	}

	/**
	 * Evicts cache
	 */
	@CacheEvict(value = { "localizedValueCache" }, allEntries = true)
	@Scheduled(fixedDelayString = "14400000") // 4 hours
	public void evictCache() {
		logger.debug("Cache evicted!");
	}

}
