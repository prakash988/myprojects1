package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalBankActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalIncentiveActionGridViewType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCiExternalBankActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCiExternalIncentiveActionBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiExternalActionFacade}
 * </p>
 * <p>
 * Description: External system facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 16:28
 */
@Validated
public interface BCiExternalActionFacade {

	/* External incentive action */

	/**
	 * Get list of currently filtered external incentive actions and total count of available external incentive  actions.
	 *
	 * @param aPromoteActionId the identifier of the promote  action
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalIncentiveActionBrowseViewOTO getExternalIncentiveActionBrowseView(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyExternalIncentiveActionGridConfiguration(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull BCnExternalIncentiveActionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getExternalIncentiveActionBrowseExportAsyncProcess(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getExternalIncentiveActionBrowseExport(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* External bank action */

	/**
	 * Get list of currently filtered external bank actions and total count of available external bank  actions.
	 *
	 * @param aPromoteActionId the identifier of the promote  action
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalBankActionBrowseViewOTO getExternalBankActionBrowseView(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyExternalBankActionGridConfiguration(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull BCnExternalBankActionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getExternalBankActionBrowseExportAsyncProcess(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getExternalBankActionBrowseExport(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);


	/* Promote action external data */

	/**
	 * Creates an asynchronous external action update task
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 * @return process ID
	 */
	@NotNull
	String getUpdateExternalActionDataAsyncProcess(@NotNull BCcDataId aPromoteActionId);

	/**
	 * Updates external action data
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 */
	void updateExternalActionData(@NotNull BCcDataId aPromoteActionId);

	/**
	 * Updates all external action data
	 */
	void updateAllExternalActionData();
}
