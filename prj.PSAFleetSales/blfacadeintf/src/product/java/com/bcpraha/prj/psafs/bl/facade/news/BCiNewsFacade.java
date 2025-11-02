package com.bcpraha.prj.psafs.bl.facade.news;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnNewsGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiChangedNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsOverviewOTO;

/**
 * <p>
 * Title: {@link BCiNewsFacade}
 * </p>
 * <p>
 * Description: News facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 13.2.2013 9:21:15
 */
@Validated
public interface BCiNewsFacade {

	/**
	 * Get list of currently filtered news and total count of available news.
	 *
	 * @param aDataFilter news data filter
	 * @return view for news data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewsBrowseViewOTO getNewsBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType news view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyNewsGridConfiguration(@NotNull BCnNewsGridViewType aViewType, @NotNull @Valid @ValidTO  BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getNewsBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getNewsBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets news overview for currently logged user
	 *
	 * @return news overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewsOverviewOTO getNewsOverview();

	/**
	 * Gets the detail of the "news"
	 *
	 * @param aNewsId Identifier of the news
	 * @return detail of the "news"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewsDetailOTO getNewsDetail(@NotNull BCcDataId aNewsId);

	/**
	 * Gets the document ID attached to the news
	 *
	 * @param aNewsId Identifier of the news
	 * @return document ID
	 */
	@NotNull
	BCcDataId getNewsDocumentId(@NotNull BCcDataId aNewsId);

	/**
	 * Gets the default values for creation of the new "news"
	 *
	 * @return detail of the "news"
	 */
	@NotNull
	@ValidTO
	BCiNewsDetailOTO getNewsDetailForNewNews();

	/**
	 * Creates new "news"
	 *
	 * @param aNewNewsITO New "news" data
	 * @return Identifier of the new "news"
	 */
	@NotNull
	BCcDataId createNews(@NotNull @Valid @ValidTO BCiNewNewsITO aNewNewsITO);

	/**
	 * Modifies existing "news"
	 *
	 * @param aChangedNewsITO Changed news data
	 */
	void modifyNews(@NotNull @Valid @ValidTO BCiChangedNewsITO aChangedNewsITO);

	/**
	 * Deletes existing "news"
	 *
	 * @param aNewsId Identifier of the "news"
	 */
	void deleteNews(@NotNull BCcDataId aNewsId);

	/**
	 * @return list of available user role list
	 */
	@NotNull
	List<BCnUserRole> getAvailableUserRoleList();

}
