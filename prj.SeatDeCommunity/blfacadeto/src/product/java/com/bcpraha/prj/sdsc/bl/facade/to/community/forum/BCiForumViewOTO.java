package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiForumViewOTO}
 * </p>
 * <p>
 * Description: The forum view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9. 10. 2016 20:27:52
 * @version $Rev$
 */
@PlTO
public interface BCiForumViewOTO extends BCiOutputDataObject {

	/**
	 * @return the list of the favourite forum topic items
	 */
	@Valid
	@NotNull
	List<BCiForumTopicItemOTO> getFavouriteForumTopicList();

	/**
	 * @return the list of forum items
	 */
	@Valid
	@NotNull
	List<BCiForumItemOTO> getForumList();

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum" can be created or not
	 * 
	 * @return permission level for the "forum" creation
	 */
	BCnPermissionLevel getForumCreationPermissionLevel();

	/**
	 * Indicates whether the forum list can be ordered or not
	 * 
	 * @return permission level for the "forum list" ordering
	 */
	BCnPermissionLevel getForumListOrderingPermisssionLevel();
}
