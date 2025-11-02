package com.bcpraha.prj.sdsc.bl.facade.to.community.activity;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaInfoOTO;

/**
 * <p>
 * Title: {@link BCiGalleryMediaActivityItemOTO}
 * </p>
 * <p>
 * Description: Gallery media activity item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.04.2019 13:30
 */
@PlTO
public interface BCiGalleryMediaActivityItemOTO extends BCiCommunityActivityItemOTO {

	/**
	 * @return gallery media info
	 */
	@Valid
	@NotNull
	BCiGalleryMediaInfoOTO getGalleryMediaInfo();

}
