package com.bcpraha.prj.sdsc.bl.facade.to.community.activity;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;

/**
 * <p>
 * Title: {@link BCiGalleryActivityItemOTO}
 * </p>
 * <p>
 * Description: Gallery activity item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2019 13:55
 */
@PlTO
public interface BCiGalleryActivityItemOTO extends BCiCommunityActivityItemOTO {

	/**
	 * @return gallery info
	 */
	@Valid
	@NotNull
	BCiGalleryInfoOTO getGalleryInfo();

	/**
	 * @return author
	 */
	@Valid
	@NotNull
	BCiMemberInfoOTO getAuthor();

}
