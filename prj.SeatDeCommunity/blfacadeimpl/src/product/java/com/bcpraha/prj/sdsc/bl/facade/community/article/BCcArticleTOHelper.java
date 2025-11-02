package com.bcpraha.prj.sdsc.bl.facade.community.article;

import java.util.Collection;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.community.BCnArticleContext;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleBaseInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCigdArticleBaseInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCigdArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCigdArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleLikeEO;

/**
 * <p>
 * Title: {@link BCcArticleTOHelper}
 * </p>
 * <p>
 * Description: Article TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 19.10.2016 9:57:50
 * @version $Rev: 1502 $
 */
@Service
public class BCcArticleTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiArticleBaseInfoOTO}
	 * 
	 * @param <T> the member type parameter
	 * @param aArticleBaseInfoOTO OTO to fill
	 * @param aArticleEO the article EO
	 * @param aContext the article context type
	 * @param aAuthorOTO the author of the article
	 * @return Filled OTO
	 */
	public <T extends BCiMemberInfoOTO> BCigdArticleBaseInfoOTO<T> fillArticleBaseInfoOTO(
			BCigdArticleBaseInfoOTO<T> aArticleBaseInfoOTO,
			BCcArticleEO aArticleEO,
			BCnArticleContext aContext,
			T aAuthorOTO) {

		aArticleBaseInfoOTO.setArticleId(aArticleEO.getArticleId());
		aArticleBaseInfoOTO.setContext(aContext);
		aArticleBaseInfoOTO.setTitle(aArticleEO.getArticleTitle());
		aArticleBaseInfoOTO.setAuthor(aAuthorOTO);
		aArticleBaseInfoOTO.setCreatedAt(aArticleEO.getCreatedAt());
		aArticleBaseInfoOTO.setChangedAt(aArticleEO.getChangedAt());

		return aArticleBaseInfoOTO;
	}

	/**
	 * Fills {@link BCiArticleInfoOTO}
	 * 
	 * @param aArticleInfoOTO OTO to fill
	 * @param aArticleEO the article EO
	 * @param aContext the article context 
	 * @param aAuthorOTO the author of the article
	 * @return Filled OTO
	 */
	public BCigdArticleInfoOTO fillArticleInfoOTO(
			BCigdArticleInfoOTO aArticleInfoOTO,
			BCcArticleEO aArticleEO,
			BCnArticleContext aContext,
			BCiMemberInfoOTO aAuthorOTO) {

		fillArticleBaseInfoOTO(aArticleInfoOTO, aArticleEO, aContext, aAuthorOTO);

		return aArticleInfoOTO;
	}

	/**
	 * Fills {@link BCiArticleItemOTO}
	 * 
	 * @param aArticleItemOTO OTO to fill
	 * @param aArticleEO the article EO
	 * @param aContext the article context 
	 * @param aAuthorOTO the author of the article
	 * @param aArticleModificationPermissionLevel the permission level
	 * @param aArticleDeletionPermissionLevel the permission level
	 * @param aArticleLikingPermissionLevel the permission level *
	 * @return Filled OTO
	 */
	public BCigdArticleItemOTO fillArticleItemOTO(
			BCigdArticleItemOTO aArticleItemOTO,
			BCcArticleEO aArticleEO,
			BCnArticleContext aContext,
			BCiMemberExtendedInfoOTO aAuthorOTO,
			BCnPermissionLevel aArticleModificationPermissionLevel,
			BCnPermissionLevel aArticleDeletionPermissionLevel,
			BCnPermissionLevel aArticleLikingPermissionLevel) {

		fillArticleBaseInfoOTO(aArticleItemOTO, aArticleEO, aContext, aAuthorOTO);

		Collection<BCcArticleLikeEO> articleLikeCollection = aArticleEO.getArticleLikeCollection();

		aArticleItemOTO.setText(aArticleEO.getArticleText());
		aArticleItemOTO.setLikeCount(articleLikeCollection.size());

		aArticleItemOTO.setChangeTimestamp(aArticleEO.getChangeTimestamp());

		aArticleItemOTO.setArticleModificationPermissionLevel(aArticleModificationPermissionLevel);
		aArticleItemOTO.setArticleDeletionPermissionLevel(aArticleDeletionPermissionLevel);
		aArticleItemOTO.setArticleLikingPermissionLevel(aArticleLikingPermissionLevel);

		return aArticleItemOTO;
	}

}
