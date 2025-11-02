package com.bcpraha.prj.sdsc.bl.facade.to.admin.forum;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForumTopicReportGroupItemOTO}
 * </p>
 * <p>
 * Description: The forum topic report group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 31. 07. 2017 22:30:52
 * @version $Rev$
 */
@PlTO
public interface BCiForumTopicReportGroupItemOTO extends BCiOutputDataObject {

	/**
	 * @return the forum name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_ENTITY.FORUM_ID_NULLABLE)
	String getForumName();

	/**
	 * @return the forum category name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_CATEGORY_ID_NULLABLE)
	String getForumCategoryName();

	/**
	 * @return the forum topic name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_NAME_NULLABLE)
	String getForumTopicName();

	/**
	 * @return the list of the forum topic article items
	 */
	@Valid
	List<BCiForumTopicArticleReportItemOTO> getItemList();
}
