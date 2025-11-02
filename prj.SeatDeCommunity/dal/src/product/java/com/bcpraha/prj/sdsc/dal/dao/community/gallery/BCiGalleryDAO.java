package com.bcpraha.prj.sdsc.dal.dao.community.gallery;

import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryKeywordEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaSearchIndexEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGallerySettingEO;

/**
 * <p>
 * Title: {@link BCiGalleryDAO}
 * </p>
 * <p>
 * Description: Gallery DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 2:17 PM
 */
public interface BCiGalleryDAO extends BCiCommonDAO {

	/**
	 * Gets the Gallery EO
	 *
	 * @param aGalleryId gallery id
	 * @param aLockMode the lock mode
	 * @return gallery EO
	 */
	BCcGalleryEO getGallery(BCcDataId aGalleryId, LockMode aLockMode);

	/**
	 * Finds the gallery according to the name
	 *
	 * @param aDepartmentId the identifier of department
	 * @param aGalleryName the name of the gallery
	 * @return the gallery EO or <code>null</code>
	 */
	BCcGalleryEO findGalleryByName(BCcDataId aDepartmentId, String aGalleryName);

	/**
	 * Inserts the Gallery
	 *
	 * @param aGalleryEO Gallery EO
	 * @return inserted Gallery EO
	 */
	BCcGalleryEO insertGallery(BCcGalleryEO aGalleryEO);

	/**
	 * Deletes the Gallery
	 *
	 * @param aGalleryEO GalleryEO
	 */
	void deleteGallery(BCcGalleryEO aGalleryEO);

	/**
	 * Gets the list of gallery EO according to the criteria.
	 *
	 * @param aDepartmentId department id
	 * @param aSearchPattern search pattern (gallery name,description) - fulltext
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of gallery EO
	 */
	List<BCcGalleryEO> getGalleryList(
			BCcDataId aDepartmentId, String aSearchPattern,
			Boolean aActive,
			Boolean aVisible,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Get the number of galleries depending on the criteria
	 *
	 * @param aDepartmentId department id
	 * @param aSearchPattern search pattern (gallery name,description) - fulltext
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return the number of galleries
	 */
	Long getGalleryCount(BCcDataId aDepartmentId, String aSearchPattern, Boolean aActive, Boolean aVisible);

	/**
	 * Gets the maximal gallery sort order
	 *
	 * @return the maximal gallery sort order
	 */
	Integer getMaximalGallerySortOrder();

	/**
	 * Gets map of highlighted gallery description
	 *
	 * @param aSearchPattern search pattern (gallery name,description)
	 * @param aGalleryList the article list
	 * @return map of highlighted member hobby
	 */
	Map<BCcDataId, String> getGalleryDescriptionHighlightedMap(String aSearchPattern, List<BCcGalleryEO> aGalleryList);

	/**
	 * Gets the map with the number of likes for all galleries
	 *
	 * @param aGalleryIds array of gallery ids
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return list of likes of all galleries
	 */
	Map<BCcDataId, Long> getGalleryLikeCountMap(BCcDataId[] aGalleryIds, Boolean aActive, Boolean aVisible);

	/**
	 * Gets the map with the number of media items for all galleries
	 *
	 * @param aGalleryIds array of gallery ids
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return list of items of all galleries
	 */
	Map<BCcDataId, Long> getGalleryMediaCountMap(BCcDataId[] aGalleryIds, Boolean aActive, Boolean aVisible);

	/**
	 * Gets the map with the number of article for all galleries
	 *
	 * @param aGalleryIds array of gallery ids
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return list of articles of all galleries
	 */
	Map<BCcDataId, Long> getGalleryArticleCountMap(BCcDataId[] aGalleryIds, Boolean aActive, Boolean aVisible);

	/* Gallery setting */

	/**
	 * Finds gallery setting
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aMemberId the identifier of the member
	 * @return gallery setting
	 */
	BCcGallerySettingEO findGallerySetting(BCcDataId aGalleryId, BCcDataId aMemberId);

	/**
	 * Inserts gallery setting
	 *
	 * @param aGallerySettingEO gallery setting
	 * @return inserted gallery setting
	 */
	BCcGallerySettingEO insertGallerySetting(BCcGallerySettingEO aGallerySettingEO);

	/**
	 * Gets gallery setting list
	 *
	 * @param aMemberId the identifier of the member
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return gallery setting list
	 */
	List<BCcGallerySettingEO> getGallerySettingList(BCcDataId aMemberId, Boolean aActive, Boolean aVisible);

	/**
	 * Get the list of BCcGallerySettingEO of a given member applying the Favourite predicate
	 *
	 * @param aMemberId the identifier of the member
	 * @param aIsFavourite the "favourite" filter
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of BCcGallerySettingEO that have Favourite set to true
	 */
	List<BCcGallerySettingEO> getGallerySettingList(
			BCcDataId aMemberId,
			Boolean aIsFavourite,
			Boolean aActive,
			Boolean aVisible,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets the number of settings of a given the gallery
	 *
	 * @param aMemberId the identifier of the member
	 * @param aIsFavourite the "favourite" filter
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return the number of favourites of the gallery
	 */
	Long getGallerySettingCount(BCcDataId aMemberId, Boolean aIsFavourite, Boolean aActive, Boolean aVisible);

	/* Gallery keyword */

	/**
	 * Tries to find the GalleryKeyword entity by the string keyword
	 *
	 * @param aGalleryId Gallery Id
	 * @param aKeyword keyword to match
	 * @return BCcGalleryKeywordEO entity
	 */
	BCcGalleryKeywordEO findGalleryKeyword(BCcDataId aGalleryId, String aKeyword);

	/**
	 * Inserts the GalleryKeyword to the Gallery
	 *
	 * @param aGalleryKeywordEO gallery keyword to be inserted
	 * @return inserted gallery keyword
	 */
	BCcGalleryKeywordEO insertGalleryKeyword(BCcGalleryKeywordEO aGalleryKeywordEO);

	/**
	 * Deletes the GalleryKeyword entity
	 *
	 * @param aGalleryKeywordEO GalleryKeywordED
	 */
	void deleteGalleryKeyword(BCcGalleryKeywordEO aGalleryKeywordEO);


	/* Gallery media */

	/**
	 * Inserts gallery media
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aLockMode the lock mode
	 * @return the gallery media
	 */
	BCcGalleryMediaEO getGalleryMedia(BCcDataId aGalleryMediaId, LockMode aLockMode);

	/**
	 * Inserts the Gallery Media
	 *
	 * @param aGalleryMediaEO Gallery Media EO
	 * @return inserted Gallery Media EO
	 */
	BCcGalleryMediaEO insertGalleryMedia(BCcGalleryMediaEO aGalleryMediaEO);

	/**
	 * Deletes the GalleryMedia entity
	 *
	 * @param aGalleryMediaEO GalleryMedia for deletion
	 */
	void deleteGalleryMedia(BCcGalleryMediaEO aGalleryMediaEO);

	/**
	 * Gets the GalleryMedia main media of a Gallery
	 *
	 * @param aGalleryId Id of the Gallery
	 * @return Data Id of the main gallery media
	 */
	BCcDataId getGalleryMediaMainMedia(BCcDataId aGalleryId);

	/**
	 * Gets gallery media list
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aVisible the visible filter
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return gallery media list
	 */
	List<BCcGalleryMediaEO> getGalleryMediaList(BCcDataId aGalleryId, Boolean aVisible, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets gallery media  position by filter
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aGalleryMediaId the identifier of the gallery
	 * @param aVisible visible filter
	 * @param aRecordCount record count
	 * @return article position
	 */
	BCiRecordPositionInResultSetOTO findGalleryMediaPositionByFilter(
			BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			Boolean aVisible, Integer aRecordCount);

	/**
	 * Gets gallery media count
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aVisible the visible filter
	 * @return gallery media count
	 */
	Long getGalleryMediaCount(BCcDataId aGalleryId, Boolean aVisible);

	/**
	 * Inserts the Gallery Media Search Index
	 *
	 * @param aGalleryMediaSearchIndexEO BCcGalleryMediaSearchIndex EO
	 * @return inserted EO
	 */
	BCcGalleryMediaSearchIndexEO insertGalleryMediaSearchIndex(BCcGalleryMediaSearchIndexEO aGalleryMediaSearchIndexEO);

	/* Gallery media like */

	/**
	 * Finds gallery media like
	 *
	 * @param aGalleryMediaId the identifier of the gallery
	 * @param aMemberId the identifier of the member
	 * @return gallery media like
	 */
	BCcGalleryMediaLikeEO findGalleryMediaLike(BCcDataId aGalleryMediaId, BCcDataId aMemberId);

	/**
	 * Inserts gallery media like
	 *
	 * @param aGalleryMediaLikeEO gallery media like
	 * @return inserted gallery media like
	 */
	BCcGalleryMediaLikeEO insertGalleryMediaLike(BCcGalleryMediaLikeEO aGalleryMediaLikeEO);

	/**
	 * Deletes gallery media like
	 *
	 * @param aGalleryMediaLikeEO gallery media like
	 */
	void deleteGalleryMediaLike(BCcGalleryMediaLikeEO aGalleryMediaLikeEO);

	/* Gallery media article */

	/**
	 * Fins gallery media article for article id
	 *
	 * @param aArticleId the identifier of the article
	 * @return gallery media article
	 */
	BCcGalleryMediaArticleEO findGalleryMediaArticle(BCcDataId aArticleId);

	/**
	 * Gets gallery media article
	 *
	 * @param aGalleryMediaArticleId the identifier of the gallery media
	 * @param aLockMode the lock mode
	 * @return the gallery media article
	 */
	BCcGalleryMediaArticleEO gatGalleryMediaArticle(BCcDataId aGalleryMediaArticleId, LockMode aLockMode);

	/**
	 * Inserts gallery media article
	 *
	 * @param aGalleryMediaArticleEO the gallery media article
	 * @return inserted gallery media article
	 */
	BCcGalleryMediaArticleEO insertGalleryMediaArticle(BCcGalleryMediaArticleEO aGalleryMediaArticleEO);

	/**
	 * Deletes gallery media article
	 *
	 * @param aGalleryMediaArticleEO the gallery media article
	 */
	void deleteGalleryMediaArticle(BCcGalleryMediaArticleEO aGalleryMediaArticleEO);

	/**
	 * Gets gallery media article list
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return gallery media article list
	 */
	List<BCcGalleryMediaArticleEO> getGalleryMediaArticleList(BCcDataId aGalleryMediaId, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets gallery media article position by filter
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aArticleId the identifier of the article
	 * @param aRecordCount record count
	 * @return article position
	 */
	BCiRecordPositionInResultSetOTO findGalleryMediaArticlePositionByFilter(
			BCcDataId aGalleryMediaId,
			BCcDataId aArticleId,
			Integer aRecordCount);

	/**
	 * Gets the number of gallery media articles for given member
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aMemberId the identifier of the member
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return the number of forum topic articles
	 */
	Long getGalleryMediaArticleCount(
			BCcDataId aGalleryMediaId,
			BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible);

}
