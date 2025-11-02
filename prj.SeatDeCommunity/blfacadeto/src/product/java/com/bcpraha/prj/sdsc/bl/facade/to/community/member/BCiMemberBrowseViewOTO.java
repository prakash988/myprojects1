package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiMemberBrowseViewOTO}
 * </p>
 * <p>
 * Description: The member browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21. 10. 2016 11:13:07
 * @version $Rev$
 */
@PlTO
public interface BCiMemberBrowseViewOTO extends BCiBaseDataListOTO<BCiMemberItemOTO> {

	/**
	 * @return the number of currently "logged in" members
	 */
	Long getLoggedInMemberCount();

	/**
	 * @return permission level for viewing of the member count
	 */
	BCnPermissionLevel getMemberCountViewingPermissionLevel();

}
