package com.bcpraha.prj.psafs.bl.core.common;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.core.BCcAbstractCommonCore;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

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
 * @date 16.3.2013 21:12:16
 * @version $Rev:$
 */
public abstract class BCcCommonCoreService extends BCcAbstractCommonCore {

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

}
