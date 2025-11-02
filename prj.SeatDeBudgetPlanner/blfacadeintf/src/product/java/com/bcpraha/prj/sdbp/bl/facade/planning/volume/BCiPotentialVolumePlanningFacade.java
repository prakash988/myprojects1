package com.bcpraha.prj.sdbp.bl.facade.planning.volume;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanTotalDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanValidationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionViewDescriptorOTO;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningFacade}
 * </p>
 * <p>
 * Description: Potential based volume planning facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 13:50
 */
@Validated
public interface BCiPotentialVolumePlanningFacade {

	/**
	 * @return potential volume overview overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanOverviewOTO getPotentialVolumePlanOverview();

	/**
	 * @param aPlanningInstrumentInputId monthly potential based volume plan
	 * @return data for new potential based volume plan OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewPotentialVolumePlanOTO getNewPotentialVolumePlan(@NotNull BCcDataId aPlanningInstrumentInputId);

	/**
	 * Creates potential based volume plan
	 *
	 * @param aNewPotentialBasedVolumePlanOTO new potential volume plan data
	 * @return potential volume plan id
	 */
	@NotNull
	BCcDataId createPotentialVolumePlan(@NotNull @Valid @ValidTO BCiNewPotentialVolumePlanITO aNewPotentialBasedVolumePlanOTO);

	/**
	 * @param aPotentialVolumePlanId the potential volume plan id
	 * @return detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanDetailOTO getPotentialVolumePlanDetail(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * Gets potential volume plan total data
	 *
	 * @param aPotentialVolumePlanId the potential volume plan id
	 * @param aSelectedPotentialVolumePlanningSectionIdList sections that are used for calculation
	 * @return total data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanTotalDataOTO getPotentialVolumePlanTotalData(
			@NotNull BCcDataId aPotentialVolumePlanId,
			List<BCcDataId> aSelectedPotentialVolumePlanningSectionIdList);

	/**
	 * Gets potential volume plan section data
	 *
	 * @param aPotentialVolumePlanningSectionId the potential volume planning section id
	 * @return section data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanningSectionDataOTO getPotentialVolumePlanningSectionData(@NotNull BCcDataId aPotentialVolumePlanningSectionId);

	/**
	 * Gets potential volume plan section data
	 *
	 * @param aPotentialVolumePlanId the potential volume plan id
	 * @return section data
	 */
	@NotNull
	@ValidTO
	BCiPotentialVolumePlanningSectionDataOTO getPotentialVolumePlanningSectionDataForNew(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * @param aPotentialVolumePlanningSectionId the potential volume planning section id
	 * @param aPotentialVolumePlanId the potential volume plan id
	 * @param aPlanningSectionType section type
	 * @param aCarModelItemList car model list
	 * @return changed potential volume planning section data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiChangedPotentialVolumePlanningSectionDataOTO getChangedPotentialVolumePlanningSectionData(
			BCcDataId aPotentialVolumePlanningSectionId,
			BCcDataId aPotentialVolumePlanId,
			@NotNull BCnPotentialVolumePlanningSectionType aPlanningSectionType,
			@NotNull @Valid @ValidTO List<BCiPotentialVolumePlanCarModelItemITO> aCarModelItemList);

	/**
	 * Creates potential volume planning section
	 *
	 * @param aNewPotentialVolumePlanningSectionITO potential volume planning section ITO
	 * @return potential volume planning section
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanningSectionViewDescriptorOTO createPotentialVolumePlanningSection(@NotNull @Valid @ValidTO BCiNewPotentialVolumePlanningSectionITO aNewPotentialVolumePlanningSectionITO);

	/**
	 * Modifies potential volume planning section
	 *
	 * @param aChangedPotentialVolumePlanningSectionITO changed potential volume planning section ITO
	 * @return descriptor
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanningSectionViewDescriptorOTO modifyPotentialVolumePlanningSection(@NotNull @Valid @ValidTO BCiChangedPotentialVolumePlanningSectionITO aChangedPotentialVolumePlanningSectionITO);

	/**
	 * Deletes volume planning section
	 *
	 * @param aPotentialVolumePlanningSectionId the potential volume planning section id
	 * @param aChangeTimestamp change timestamp
	 */
	void deletePotentialVolumePlanningSection(@NotNull BCcDataId aPotentialVolumePlanningSectionId, @NotNull Long aChangeTimestamp);

	/**
	 * Calculates potential volume plan data
	 *
	 * @param aPotentialVolumePlanId potential volume plan id
	 */
	void calculatePotentialVolumePlanData(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * Calculates potential volume plan data
	 *
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @return process ID
	 */
	String getCalculatePotentialVolumePlanDataAsyncProcess(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * Calculates potential volume plan data
	 *
	 * @param aPotentialVolumePlanningSectionId potential volume planning section id
	 */
	void calculatePotentialVolumePlanningSectionData(@NotNull BCcDataId aPotentialVolumePlanningSectionId);

	/**
	 * Calculates potential volume plan data
	 *
	 * @param aPotentialVolumePlanningSectionId potential volume planning section id
	 * @return process ID
	 */
	String getCalculatePotentialVolumePlanningSectionDataAsyncProcess(@NotNull BCcDataId aPotentialVolumePlanningSectionId);

	/**
	 * Validates potential volume plan
	 *
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanValidationResultOTO validatePotentialVolumePlan(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * Publish potential volume plan
	 *
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @param aForceUpdate force update
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanValidationResultOTO publishPotentialVolumePlan(@NotNull BCcDataId aPotentialVolumePlanId, boolean aForceUpdate);

	/**
	 * Freeze potential volume plan
	 *
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @param aForceUpdate force update
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPotentialVolumePlanValidationResultOTO freezePotentialVolumePlan(@NotNull BCcDataId aPotentialVolumePlanId, boolean aForceUpdate);

	/**
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @return document id identifying the stored document
	 */
	@NotNull
	String getPotentialVolumePlanReportAsyncProcess(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @return document id identifying the stored document
	 */
	@NotNull
	BCcDataId getPotentialVolumePlanReport(@NotNull BCcDataId aPotentialVolumePlanId);

	/* Support methods */

	/**
	 * @param aDataSourceType data source type
	 * @return available potential based volume planning list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePotentialVolumePlanList(@NotNull BCnDataSourceType aDataSourceType);

	/**
	 * Gets available customer category list
	 *
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @return available customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryList(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @return available nadin action list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<String> getAvailableNadinActionList(@NotNull BCcDataId aPotentialVolumePlanId);

	/**
	 * Gets available dealer list
	 *
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @return available dealer list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableDealerList(@NotNull BCcDataId aPotentialVolumePlanId);

}
