package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiMemberListViewOTO}
 * </p>
 * <p>
 * Description: The member list view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21. 10. 2016 11:10:45
 * @version $Rev$
 */
@PlTO
public interface BCiMemberListViewOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for viewing the member list
	 */
	BCnPermissionLevel getViewMemberListPermissionLevel();

	/**
	 * @return permission level for viewing and using the the member search function
	 */
	BCnPermissionLevel getViewMemberSearchPermissionLevel();

	/**
	 * @return permission level for viewing the member activity list
	 */
	BCnPermissionLevel getViewMemberActivityListPermissionLevel();

}
