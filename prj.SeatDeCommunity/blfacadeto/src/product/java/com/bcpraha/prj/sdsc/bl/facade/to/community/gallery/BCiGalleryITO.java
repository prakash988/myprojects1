package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiGalleryITO}
 * </p>
 * <p>
 * Description: Gallery ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 16:56
 */
public interface BCiGalleryITO extends BCiInputDataObject {

	/**
	 * @return the title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_LENGTH)
	String getGalleryName();

	/**
	 * @return the description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_LENGTH)
	String getGalleryDescription();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return visible
	 */
	boolean isVisible();

}