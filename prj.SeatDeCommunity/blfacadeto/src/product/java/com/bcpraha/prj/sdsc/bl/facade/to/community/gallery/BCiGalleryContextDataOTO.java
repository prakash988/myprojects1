package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiGalleryContextDataOTO}
 * </p>
 * <p>
 * Description: Gallery context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.04.2019 16:30
 */
@PlTO
public interface BCiGalleryContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return the identifier of the gallery
	 */
	@NotNull
	BCcDataId getGalleryId();

	/**
	 * @return identifier of the gallery media
	 */
	BCcDataId getGalleryMediaId();

	/**
	 * @return identifier of the article
	 */
	BCcDataId getArticleId();

}
