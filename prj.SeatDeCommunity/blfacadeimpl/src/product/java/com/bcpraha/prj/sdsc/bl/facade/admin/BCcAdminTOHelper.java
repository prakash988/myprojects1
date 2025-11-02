package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnAdministrationConsoleAction;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiMailingListFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiUserAccountGroupFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdUserAccountGroupBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleActionItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCigdAdministrationConsoleActionItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCigdAdministrationConsoleOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCigdUserAccountGroupBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCigdUserAccountGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicReportGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCigdForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCigdForumTopicArticleReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCigdForumTopicReportGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCigdMailingListBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCigdMailingListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCigdMailingListItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcAdminTOHelper}
 * </p>
 * <p>
 * Description: Admin TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:34
 */
@Service
public class BCcAdminTOHelper extends BCcCommonTOHelper {

	/**
	 * @param aUserAccountGroupItemOTO TO to fill
	 * @param aUserAccountGroupFlatItemOTO user account group flat item oto
	 * @param aUserAccountGroupDeletionPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdUserAccountGroupItemOTO fillUserAccountGroupItemOTO(
			BCigdUserAccountGroupItemOTO aUserAccountGroupItemOTO,
			BCiUserAccountGroupFlatItemOTO aUserAccountGroupFlatItemOTO,
			BCnPermissionLevel aUserAccountGroupDeletionPermissionLevel) {

		aUserAccountGroupItemOTO.setUserAccountGroupId(aUserAccountGroupFlatItemOTO.getUserAccountGroupId());
		aUserAccountGroupItemOTO.setUserAccountGroupNumber(aUserAccountGroupFlatItemOTO.getUserAccountGroupNumber());
		aUserAccountGroupItemOTO.setMasterUserName(aUserAccountGroupFlatItemOTO.getMasterUserName());
		aUserAccountGroupItemOTO.setSlaveUserName(aUserAccountGroupFlatItemOTO.getSlaveUserName());
		aUserAccountGroupItemOTO.setCreatedByUserName(aUserAccountGroupFlatItemOTO.getCreatedByUserName());
		aUserAccountGroupItemOTO.setCreatedAt(aUserAccountGroupFlatItemOTO.getCreatedAt());
		aUserAccountGroupItemOTO.setUserAccountGroupDeletionPermissionLevel(aUserAccountGroupDeletionPermissionLevel);

		return aUserAccountGroupItemOTO;
	}

	/**
	 * @param aUserAccountGroupBrowseViewOTO TO to fill
	 * @param aUserAccountGroupItemList user account group item list
	 * @param aCount item count
	 * @param aUserAccountGroupCreationPermissionLevel permission level
	 * @param aUserAccountGroupListViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdUserAccountGroupBrowseViewOTO fillUserAccountGroupBrowseViewOTO(
			BCcgdUserAccountGroupBrowseViewOTO aUserAccountGroupBrowseViewOTO,
			List<BCiUserAccountGroupItemOTO> aUserAccountGroupItemList,
			Long aCount,
			BCnPermissionLevel aUserAccountGroupCreationPermissionLevel,
			BCnPermissionLevel aUserAccountGroupListViewingPermissionLevel) {

		fillBaseDataList(aUserAccountGroupBrowseViewOTO, aUserAccountGroupItemList, aCount);
		aUserAccountGroupBrowseViewOTO.setUserAccountGroupCreationPermissionLevel(aUserAccountGroupCreationPermissionLevel);
		aUserAccountGroupBrowseViewOTO.setUserAccountGroupListExportPermissionLevel(aUserAccountGroupListViewingPermissionLevel);

		return aUserAccountGroupBrowseViewOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleActionItemOTO}
	 *
	 * @param aAdministrationConsoleActionItemOTO TO to fill
	 * @param aAction action
	 * @param aIsSelected is selected
	 * @param aAdministrationConsoleActionPerformPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdAdministrationConsoleActionItemOTO fillAdministrationConsoleActionItemOTO(
			BCigdAdministrationConsoleActionItemOTO aAdministrationConsoleActionItemOTO,
			BCnAdministrationConsoleAction aAction,
			boolean aIsSelected,
			BCnPermissionLevel aAdministrationConsoleActionPerformPermissionLevel) {

		aAdministrationConsoleActionItemOTO.setSelected(aIsSelected);
		aAdministrationConsoleActionItemOTO.setAdministrationConsoleAction(aAction);
		aAdministrationConsoleActionItemOTO.setAdministrationConsoleActionPerformPermissionLevel(
				aAdministrationConsoleActionPerformPermissionLevel);

		return aAdministrationConsoleActionItemOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleOTO}
	 *
	 * @param aAdministrationConsoleOTO TO to fill
	 * @param aActionList action list
	 * @param aServerInfo server info. eg. ip, host name.
	 * @param aAdministrationConsoleActionPerformPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdAdministrationConsoleOTO fillAdministrationConsoleOTO(
			BCigdAdministrationConsoleOTO aAdministrationConsoleOTO,
			List<BCiAdministrationConsoleActionItemOTO> aActionList,
			String aServerInfo,
			BCnPermissionLevel aAdministrationConsoleActionPerformPermissionLevel) {

		aAdministrationConsoleOTO.setActionList(aActionList);
		aAdministrationConsoleOTO.setServerInfo(aServerInfo);
		aAdministrationConsoleOTO.setAdministrationConsoleActionsPerformPermissionLevel(aAdministrationConsoleActionPerformPermissionLevel);

		return aAdministrationConsoleOTO;
	}

	/**
	 * Fills {@link BCiForumTopicArticleReportItemOTO}
	 *
	 * @param aForumTopicArticleReportItemOTO OTO to fill
	 * @param aForumTopicArticleEO The forum topic article EO
	 * @return Filled OTO
	 */
	public BCigdForumTopicArticleReportItemOTO fillForumTopicArticleReportItemOTO(
			BCigdForumTopicArticleReportItemOTO aForumTopicArticleReportItemOTO,
			BCcForumTopicArticleEO aForumTopicArticleEO) {

		BCcArticleEO articleEO = aForumTopicArticleEO.getArticle();
		BCcForumTopicEO forumTopicEO = aForumTopicArticleEO.getForumTopic();
		BCcUserEO userEO = articleEO.getMember().getUser();

		aForumTopicArticleReportItemOTO.setArticleId(articleEO.getArticleId());
		aForumTopicArticleReportItemOTO.setForumTopicId(forumTopicEO.getForumTopicId());
		aForumTopicArticleReportItemOTO.setAuthorName(BCsCommonUtils.resolveDisplayName(
				userEO.getFirstName(),
				userEO.getLastName(),
				BCnUserState.WITHDRAWN.equals(userEO.getState()),
				false));
		aForumTopicArticleReportItemOTO.setArticleChangedAt(resolveArticleChangeDate(articleEO));
		aForumTopicArticleReportItemOTO.setArticleText(articleEO.getArticleText());

		return aForumTopicArticleReportItemOTO;
	}

	private Date resolveArticleChangeDate(BCcArticleEO aArticleEO) {

		Date createdAt = aArticleEO.getCreatedAt();
		Date changedAt = aArticleEO.getChangedAt();

		if (changedAt != null && changedAt.after(createdAt)) {
			return changedAt;
		}

		return createdAt;
	}

	/**
	 * Fills {@link BCiForumTopicReportGroupItemOTO}
	 *
	 * @param aForumTopicReportGroupItemOTO OTO to fill
	 * @param aForumTopicEO The forum topic EO
	 * @param aItemList the list of the articles
	 * @return Filled OTO
	 */
	public BCigdForumTopicReportGroupItemOTO fillForumTopicReportGroupItemOTO(
			BCigdForumTopicReportGroupItemOTO aForumTopicReportGroupItemOTO,
			BCcForumTopicEO aForumTopicEO,
			List<BCiForumTopicArticleReportItemOTO> aItemList) {

		BCcForumCategoryEO forumCategoryEO = aForumTopicEO.getForumCategory();
		BCcForumEO forumEO = forumCategoryEO.getForum();

		aForumTopicReportGroupItemOTO.setForumName(forumEO.getForumName());
		aForumTopicReportGroupItemOTO.setForumCategoryName(forumCategoryEO.getForumCategoryName());
		aForumTopicReportGroupItemOTO.setForumTopicName(aForumTopicEO.getForumTopicName());
		aForumTopicReportGroupItemOTO.setItemList(aItemList);

		return aForumTopicReportGroupItemOTO;
	}

	/**
	 * Fills {@link BCiForumTopicArticleReportDataTO}
	 *
	 * @param aForumTopicArticleReportDataTO OTO to fill
	 * @param aStartDate start date
	 * @param aEndDate end date
	 * @param aItemList the list of the items
	 * @return Filled OTO
	 */
	public BCigdForumTopicArticleReportDataTO fillForumTopicArticleReportDataTO(
			BCigdForumTopicArticleReportDataTO aForumTopicArticleReportDataTO,
			Date aStartDate,
			Date aEndDate,
			List<BCiForumTopicReportGroupItemOTO> aItemList) {

		aForumTopicArticleReportDataTO.setStartDate(aStartDate);
		aForumTopicArticleReportDataTO.setEndDate(aEndDate);
		aForumTopicArticleReportDataTO.setItemList(aItemList);

		return aForumTopicArticleReportDataTO;
	}

	/**
	 * Fills {@link BCiMailingListContextDataOTO}
	 *
	 * @param aMailingListContextDataOTO OTO to fill
	 * @param aMailingListEO mailing list EO
	 * @return Filled mailing list context data OTO
	 */
	public BCigdMailingListContextDataOTO fillMailingListContextDataOTO(
			BCigdMailingListContextDataOTO aMailingListContextDataOTO,
			BCcMailingListEO aMailingListEO) {

		aMailingListContextDataOTO.setMailingListId(aMailingListEO.getMailingListId());
		aMailingListContextDataOTO.setMailingListType(aMailingListEO.getMailingListType());

		return aMailingListContextDataOTO;
	}

	/**
	 * Fills {@link BCiMailingListBrowseViewOTO}
	 *
	 * @param aMailingListBrowseViewOTO OTO to fill
	 * @param aMailingListId mailing list id
	 * @param aMailingListItemList list of mailing list items
	 * @param aCount count of mailing list items
	 * @param aMailingListItemCreationPermissionLevel permission for creation of mailing list item
	 * @param aMailingListExportPermissionLevel permission for export of mailing list
	 * @return Filled mailing list browse view OTO
	 */
	public BCigdMailingListBrowseViewOTO fillMailingListBrowseViewOTO(
			BCigdMailingListBrowseViewOTO aMailingListBrowseViewOTO,
			BCcDataId aMailingListId,
			List<BCiMailingListItemOTO> aMailingListItemList,
			Long aCount,
			BCnPermissionLevel aMailingListItemCreationPermissionLevel,
			BCnPermissionLevel aMailingListExportPermissionLevel) {

		fillBaseDataList(aMailingListBrowseViewOTO, aMailingListItemList, aCount);
		aMailingListBrowseViewOTO.setMailingListId(aMailingListId);
		aMailingListBrowseViewOTO.setMailingListItemCreationPermissionLevel(aMailingListItemCreationPermissionLevel);
		aMailingListBrowseViewOTO.setMailingListExportPermissionLevel(aMailingListExportPermissionLevel);

		return aMailingListBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiMailingListItemOTO}
	 *
	 * @param aMailingListItemOTO OTO to fill
	 * @param aMailingListFlatItemOTO mailing list items OTO
	 * @param aMailingListItemModificationPermissionLevel permission for modification of mailing list item
	 * @param aMailingListItemDeletionPermissionLevel permission to delete the mailing list item
	 * @return Filled mailing list item OTO
	 */
	public BCigdMailingListItemOTO fillMailingListItemOTO(
			BCigdMailingListItemOTO aMailingListItemOTO,
			BCiMailingListFlatItemOTO aMailingListFlatItemOTO,
			BCnPermissionLevel aMailingListItemModificationPermissionLevel,
			BCnPermissionLevel aMailingListItemDeletionPermissionLevel) {

		aMailingListItemOTO.setMailingListItemId(aMailingListFlatItemOTO.getMailingListItemId());
		aMailingListItemOTO.setEmail(aMailingListFlatItemOTO.getEmail());
		aMailingListItemOTO.setChangeTimestamp(aMailingListFlatItemOTO.getChangeDate().getTime());
		aMailingListItemOTO.setMailingListItemModificationPermissionLevel(aMailingListItemModificationPermissionLevel);
		aMailingListItemOTO.setMailingListItemDeletionPermissionLevel(aMailingListItemDeletionPermissionLevel);

		return aMailingListItemOTO;
	}

}
