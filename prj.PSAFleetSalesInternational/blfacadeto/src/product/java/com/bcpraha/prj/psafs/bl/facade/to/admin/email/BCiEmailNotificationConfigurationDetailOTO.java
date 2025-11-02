package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiEmailNotificationConfigurationDetailOTO}
 * </p>
 * <p>
 * Description: Email notification configuration detail OTO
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
public interface BCiEmailNotificationConfigurationDetailOTO extends BCiOutputDataObject, BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * @return email notification configuration id
	 */
	@Nullable(BCcgTOConstraintMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_NULLABLE)
	BCcDataId getEmailNotificationConfigurationId();

	/**
	 * @return user
	 */
	@Nullable(BCcgTOConstraintMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.USER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getUser();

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
	 * @return email notification event group list
	 */
	@Valid
	List<BCiEmailNotificationEventGroupOTO> getEmailNotificationEventGroupList();

	/* Action permissions */

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getEmailNotificationConfigurationModificationPermissionLevel();

	/**
	 * @return deletion permission level
	 */
	BCnPermissionLevel getEmailNotificationConfigurationDeletionPermissionLevel();

}
