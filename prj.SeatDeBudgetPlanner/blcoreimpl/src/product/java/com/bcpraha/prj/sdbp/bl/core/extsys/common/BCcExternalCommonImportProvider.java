package com.bcpraha.prj.sdbp.bl.core.extsys.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.sdbp.bl.core.extsys.common.BCcExternalCommonImportProvider}
 * </p>
 * <p>
 * Description: External common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2019 14:33
 */
public abstract class BCcExternalCommonImportProvider implements BCiExternalCommonImportProvider {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionConcurrencyMediator;

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return the transactionConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionConcurrencyMediator() {
		return transactionConcurrencyMediator;
	}

	/**
	 * @return logger
	 */
	protected final Logger getLogger() {
		return log;
	}

}
