package com.bcpraha.prj.sdsc.bl.facade.to.community.activity;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCommunityActivityBrowseViewOTO}
 * </p>
 * <p>
 * Description: The community activity browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7. 11. 2016 16:03:26
 * @version $Rev$
 */
@PlTO
public interface BCiCommunityActivityBrowseViewOTO extends BCiBaseDataListOTO<BCiCommunityActivityItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum topic" can be created or not
	 * 
	 * @return permission level for the "forum topic" creation
	 */
	BCnPermissionLevel getForumTopicCreationPermissionLevel();
	
}
