package com.bcpraha.prj.sdsc.bl.core.common;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcCommonHelper}
 * </p>
 * <p>
 * Description: Common helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 24.07.2024 10:50
 */
public abstract class BCcCommonHelper {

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
