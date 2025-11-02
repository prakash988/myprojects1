package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForumTopicInfoOTO}
 * </p>
 * <p>
 * Description: The forum topic info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20. 10. 2016 14:45:19
 * @version $Rev$
 */
@PlTO(idProperty = "forumTopicId")
public interface BCiForumTopicInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the forum topic
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_ID_NULLABLE)
	BCcDataId getForumTopicId();

	/**
	 * @return the name of the forum topic
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_LENGTH)
	String getForumTopicName();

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
