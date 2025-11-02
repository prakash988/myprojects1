package com.bcpraha.prj.sdsc.bl.facade.community;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnHighlightGridViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiChangedHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightOTO;

/**
 * <p>
 * Title: {@link BCiHighlightFacade}
 * </p>
 * <p>
 * Description: Highlight facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 9:34
 */
@Validated
public interface BCiHighlightFacade {

	/**
	 * Gets highlight
	 *
	 * @param aHighlightId the identifier of the highlight
	 * @return highlight
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiHighlightOTO getHighlight(@NotNull BCcDataId aHighlightId);

	/**
	 * Modifies the highlight list view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyHighlightListViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets highlight browse view
	 *
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiHighlightBrowseViewOTO getHighlightBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyHighlightGridConfiguration(
			@NotNull BCnHighlightGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getHighlightBrowseExportAsyncProcess(
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets highlight configuration
	 *
	 * @param aHighlightId the identifier of the highlight
	 * @return highlight configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiHighlightConfigurationOTO getHighlightConfiguration(@NotNull BCcDataId aHighlightId);

	/**
	 * Gets highlight configuration for new highlight
	 *
	 * @return highlight configuration
	 */
	@NotNull
	@ValidTO
	BCiHighlightConfigurationOTO getHighlightConfigurationDataForNewHighlight();

	/**
	 * Create new highlight
	 *
	 * @param aHighlightITO the highlight data
	 * @param aImageITO the image data
	 * @return identifier of the new highlight
	 */
	@NotNull
	BCcDataId createNewHighlight(@NotNull @Valid @ValidTO BCiHighlightITO aHighlightITO, @NotNull @Valid @ValidTO BCiDocumentITO aImageITO);

	/**
	 * Modifies highlight
	 *
	 * @param aChangedHighlightITO the highlight data
	 * @param aImageITO the image data
	 */
	void modifyHighlight(
			@NotNull @Valid @ValidTO BCiChangedHighlightITO aChangedHighlightITO,
			@Valid @ValidTO BCiDocumentITO aImageITO);

	/**
	 * Deletes highlight
	 *
	 * @param aHighlightId the identifier of the highlight
	 * @param aChangeTimestamp the changeTimestamp
	 */
	void deleteHighlight(@NotNull BCcDataId aHighlightId, @NotNull Long aChangeTimestamp);
}
