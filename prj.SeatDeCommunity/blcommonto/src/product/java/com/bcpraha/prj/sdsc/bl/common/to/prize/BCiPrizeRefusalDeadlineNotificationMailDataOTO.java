package com.bcpraha.prj.sdsc.bl.common.to.prize;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

/**
 * <p>
 * Title: {@link BCiPrizeRefusalDeadlineNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: Prize Refusal Deadline Notification Mail Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 27.05.2019 9:28
 */
public interface BCiPrizeRefusalDeadlineNotificationMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return the User Id
	 */
	BCcDataId getUserId();

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return First Name
	 */
	String getFirstName();

	/**
	 * @return Last Name
	 */
	String getLastName();

	/**
	 * @return To
	 */
	String getTo();

	/**
	 * @return the Prize Id
	 */
	BCcDataId getPrizeId();

	/**
	 * @return the prize refusal deadline notification type
	 */
	BCnPrizeRefusalDeadlineNotificationType getPrizeRefusalDeadlineNotificationType();
}
