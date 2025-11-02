package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiGalleryMediaITO}
 * </p>
 * <p>
 * Description: Changed gallery media ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.04.2019 15:34
 */
@PlTO
public interface BCiGalleryMediaITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return gallery media
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	BCcDataId getGalleryMediaId();

	/**
	 * @return media name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_LENGTH)
	String getMediaName();

	/**
	 * @return media description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_LENGTH)
	String getMediaDescription();

	/**
	 * @return is main media
	 */
	boolean isMainMedia();

}
