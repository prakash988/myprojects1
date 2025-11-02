package com.bcpraha.prj.sdsc.bl.core.community.gallery;

import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>
 * Title: {@link BCiGallerySecurityCondition}
 * </p>
 * <p>
 * Description: Gallery security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 12:33
 */
public interface BCiGallerySecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return the filter for the "activity" flag
	 */
	Boolean getIsActive();

	/**
	 * @return the filter for the "visibility" flag
	 */
	Boolean getIsVisible();

}
