package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedGalleryITO}
 * </p>
 * <p>
 * Description: Changed gallery ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 16:58
 */
@PlTO
public interface BCiChangedGalleryITO extends BCiGalleryITO, BCiVersionable {

	/**
	 * @return the identifier of the gallery
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_NULLABLE)
	BCcDataId getGalleryId();

}
