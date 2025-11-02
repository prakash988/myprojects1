package com.bcpraha.prj.sdsc.bl.core.extsys.common;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcExternalCommonImportProvider}
 * </p>
 * <p>
 * Description: External common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2018 15:04
 */
public abstract class BCcExternalCommonImportProvider {

	@AutowiredLogger
	private final Logger log = null;

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return logger
	 */
	protected final Logger getLogger() {
		return log;
	}

}
