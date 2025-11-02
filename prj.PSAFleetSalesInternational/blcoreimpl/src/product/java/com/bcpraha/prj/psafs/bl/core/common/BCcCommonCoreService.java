package com.bcpraha.prj.psafs.bl.core.common;

import java.util.function.Consumer;

import org.hibernate.LockMode;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import com.bcpraha.common.spring.common.core.BCcAbstractCommonCore;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.system.BCiBusinessCodeGeneratorProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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

	@Autowired
	private BCiBusinessCodeGeneratorProvider businessCodeGeneratorProvider;

	private ApplicationContext applicationContext;

	protected final <T> boolean updateValue(T aNewValue, T aOldValue, Consumer<T> aSetter, boolean aIsChanged) {
		return BCsCommonUtils.updateValue(aNewValue, aOldValue, aSetter, aIsChanged);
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
	 * @return the transactionConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionConcurrencyMediator;
	}

	/**
	 * @return business code generator provider
	 */
	protected final BCiBusinessCodeGeneratorProvider getBusinessCodeGeneratorProvider() {
		return businessCodeGeneratorProvider;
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

	protected BCcUserEO resolveModificationUser(BCiDataModificationContext aModificationContext) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);
		return userEO;
	}
}
