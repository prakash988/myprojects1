package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiUserLoginStatisticsConfigOTO}
 * </p>
 * <p>
 * Description: User login statistics config OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jun 4, 2014 2:40:52 PM
 * @version $Rev$
 */
@PlTO
public interface BCiUserLoginStatisticsConfigOTO extends BCiOutputDataObject {

	/**
	 * @return date of the first login
	 */
	Date getFirstLoginDate();
}
