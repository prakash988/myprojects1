package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiForumItemOTO}
 * </p>
 * <p>
 * Description: The forum item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 9. 10. 2016 20:54:11
 */
@PlTO(idProperty = "forumId")
public interface BCiForumItemOTO extends BCiForumInfoOTO, BCiVersionable {

	/**
	 * @return the list of the forum categories
	 */
	@Valid
	@NotNull
	List<BCiForumCategoryItemOTO> getForumCategoryList();

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum category" can be created or not
	 *
	 * @return permission level for the "forum category" creation
	 */
	BCnPermissionLevel getForumCategoryCreationPermissionLevel();

	/**
	 * Indicates whether the forum can be deleted or not
	 *
	 * @return permission level for the "forum" deletion
	 */
	BCnPermissionLevel getForumDeletionPermissionLevel();

	/**
	 * Indicates whether the forum "activity" can be toggled or not
	 *
	 * @return permission level for the "activity" toggling
	 */
	BCnPermissionLevel getForumActivityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum "visibility" can be toggled or not
	 *
	 * @return permission level for the "visibility" toggling
	 */
	BCnPermissionLevel getForumVisibilityTogglingPermissionLevel();

}
