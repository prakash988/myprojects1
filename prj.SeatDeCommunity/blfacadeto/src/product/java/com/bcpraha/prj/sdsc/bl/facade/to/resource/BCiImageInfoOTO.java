package com.bcpraha.prj.sdsc.bl.facade.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiImageInfoOTO}
 * </p>
 * <p>
 * Description: Image OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.04.2019 15:27
 */
@PlTO
public interface BCiImageInfoOTO extends BCiOutputDataObject {

	/**
	 * @return image id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DRE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	BCcDataId getImageId();

	/**
	 * @return width
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.WIDTH_NULLABLE)
	Integer getWidth();

	/**
	 * @return height
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.HEIGHT_NULLABLE)
	Integer getHeight();

}
