package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemConfigurationHelper}
 * </p>
 * <p>
 * Description: External system configuration helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.06.2022 15:16
 */
@Component
public class BCcExternalSystemConfigurationHelper {

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger logger = LoggerFactory.getLogger(BCcExternalSystemConfigurationHelper.class);

	/**
	 * @param aExternalSystemId external system id
	 * @param aMarketMandantId market mandant id
	 * @return is export supported
	 */
	@Cacheable(cacheNames = "externalSystemMarketMandantConfigurationCache")
	public boolean isExportSupported(BCcDataId aExternalSystemId, BCcDataId aMarketMandantId) {
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		if (aMarketMandantId == null) {
			return false;
		}

		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
				aExternalSystemId,
				aMarketMandantId);
		return externalSystemConfigurationEO != null && externalSystemConfigurationEO.isExportSupported();
	}

	/**
	 * @param aExternalSystemId external system id
	 * @param aMarketId market mandant id
	 * @return is export supported
	 */
	@Cacheable(cacheNames = "externalSystemMarketConfigurationCache")
	public boolean isExportSupportedForMarket(BCcDataId aExternalSystemId, BCcDataId aMarketId) {
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
				aExternalSystemId,
				aMarketId,
				null, true,
				null);

		return !externalSystemConfigurationList.isEmpty();
	}

	/**
	 *
	 */
	@CacheEvict(value = { "externalSystemMarketMandantConfigurationCache", "externalSystemMarketConfigurationCache" }, allEntries = true)
	@Scheduled(fixedDelayString = "3600000")
	public void evictCache() {
		logger.debug("Cache evicted!");
	}

}
