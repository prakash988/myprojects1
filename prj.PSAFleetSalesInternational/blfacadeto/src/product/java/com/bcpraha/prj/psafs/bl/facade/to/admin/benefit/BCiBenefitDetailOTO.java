package com.bcpraha.prj.psafs.bl.facade.to.admin.benefit;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiBenefitDetailOTO}
 * </p>
 * <p>
 * Description: Benefit Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 12:12
 */
@PlTO
@BlTO
public interface BCiBenefitDetailOTO extends BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * Gets benefit id.
	 *
	 * @return the benefit id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_ID_NULLABLE)
	BCcDataId getBenefitId();

	/**
	 * Gets benefit code.
	 *
	 * @return the benefit code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_LENGTH)
	String getBenefitCode();

	/**
	 * Gets benefit name.
	 *
	 * @return the benefit name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	String getBenefitName();

	/**
	 * Gets default description.
	 *
	 * @return the default description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.DEFAULT_DESCRIPTION_NULLABLE)
	String getDefaultDescription();

	/**
	 * @return the created by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_BENEFIT_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();


	/* Action permissions */

	/**
	 * Indicates whether benefit can be modified or not
	 *
	 * @return permission level for the benefit modification
	 */
	BCnPermissionLevel getBenefitModificationPermissionLevel();

	/**
	 * Indicates whether benefit be deleted or not
	 *
	 * @return permission level for the benefit deletion
	 */
	BCnPermissionLevel getBenefitDeletionPermissionLevel();
}
