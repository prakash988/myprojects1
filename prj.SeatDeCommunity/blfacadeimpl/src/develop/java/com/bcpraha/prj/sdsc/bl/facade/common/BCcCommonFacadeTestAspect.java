package com.bcpraha.prj.sdsc.bl.facade.common;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;

/**
 * <p>
 * Title: {@link BCcCommonFacadeTestAspect}
 * </p>
 * <p>
 * Description: Common facade aspect
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 13.12.2010 14:58:29
 * @version $Rev:$
 */
@Aspect
@Component
public class BCcCommonFacadeTestAspect extends BCcAbstractFacadeAspect {

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * Constructs {@link BCcCommonFacadeTestAspect}
	 */
	public BCcCommonFacadeTestAspect() {
		super();
	}

	/* ADVICES */

	/**
	 * Triggered after normal execution of a facade method
	 */
	@AfterReturning("allFacadeMethodsPointcut()")
	public void flushAndClear() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		try {
			systemDAO.flush();
		}
		finally {
			systemDAO.clear();
		}
	}

	/**
	 * Triggered after failed execution of a facade method
	 */
	@AfterThrowing("allFacadeMethodsPointcut()")
	public void flushAndClear1() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		systemDAO.clear();
	}

}
