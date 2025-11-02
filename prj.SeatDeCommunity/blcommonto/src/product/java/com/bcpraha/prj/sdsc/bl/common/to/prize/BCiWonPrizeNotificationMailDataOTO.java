package com.bcpraha.prj.sdsc.bl.common.to.prize;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

/**
 * <p>
 * Title: {@link BCiWonPrizeNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: Won Prize Notification Mail Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 24.05.2019 10:42
 */
public interface BCiWonPrizeNotificationMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return To
	 */
	String getTo();

	/**
	 * @return First Name
	 */
	String getFirstName();

	/**
	 * @return Last Name
	 */
	String getLastName();

}
