package com.bcpraha.prj.psafs.bl.facade.common;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;


/**
 * <p>Title: {@link BCcCommonReportDataResolver}</p>
 * <p>Description: Common report data resolver</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 19.3.2013 22:04:19
 * @version $Rev: 601 $
 *
 */
public abstract class BCcCommonReportDataResolver {

	@Autowired
	private BCiDaoManager daoManager;
	
	/**
	 * @return dao manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}
	
}
