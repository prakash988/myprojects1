package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForumCategoryInfoOTO}
 * </p>
 * <p>
 * Description: The forum category info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20. 10. 2016 14:40:33
 * @version $Rev$
 */
@PlTO(idProperty = "forumCategoryId")
public interface BCiForumCategoryInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the forum category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_CATEGORY_ID_NULLABLE)
	BCcDataId getForumCategoryId();

	/**
	 * @return the name of the forum category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_CATEGORY_NAME_LENGTH)
	String getForumCategoryName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return the visibility flag
	 */
	boolean isVisible();

	/**
	 * @return the "pin" flag
	 */
	boolean isPinned();

}
