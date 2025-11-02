package com.bcpraha.prj.sdsc.bl.core.extsys.common;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcExternalCommonProvider}
 * </p>
 * <p>
 * Description: External common provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 4:38 PM
 */
public abstract class BCcExternalCommonProvider {

	@AutowiredLogger
	private final Logger log = null;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	/**
	 * @return logger
	 */
	protected final Logger getLogger() {
		return log;
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * Gets transactional Concurrency Mediator
	 *
	 * @return transactional Concurrency Mediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

}
