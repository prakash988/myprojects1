package com.bcpraha.prj.psafs.bl.common.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>Title: {@link BCiUserLoginStatisticsItemOTO}</p>
 * <p>Description: The user login statistics item OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 29. 5. 2014 22:32:48
 * @version $Rev$
 *
 */
@BlTO
public interface BCiUserLoginStatisticsItemOTO extends BCiOutputDataObject {

	/**
	 * @return The user identifier
	 */
	BCcDataId getUserId();

	/**
	 * @return the total number of logins
	 */
	Long getTotalLoginCount();
	
	/**
	 * @return the total active time in milliseconds
	 */
	Long getTotalActiveTimeMillis();
	
}
