package com.bcpraha.prj.sdsc.bl.core.prize;

import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeRefusalDeadlineNotificationMailDataOTO;

/**
 * <p>
 * Title: {@link BCiPrizeRefusalDeadlineNotificationService}
 * </p>
 * <p>
 * Description: Prize Refusal Deadline Notification Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 27.05.2019 10:08
 */
public interface BCiPrizeRefusalDeadlineNotificationService extends BCiCommonMailService<BCiPrizeRefusalDeadlineNotificationMailDataOTO> {
}
