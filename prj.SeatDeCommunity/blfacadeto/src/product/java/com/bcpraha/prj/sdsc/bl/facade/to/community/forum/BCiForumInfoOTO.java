package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForumInfoOTO}
 * </p>
 * <p>
 * Description: The forum info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20. 10. 2016 14:36:15
 * @version $Rev$
 */
@PlTO(idProperty = "forumId")
public interface BCiForumInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the forum
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_ENTITY.FORUM_ID_NULLABLE)
	BCcDataId getForumId();

	/**
	 * @return the name of the forum
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_ENTITY.FORUM_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_FORUM_ENTITY.FORUM_NAME_LENGTH)
	String getForumName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return the visibility flag
	 */
	boolean isVisible();
	
}
