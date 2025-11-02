package com.bcpraha.prj.sdsc.bl.core.community.gallery;

/**
 * <p>
 * Title: {@link BCcGallerySecurityCondition}
 * </p>
 * <p>
 * Description: The forum security condition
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
public class BCcGallerySecurityCondition implements BCiGallerySecurityCondition {

	private final Boolean active;
	private final Boolean visible;

	/**
	 * Constructs {@link BCcGallerySecurityCondition}
	 *  @param aIsActive the "activity" flag
	 * @param aIsVisible the "visibility" flag
	 */
	public BCcGallerySecurityCondition(Boolean aIsActive, Boolean aIsVisible) {
		super();
		active = aIsActive;
		visible = aIsVisible;
	}

	@Override
	public Boolean getIsActive() {
		return active;
	}

	@Override
	public Boolean getIsVisible() {
		return visible;
	}

}
