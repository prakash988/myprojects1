package com.bcpraha.prj.sdsc.bl.core.system;

import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.prj.sdsc.bl.common.to.system.BCiFailedJobNotificationMailDataOTO;

/**
 * <p>
 * Title: {@link BCiFailedJobNotificationMailService}
 * </p>
 * <p>
 * Description: Failed Job Notification Mail Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.09.2019 13:49
 */
public interface BCiFailedJobNotificationMailService extends BCiCommonMailService<BCiFailedJobNotificationMailDataOTO> {
}
