package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCcGalleryTOResolver}
 * </p>
 * <p>
 * Description: Implementation of the BCiGalleryTOResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 4/12/2019 10:37 AM
 */
@Service
public class BCcGalleryTOResolver extends BCcCommonTOResolver implements BCiGalleryTOResolver {

	@Autowired
	private BCiMemberTOResolver memberTOResolver;

	@Autowired
	private BCcGalleryTOHelper galleryTOHelper;

	@Override
	public BCiGalleryMediaArticleInfoOTO resolveGalleryMediaArticleInfo(
			BCiSessionUser aSessionUser, BCcGalleryMediaArticleEO aGalleryMediaArticleEO, Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcArticleEO articleEO = aGalleryMediaArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		BCiMemberInfoOTO authorOTO = resolveOTOMap(memberEO, aMemberMap, e -> memberTOResolver.getMemberInfo(aSessionUser, memberEO));

		BCiGalleryMediaArticleInfoOTO galleryMediaArticleInfoOTO = galleryTOHelper.fillGalleryMediaArticleInfoOTO(
				new BCcgdGalleryMediaArticleInfoOTO(),
				aGalleryMediaArticleEO,
				authorOTO);

		return galleryMediaArticleInfoOTO;

	}

	@Override
	public BCiGalleryMediaInfoOTO resolveGalleryMediaInfo(
			BCiSessionUser aSessionUser, BCcGalleryMediaActivityEO aGalleryMediaActivityEO, Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcGalleryMediaEO galleryMediaEO = aGalleryMediaActivityEO.getGalleryMedia();
		BCcMemberEO memberEO = galleryMediaEO.getMember();

		BCiMemberInfoOTO authorOTO = resolveOTOMap(memberEO, aMemberMap, e -> memberTOResolver.getMemberInfo(aSessionUser, memberEO));

		BCiGalleryMediaInfoOTO galleryMediaInfoOTO = galleryTOHelper.fillGalleryMediaInfoOTO(
				new BCcgdGalleryMediaInfoOTO(),
				galleryMediaEO,
				authorOTO);

		return galleryMediaInfoOTO;
	}

}
