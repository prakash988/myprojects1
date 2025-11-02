package com.bcpraha.prj.psafs.bl.facade.protocol;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringKpiValueGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiChangedScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiNewScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueValidationResultOTO;

/**
 * <p>
 * Title: {@link BCiScoringKpiFacade}
 * </p>
 * <p>
 * Description: Scoring kpi facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2023 14:56
 */
@Validated
public interface BCiScoringKpiFacade {

	/**
	 * Get list of currently filtered scoring kpi value.
	 *
	 * @param aDataFilter data filter
	 * @return scoring kpi value browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringKpiValueBrowseViewOTO getScoringKpiValueBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify scoring kpi value grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyScoringKpiValueGridConfiguration(
			@NotNull BCnScoringKpiValueGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting scoring kpi value data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getScoringKpiValueBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets scoring kpi value detail
	 *
	 * @param aScoringKpiValueId the identifier of the scoring kpi value
	 * @return scoring kpi value detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringKpiValueDetailOTO getScoringKpiValueDetail(@NotNull BCcDataId aScoringKpiValueId);

	/**
	 * Gets scoring kpi value detail
	 *
	 * @return scoring kpi value detail
	 */
	@NotNull
	@ValidTO
	BCiScoringKpiValueDetailOTO getScoringKpiValueDetailForNew();

	/**
	 * Creates new scoring kpi value
	 *
	 * @param aNewScoringKpiValueITO the input data
	 * @return identifier of the  new scoring kpi value
	 */
	@NotNull
	BCcDataId createScoringKpiValue(@NotNull @Valid @ValidTO BCiNewScoringKpiValueITO aNewScoringKpiValueITO);

	/**
	 * Modifies promo code
	 *
	 * @param aChangedScoringKpiValueITO the input
	 * @return identifier of new scoring kpi value
	 */
	@NotNull
	BCcDataId modifyScoringKpiValue(@NotNull @Valid @ValidTO BCiChangedScoringKpiValueITO aChangedScoringKpiValueITO);

	/**
	 * Deletes promo code
	 *
	 * @param aScoringKpiValueId the identifier of the scoring kpi value
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteScoringKpiValue(@NotNull BCcDataId aScoringKpiValueId, @NotNull Long aChangeTimestamp);

	/**
	 * @param aMarketId market id
	 * @param aScoringKpiType scoring kpi type
	 * @param aScoringKpiValueId kpi value id
	 * @param aVolumeFrom volume from
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiScoringKpiValueValidationResultOTO validateScoringKpiValueAttributes(
			@NotNull BCcDataId aMarketId,
			@NotNull BCnScoringKpiType aScoringKpiType,
			BCcDataId aScoringKpiValueId,
			Integer aVolumeFrom);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

}
