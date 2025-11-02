package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetITO}
 * </p>
 * <p>
 * Description: Baseline budget ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.01.2021 17:17
 */
@PlTO
public interface BCiBaselineBudgetITO extends BCiInputDataObject {

	/**
	 * @return planning year id
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	BCcDataId getPlanningYearId();

	/**
	 * @return car brand
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_BRAND_NULLABLE)
	BCnCarBrand getCarBrand();

	/**
	 * @return baseline budget name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_LENGTH)
	String getBaselineBudgetName();

	/**
	 * @return description
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/**
	 * @return baseline budget planning document
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DOCUMENT_ID_NULLABLE)
	BCcDataId getBaselineBudgetPlanDocumentId();

}
