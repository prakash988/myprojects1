package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiEmailTemplateConfigurationDetailOTO}
 * </p>
 * <p>
 * Description: Financial Approval Email Configuration Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 11:27
 */
@PlTO
@BlTO
public interface BCiEmailTemplateConfigurationDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return email template configuration id
	 */
	@Nullable(BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_NULLABLE)
	BCcDataId getEmailTemplateConfigurationId();

	/**
	 * @return email template context
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_TYPE_NULLABLE)
	BCnEmailTemplateContext getEmailTemplateContext();

	/**
	 * @return email template type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_TYPE_NULLABLE)
	BCnEmailTemplateType getEmailTemplateType();

	/**
	 * @return market
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getMarket();

	/**
	 * @return language
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.LANGUAGE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getLanguage();

	/**
	 * @return subject
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_LENGTH)
	String getSubject();

	/**
	 * @return body
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_NULLABLE)
	String getBody();

	/**
	 * @return the created by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/* Action permissions */

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getEmailTemplateConfigurationModificationPermissionLevel();

	/**
	 * @return deletion permission level
	 */
	BCnPermissionLevel getEmailTemplateConfigurationDeletionPermissionLevel();
}
