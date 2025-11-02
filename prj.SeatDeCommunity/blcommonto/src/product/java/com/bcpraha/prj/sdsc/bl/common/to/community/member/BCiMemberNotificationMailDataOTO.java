package com.bcpraha.prj.sdsc.bl.common.to.community.member;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.to.community.activity.BCiCommunityActivityMailDataOTO;

/**
 * <p>
 * Title: {@link BCiMemberNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: Member notification mail data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 8. 12. 2016 10:48:39
 */
public interface BCiMemberNotificationMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return to
	 */
	String getTo();

	/**
	 * @return user name
	 */
	String getUserName();

	/**
	 * @return start date
	 */
	Date getStartDate();

	/**
	 * @return end date
	 */
	Date getEndDate();

	/**
	 * @return community activity list
	 */
	List<BCiCommunityActivityMailDataOTO> getCommunityActivityList();

	/**
	 * @return outgoing request list
	 */
	List<BCiMemberContactMailDataOTO> getMemberContactList();

}
