package com.bcpraha.prj.psafs.bl.core.common;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcCommonHelper}
 * </p>
 * <p>
 * Description: Common helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2021 11:59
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
