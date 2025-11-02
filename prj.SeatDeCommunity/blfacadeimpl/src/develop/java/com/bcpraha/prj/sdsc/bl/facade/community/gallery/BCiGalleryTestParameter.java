package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiGalleryTestParameter}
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
public interface BCiGalleryTestParameter extends BCiCommonTestParameter {

	/**
	 * @return return gallery id
	 */
	BCcDataId getGalleryId();

	/**
	 * @return return the image id list
	 */
	List<BCcDataId> getImageIdList();

	/**
	 * @return expected number of items for the gallery browse view method
	 */
	Integer getExpectedGalleryCount();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedGalleryListWidgetList();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedGalleryWidgetList();

	/* Gallery media */

	/**
	 * @return the gallery media id
	 */
	BCcDataId getGalleryMediaId();

	/**
	 * @return expected gallery media count
	 */
	Integer getExpectedGalleryMediaCount();

	/* Article */

	/**
	 * @return the identifier of the article
	 */
	BCcDataId getArticleId();

	/**
	 * @return expected gallery media article count
	 */
	Integer getExpectedGalleryMediaArticleCount();

	/* Gallery search */

	/**
	 * @return the search pattern
	 */
	String getSearchPattern();

	/**
	 * @return the expected search result number of galleries
	 */
	Integer getExpectedSearchResultGalleryCount();

	/**
	 * @return expected exceptions
	 */
	BCiGalleryExpectedExceptions getExpectedExceptions();
}
