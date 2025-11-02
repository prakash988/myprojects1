package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;

/**
 * <p>
 * Title: {@link BCiEmailNotificationEventItemOTO}
 * </p>
 * <p>
 * Description: Event notification event item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:45
 */
@PlTO
public interface BCiEmailNotificationEventItemOTO extends BCiOutputDataObject {

	/**
	 * @return event type
	 */
	BCnEmailNotificationEventType getEventType();

	/**
	 * @return is selected
	 */
	boolean isSelected();

	/**
	 * #
	 *
	 * @return email notification event field permission
	 */
	BCnPermissionLevel getEmailNotificationEventFieldPermissionLevel();

}
