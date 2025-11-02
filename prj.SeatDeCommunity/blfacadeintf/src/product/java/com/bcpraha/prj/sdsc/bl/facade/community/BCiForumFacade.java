package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiChangedVisibilityITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiVisibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiFavouriteForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumTopicITO;

/**
 * <p>
 * Title: {@link BCiForumFacade}
 * </p>
 * <p>
 * Description: Forum facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1464 $
 * @date 9.10.2016 20:24:50
 */
@Validated
public interface BCiForumFacade {

	/**
	 * Gets the forum browse view
	 *
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the forum browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumBrowseViewOTO getForumBrowseView(Integer aStartIndex, Integer aRecordCount);

	/**
	 * Modifies the forum list view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyForumListViewConfiguration(@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets the forum detail
	 *
	 * @param aForumId the identifier of the forum
	 * @return the forum detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumDetailOTO getForumDetail(@NotNull BCcDataId aForumId);

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @param aForumId the identifier of the forum
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyForumViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO,
			@NotNull BCcDataId aForumId);

	/**
	 * Gets the forum view
	 *
	 * @return the forum view
	 */
	@NotNull
	@Valid
	@ValidTO
	@Deprecated
	// extjs classic only
	BCiForumViewOTO getForumView();

	/**
	 * Gets the forum item
	 *
	 * @param aForumId the identifier of the forum
	 * @return the forum item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumItemOTO getForumItem(@NotNull BCcDataId aForumId);

	/**
	 * Creates the new forum
	 *
	 * @param aNewForumITO the new forum data
	 * @return the identifier of the new forum
	 */
	@NotNull
	BCcDataId createForum(@NotNull @Valid @ValidTO BCiNewForumITO aNewForumITO);

	/**
	 * Deletes the forum
	 *
	 * @param aForumId the identifier of the forum
	 * @param aChangeTimestamp the change time stamp
	 */
	void deleteForum(@NotNull BCcDataId aForumId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the activity of the forum
	 *
	 * @param aForumId the identifier of the forum
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleForumActivity(@NotNull BCcDataId aForumId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the visibility of the forum
	 *
	 * @param aForumId the identifier of the forum
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleForumVisibility(@NotNull BCcDataId aForumId, @NotNull Long aChangeTimestamp);

	/**
	 * Changes the order of the forum items
	 *
	 * @param aForumItemList the list of forum identifiers
	 */
	void orderForumList(@NotNull List<BCcDataId> aForumItemList);

	/**
	 * Gets the list of available forum items
	 *
	 * @return the list of available forum items
	 * @deprecated used by classic only
	 */
	@NotNull
	@Valid
	@ValidTO
	@Deprecated
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumList();

	/**
	 * Gets the forum category browse view OTO
	 *
	 * @param aForumId the identifier of the forum
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return forum category browse view
	 * @deprecated used by classic only
	 */
	@NotNull
	@Valid
	@ValidTO
	@Deprecated
	BCiForumCategoryBrowseViewOTO getForumCategoryBrowseView(@NotNull BCcDataId aForumId, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets the forum category detail
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @return the forum category detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumCategoryDetailOTO getForumCategoryDetail(@NotNull BCcDataId aForumCategoryId);

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @param aForumCategoryId the identifier of the forum category
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyForumCategoryViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO,
			@NotNull BCcDataId aForumCategoryId);

	/**
	 * Gets the forum category view
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @return the forum category view
	 */
	@NotNull
	@Valid
	@ValidTO
	@Deprecated
//exjts classic only
	BCiForumCategoryViewOTO getForumCategoryView(@NotNull BCcDataId aForumCategoryId);

	/**
	 * Gets the forum category item
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @return the forum category item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumCategoryItemOTO getForumCategoryItem(@NotNull BCcDataId aForumCategoryId);

	/**
	 * /** Creates the new forum category
	 *
	 * @param aNewForumCategoryITO the new forum category data
	 * @return the identifier of the new forum category
	 */
	@NotNull
	BCcDataId createForumCategory(@NotNull @Valid @ValidTO BCiNewForumCategoryITO aNewForumCategoryITO);

	/**
	 * Deletes the forum category
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aChangeTimestamp the change time stamp
	 */
	void deleteForumCategory(@NotNull BCcDataId aForumCategoryId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the activity of the forum category
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleForumCategoryActivity(@NotNull BCcDataId aForumCategoryId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the visibility of the forum category
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleForumCategoryVisibility(@NotNull BCcDataId aForumCategoryId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the "pin" of the forum category
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleForumCategoryPin(@NotNull BCcDataId aForumCategoryId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets the list of available forum category items
	 *
	 * @param aForumId the identifier of the forum
	 * @return the list of available forum category items
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumCategoryList(@NotNull BCcDataId aForumId);

	/**
	 * Gets forum topic browse view
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return forum topic browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumTopicBrowseViewOTO getForumTopicBrowseView(@NotNull BCcDataId aForumCategoryId, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aArticleId the identifier of the article (optional)
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyForumTopicViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO,
			@NotNull BCcDataId aForumTopicId,
			BCcDataId aArticleId);

	/**
	 * Gets the forum topic view
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aArticleId the identifier of the article (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the forum topic view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumTopicDetailOTO getForumTopicDetail(@NotNull BCcDataId aForumTopicId, BCcDataId aArticleId, Integer aRecordCount);

	/**
	 * Gets the forum topic view
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aArticleId the identifier of the article (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the forum topic view
	 */
	@NotNull
	@Valid
	@ValidTO
	@Deprecated
	// extjs classic only
	BCiForumTopicViewOTO getForumTopicView(@NotNull BCcDataId aForumTopicId, BCcDataId aArticleId, Integer aRecordCount);

	/**
	 * Gets the forum topic item
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @return the forum topic item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumTopicItemOTO getForumTopicItem(@NotNull BCcDataId aForumTopicId);

	/**
	 * Creates the new forum topic
	 *
	 * @param aNewForumTopicITO the new forum topic data
	 * @return the identifier of the new forum topic
	 */
	@NotNull
	BCcDataId createForumTopic(@NotNull @Valid @ValidTO BCiNewForumTopicITO aNewForumTopicITO);

	/**
	 * Gets the list of available forum items
	 *
	 * @return the list of available forum items
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumListForNewTopic();

	/**
	 * Gets the list of available category items
	 *
	 * @param aForumId the identifier of the forum
	 * @return the list of available category items
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumCategoryListForNewTopic(BCcDataId aForumId);

	/**
	 * Deletes the forum topic
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aChangeTimestamp the change time stamp
	 */
	void deleteForumTopic(@NotNull BCcDataId aForumTopicId, @NotNull Long aChangeTimestamp);

	/**
	 * Increases the number of this forum topic visits by the current user/member
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 */
	void visitForumTopic(@NotNull BCcDataId aForumTopicId);

	/**
	 * Toggles the activity of the forum topic
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleForumTopicActivity(@NotNull BCcDataId aForumTopicId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets forum topic "visibility" configuration
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @return the forum topic "visibility" configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiVisibilityOTO getForumTopicVisibility(@NotNull BCcDataId aForumTopicId);

	/**
	 * Toggles the visibility of the forum topic
	 *
	 * @param aChangedVisibilityITO the visibility data
	 */
	void toggleForumTopicVisibility(@NotNull @Valid @ValidTO BCiChangedVisibilityITO aChangedVisibilityITO);

	/**
	 * Toggles the pin of the forum topic
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleForumTopicPin(@NotNull BCcDataId aForumTopicId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the favourite flag for the forum topic
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 */
	void toggleForumTopicFavouriteFlag(@NotNull BCcDataId aForumTopicId);

	/**
	 * Toggles the "email notification" for the forum topic
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 */
	void toggleForumTopicNotification(@NotNull BCcDataId aForumTopicId);

	/**
	 * Gets the list of article items for the given forum topic
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of forum articles
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumArticleBrowseViewOTO getForumArticleBrowseView(@NotNull BCcDataId aForumTopicId, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets the forum article item
	 *
	 * @param aArticleId the identifier of the forum article
	 * @return the forum article item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumArticleItemOTO getForumArticleItem(@NotNull BCcDataId aArticleId);

	/**
	 * Creates the new forum article
	 *
	 * @param aNewForumArticleITO the new forum article data
	 * @return the identifier of the new forum article
	 */
	@NotNull
	BCcDataId createForumArticle(@NotNull @Valid @ValidTO BCiNewForumArticleITO aNewForumArticleITO);

	/**
	 * Modifies the forum article
	 *
	 * @param aChangedArticleITO the changed forum article data
	 */
	void modifyForumArticle(@NotNull @Valid @ValidTO BCiChangedArticleITO aChangedArticleITO);

	/**
	 * Deletes the forum article
	 *
	 * @param aArticleId the identifier of the forum article
	 * @param aChangeTimestamp the change time stamp
	 */
	void deleteForumArticle(@NotNull BCcDataId aArticleId, @NotNull Long aChangeTimestamp);

	/**
	 * The current user "likes" the forum article
	 *
	 * @param aArticleId the identifier of the forum article
	 * @return the total number of "likes" for this article
	 */
	Integer likeForumArticle(@NotNull BCcDataId aArticleId);

	/**
	 * Gets the email properties for sending the complaint about the forum article
	 *
	 * @param aArticleId the identifier of the article
	 * @return the email properties
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumArticleComplaintEmailOTO getForumArticleComplaintEmail(@NotNull BCcDataId aArticleId);

	/**
	 * Gets the list of article items for the given forum topic
	 *
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of forum articles
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFavouriteForumTopicBrowseViewOTO getFavouriteForumTopicBrowseView(Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets forum article search result browse view
	 *
	 * @param aSearchPattern search pattern
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return forum article search result browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumArticleSearchResultBrowseViewOTO getForumArticleSearchResultBrowseView(
			String aSearchPattern,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Updates all the forums articles data
	 */
	void updateForumArticleData();

}
