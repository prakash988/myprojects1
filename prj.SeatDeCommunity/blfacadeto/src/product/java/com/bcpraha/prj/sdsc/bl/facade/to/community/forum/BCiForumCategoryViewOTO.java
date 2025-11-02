package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForumCategoryViewOTO}
 * </p>
 * <p>
 * Description: The forum category view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 19. 10. 2016 10:40:52
 * @version $Rev$
 */
@PlTO
public interface BCiForumCategoryViewOTO extends BCiForumCategoryInfoOTO, BCiVersionable {

	/**
	 * @return the forum
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_ID_NULLABLE)
	BCiForumInfoOTO getForum();

	/**
	 * @return the list of forum topic items
	 */
	@Valid
	@NotNull
	List<BCiForumTopicItemOTO> getForumTopicList();

	/* Activity permissions */

	/**
	 * Indicates whether a new "forum topic" can be created or not
	 * 
	 * @return permission level for the "forum topic" creation
	 */
	BCnPermissionLevel getForumTopicCreationPermissionLevel();

	/**
	 * Indicates whether the forum category can be deleted or not
	 * 
	 * @return permission level for the "forum category" deletion
	 */
	BCnPermissionLevel getForumCategoryDeletionPermissionLevel();

	/**
	 * Indicates whether the forum category "activity" can be toggled or not
	 * 
	 * @return permission level for the "activity" toggling
	 */
	BCnPermissionLevel getForumCategoryActivityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum category "visibility" can be toggled or not
	 * 
	 * @return permission level for the "visibility" toggling
	 */
	BCnPermissionLevel getForumCategoryVisibilityTogglingPermissionLevel();

	/**
	 * Indicates whether the forum category "pin" can be toggled or not
	 * 
	 * @return permission level for the "pin" toggling
	 */
	BCnPermissionLevel getForumCategoryPinTogglingPermissionLevel();

}
