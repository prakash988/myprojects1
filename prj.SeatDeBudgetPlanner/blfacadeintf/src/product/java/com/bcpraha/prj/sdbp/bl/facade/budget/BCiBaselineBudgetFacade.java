package com.bcpraha.prj.sdbp.bl.facade.budget;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBaselineBudgetGridViewType;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiChangedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiCopiedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiNewBaselineBudgetITO;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetFacade}
 * </p>
 * <p>
 * Description: Baseline budget
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 16:55:00
 */
@Validated
public interface BCiBaselineBudgetFacade {

	/**
	 * Gets baseline budget browse view
	 *
	 * @param aDataFilter data filter
	 * @return baseline budget browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBaselineBudgetBrowseViewOTO getBaselineBudgetBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify  grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBaselineBudgetGridConfiguration(
			@NotNull BCnBaselineBudgetGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBaselineBudgetBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getBaselineBudgetBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @return base budget overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBaselineBudgetOverviewOTO getBaselineBudgetOverview();

	/**
	 * @param aBaselineBudgetId baseline budget ID
	 * @return baseline budget detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBaselineBudgetDetailOTO getBaselineBudgetDetail(@NotNull BCcDataId aBaselineBudgetId);

	/**
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @param aIsCopy is copied baseline budget (as opposed to creating a new version from a source)
	 * @return baseline budget detail OTO for new baseline budget
	 */
	@NotNull
	@ValidTO
	BCiBaselineBudgetDetailOTO getBaselineBudgetDetailForNew(BCcDataId aSourceBaselineBudgetId, boolean aIsCopy);

	/**
	 * @param aNewBaselineBudgetITO new baseline budget ITO
	 * @return Identifier of just created baseline budget
	 */
	@NotNull
	BCcDataId createBaselineBudget(@NotNull @Valid @ValidTO BCiNewBaselineBudgetITO aNewBaselineBudgetITO);

	/**
	 * @param aCopiedBaselineBudgetITO copied baseline budget EO
	 * @return Identifier of just created baseline budget
	 */
	@NotNull
	BCcDataId copyBaselineBudget(@NotNull @Valid @ValidTO BCiCopiedBaselineBudgetITO aCopiedBaselineBudgetITO);

	/**
	 * @param aChangedBaselineBudgetITO changed baseline budget ITO
	 */
	void modifyBaselineBudget(@NotNull @Valid @ValidTO BCiChangedBaselineBudgetITO aChangedBaselineBudgetITO);

	/**
	 * @param aBaselineBudgetId baseline budget ID
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteBaselineBudget(@NotNull BCcDataId aBaselineBudgetId, @NotNull Long aChangeTimestamp);

	/**
	 * Get identifier to the generated baseline budget plan template.
	 *
	 * @param aBaselineBudgetId the identifier of the baseline budget
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getBaselineBudgetPlanTemplate(@NotNull BCcDataId aBaselineBudgetId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aBaselineBudgetId the identifier of the baseline budget
	 * @return process ID
	 */
	@NotNull
	String getBaselineBudgetPlanTemplateAsyncProcess(@NotNull BCcDataId aBaselineBudgetId);


	/* Support methods */

	/**
	 * Gets available planning year list for detail
	 *
	 * @return available planning year list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePlanningYearList();

	/**
	 * Gets available car brand list
	 *
	 * @return available car brand list
	 */
	@NotNull
	List<BCnCarBrand> getAvailableCarBrandList();

	/**
	 * Gets available planning year list for grid
	 *
	 * @return available planning year list
	 */
	@NotNull
	List<Integer> getAvailableFilterPlanningYearList();

}
