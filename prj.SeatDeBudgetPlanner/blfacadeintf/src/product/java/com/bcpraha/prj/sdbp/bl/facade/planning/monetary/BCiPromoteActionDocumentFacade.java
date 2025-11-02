package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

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
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionDocumentGridViewType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiChangedPromoteActionDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCiNewDataDocumentITO;

/**
 * <p>
 * Title: {@link BCiPromoteActionDocumentFacade}
 * </p>
 * <p>
 * Description: Promote action document
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 1:24 PM
 */
@Validated
public interface BCiPromoteActionDocumentFacade {

	/**
	 * Gets promote action document browse view
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aDataFilter data filter
	 * @return promote action browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionDocumentBrowseViewOTO getPromoteActionDocumentBrowseView(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify  grid configuration according to given view type.
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPromoteActionDocumentGridConfiguration(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull BCnPromoteActionDocumentGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aPromoteActionId promote action ID
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPromoteActionDocumentBrowseExportAsyncProcess(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aPromoteActionId promote action ID
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getPromoteActionDocumentBrowseExport(@NotNull BCcDataId aPromoteActionId, @NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aPromoteActionDocumentId promote action document ID
	 * @return promote action document detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionDocumentDetailOTO getPromoteActionDocumentDetail(@NotNull BCcDataId aPromoteActionDocumentId);

	/**
	 * @param aPromoteActionVersionId promote action version ID
	 * @return promote action document detail OTO
	 */
	@NotNull
	@ValidTO
	BCiPromoteActionDocumentDetailOTO getPromoteActionDocumentDetailForNewDocument(@NotNull BCcDataId aPromoteActionVersionId);

	/**
	 * @param aNewPromoteActionDocumentITO new promote action document ITO
	 * @return ID of the inserted document
	 */
	@NotNull
	BCcDataId createPromoteActionDocument(@NotNull @Valid @ValidTO BCiNewDataDocumentITO aNewPromoteActionDocumentITO);

	/**
	 * @param aChangedPromoteActionDocumentITO changed document ITO
	 */
	void modifyPromoteActionDocument(@NotNull @Valid @ValidTO BCiChangedPromoteActionDocumentITO aChangedPromoteActionDocumentITO);

	/**
	 * @param aPromoteActionDocumentId promote action document ID
	 * @param aChangeTimestamp change timestamp
	 */
	void deletePromoteActionDocument(@NotNull BCcDataId aPromoteActionDocumentId, @NotNull Long aChangeTimestamp);

	/**
	 * @param aPromoteActionId promote action id
	 * @return available promote action version list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionVersionList(@NotNull BCcDataId aPromoteActionId);

}
