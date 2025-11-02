package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiGalleryMediaArticleItemOTO}
 * </p>
 * <p>
 * Description: Gallery media article ITO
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
@PlTO
public interface BCiNewGalleryMediaArticleITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the gallery media
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ARTICLE_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	BCcDataId getGalleryMediaId();

	/**
	 * @return the text of the article
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ARTICLE_ENTITY.ARTICLE_TEXT_NULLABLE)
	String getArticleText();

}
