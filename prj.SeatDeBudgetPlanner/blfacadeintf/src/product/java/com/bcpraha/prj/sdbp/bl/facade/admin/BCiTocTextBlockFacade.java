package com.bcpraha.prj.sdbp.bl.facade.admin;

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
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiChangedTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiNewTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockPromoteActionBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiTocTextBlockFacade}
 * </p>
 * <p>
 * Description: TOC text block facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 12:13
 */
@Validated
public interface BCiTocTextBlockFacade {

	/**
	 * Gets TOC text block browse view
	 *
	 * @param aDataFilter data filter
	 * @return baseline budget browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTocTextBlockBrowseViewOTO getTocTextBlockBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
	BCiGridConfigurationOTO modifyTocTextBlockGridConfiguration(
			@NotNull BCnTocTextBlockGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getTocTextBlockBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getTocTextBlockBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aTocTextBlockId baseline budget ID
	 * @return baseline budget detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTocTextBlockDetailOTO getTocTextBlockDetail(@NotNull BCcDataId aTocTextBlockId);

	/**
	 * @param aSourceTocTextBlockId source baseline budget id
	 * @return baseline budget detail OTO for new baseline budget
	 */
	@NotNull
	@ValidTO
	BCiTocTextBlockDetailOTO getTocTextBlockDetailForNew(BCcDataId aSourceTocTextBlockId);

	/**
	 * @param aNewTocTextBlockITO new baseline budget ITO
	 * @return Identifier of just created baseline budget
	 */
	@NotNull
	BCcDataId createTocTextBlock(@NotNull @Valid @ValidTO BCiNewTocTextBlockITO aNewTocTextBlockITO);

	/**
	 * @param aChangedTocTextBlockITO changed baseline budget ITO
	 */
	void modifyTocTextBlock(@NotNull @Valid @ValidTO BCiChangedTocTextBlockITO aChangedTocTextBlockITO);

	/**
	 * @param aTocTextBlockId baseline budget ID
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteTocTextBlock(@NotNull BCcDataId aTocTextBlockId, @NotNull Long aChangeTimestamp);

	/* TOC text block promote action browse */

	/**
	 * Gets TOC text block browse view
	 *
	 * @param aTocTextBlockId the identifier of the TOC text block
	 * @param aDataFilter data filter
	 * @return the TOC text block promote action browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTocTextBlockPromoteActionBrowseViewOTO getTocTextBlockPromoteActionBrowseView(
			@NotNull BCcDataId aTocTextBlockId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
	BCiGridConfigurationOTO modifyTocTextBlockPromoteActionGridConfiguration(
			@NotNull BCnTocTextBlockPromoteActionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aTocTextBlockId the identifier of the TOC text block
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getTocTextBlockPromoteActionBrowseExportAsyncProcess(
			@NotNull BCcDataId aTocTextBlockId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aTocTextBlockId the identifier of the TOC text block
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getTocTextBlockPromoteActionBrowseExport(
			@NotNull BCcDataId aTocTextBlockId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* Support methods */

	/**
	 * @return available toc category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableTocCategoryList();

	/**
	 * @return the available toc category list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterTocCategoryList();

}
