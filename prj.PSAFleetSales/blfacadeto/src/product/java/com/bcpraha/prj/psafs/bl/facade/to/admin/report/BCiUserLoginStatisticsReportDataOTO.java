package com.bcpraha.prj.psafs.bl.facade.to.admin.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiUserLoginStatisticsReportDataOTO}
 * </p>
 * <p>
 * Description: User login statistics report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date May 20, 2014 2:20:24 PM
 * @version $Rev$
 */
public interface BCiUserLoginStatisticsReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return current date
	 */
	Date getCurrentDate();

	/**
	 * @return user role group name
	 */
	String getUserRoleGroup();

	/**
	 * @return date from
	 */
	Date getDateFrom();

	/**
	 * @return date to
	 */
	Date getDateTo();

	/**
	 * @return active users only
	 */
	Boolean getActiveUsersOnly();

	/**
	 * @return at least one action
	 */
	Boolean getAtLeastOneAction();

	/**
	 * @return user login statistics item list
	 */
	List<BCiUserLoginStatisticsReportItemOTO> getUserLoginStatisticsItemList();
}
