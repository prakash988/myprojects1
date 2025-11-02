package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiContentComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiChangedGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiFavouriteGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiNewGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiNewGalleryMediaArticleITO;

/**
 * <p>
 * Title: {@link BCiGalleryFacade}
 * </p>
 * <p>
 * Description: Gallery facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.03.2019 15:11
 */
@Validated
public interface BCiGalleryFacade {

	/**
	 * Modifies the gallery list view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */

	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyGalleryListViewConfiguration(@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets the gallery browse view
	 *
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the gallery browse view
	 */

	@NotNull
	@Valid
	@ValidTO
	BCiGalleryBrowseViewOTO getGalleryBrowseView(Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets gallery item
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @return gallery item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryItemOTO getGalleryItem(@NotNull BCcDataId aGalleryId);

	/**
	 * Modifies the gallery media view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @param aGalleryId the identifier of the gallery
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aArticleId the identifier of the article
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyGalleryViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO,
			@NotNull BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCcDataId aArticleId);

	/**
	 * Gets gallery detail
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aArticleId the identifier of the gallery media article
	 * @param aGalleryMediaRecordCount record count
	 * @param aGalleryMediaArticleRecordCount record count
	 * @return gallery detail OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryDetailOTO getGalleryDetail(
			@NotNull BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCcDataId aArticleId,
			Integer aGalleryMediaRecordCount,
			Integer aGalleryMediaArticleRecordCount);

	/**
	 * Gets gallery configuration for new gallery
	 *
	 * @return gallery configuration
	 */
	@NotNull
	@ValidTO
	BCiGalleryModificationDataOTO getGalleryModificationDataForNewGallery();

	/**
	 * Create new gallery
	 *
	 * @param aGalleryITO the gallery data
	 * @return identifier of the new gallery
	 */
	@NotNull
	BCcDataId createGallery(@NotNull @Valid @ValidTO BCiNewGalleryITO aGalleryITO);

	/**
	 * Gets gallery configuration
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @return gallery configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryModificationDataOTO getGalleryModificationData(@NotNull BCcDataId aGalleryId);

	/**
	 * Modifies gallery
	 *
	 * @param aChangedGalleryITO the gallery data
	 */
	void modifyGallery(
			@NotNull @Valid @ValidTO BCiChangedGalleryITO aChangedGalleryITO);

	/**
	 * Deletes gallery
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aChangeTimestamp the changeTimestamp
	 */
	void deleteGallery(@NotNull BCcDataId aGalleryId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the activity of the gallery
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleGalleryActivity(@NotNull BCcDataId aGalleryId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the visibility of the gallery
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleGalleryVisibility(@NotNull BCcDataId aGalleryId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the favourite flag for the gallery
	 *
	 * @param aGalleryId the identifier of the gallery
	 */
	void toggleGalleryFavouriteFlag(@NotNull BCcDataId aGalleryId);

	/* Gallery media */

	/**
	 * Gets gallery media browse view
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aStartIndex the start index
	 * @param aRecordCount the record count
	 * @return gallery media browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryMediaBrowseViewOTO getGalleryMediaBrowseView(@NotNull BCcDataId aGalleryId, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets gallery media item
	 *
	 * @param aGalleryMediaId the identifier of the gallery media item
	 * @return the gallery media item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryMediaItemOTO getGalleryMediaItem(@NotNull BCcDataId aGalleryMediaId);

	/**
	 * Create gallery media for the images
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aImageIdList the image id list
	 */
	void createGalleryMedia(@NotNull BCcDataId aGalleryId, List<BCcDataId> aImageIdList);

	/**
	 * Gets gallery media modification data
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return gallery media modification data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryMediaModificationDataOTO getGalleryMediaModificationData(@NotNull BCcDataId aGalleryMediaId);

	/**
	 * Modifies the gallery media
	 *
	 * @param aGalleryMediaITO the gallery media ITO
	 */
	void modifyGalleryMedia(@NotNull @Valid @ValidTO BCiGalleryMediaITO aGalleryMediaITO);

	/**
	 * Deletes gallery
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aChangeTimestamp the changeTimestamp
	 */
	void deleteGalleryMedia(@NotNull BCcDataId aGalleryMediaId, @NotNull Long aChangeTimestamp);

	/**
	 * Toggles the visibility of the gallery media
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aChangeTimestamp the change time stamp
	 */
	void toggleGalleryMediaVisibility(@NotNull BCcDataId aGalleryMediaId, @NotNull Long aChangeTimestamp);

	/**
	 * The current user "likes" the gallery media
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return the total number of "likes" for this gallery media
	 */
	Integer likeGalleryMedia(@NotNull BCcDataId aGalleryMediaId);

	/**
	 * Gets the email properties for sending the complaint about the gallery media
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return the email properties
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContentComplaintEmailOTO getGalleryMediaComplaintEmail(@NotNull BCcDataId aGalleryMediaId);


	/* Gallery media article */

	/**
	 * Gets gallery media article browse view
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aStartIndex the start index
	 * @param aRecordCount the record count
	 * @return gallery media article browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryMediaArticleBrowseViewOTO getGalleryMediaArticleBrowseView(
			BCcDataId aGalleryMediaId,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets the gallery media article item
	 *
	 * @param aArticleId the identifier of the gallery media article
	 * @return the gallery media article item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryMediaArticleItemOTO getGalleryMediaArticleItem(@NotNull BCcDataId aArticleId);

	/**
	 * Creates the new gallery media article
	 *
	 * @param aNewGalleryMediaArticleITO the new gallery media article data
	 * @return the identifier of the new gallery media article
	 */
	@NotNull
	BCcDataId createGalleryMediaArticle(@NotNull @Valid @ValidTO BCiNewGalleryMediaArticleITO aNewGalleryMediaArticleITO);

	/**
	 * Modifies the gallery media article
	 *
	 * @param aChangedArticleITO the changed gallery media article data
	 */
	void modifyGalleryMediaArticle(@NotNull @Valid @ValidTO BCiChangedArticleITO aChangedArticleITO);

	/**
	 * Deletes the gallery media article
	 *
	 * @param aArticleId the identifier of the gallery media article
	 * @param aChangeTimestamp the change time stamp
	 */
	void deleteGalleryMediaArticle(@NotNull BCcDataId aArticleId, @NotNull Long aChangeTimestamp);

	/**
	 * The current user "likes" the gallery media article
	 *
	 * @param aArticleId the identifier of the gallery media article
	 * @return the total number of "likes" for this article
	 */
	Integer likeGalleryMediaArticle(@NotNull BCcDataId aArticleId);

	/**
	 * Gets the email properties for sending the complaint about the gallery media article
	 *
	 * @param aArticleId the identifier of the article
	 * @return the email properties
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContentComplaintEmailOTO getGalleryMediaArticleComplaintEmail(@NotNull BCcDataId aArticleId);

	/**
	 * Gets favourite gallery browse view OTO
	 *
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return browse view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFavouriteGalleryBrowseViewOTO getFavouriteGalleryBrowseView(Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets the list of founded galleries.
	 *
	 * @param aSearchPattern the search patter (gallery name, gallery description)
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of founded galleries.
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGalleryBrowseViewOTO getGallerySearchResultBrowseView(String aSearchPattern, Integer aStartIndex, Integer aRecordCount);
}
