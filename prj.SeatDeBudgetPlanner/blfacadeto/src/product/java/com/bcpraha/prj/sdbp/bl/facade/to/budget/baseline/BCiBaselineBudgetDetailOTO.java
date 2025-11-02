package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetDetailOTO}
 * </p>
 * <p>
 * Description: Baseline budget detail.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 24.1.2021 17:15:00
 */
@PlTO
@BlTO
public interface BCiBaselineBudgetDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the baseline budget
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_ID_NULLABLE)
	BCcDataId getBaselineBudgetId();

	/**
	 * @return planning year
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, Integer> getPlanningYear();

	/**
	 * @return the car brand
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_BRAND_NULLABLE)
	BCnCarBrand getCarBrand();

	/**
	 * @return the baseline budget name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_LENGTH)
	String getBaselineBudgetName();

	/**
	 * @return the version number
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.VERSION_NUMBER_NULLABLE)
	Integer getVersionNumber();

	/**
	 * @return the description
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/**
	 * @return the baseline budget document (already uploaded)
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DOCUMENT_ID_NULLABLE)
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getBaselineBudgetPlanDocument();

	/**
	 * @return baseline budget plan data
	 */
	@Valid
	BCiBaselineBudgetPlanDataOTO getBaselineBudgetPlanData();

	/**
	 * @return created by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/* Activity permissions */

	/**
	 * @return permission level for baseline budget creation
	 */
	BCnPermissionLevel getBaselineBudgetVersionCreationPermissionLevel();

	/**
	 * @return permission level for baseline budget copying
	 */
	BCnPermissionLevel getBaselineBudgetVersionCopyingPermissionLevel();

	/**
	 * Indicates whether "baseline budget" can be modified or not
	 *
	 * @return permission level for the "baseline budget" modification
	 */
	BCnPermissionLevel getBaselineBudgetModificationPermissionLevel();

	/**
	 * Indicates whether "baseline budget" can be deleted or not
	 *
	 * @return permission level for the "baseline budget" deletion
	 */
	BCnPermissionLevel getBaselineBudgetDeletionPermissionLevel();

	/**
	 * @return permission level for generation of the baseline budget plan template
	 */
	BCnPermissionLevel getBaselineBudgetPlanTemplateGenerationPermissionLevel();

	/* Field permissions */

	/**
	 * @return permission level for baseline budget planning year modification
	 */
	BCnPermissionLevel getBaselineBudgetPlanningYearModificationPermissionLevel();

	/**
	 * @return permission level for baseline budget name modification
	 */
	BCnPermissionLevel getBaselineBudgetNameModificationPermissionLevel();

	/**
	 * @return permission level for baseline budget car brand modification
	 */
	BCnPermissionLevel getBaselineBudgetCarBrandModificationPermissionLevel();

	/**
	 * @return permission level for baseline budget description modification
	 */
	BCnPermissionLevel getBaselineBudgetDescriptionModificationPermissionLevel();

	/**
	 * @return permission level for modification of the budget plan document
	 */
	BCnPermissionLevel getBaselineBudgetPlanDocumentModificationPermissionLevel();

}
