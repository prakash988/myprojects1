package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;

/**
 * <p>
 * Title: {@link BCiGalleryMediaArticleInfoOTO}
 * </p>
 * <p>
 * Description: Gallery media article info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2019 14:21
 */
@PlTO
public interface BCiGalleryMediaArticleInfoOTO extends BCiArticleInfoOTO {

	/**
	 * @return the identifier of the gallery media
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_ID_NULLABLE)
	BCcDataId getGalleryId();

	/**
	 * @return the identifier of the gallery media
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	BCcDataId getGalleryMediaId();
}
