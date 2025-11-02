package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;

/**
 * <p>
 * Title: {@link BCiExternalSystemNotificationService}
 * </p>
 * <p>
 * Description: External system notification service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2020 11:51
 */
public interface BCiExternalSystemNotificationService extends BCiExternalSystemNotifier {

	/**
	 * Subscribe to be notified about notifications
	 *
	 * @param aExternalCommonProvider external system notification service
	 */
	void subscribe(BCiExternalCommonProvider aExternalCommonProvider);

}
