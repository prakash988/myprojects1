package com.bcpraha.prj.psafs.bl.core.news;

import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>
 * Title: {@link BCiNewsSecurityCondition}
 * </p>
 * <p>
 * Description: News security condition.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Mar 23, 2015 1:03:16 PM
 * @version $Rev$
 */
public interface BCiNewsSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return user role filter
	 */
	BCnUserRole getUserRoleFilter();

	/**
	 * @return show only active news?
	 */
	boolean isShowOnlyActiveNews();

	/**
	 * @return news display date
	 */
	Date getNewsDisplayDate();
}
