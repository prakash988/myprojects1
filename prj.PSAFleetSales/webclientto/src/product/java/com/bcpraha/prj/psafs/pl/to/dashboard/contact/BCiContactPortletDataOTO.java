package com.bcpraha.prj.psafs.pl.to.dashboard.contact;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.pl.to.dashboard.BCiPortletCountCodeOTO;

/**
 * <p>Title: {@link BCiContactPortletDataOTO}</p>
 * <p>Description: TO for contact portlet data</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 31.10.2013 17:59:21
 * @version $Rev$
 *
 */
@PlTO
public interface BCiContactPortletDataOTO<T> extends BCiOutputDataObject {
	/**
	 * @return count of all tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getAllContacts();

	/**
	 * @return count of all red tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getRedContacts();

	/**
	 * @return count of all yellow tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getYellowContacts();

	/**
	 * @return count of all green tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getGreenContacts();
	
	/**
	 * @return Gets user's permission to see tasks other user
	 */
	BCnPermissionLevel getContactOverviewForOtherUsersPermissionLevel();

}
