package com.bcpraha.prj.sdsc.bl.facade.common.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.scheduling.job.BCcAbstractScheduledJob;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcCommonScheduledJob}
 * </p>
 * <p>
 * Description: Common scheduled job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.3.2013 13:48:18
 * @version $Rev: 24 $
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
