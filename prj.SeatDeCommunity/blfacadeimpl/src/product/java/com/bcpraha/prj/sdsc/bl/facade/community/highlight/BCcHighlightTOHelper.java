package com.bcpraha.prj.sdsc.bl.facade.community.highlight;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.to.community.highlight.BCiHighlightItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCigdHighlightBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCigdHighlightConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCigdHighlightContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCigdHighlightOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;

/**
 * <p>
 * Title: {@link BCcHighlightTOHelper}
 * </p>
 * <p>
 * Description: Highlight TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.03.2019 10:46
 */
@Service
public class BCcHighlightTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiHighlightContextDataOTO}
	 *
	 * @param aHighlightContextData TO to fill
	 * @param aHighlightEO highlight EO
	 * @return filled TO
	 */
	public BCigdHighlightContextDataOTO fillHighlightContextDataOTO(
			BCigdHighlightContextDataOTO aHighlightContextData,
			BCcHighlightEO aHighlightEO) {

		aHighlightContextData.setHighlightId(aHighlightEO.getHighlightId());

		return aHighlightContextData;
	}

	/**
	 * Fills {@link BCiHighlightOTO}
	 *
	 * @param aHighlightOTO TO to fill
	 * @param aIsInternalLink is internal link
	 * @param aHighlightEO highlight EO
	 * @return filled TO
	 */
	public BCigdHighlightOTO fillHighlightOTO(
			BCigdHighlightOTO aHighlightOTO,
			boolean aIsInternalLink,
			BCcHighlightEO aHighlightEO) {

		BCcArticleEO articleEO = aHighlightEO.getArticle();
		BCcImageEO imageEO = aHighlightEO.getImage();
		BCcResponsiveImageEO responsiveImageEO = imageEO.getResponsiveImageCollection().stream()
				.filter(e -> BCnImageType.ORIGINAL.equals(e.getImageType()))
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("Invalid image!"));

		aHighlightOTO.setHighlightId(aHighlightEO.getHighlightId());
		aHighlightOTO.setTitle(articleEO.getArticleTitle());
		aHighlightOTO.setText(articleEO.getArticleText());
		aHighlightOTO.setLinkUrl(aHighlightEO.getLinkUrl());
		aHighlightOTO.setInternalLink(aIsInternalLink);
		aHighlightOTO.setImageId(imageEO.getImageId());
		aHighlightOTO.setImageOriginalHeight(responsiveImageEO.getHeight());
		aHighlightOTO.setImageOriginalWidth(responsiveImageEO.getWidth());

		return aHighlightOTO;
	}

	/**
	 * Fills {@link BCiHighlightBrowseViewOTO}
	 *
	 * @param aHighlightBrowseViewOTO highlight browse view oto
	 * @param aHighlightItemList highlight item oto list
	 * @param aCount item count
	 * @param aPermissionLevel permission level
	 * @return filled TO
	 */
	public BCiHighlightBrowseViewOTO fillHighlightBrowViewOTO(
			BCigdHighlightBrowseViewOTO aHighlightBrowseViewOTO,
			List<BCiHighlightItemOTO> aHighlightItemList,
			Long aCount,
			BCnPermissionLevel aPermissionLevel) {

		fillBaseDataList(aHighlightBrowseViewOTO, aHighlightItemList, aCount);

		aHighlightBrowseViewOTO.setHighlightCreationPermissionLevel(aPermissionLevel);

		return aHighlightBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiHighlightConfigurationOTO}
	 *
	 * @param aHighlightConfigurationOTO highlight configuration OTO
	 * @param aHighlightEO highlight EO
	 * @param aHighlightModificationPermissionLevel highlight modification permission level
	 * @param aHighlightDeletionPermissionLevel highlight deletion permission level
	 * @return filled TO
	 */
	public BCiHighlightConfigurationOTO fillHighlightConfiguration(
			BCigdHighlightConfigurationOTO aHighlightConfigurationOTO,
			BCcHighlightEO aHighlightEO,
			BCnPermissionLevel aHighlightModificationPermissionLevel,
			BCnPermissionLevel aHighlightDeletionPermissionLevel) {

		BCcArticleEO articleEO = aHighlightEO.getArticle();

		aHighlightConfigurationOTO.setHighlightId(aHighlightEO.getHighlightId());
		aHighlightConfigurationOTO.setTitle(articleEO.getArticleTitle());
		aHighlightConfigurationOTO.setText(articleEO.getArticleText());
		aHighlightConfigurationOTO.setImageId(aHighlightEO.getImage().getImageId());
		aHighlightConfigurationOTO.setLinkUrl(aHighlightEO.getLinkUrl());
		aHighlightConfigurationOTO.setActive(aHighlightEO.isActive());
		aHighlightConfigurationOTO.setSortOrder(aHighlightEO.getSortOrder());
		aHighlightConfigurationOTO.setChangeByUserName(resolveDisplayName(aHighlightEO.getChangedBy(), true));
		aHighlightConfigurationOTO.setChangedAt(aHighlightEO.getChangedAt());
		aHighlightConfigurationOTO.setChangeTimestamp(aHighlightEO.getChangeTimestamp());
		aHighlightConfigurationOTO.setHighlightDeletionPermissionLevel(aHighlightModificationPermissionLevel);
		aHighlightConfigurationOTO.setHighlightModificationPermissionLevel(aHighlightDeletionPermissionLevel);

		return aHighlightConfigurationOTO;
	}

	/**
	 * Fills {@link BCiHighlightConfigurationOTO} for a new highlight
	 *
	 * @param aHighlightConfigurationOTO new highlight configuration
	 * @param aHighlightModificationPermissionLevel highlight modification permission level
	 * @param aHighlightDeletionPermissionLevel highlight deletion permission level
	 * @return filled TO
	 */
	public BCiHighlightConfigurationOTO fillHighlightConfigurationForNewHighlight(
			BCigdHighlightConfigurationOTO aHighlightConfigurationOTO,
			BCnPermissionLevel aHighlightModificationPermissionLevel,
			BCnPermissionLevel aHighlightDeletionPermissionLevel) {

		aHighlightConfigurationOTO.setHighlightId(null);
		aHighlightConfigurationOTO.setTitle(null);
		aHighlightConfigurationOTO.setText(null);
		aHighlightConfigurationOTO.setImageId(null);
		aHighlightConfigurationOTO.setLinkUrl(null);
		aHighlightConfigurationOTO.setActive(false);
		aHighlightConfigurationOTO.setSortOrder(null);
		aHighlightConfigurationOTO.setChangeByUserName(null);
		aHighlightConfigurationOTO.setChangeTimestamp(null);
		aHighlightConfigurationOTO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
		aHighlightConfigurationOTO.setHighlightModificationPermissionLevel(aHighlightDeletionPermissionLevel);
		aHighlightConfigurationOTO.setHighlightDeletionPermissionLevel(aHighlightModificationPermissionLevel);

		return aHighlightConfigurationOTO;
	}
}
