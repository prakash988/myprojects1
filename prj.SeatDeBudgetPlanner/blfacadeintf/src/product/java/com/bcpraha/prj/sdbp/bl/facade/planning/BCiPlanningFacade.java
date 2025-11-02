package com.bcpraha.prj.sdbp.bl.facade.planning;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiChangedForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiChangedMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiNewForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiNewMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetVisitHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningYearItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPublishedPlanningSheetItemOTO;

/**
 * <p>
 * Title: {@link BCiPlanningFacade}
 * </p>
 * <p>
 * Description: Planning Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.08.2021 7:26
 */
@Validated
public interface BCiPlanningFacade {

	/**
	 * Gets Planning Data OTO
	 *
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @return planning data OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningDataOTO getPlanningData(BCcDataId aPlanningTreeConfigurationId);

	/**
	 * Gets the list of published planning sheets
	 * @return the list of published planning sheets
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiPublishedPlanningSheetItemOTO> getPublishedPlanningSheetItemList();

	/**
	 * Gets list of planning items
	 *
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @param aParentItemType parent item type
	 * @param aParentItemId parent item id
	 * @return list of planning items
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiPlanningTreeItemOTO> getPlanningItems(
			@NotNull BCcDataId aPlanningTreeConfigurationId,
			@NotNull BCnPlanningItemType aParentItemType,
			@NotNull BCcDataId aParentItemId);

	/**
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @param aPlanningItemType planning item type
	 * @param aPlanningItemId planning item id
	 */
	void collapsePlanningItem(
			@NotNull BCcDataId aPlanningTreeConfigurationId,
			@NotNull BCnPlanningItemType aPlanningItemType,
			@NotNull BCcDataId aPlanningItemId);

	/**
	 * Creates planning year
	 *
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @return planning year item OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningYearItemOTO createNextPlanningYear(@NotNull BCcDataId aPlanningTreeConfigurationId);

	/**
	 * Creates monthly planning instrument input
	 *
	 * @param aNewMonthlyPlanningInstrumentInputITO new monthly planning instrument input ITO
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @return monthly planning instrument input item OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMonthlyPlanningInstrumentInputItemOTO createMonthlyPlanningInstrumentInput(
			@NotNull @Valid @ValidTO BCiNewMonthlyPlanningInstrumentInputITO aNewMonthlyPlanningInstrumentInputITO,
			@NotNull BCcDataId aPlanningTreeConfigurationId);

	/**
	 * Modifies monthly planning instrument input
	 *
	 * @param aChangedMonthlyPlanningInstrumentInputITO changed monthly planning instrument input ITO
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @return monthly planning instrument input item OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMonthlyPlanningInstrumentInputItemOTO modifyMonthlyPlanningInstrumentInput(
			@NotNull @Valid @ValidTO BCiChangedMonthlyPlanningInstrumentInputITO aChangedMonthlyPlanningInstrumentInputITO,
			@NotNull BCcDataId aPlanningTreeConfigurationId);

	/**
	 * Creates forecast planning instrument input
	 *
	 * @param aNewForecastPlanningInstrumentInputITO new forecast planning instrument input ITO
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @return forecast planning instrument input item OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForecastPlanningInstrumentInputItemOTO createForecastPlanningInstrumentInput(
			@NotNull @Valid @ValidTO BCiNewForecastPlanningInstrumentInputITO aNewForecastPlanningInstrumentInputITO,
			@NotNull BCcDataId aPlanningTreeConfigurationId);

	/**
	 * Modifies forecast planning instrument input
	 *
	 * @param aChangedForecastPlanningInstrumentInputITO changed forecast planning instrument input ITO
	 * @param aPlanningTreeConfigurationId planning tree configuration id
	 * @return forecast planning instrument input item OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForecastPlanningInstrumentInputItemOTO modifyForecastPlanningInstrumentInput(
			@NotNull @Valid @ValidTO BCiChangedForecastPlanningInstrumentInputITO aChangedForecastPlanningInstrumentInputITO,
			@NotNull BCcDataId aPlanningTreeConfigurationId);

	/**
	 * @param aPlanningSheetId planning sheet id
	 * @param aFavourite favourite
	 */
	void setPlanningSheetFavouriteFlag(@NotNull BCcDataId aPlanningSheetId, boolean aFavourite);

	/**
	 * @param aPlanningSheetId planning sheet id
	 * @return planning sheet visit history item list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiPlanningSheetVisitHistoryItemOTO> visitPlanningSheet(@NotNull BCcDataId aPlanningSheetId);
}
