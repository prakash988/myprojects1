package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchHistoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultViewOTO;

/**
 * <p>
 * Title: {@link BCiSearchFacade}
 * </p>
 * <p>
 * Description: Search facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 13:30
 */
@Validated
public interface BCiSearchFacade {

	/**
	 * Gets search result view
	 *
	 * @param aSearchForumArticles search forum articles flag
	 * @param aSearchMembers search members flag
	 * @return search result view
	 */
	@NotNull
	@Valid
	@ValidTO
	@Deprecated  /* classic only */
	BCiSearchResultViewOTO getSearchResultView(Boolean aSearchForumArticles, Boolean aSearchMembers);

	/**
	 * Modifies the search result view configuration
	 *
	 * @param aSearchForumArticles the flag indicating whether the search in forum articles is supported
	 * @param aSearchGalleries the flag indicating whether the search in galleires data is supported
	 * @param aSearchMembers the flag indicating whether the search in member data is supported
	 * @param aSearchQuery the search query
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifySearchResultViewConfiguration(
			Boolean aSearchForumArticles,
			Boolean aSearchGalleries,
			Boolean aSearchMembers,
			@NotNull String aSearchQuery,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Creates(or updates usage count) member search query
	 *
	 * @param aSearchQuery search query
	 */
	void logMemberSearchQuery(@NotNull String aSearchQuery);

	/**
	 * Gets search phrases list
	 *
	 * @param aSearchPattern search pattern
	 * @return search phrases list
	 */
	@NotNull
	@Valid
	List<String> findMemberSearchQueryList(String aSearchPattern);

	/**
	 * Gets search phrases list
	 *
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return search phrases list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSearchHistoryBrowseViewOTO getSearchHistoryBrowseView(Integer aStartIndex, Integer aRecordCount);
}
