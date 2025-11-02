package com.bcpraha.prj.sdsc.bl.common.to.system;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiFailedJobNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: Failed Job Notification Mail Data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.09.2019 13:51
 */
public interface BCiFailedJobNotificationMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return job name
	 */
	String getJobName();

	/**
	 * @return server info
	 */
	String getServerInfo();

	/**
	 * @return exception
	 */
	Throwable getException();
}
