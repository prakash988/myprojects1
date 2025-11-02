package com.bcpraha.prj.sdbp.bl.core.common;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import com.bcpraha.common.spring.common.core.BCcAbstractCommonCore;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcCommonCoreService}
 * </p>
 * <p>
 * Description: Common core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 16.3.2013 21:12:16
 */
public abstract class BCcCommonCoreService extends BCcAbstractCommonCore implements ApplicationContextAware {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionConcurrencyMediator;

	private ApplicationContext applicationContext;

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
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionConcurrencyMediator;
	}

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		this.applicationContext = aApplicationContext;
	}

	/**
	 * @return the applicationContext
	 */
	protected final ApplicationContext getApplicationContext() {
		return applicationContext;
	}

}
