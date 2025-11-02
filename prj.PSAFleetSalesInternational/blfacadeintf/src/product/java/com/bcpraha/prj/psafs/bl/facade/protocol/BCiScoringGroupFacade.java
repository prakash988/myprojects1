package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Date;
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
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiAvailableProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiChangedScoringGroupBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiNewScoringGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupHistoryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationAttributesITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupFacade}
 * </p>
 * <p>
 * Description: Scoring group facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2023 10:55
 */
@Validated
public interface BCiScoringGroupFacade {

	/**
	 * Get list of currently filtered scoring group and their total count.
	 *
	 * @param aDataFilter data filter
	 * @return scoring group browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupBrowseViewOTO getScoringGroupBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify scoring group grid configuration according to given view type.
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyScoringGroupGridConfiguration(
			@NotNull BCnScoringGroupGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting scoring group data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getScoringGroupBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets scoring group detail
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @return scoring group detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupDetailOTO getScoringGroupDetail(@NotNull BCcDataId aScoringGroupId);

	/**
	 * Gets scoring group detail
	 *
	 * @return scoring group detail
	 */
	@NotNull
	@ValidTO
	BCiScoringGroupDetailOTO getScoringGroupDetailForNew();

	/**
	 * Creates new scoring group
	 *
	 * @param aNewScoringGroupITO the input data
	 * @param aSkippedValidationList skipped validations
	 * @return identifier of the new scoring group
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupModificationResultOTO createScoringGroup(
			@NotNull @Valid @ValidTO BCiNewScoringGroupITO aNewScoringGroupITO,
			List<String> aSkippedValidationList);

	/**
	 * Deletes scoring group
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteScoringGroup(@NotNull BCcDataId aScoringGroupId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets scoring group base data
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @return scoring group base data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupBaseDataOTO getScoringGroupBaseData(@NotNull BCcDataId aScoringGroupId);

	/**
	 * Gets scoring group base data
	 *
	 * @return scoring group base data
	 */
	@NotNull
	@ValidTO
	BCiScoringGroupBaseDataOTO getScoringGroupBaseDataForNew();

	/**
	 * Modifies scoring group base data
	 *
	 * @param aChangedScoringGroupBaseDataITO the input data
	 * @param aSkippedValidationList skipped validations
	 * @return result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupModificationResultOTO modifyScoringGroupBaseData(
			@NotNull @Valid @ValidTO BCiChangedScoringGroupBaseDataITO aChangedScoringGroupBaseDataITO,
			List<String> aSkippedValidationList);

	/**
	 * Validates scoring group attributes
	 *
	 * @param aScoringGroupValidationAttributesITO attributes
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupValidationResultOTO validateScoringGroupAttributes(@NotNull @Valid @ValidTO BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO);

	/**
	 * Gets available protocol types
	 *
	 * @param aScoringGroupValidationAttributesITO scoring group data ITO
	 * @return available protocol types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAvailableProtocolTypeItemOTO> getAvailableProtocolTypeList(@NotNull @Valid @ValidTO BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO);

	/**
	 * Adds scoring group protocol types
	 *
	 * @param aScoringGroupValidationAttributesITO scoring group data
	 * @param aProtocolBaseConditionIdList new base condition ids
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupProtocolTypeModificationResultOTO addScoringGroupProtocolTypes(
			@NotNull @Valid @ValidTO BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO,
			List<BCcDataId> aProtocolBaseConditionIdList);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupState state
	 * @param aChangeTimeStamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO modifyScoringGroupState(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull BCnScoringGroupState aScoringGroupState,
			@NotNull Long aChangeTimeStamp);

	/**
	 * @param aScoringGroupId scoring group id
	 * @return scoring group history data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupHistoryDataOTO getScoringGroupHistoryData(@NotNull BCcDataId aScoringGroupId);

	/**
	 * Updates Scoring Groups
	 */
	void updateScoringGroups();

	/* Scoring group car model */

	/**
	 * Get list of currently filtered scoring group car models and their total count.
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aReferenceDate if null default reference date is used (e.g. today)
	 * @param aDataFilter scoring group car model data filter
	 * @return view for scoring group model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupCarModelBrowseViewOTO getScoringGroupCarModelBrowseView(
			@NotNull BCcDataId aScoringGroupId,
			Date aReferenceDate,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify scoring group car model grid configuration according to given view type.
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aViewType scoring group car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringGroupCarModelGridConfigurationOTO modifyScoringGroupCarModelGridConfiguration(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull BCnScoringGroupCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aReferenceDate reference date
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getScoringGroupCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull Date aReferenceDate,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @param aMarketId market id
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aMarketId);

	/**
	 * @param aScoringGroupId scoring group id
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @return available car model set
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelSetList(
			BCcDataId aScoringGroupId,
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantList();

	/**
	 * @param aScoringGroupId scoring group is
	 * @return available scoring group state list
	 */
	@NotNull
	List<BCnScoringGroupState> getAvailableScoringGroupStateList(@NotNull BCcDataId aScoringGroupId);

}
