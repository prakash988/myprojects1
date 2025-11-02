package com.bcpraha.prj.sdsc.bl.facade.resource;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;

/**
 * <p>
 * Title: {@link BCiImageFacade}
 * </p>
 * <p>
 * Description: Document facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 61 $
 * @date 16.2.2016 21:28:55
 */
@Validated
public interface BCiImageFacade {

	/**
	 * Gets image
	 *
	 * @param aImageId Identifier of the image
	 * @param aImageType the image type (optional)
	 * @return image
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDocumentOTO getImage(@NotNull BCcDataId aImageId, BCnImageType aImageType);

	/**
	 * Uploads new image
	 *
	 * @param aNewImageITO Image data
	 * @param aImageCropDataITO Image crop data
	 * @return Identifier of the uploaded image
	 */
	@NotNull
	BCcDataId uploadImage(
			@NotNull @Valid @ValidTO BCiDocumentITO aNewImageITO,
			@Valid @ValidTO BCiImageCropDataITO aImageCropDataITO);

}
