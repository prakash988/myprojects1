package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalSystemNotifier}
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
 * @date 02.11.2020 10:02
 */
public interface BCiExternalSystemNotifier {

	/**
	 * Notify external system about
	 *
	 * @param aNotificationType notification type
	 * @param aDataId data id
	 */
	void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId);

}
