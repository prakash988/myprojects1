package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleItemOTO;

/**
 * <p>
 * Title: {@link BCiGalleryMediaArticleItemOTO}
 * </p>
 * <p>
 * Description: Gallery media article item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.04.2019 9:16
 */
public interface BCiGalleryMediaArticleItemOTO extends BCiArticleItemOTO {

	/**
	 * @return the identifier of the forum topic
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	BCcDataId getGalleryMediaId();

	/* Activity permissions */

	/**
	 * Indicates whether a new "article" can be created or not
	 *
	 * @return permission level for the "article" creation (reply)
	 */
	BCnPermissionLevel getArticleCreationPermissionLevel();

}
