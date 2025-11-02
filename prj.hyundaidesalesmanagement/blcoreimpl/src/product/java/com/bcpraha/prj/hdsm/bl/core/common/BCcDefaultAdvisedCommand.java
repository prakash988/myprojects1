package com.bcpraha.prj.hdsm.bl.core.common;

import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcDefaultAdvisedCommand}
 * </p>
 * <p>
 * Description: Default advised command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 10. 2. 2014 13:21:20
 * @version $Rev$
 */
public abstract class BCcDefaultAdvisedCommand<T> implements BCiCommonAdvisedCommand<T> {

	private final BCiDaoManager daoManager;

	/**
	 * Constructs {@link BCcDefaultAdvisedCommand}
	 * 
	 * @param aDaoManager the DAO manager
	 */
	public BCcDefaultAdvisedCommand(BCiDaoManager aDaoManager) {
		this.daoManager = aDaoManager;
	}

	@Override
	public T execute() {

		T result;

		// This code has to be present so everything runs correctly under a test environment
		try {
			result = doExecute();
		}
		catch (Throwable ex) {
			daoManager.getSystemDAO().clear();
			throw ex;
		}

		return result;
	}

	/**
	 * @return the execution result
	 */
	public abstract T doExecute();
}
