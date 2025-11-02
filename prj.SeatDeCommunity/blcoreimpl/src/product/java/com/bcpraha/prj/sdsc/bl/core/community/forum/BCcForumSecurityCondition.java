package com.bcpraha.prj.sdsc.bl.core.community.forum;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcForumSecurityCondition}
 * </p>
 * <p>
 * Description: The forum security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 10. 2016 9:10:33
 */
public class BCcForumSecurityCondition implements BCiForumSecurityCondition {

	private final Boolean active;
	private final Boolean visible;
	private final Date visibleSince;
	private final Boolean categoryExist;

	/**
	 * Constructs {@link BCcForumSecurityCondition}
	 *
	 * @param aIsActive the "activity" flag
	 * @param aIsVisible the "visibility" flag
	 * @param aVisibleSince the "visible since" date
	 * @param aCategoryExist the "existence of the category" flag
	 */
	public BCcForumSecurityCondition(Boolean aIsActive, Boolean aIsVisible, Date aVisibleSince, Boolean aCategoryExist) {
		super();
		active = aIsActive;
		visible = aIsVisible;
		visibleSince = aVisibleSince;
		categoryExist = aCategoryExist;
	}

	@Override
	public Boolean getIsActive() {
		return active;
	}

	@Override
	public Boolean getIsVisible() {
		return visible;
	}

	@Override
	public Date getVisibleSince() {
		return visibleSince;
	}

	@Override
	public Boolean getForumCategoryExist() {
		return categoryExist;
	}

}
