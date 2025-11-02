package com.bcpraha.prj.psafs.bl.core.news;

import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcNewsSecurityCondition}
 * </p>
 * <p>
 * Description: News security condition implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Mar 23, 2015 1:15:21 PM
 * @version $Rev$
 */
public class BCcNewsSecurityCondition implements BCiNewsSecurityCondition {

	private final BCnUserRole userRoleFilter;
	private final boolean showOnlyActiveNews;
	private final Date newsDisplayDate;

	/**
	 * Constructs {@link BCcNewsSecurityCondition}
	 * 
	 * @param aUserRoleFilter user role filter
	 * @param aShowOnlyActiveNews show only active news?
	 * @param aNewsDisplayDate news display date
	 */
	public BCcNewsSecurityCondition(BCnUserRole aUserRoleFilter, boolean aShowOnlyActiveNews, Date aNewsDisplayDate) {
		userRoleFilter = aUserRoleFilter;
		showOnlyActiveNews = aShowOnlyActiveNews;
		newsDisplayDate = aNewsDisplayDate;
	}

	@Override
	public BCnUserRole getUserRoleFilter() {
		return userRoleFilter;
	}

	@Override
	public boolean isShowOnlyActiveNews() {
		return showOnlyActiveNews;
	}

	@Override
	public Date getNewsDisplayDate() {
		return newsDisplayDate;
	}
}
