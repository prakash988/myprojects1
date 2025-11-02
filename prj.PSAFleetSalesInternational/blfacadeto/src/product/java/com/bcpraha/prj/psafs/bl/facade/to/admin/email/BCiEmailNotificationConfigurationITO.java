package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiEmailNotificationConfigurationITO}
 * </p>
 * <p>
 * Description: Email notification configuration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:26
 */
@PlTO
public interface BCiEmailNotificationConfigurationITO extends BCiInputDataObject {

	/**
	 * @return user id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.USER_ID_NULLABLE)
	BCcDataId getUserId();

	/**
	 * @return email
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return email
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return event type list
	 */
	@Nullable(false)
	List<BCnEmailNotificationEventType> getEmailNotificationEventTypeList();

}
