package com.bcpraha.prj.psafs.bl.facade.to.admin.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiUserLoginStatisticsReportFilterITO}
 * </p>
 * <p>
 * Description: User login statistics setup data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date May 20, 2014 12:22:47 PM
 * @version $Rev$
 */
@PlTO
public interface BCiUserLoginStatisticsReportFilterITO extends BCiInputDataObject {

	/**
	 * @return user role group
	 */
	BCnUserRole getUserRole();

	/**
	 * @return only export active users
	 */
	Boolean getOnlyActiveUsers();

	/**
	 * @return only export users with at least one login
	 */
	Boolean getAtLeastOneAction();

	/**
	 * @return start date
	 */
	Date getDateFrom();

	/**
	 * @return end date
	 */
	Date getDateTo();
}
