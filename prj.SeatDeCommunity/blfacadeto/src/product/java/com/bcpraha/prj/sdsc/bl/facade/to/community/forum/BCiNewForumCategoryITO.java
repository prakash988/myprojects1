package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewForumCategoryITO}
 * </p>
 * <p>
 * Description: The new forum category ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 4. 11. 2016 16:20:02
 * @version $Rev$
 */
@PlTO
public interface BCiNewForumCategoryITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the forum 
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_ID_NULLABLE)
	BCcDataId getForumId();

	/**
	 * @return the name of the forum category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_CATEGORY_NAME_LENGTH)
	String getForumCategoryName();

}
