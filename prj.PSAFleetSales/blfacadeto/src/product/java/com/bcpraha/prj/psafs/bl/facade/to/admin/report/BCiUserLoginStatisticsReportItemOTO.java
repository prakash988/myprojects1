package com.bcpraha.prj.psafs.bl.facade.to.admin.report;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiUserLoginStatisticsReportItemOTO}
 * </p>
 * <p>
 * Description: User login statistics item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date May 20, 2014 3:36:23 PM
 * @version $Rev$
 */
public interface BCiUserLoginStatisticsReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @return dealer name
	 */
	String getDealerName();

	/**
	 * @return user role group
	 */
	String getUserRoleGroup();

	/**
	 * @return user name
	 */
	String getUserName();

	/**
	 * @return total login count
	 */
	Integer getTotalLoginCount();

	/**
	 * @return last login date
	 */
	Date getLastLoginDate();

	/**
	 * @return total login time
	 */
	BigDecimal getTotalLoginTime();
}
