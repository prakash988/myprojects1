package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

import java.util.Map;

import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCiCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCiGalleryTOResolver}
 * </p>
 * <p>
 * Description: Gallery TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 4/12/2019 10:35 AM
 */
public interface BCiGalleryTOResolver extends BCiCommonTOResolver {

	/**
	 * Resolves the gallery media article info
	 *
	 * @param aSessionUser the session user
	 * @param aGalleryMediaArticleEO the gallery media article EO
	 * @param aMemberMap the map with the cached members
	 * @return the gallery media article item
	 */
	BCiGalleryMediaArticleInfoOTO resolveGalleryMediaArticleInfo(
			BCiSessionUser aSessionUser,
			BCcGalleryMediaArticleEO aGalleryMediaArticleEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap);

	/**
	 * @param aSessionUser the session user
	 * @param aGalleryMediaActivityEO the source data
	 * @param aMemberMap the map with cached members
	 * @return the gallery media info
	 */
	BCiGalleryMediaInfoOTO resolveGalleryMediaInfo(
			BCiSessionUser aSessionUser,
			BCcGalleryMediaActivityEO aGalleryMediaActivityEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap);

}
