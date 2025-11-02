package com.bcpraha.prj.psafs.bl.facade.news;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.news.BCiNewsItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCigdNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCigdNewsDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCigdNewsInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCigdNewsOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCigdNewsOverviewOTO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsUserRoleEO;

/**
 * <p>
 * Title: {@link BCcNewsTOHelper}
 * </p>
 * <p>
 * Description: News TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcNewsTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiNewsBrowseViewOTO}
	 *
	 * @param aNewsBrowseViewOTO TO to fill
	 * @param aNewsList List of news items
	 * @param aTotalCount total count
	 * @param aNewsViewingPermissionLevel Permission level
	 * @param aNewsCreationPermissionLevel Permission level
	 * @param aNewsModificationPermissionLevel Permission level
	 * @param aNewsListExportPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdNewsBrowseViewOTO fillNewsBrowseViewOTO(
			BCigdNewsBrowseViewOTO aNewsBrowseViewOTO,
			List<BCiNewsItemOTO> aNewsList,
			Long aTotalCount,
			BCnPermissionLevel aNewsViewingPermissionLevel,
			BCnPermissionLevel aNewsCreationPermissionLevel,
			BCnPermissionLevel aNewsModificationPermissionLevel,
			BCnPermissionLevel aNewsListExportPermissionLevel) {

		fillBaseDataList(aNewsBrowseViewOTO, aNewsList, aTotalCount);

		aNewsBrowseViewOTO.setNewsViewingPermissionLevel(aNewsViewingPermissionLevel);
		aNewsBrowseViewOTO.setNewsCreationPermissionLevel(aNewsCreationPermissionLevel);
		aNewsBrowseViewOTO.setNewsModificationPermissionLevel(aNewsModificationPermissionLevel);
		aNewsBrowseViewOTO.setNewsListExportPermissionLevel(aNewsListExportPermissionLevel);

		return aNewsBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiNewsOverviewItemOTO}
	 *
	 * @param aNewsOverviewItemOTO TO to fill
	 * @param aNewsEO Source data
	 * @return Filled TO
	 */
	public BCigdNewsOverviewItemOTO fillNewsOverviewItemOTO(BCigdNewsOverviewItemOTO aNewsOverviewItemOTO, BCcNewsEO aNewsEO) {

		Collection<BCcNewsDocumentEO> newsDocumentCollection = aNewsEO.getNewsDocumentCollection();
		BCiKeyValueOTO<BCcDataId, String> newsDocumentDescriptorOTO = createNewsDocumentDescriptor(newsDocumentCollection);

		aNewsOverviewItemOTO.setNewsId(aNewsEO.getNewsId());
		aNewsOverviewItemOTO.setTitle(aNewsEO.getTitle());
		aNewsOverviewItemOTO.setDescription(aNewsEO.getDescription());
		aNewsOverviewItemOTO.setValidSince(aNewsEO.getValidSince());
		aNewsOverviewItemOTO.setValidUntil(aNewsEO.getValidUntil());
		aNewsOverviewItemOTO.setDocument(newsDocumentDescriptorOTO);

		return aNewsOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiNewsOverviewOTO}
	 *
	 * @param aNewsOverviewOTO TO to fill
	 * @param aNewsItemList List of news item
	 * @return Filled TO
	 */
	public BCigdNewsOverviewOTO fillNewsOverviewOTO(BCigdNewsOverviewOTO aNewsOverviewOTO, List<BCiNewsOverviewItemOTO> aNewsItemList) {

		aNewsOverviewOTO.setNewsItemList(aNewsItemList);

		return aNewsOverviewOTO;
	}

	/**
	 * Fills {@link BCiNewsInfoOTO}
	 *
	 * @param aNewsInfoOTO TO to fill
	 * @param aNewsEO Source data
	 * @return Filled TO
	 */
	public BCigdNewsInfoOTO fillNewsInfoOTO(BCigdNewsInfoOTO aNewsInfoOTO, BCcNewsEO aNewsEO) {

		BCiKeyValueOTO<BCcDataId, String> newsDocumentDescriptorOTO = createNewsDocumentDescriptor(aNewsEO.getNewsDocumentCollection());

		Collection<BCcNewsUserRoleEO> newsUserRoleCollection = aNewsEO.getNewsUserRoleCollection();
		List<BCnUserRole> allowedUserRoleList = new ArrayList<>(newsUserRoleCollection.size());
		for (BCcNewsUserRoleEO newsUserRoleEO : newsUserRoleCollection) {
			BCnUserRole userRole = newsUserRoleEO.getUserRoleDefinition().getUserRole();
			allowedUserRoleList.add(userRole);
		}

		aNewsInfoOTO.setNewsId(aNewsEO.getNewsId());
		aNewsInfoOTO.setTitle(aNewsEO.getTitle());
		aNewsInfoOTO.setDescription(aNewsEO.getDescription());
		aNewsInfoOTO.setIsActive(aNewsEO.isActive());
		aNewsInfoOTO.setValidSince(aNewsEO.getValidSince());
		aNewsInfoOTO.setValidUntil(aNewsEO.getValidUntil());

		aNewsInfoOTO.setDocument(newsDocumentDescriptorOTO);
		aNewsInfoOTO.setAllowedUserRoleList(allowedUserRoleList);

		return aNewsInfoOTO;
	}

	/**
	 * Fills {@link BCiNewsInfoOTO}
	 *
	 * @param aNewsInfoOTO TO to fill
	 * @return Filled TO
	 */
	public BCigdNewsInfoOTO fillNewsInfoOTOForNewNews(BCigdNewsInfoOTO aNewsInfoOTO) {

		List<BCnUserRole> allowedUserRoleList = Collections.emptyList();

		aNewsInfoOTO.setNewsId(null);
		aNewsInfoOTO.setTitle(null);
		aNewsInfoOTO.setDescription(null);
		aNewsInfoOTO.setIsActive(true);
		aNewsInfoOTO.setValidSince(null);
		aNewsInfoOTO.setValidUntil(null);

		aNewsInfoOTO.setDocument(null);
		aNewsInfoOTO.setAllowedUserRoleList(allowedUserRoleList);

		return aNewsInfoOTO;
	}

	/**
	 * Fills {@link BCiNewsDetailOTO}
	 *
	 * @param aNewsDetailOTO TO to fill
	 * @param aNewsEO Source data
	 * @param aNewsModificationPermissionLevel Permission level
	 * @param aNewsDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdNewsDetailOTO fillNewsDetailOTO(
			BCigdNewsDetailOTO aNewsDetailOTO,
			BCcNewsEO aNewsEO,
			BCnPermissionLevel aNewsModificationPermissionLevel,
			BCnPermissionLevel aNewsDeletionPermissionLevel) {

		fillNewsInfoOTO(aNewsDetailOTO, aNewsEO);

		aNewsDetailOTO.setNewsModificationPermissionLevel(aNewsModificationPermissionLevel);
		aNewsDetailOTO.setNewsDeletionPermissionLevel(aNewsDeletionPermissionLevel);

		aNewsDetailOTO.setChangeTimestamp(aNewsEO.getChangeTimestamp());

		return aNewsDetailOTO;
	}

	/**
	 * Fills {@link BCiNewsDetailOTO}
	 *
	 * @param aNewsDetailOTO TO to fill
	 * @param aNewsModificationPermissionLevel Permission level
	 * @param aNewsDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdNewsDetailOTO fillNewsDetailOTOForNewNews(
			BCigdNewsDetailOTO aNewsDetailOTO,
			BCnPermissionLevel aNewsModificationPermissionLevel,
			BCnPermissionLevel aNewsDeletionPermissionLevel) {

		fillNewsInfoOTOForNewNews(aNewsDetailOTO);

		aNewsDetailOTO.setNewsModificationPermissionLevel(aNewsModificationPermissionLevel);
		aNewsDetailOTO.setNewsDeletionPermissionLevel(aNewsDeletionPermissionLevel);

		aNewsDetailOTO.setChangeTimestamp(null);

		return aNewsDetailOTO;
	}

	/**
	 * Creates list of task document descriptors
	 *
	 * @param aNewsDocumentCollection List of task documents in EOs
	 * @return list of task document descriptors
	 */
	private BCiKeyValueOTO<BCcDataId, String> createNewsDocumentDescriptor(Collection<BCcNewsDocumentEO> aNewsDocumentCollection) {

		if (aNewsDocumentCollection.size() > 1) {
			throw new IllegalStateException("Only one document can be assigned to the \"news\"!");
		}

		BCiKeyValueOTO<BCcDataId, String> documentDescriptionOTO = aNewsDocumentCollection.stream()
				.map(e -> createDocumentDescriptionOTO(e.getDocument(), true))
				.findFirst()
				.orElse(null);

		return documentDescriptionOTO;
	}
}
