package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationAnalysisCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisTreeItemType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisFacade}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.11.2023 14:51
 */
@Validated
public interface BCiProtocolSolicitationAnalysisFacade {

	/* The protocol solicitation analysis filter and grid */

	/**
	 * Gets the protocol solicitation analysis filter
	 *
	 * @param aProtocolSolicitationAnalysisFilterITO the protocol solicitation analysis filter
	 * @return the protocol solicitation analysis filter
	 */
	@NotNull
	@ValidTO
	BCiProtocolSolicitationAnalysisFilterOTO getProtocolSolicitationAnalysisFilter(@Valid @ValidTO BCiProtocolSolicitationAnalysisFilterITO aProtocolSolicitationAnalysisFilterITO);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request (optional)
	 * @param aDataFilter the data filter
	 * @return view for protocol authorization  car model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO getProtocolSolicitationAnalysisCarModelBrowseView(
			@NotNull BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request (optional)
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid filter
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO modifyProtocolSolicitationAnalysisCarModelGridConfiguration(
			@NotNull BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			@NotNull BCnProtocolSolicitationAnalysisCarModelGridViewType aViewType,
			@ValidTO @NotNull @Valid BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Creates the asynchronous process for exporting protocol solicitation analysis car model grid data
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request (optional)
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);


	/* Tree analysis */

	/**
	 * Gets protocol solicitation analysis tree data
	 *
	 * @param aScoringGroupId the scoring group id
	 * @return tree data
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiProtocolSolicitationAnalysisTreeDataOTO getProtocolSolicitationAnalysisTreeData(@NotNull BCcDataId aScoringGroupId);

	/**
	 * Gets protocol solicitation analysis tree item list
	 *
	 * @param aScoringGroupId the scoring group id
	 * @param aCarModelId car model id
	 * @param aParentItemType parent item type (parent type - it defines the item entity)
	 * @param aParentItemId parent item id (id of related entity)
	 * @return analysis tree item list
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiProtocolSolicitationAnalysisTreeItemOTO> getProtocolSolicitationAnalysisTreeItemList(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull BCcDataId aCarModelId,
			@NotNull BCnProtocolSolicitationAnalysisTreeItemType aParentItemType,
			@NotNull BCcDataId aParentItemId);

	/* Scoring group change request */

	/**
	 * Creates scoring group change request
	 *
	 * @param aScoringGroupChangeRequestITO the scoring group change request data
	 * @return ID of the new change request
	 */
	@NotNull
	BCcDataId createScoringGroupChangeRequest(@NotNull @Valid @ValidTO BCiScoringGroupChangeRequestITO aScoringGroupChangeRequestITO);

	/**
	 * Gets data for change request approval
	 *
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group
	 * @return scoring group change request approval data
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiScoringGroupChangeRequestExecutionDataOTO getScoringGroupChangeRequestExecutionData(@NotNull BCcDataId aScoringGroupChangeRequestId);

	/**
	 * Approve scoring group change request
	 *
	 * @param aScoringGroupChangeRequestExecutionDataITO scoring group change request approval data ITO
	 * @return modification result
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiModificationResultOTO executeScoringGroupChangeRequest(@NotNull @Valid @ValidTO BCiScoringGroupChangeRequestExecutionDataITO aScoringGroupChangeRequestExecutionDataITO);

	/**
	 * Deletes scoring group change request
	 *
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group
	 * @param aChangeTimestamp change timestamp
	 */
	void cancelScoringGroupChangeRequest(@NotNull BCcDataId aScoringGroupChangeRequestId, @NotNull Long aChangeTimestamp);

	/**
	 * Modifies scoring group change request car model discount
	 *
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request
	 * @param aScoringGroupProtocolTypeId the identifier of the scoring group protocol type id
	 * @param aCarModelId the identifier of the car model
	 * @param aDiscount discount
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiScoringGroupChangeRequestCarModelModificationResultOTO modifyScoringGroupChangeRequestCarModelDiscount(
			@NotNull BCcDataId aScoringGroupChangeRequestId,
			@NotNull BCcDataId aScoringGroupProtocolTypeId,
			@NotNull BCcDataId aCarModelId,
			@Min(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT) @Max(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT) BigDecimal aDiscount,
			Long aChangeTimestamp);

	/**
	 * Updates protocol solicitation analysis data
	 */
	void updateProtocolSolicitationAnalysisData();

	/* Support methods */

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @param aMarketId the market id
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aMarketId);

	/**
	 * @param aMarketId the market id
	 * @param aMandantId the mandant id
	 * @return available scoring group list
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableScoringGroupList(@NotNull BCcDataId aMarketId, @NotNull BCcDataId aMandantId);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @return available car model sets
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelSetList(@NotNull BCcDataId aScoringGroupId);

}
