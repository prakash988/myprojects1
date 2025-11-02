package com.bcpraha.prj.sdsc.bl.core.community.gallery;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnGallerySecurityAction}
 * </p>
 * <p>
 * Description: Gallery security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 11:21 AM
 */
public enum BCnGallerySecurityAction implements BCiSecurityAction {

	VIEW_GALLERY_LIST,
	VIEW_GALLERY,
	CREATE_GALLERY,
	MODIFY_GALLERY,
	DELETE_GALLERY,
	TOGGLE_GALLERY_ACTIVITY,
	TOGGLE_GALLERY_VISIBILITY,
	TOGGLE_GALLERY_FAVOURITE_FLAG,

	VIEW_GALLERY_MEDIA_LIST,
	VIEW_GALLERY_MEDIA,
	CREATE_GALLERY_MEDIA,
	MODIFY_GALLERY_MEDIA,
	DELETE_GALLERY_MEDIA,
	TOGGLE_GALLERY_MEDIA_VISIBILITY,
	LIKE_GALLERY_MEDIA,

	VIEW_GALLERY_MEDIA_ARTICLE_LIST,
	VIEW_GALLERY_MEDIA_ARTICLE,
	CREATE_GALLERY_MEDIA_ARTICLE,
	MODIFY_GALLERY_MEDIA_ARTICLE,
	DELETE_GALLERY_MEDIA_ARTICLE,
	LIKE_GALLERY_MEDIA_ARTICLE,

	VIEW_FAVOURITE_GALLERY_LIST,

	VIEW_GALLERY_SEARCH_RESULT
}
