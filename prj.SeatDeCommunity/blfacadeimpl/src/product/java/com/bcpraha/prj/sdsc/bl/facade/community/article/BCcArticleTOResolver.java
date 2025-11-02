package com.bcpraha.prj.sdsc.bl.facade.community.article;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.Parser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnArticleContext;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCcMemberTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiImageTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCcgdArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.article.BCiArticleDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleImageEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;

/**
 * <p>
 * Title: {@link BCcArticleTOResolver}
 * </p>
 * <p>
 * Description: Article TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1665 $
 * @date 19.10.2016 9:54:30
 */
@Service
public class BCcArticleTOResolver extends BCcCommonTOResolver implements BCiArticleTOResolver {

	@Autowired
	private BCcArticleTOHelper articleTOHelper;

	@Autowired
	private BCcMemberTOHelper memberTOHelper;

	@Autowired
	private BCiMemberSecurityResolver memberSecurityResolver;

	@Autowired
	private BCiImageTOResolver imageTOResolver;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	private static final Integer ARTICLE_ABSTRACT_MAX_LENGTH = 250;

	@Override
	public BCiArticleInfoOTO getArticleInfo(
			BCiSessionUser aSessionUser,
			BCcDataId aArticleId,
			BCnArticleContext aContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();

		BCcArticleEO articleEO = articleDAO.getArticle(aArticleId, LockMode.NONE);

		BCiArticleInfoOTO articleInfoOTO = getArticleInfo(aSessionUser, articleEO, aContext);
		return articleInfoOTO;
	}

	@Override
	public BCiArticleInfoOTO getArticleInfo(
			BCiSessionUser aSessionUser,
			BCcArticleEO aArticleEO,
			BCnArticleContext aContext) {

		BCcMemberEO memberEO = aArticleEO.getMember();
		BCnPermissionLevel memberViewingPermissionLevel = memberSecurityResolver.resolveMemberViewingPermissionLevel(
				aSessionUser,
				memberEO.getMemberId());

		BCiMemberInfoOTO memberInfoOTO = memberTOHelper.fillMemberInfoOTO(new BCcgdMemberInfoOTO(), memberEO, memberViewingPermissionLevel);

		BCiArticleInfoOTO articleInfoOTO = articleTOHelper.fillArticleInfoOTO(new BCcgdArticleInfoOTO(), aArticleEO, aContext, memberInfoOTO);
		return articleInfoOTO;
	}

	@Override
	public BCcArticleEO createArticle(BCcMemberEO aMemberEO, String aArticleTitle, String aArticleText) {

		BCiArticleDAO articleDAO = getDaoManager().getArticleDAO();

		String articleTitle = resolveArticleTitle(aArticleTitle, aArticleText);

		BCcArticleEO articleEO = new BCcArticleEO();
		articleEO.setMember(aMemberEO);
		articleEO.setArticleTitle(articleTitle);
		articleEO.setArticleText(aArticleText);
		articleEO.setArticleAbstract(null);
		articleEO.setCreatedAt(BCsDateTimeUtils.createCurrentDate());
		articleEO.setChangedAt(null);

		articleEO = articleDAO.insertArticle(articleEO);

		String articleText = normalizeArticleTextAndImages(articleEO, aArticleText);
		String articleAbstract = resolveArticleAbstract(articleText);

		articleEO.setArticleText(articleText);
		articleEO.setArticleAbstract(articleAbstract);

		return articleEO;
	}

	@Override
	public void updateArticle(BCcArticleEO aArticleEO, BCiChangedArticleITO aChangedArticleITO) {

		updateArticle(aArticleEO, aChangedArticleITO.getArticleText());
		aArticleEO.setChangeTimestamp(aChangedArticleITO.getChangeTimestamp());
	}

	@Override
	public void updateArticle(BCcArticleEO aArticleEO, String aArticleText) {

		boolean textChanged = !StringUtils.equals(aArticleText, aArticleEO.getArticleText());

		String articleTitle = resolveArticleTitle(null, aArticleText);
		String articleText = normalizeArticleTextAndImages(aArticleEO, aArticleText);
		String articleAbstract = resolveArticleAbstract(articleText);

		aArticleEO.setArticleTitle(articleTitle);
		aArticleEO.setArticleAbstract(articleAbstract);
		aArticleEO.setArticleText(articleText);

		if (textChanged) {
			aArticleEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
		}
	}

	/**
	 * Resolves the article title from the article text
	 *
	 * @param aArticleTitle article title
	 * @param aArticleText the article text
	 * @return the article title
	 */
	private String resolveArticleTitle(String aArticleTitle, String aArticleText) {
		if (!StringUtils.isEmpty(aArticleTitle)) {
			return aArticleTitle;
		}

		String text = Jsoup.parse(aArticleText).text();
		return StringUtils.isEmpty(text)
				? BCsLocalizator.getText(BCrgSDSCBundle.COMMUNITY_FORUM_FACADE_NOARTICLETEXT)
				: text.substring(0, Math.min(40, text.length())) + "...";
	}

	private String resolveArticleAbstract(String aArticleText) {

		if (StringUtils.isEmpty(aArticleText)) {
			return aArticleText;
		}

		Document document = Jsoup.parse(aArticleText, "", Parser.xmlParser());
		shortenNode(document, ARTICLE_ABSTRACT_MAX_LENGTH);

		document.select("img").stream()
				.skip(1)
				.forEach(Element::remove);

		String articleAbstract = document.outerHtml();
		return articleAbstract;

	}

	/**
	 * Normalizes the article text and the images. The method scans the image references and store them in the BCcArticleImageEO entity.
	 * In addition the base64 image data is converted and stored into the database.
	 *
	 * @param aArticleEO The article EO
	 * @param aArticleText the original article text
	 * @return the updated article text
	 */
	private String normalizeArticleTextAndImages(BCcArticleEO aArticleEO, String aArticleText) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();

		Map<BCcDataId, BCcArticleImageEO> articleImageMap = aArticleEO.getArticleImageCollection().stream()
				.collect(Collectors.toMap(e -> e.getImage().getImageId(), e -> e));

		Document doc = Jsoup.parse(aArticleText, "", Parser.xmlParser());

		Set<BCcDataId> duplicatedImageIdSet = new HashSet<>();

		doc.select("img").forEach(element -> {

			String imageAttrString = element.attr("src");
			String[] splittedAttributeInfo = imageAttrString.split(",");
			BCcImageEO imageEO = null;

			if (splittedAttributeInfo.length >= 2 && StringUtils.startsWith(splittedAttributeInfo[0], "data:image")) {

				imageEO = imageTOResolver.uploadBase64Image(imageAttrString, null);

				if (imageEO != null) {
					String imageSrc = applicationLinkProvider.encodeImageSrc(imageEO.getImageId(), BCnImageType.MEDIUM);
					element.attr("src", imageSrc);
				}
			}
			else {

				BCcDataId imageId = applicationLinkProvider.decodeImageSrc(imageAttrString);
				if (imageId != null && duplicatedImageIdSet.add(imageId)) {
					imageEO = resourceDAO.findImage(imageId);
				}
			}

			if (imageEO != null) {

				BCcArticleImageEO articleImageEO = articleImageMap.remove(imageEO.getImageId());

				if (articleImageEO == null) {

					BCcArticleImageEO newArticleImageEO = new BCcArticleImageEO();
					newArticleImageEO.setArticle(aArticleEO);
					newArticleImageEO.setImage(imageEO);

					articleDAO.insertArticleImage(newArticleImageEO);
				}
			}
		});

		articleImageMap.forEach((aImageId, aArticleImageEO) -> articleDAO.deleteArticleImage(aArticleImageEO));
		String resultDoc = doc.outerHtml();

		return resultDoc;
	}

	@Override
	public Integer likeArticle(BCiSessionUser aSessionUser, BCcArticleEO aArticleEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcArticleLikeEO articleLikeEO = articleDAO.findArticleLike(aArticleEO.getArticleId(), aSessionUser.getUserId());

		if (articleLikeEO != null) {
			throw new IllegalStateException(
					"The article [" + aArticleEO.getArticleId() + "] was already marked as like by the user [" + aSessionUser.getUserId()
							+ "]!");
		}

		BCcMemberEO memberEO = memberDAO.getMemberByUser(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());

		articleLikeEO = new BCcArticleLikeEO();
		articleLikeEO.setArticle(aArticleEO);
		articleLikeEO.setMember(memberEO);

		articleDAO.insertArticleLike(articleLikeEO);
		articleDAO.flush();

		int likeCount = aArticleEO.getArticleLikeCollection().size();

		return likeCount;

	}

	private BCcNodeInfo shortenNode(Node aNode, Integer aMaxTextLength) {
		if (aMaxTextLength <= 0) {
			return new BCcNodeInfo(0, true);
		}

		if (aNode instanceof TextNode) {
			TextNode textNode = (TextNode) aNode;
			if (nonWhitespaceLength(textNode.text()) > aMaxTextLength) {
				textNode.text(createWholeWordSubstring(textNode.text(), aMaxTextLength));
				return new BCcNodeInfo(aMaxTextLength, false);
			}
			return new BCcNodeInfo(nonWhitespaceLength(textNode.text()), false);
		}
		else if (aNode instanceof Element) {
			Element element = (Element) aNode;
			int currMaxLength = aMaxTextLength;
			List<Node> toRemove = new ArrayList<>();
			boolean itIsOver = false;

			for (Node childNode : element.childNodes()) {
				BCcNodeInfo childInfo = shortenNode(childNode, currMaxLength);
				if (childInfo.isToRemove()) {
					toRemove.add(childNode);
				}
				currMaxLength -= childInfo.getLength();
			}
			if (isTableRow(element) && !toRemove.isEmpty()) {
				toRemove.clear();
				toRemove.addAll(element.childNodes());
				itIsOver = true;
			}
			toRemove.forEach(Node::remove);

			if (element.childNodes().size() <= 0) {
				if (itIsOver) {
					return new BCcNodeInfo(aMaxTextLength, true);
				}
				else {
					return new BCcNodeInfo(0, false);
				}
			}
			else {
				return new BCcNodeInfo(BCsCommonUtils.subtractIntegers(aMaxTextLength, currMaxLength), false);
			}
		}
		else {
			return new BCcNodeInfo(0, false);
		}
	}

	private boolean isTableRow(Element aElement) {
		return aElement.tagName().equals("tr");
	}

	private long nonWhitespaceLength(String aStr) {
		return aStr.chars()
				.filter(c -> !Character.isWhitespace(c))
				.count();
	}

	private String createWholeWordSubstring(String aStr, int aLastIndex) {
		if (aLastIndex == aStr.length()) {
			return aStr;
		}

		int end = 0;
		int nonWhiteSpaceChars = 0;

		for (int i = 0; i < aStr.length(); i++) {
			if (nonWhiteSpaceChars == aLastIndex) {
				end = i;
				break;
			}
			if (!Character.isWhitespace(aStr.charAt(i))) {
				nonWhiteSpaceChars++;
			}
		}

		while (end > 0 && !Character.isWhitespace(aStr.charAt(end))) {
			end--;
		}

		return aStr.substring(0, end);
	}

	private static final class BCcNodeInfo {

		private final long length;
		private final boolean toRemove;

		BCcNodeInfo(long aLength, boolean aToRemove) {
			length = aLength;
			toRemove = aToRemove;
		}

		/**
		 * Gets length
		 *
		 * @return length
		 */
		public long getLength() {
			return length;
		}

		/**
		 * Gets toRemove
		 *
		 * @return toRemove
		 */
		public boolean isToRemove() {
			return toRemove;
		}
	}

}
