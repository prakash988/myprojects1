package com.bcpraha.prj.psafs.bl.facade.common.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.scheduling.job.BCcAbstractScheduledJob;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcCommonScheduledJob}
 * </p>
 * <p>
 * Description: Common scheduled job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 30.09.2019 15:22
 */
public abstract class BCcCommonScheduledJob extends BCcAbstractScheduledJob {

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
