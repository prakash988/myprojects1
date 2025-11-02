package com.bcpraha.prj.psafs.bl.core.system;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationHelper}
 * </p>
 * <p>
 * Description: System configuration helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.07.2022 12:24
 */
@Component
public class BCcSystemConfigurationHelper {

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger logger = LoggerFactory.getLogger(BCcSystemConfigurationHelper.class);

	/**
	 * @param aMarketMandantId market mandant id
	 * @return is national protocol exported as the local
	 */
	@Cacheable(cacheNames = "systemConfigurationCache")
	public boolean isNationalProtocolExportedAsLocal(BCcDataId aMarketMandantId) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketMandantId);
		return systemConfigurationEO.isNationalProtocolExportedAsLocal();
	}

	/**
	 *
	 */
	@CacheEvict(value = { "systemConfigurationCache" }, allEntries = true)
	@Scheduled(fixedDelayString = "3600000")
	public void evictCache() {
		logger.debug("Cache evicted!");
	}

}
