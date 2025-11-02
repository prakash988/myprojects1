package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcGalleryTestParameter}
 * </p>
 * <p>
 * Description: Gallery test case parameters.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 10:04 AM
 */
public class BCcGalleryTestParameter extends BCcCommonTestParameter implements BCiGalleryTestParameter {

	private final BCcDataId galleryId;
	private final Integer expectedGalleryCount;
	private final List<BCnWidgetType> expectedGalleryListWidgetList;
	private final List<BCnWidgetType> expectedGalleryWidgetList;
	private final List<BCcDataId> imageIdList;
	private final BCcDataId galleryMediaId;
	private final Integer expectedGalleryMediaCount;
	private final BCcDataId articleId;
	private final Integer expectedGalleryMediaArticleCount;
	private final String searchPattern;
	private final Integer expectedSearchResultGalleryCount;

	private final BCiGalleryExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aGalleryId gallery id
	 * @param aExpectedGalleryCount expected item count of the gallery browse view method call
	 * @param aExpectedGalleryListWidgetList expected widget list
	 * @param aExpectedGalleryWidgetList expected gallery widget list
	 * @param aImageIdList image id list
	 * @param aGalleryMediaId gallery media id
	 * @param aExpectedGalleryMediaCount gallery media count
	 * @param aArticleId article id
	 * @param aExpectedGalleryMediaArticleCount gallery media article count
	 * @param aSearchPattern search pattern
	 * @param aExpectedSearchResultGalleryCount expected search result gallery count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcGalleryTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aGalleryId,
			Integer aExpectedGalleryCount,
			List<BCnWidgetType> aExpectedGalleryListWidgetList,
			List<BCnWidgetType> aExpectedGalleryWidgetList,
			List<BCcDataId> aImageIdList,
			BCcDataId aGalleryMediaId,
			Integer aExpectedGalleryMediaCount,
			BCcDataId aArticleId,
			Integer aExpectedGalleryMediaArticleCount, String aSearchPattern,
			Integer aExpectedSearchResultGalleryCount,
			BCiGalleryExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		galleryId = aGalleryId;
		expectedGalleryCount = aExpectedGalleryCount;
		expectedGalleryListWidgetList = aExpectedGalleryListWidgetList;
		expectedGalleryWidgetList = aExpectedGalleryWidgetList;
		imageIdList = aImageIdList;
		galleryMediaId = aGalleryMediaId;
		expectedGalleryMediaCount = aExpectedGalleryMediaCount;
		articleId = aArticleId;
		expectedGalleryMediaArticleCount = aExpectedGalleryMediaArticleCount;
		searchPattern = aSearchPattern;
		expectedSearchResultGalleryCount = aExpectedSearchResultGalleryCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getGalleryId() {
		return galleryId;
	}

	@Override
	public List<BCcDataId> getImageIdList() {
		return imageIdList;
	}

	@Override
	public Integer getExpectedGalleryCount() {
		return expectedGalleryCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedGalleryListWidgetList() {
		return expectedGalleryListWidgetList;
	}

	@Override
	public List<BCnWidgetType> getExpectedGalleryWidgetList() {
		return expectedGalleryWidgetList;
	}

	@Override
	public BCcDataId getGalleryMediaId() {
		return galleryMediaId;
	}

	@Override
	public Integer getExpectedGalleryMediaCount() {
		return expectedGalleryMediaCount;
	}

	@Override
	public BCcDataId getArticleId() {
		return articleId;
	}

	@Override
	public Integer getExpectedGalleryMediaArticleCount() {
		return expectedGalleryMediaArticleCount;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public Integer getExpectedSearchResultGalleryCount() {
		return expectedSearchResultGalleryCount;
	}

	@Override
	public BCiGalleryExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
