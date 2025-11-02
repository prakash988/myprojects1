package com.bcpraha.prj.sdbp.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock.BCcTocTextBlockTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.common.util.BCcJsoupSafelist;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCcgdTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCcgdTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCcgdTocTextBlockPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiChangedTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiNewTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCigdTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiTocTextBlockDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTocTextBlockFacade}
 * </p>
 * <p>
 * Description: Toc Text Block Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.09.2022 10:51
 */
@Service
public class BCcTocTextBlockFacade extends BCcCommonFacade implements BCiTocTextBlockFacade {

	private static final String TOC_TEXT_BLOCK_ID_PARAM_NAME = "aTocTextBlockId";

	private static final int MAX_TOC_TEXT_BLOCK_SIZE = 4000;

	private static final Set<BCnPromoteActionVersionState> TOC_TEXT_BLOCK_FILTER_PROMOTE_ACTION_VERSION_STATE_SET = Set.of(
			BCnPromoteActionVersionState.NOT_PUBLISHED,
			BCnPromoteActionVersionState.PUBLISHED);

	private static final List<String> BACKGROUND_COLOR_HTML_CODE_LIST = List.of("rgb(252, 193, 103)", "hsl(36, 96.1%, 69.6%)", "#fcc167");

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcTocTextBlockTOHelper tocTextBlockTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_TOC_TEXT_BLOCK_LIST)
	public BCiTocTextBlockBrowseViewOTO getTocTextBlockBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		List<BCiTocTextBlockItemOTO> tocTextBlockItemList = tocTextBlockDAO.getTocTextBlockItemList(null, null, aDataFilter);
		Long tocTextBlockItemCount = tocTextBlockDAO.getTocTextBlockItemCount(null, null, aDataFilter);

		BCnPermissionLevel tocTextBlockCreationPermissionLevel = adminSecurityResolver.resolveTocTextBlockCreationPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel tocTextBlockExportListPermissionLevel = adminSecurityResolver.resolveTocTextBlockListExportPermissionLevel(
				sessionUser);

		BCiTocTextBlockBrowseViewOTO tocTextBlockBrowseViewOTO = tocTextBlockTOHelper.fillTocTextBlockBrowseViewOTO(
				new BCcgdTocTextBlockBrowseViewOTO(),
				tocTextBlockItemList,
				tocTextBlockItemCount,
				tocTextBlockCreationPermissionLevel,
				tocTextBlockExportListPermissionLevel);

		return tocTextBlockBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_TOC_TEXT_BLOCK_LIST)
	public BCiGridConfigurationOTO modifyTocTextBlockGridConfiguration(
			BCnTocTextBlockGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_TOC_TEXT_BLOCK_LIST)
	public String getTocTextBlockBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createTocTextBlockBrowseExport(aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_TOC_TEXT_BLOCK_LIST)
	public BCcDataId getTocTextBlockBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createTocTextBlockBrowseExport(aFilter, null);
	}

	private BCcDataId createTocTextBlockBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getTocTextBlockDAO().getTocTextBlockItemList(null, null, aFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_TOC_TEXT_BLOCK, paramName = TOC_TEXT_BLOCK_ID_PARAM_NAME)
	public BCiTocTextBlockDetailOTO getTocTextBlockDetail(BCcDataId aTocTextBlockId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcTocTextBlockEO tocTextBlockEO = tocTextBlockDAO.getTocTextBlock(aTocTextBlockId, LockMode.NONE);

		BCnPermissionLevel tocTextBlockCreationPermissionLevel = adminSecurityResolver.resolveTocTextBlockCreationPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel tocTextBlockCopyingPermissionLevel = adminSecurityResolver.resolveTocTextBlockCreationPermissionLevel(
				sessionUser,
				aTocTextBlockId);
		BCnPermissionLevel tocTextBlockModificationPermissionLevel = adminSecurityResolver.resolveTocTextBlockModificationPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel tocTextBlockDeletionPermissionLevel = adminSecurityResolver.resolveTocTextBlockDeletionPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel tocTextBlockPromoteActionListViewingPermissionLevel = adminSecurityResolver.resolveTocTextBlockPromoteActionListViewingPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());

		BCnPermissionLevel tocCategoryFieldPermissionLevel = adminSecurityResolver.resolveTocTextBlockTocCategoryFieldPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel isForInternalFieldPermissionLevel = adminSecurityResolver.resolveTocTextBlockIsForInternalFieldPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel isForDealerFieldPermissionLevel = adminSecurityResolver.resolveTocTextBlockIsForDealerFieldPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel isForCustomerFieldPermissionLevel = adminSecurityResolver.resolveTocTextBlockIsForCustomerFieldPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel formattedTextFieldPermissionLevel = adminSecurityResolver.resolveTocTextBlockFormattedTextFieldPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());
		BCnPermissionLevel isImportantFieldPermissionLevel = adminSecurityResolver.resolveTocTextBlockIsImportantFieldPermissionLevel(
				sessionUser,
				tocTextBlockEO.getTocTextBlockId());

		BCiTocTextBlockDetailOTO tocTextBlockDetailOTO = tocTextBlockTOHelper.fillTocTextBlockDetailOTO(
				new BCcgdTocTextBlockDetailOTO(),
				tocTextBlockEO,
				MAX_TOC_TEXT_BLOCK_SIZE,
				tocTextBlockCreationPermissionLevel,
				tocTextBlockModificationPermissionLevel,
				tocTextBlockCopyingPermissionLevel,
				tocTextBlockDeletionPermissionLevel,
				tocTextBlockPromoteActionListViewingPermissionLevel,
				tocCategoryFieldPermissionLevel,
				isForInternalFieldPermissionLevel,
				isForDealerFieldPermissionLevel,
				isForCustomerFieldPermissionLevel,
				formattedTextFieldPermissionLevel,
				isImportantFieldPermissionLevel);

		return tocTextBlockDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_TOC_TEXT_BLOCK, paramName = "aSourceTocTextBlockId")
	public BCiTocTextBlockDetailOTO getTocTextBlockDetailForNew(BCcDataId aSourceTocTextBlockId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcTocTextBlockEO sourceTocTextBlockEO = null;
		if (aSourceTocTextBlockId != null) {
			sourceTocTextBlockEO = tocTextBlockDAO.getTocTextBlock(aSourceTocTextBlockId, LockMode.NONE);
		}

		BCnPermissionLevel tocTextBlockCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel tocTextBlockModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel tocTextBlockCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel tocTextBlockDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewTocTextBlockPromoteActionListPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel tocCategoryFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isForInternalFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isForDealerFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isForCustomerFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel formattedTextFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isImportantFieldPermissionLevel = BCnPermissionLevel.ENABLED;

		BCigdTocTextBlockDetailOTO tocTextBlockDetailOTO = tocTextBlockTOHelper.fillTocTextBlockDetailOTOForNew(
				new BCcgdTocTextBlockDetailOTO(),
				sourceTocTextBlockEO,
				MAX_TOC_TEXT_BLOCK_SIZE,
				tocTextBlockCreationPermissionLevel,
				tocTextBlockModificationPermissionLevel,
				tocTextBlockCopyingPermissionLevel,
				tocTextBlockDeletionPermissionLevel,
				viewTocTextBlockPromoteActionListPermissionLevel,
				tocCategoryFieldPermissionLevel,
				isForInternalFieldPermissionLevel,
				isForDealerFieldPermissionLevel,
				isForCustomerFieldPermissionLevel,
				formattedTextFieldPermissionLevel,
				isImportantFieldPermissionLevel);

		return tocTextBlockDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_TOC_TEXT_BLOCK)
	public BCcDataId createTocTextBlock(BCiNewTocTextBlockITO aNewTocTextBlockITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcTocTextBlockEO tocTextBlockEO = new BCcTocTextBlockEO();

		String tocTextBlockCode = tocTextBlockDAO.generateTocTextBlockCode();
		tocTextBlockEO.setTocTextBlockCode(tocTextBlockCode);
		tocTextBlockEO.setImportant(false);

		updateTocTextBlock(sessionUser, aNewTocTextBlockITO, tocTextBlockEO);
		tocTextBlockEO.setCreatedBy(userEO);
		tocTextBlockEO.setCreatedAt(BCsDateTimeUtils.createCurrentDate());

		tocTextBlockEO = tocTextBlockDAO.insertTocTextBlock(tocTextBlockEO);
		return tocTextBlockEO.getTocTextBlockId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_TOC_TEXT_BLOCK, paramName = "aChangedTocTextBlockITO.tocTextBlockId")
	public void modifyTocTextBlock(BCiChangedTocTextBlockITO aChangedTocTextBlockITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcTocTextBlockEO tocTextBlockEO = tocTextBlockDAO.getTocTextBlock(
				aChangedTocTextBlockITO.getTocTextBlockId(),
				LockMode.PESSIMISTIC_WRITE);

		updateTocTextBlock(sessionUser, aChangedTocTextBlockITO, tocTextBlockEO);
	}

	private void updateTocTextBlock(
			BCiSessionUser aSessionUser,
			BCiTocTextBlockITO aTocTextBlockITO,
			BCcTocTextBlockEO aTocTextBlockEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTocCategoryEO tocCategoryEO = tocTextBlockDAO.getTocCategory(aTocTextBlockITO.getTocCategoryId(), LockMode.NONE);

		boolean changed = validateAndUpdateValue(
				tocCategoryEO,
				aTocTextBlockEO.getTocCategory(),
				!BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_CATEGORY_ID_NULLABLE,
				() -> adminSecurityResolver.resolveTocTextBlockTocCategoryFieldPermissionLevel(aSessionUser, aTocTextBlockEO.getTocTextBlockId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_MONETARY_TOC_TEXT_BLOCK_DETAIL_OTO.TOC_CATEGORY,
				aTocTextBlockEO::setTocCategory,
				false);
		changed = updateValue(
				aTocTextBlockITO.getKeyword(),
				aTocTextBlockEO.getKeyword(),
				aTocTextBlockEO::setKeyword,
				changed);
		changed = updateValue(
				aTocTextBlockITO.isActive(),
				aTocTextBlockEO.isActive(),
				aTocTextBlockEO::setActive,
				changed);
		changed = validateAndUpdateValue(
				aTocTextBlockITO.isForInternal(),
				aTocTextBlockEO.isForInternal(),
				!BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_INTERNAL_NULLABLE,
				() -> adminSecurityResolver.resolveTocTextBlockIsForInternalFieldPermissionLevel(aSessionUser, aTocTextBlockEO.getTocTextBlockId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_MONETARY_TOC_TEXT_BLOCK_DETAIL_OTO.FOR_INTERNAL,
				aTocTextBlockEO::setForInternal,
				changed);
		changed = validateAndUpdateValue(
				aTocTextBlockITO.isForDealer(),
				aTocTextBlockEO.isForDealer(),
				!BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_DEALER_NULLABLE,
				() -> adminSecurityResolver.resolveTocTextBlockIsForDealerFieldPermissionLevel(aSessionUser, aTocTextBlockEO.getTocTextBlockId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_MONETARY_TOC_TEXT_BLOCK_DETAIL_OTO.FOR_DEALER,
				aTocTextBlockEO::setForDealer,
				changed);
		changed = validateAndUpdateValue(
				aTocTextBlockITO.isForCustomer(),
				aTocTextBlockEO.isForCustomer(),
				!BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_FOR_CUSTOMER_NULLABLE,
				() -> adminSecurityResolver.resolveTocTextBlockIsForCustomerFieldPermissionLevel(aSessionUser, aTocTextBlockEO.getTocTextBlockId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_MONETARY_TOC_TEXT_BLOCK_DETAIL_OTO.FOR_CUSTOMER,
				aTocTextBlockEO::setForCustomer,
				changed);
		changed = validateAndUpdateValue(
				aTocTextBlockITO.isImportant(),
				aTocTextBlockEO.isImportant(),
				!BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.IS_IMPORTANT_NULLABLE,
				() -> adminSecurityResolver.resolveTocTextBlockIsImportantFieldPermissionLevel(aSessionUser, aTocTextBlockEO.getTocTextBlockId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_MONETARY_TOC_TEXT_BLOCK_DETAIL_OTO.IMPORTANT,
				aTocTextBlockEO::setImportant,
				changed);

		BCnPermissionLevel formattedTextFieldPermissionLevel = adminSecurityResolver.resolveTocTextBlockFormattedTextFieldPermissionLevel(
				aSessionUser,
				aTocTextBlockEO.getTocTextBlockId());
		if (BCnPermissionLevel.ENABLED.equals(formattedTextFieldPermissionLevel)) {

			BCcJsoupSafelist safeList = BCcJsoupSafelist.simpleText()
					.addTags("div", "span", "ul", "ol", "li", "br")
					.addAllowedAttributeValue("span", "style", "white-space:pre");
			BACKGROUND_COLOR_HTML_CODE_LIST
					.forEach(c -> safeList.addAllowedAttributeValue(":all", "style", "background-color:" + c));
			String plainText = Jsoup.clean(aTocTextBlockITO.getFormattedText(), Safelist.none());
			String formattedText = Jsoup.clean(
					aTocTextBlockITO.getFormattedText(),
					"",
					safeList,
					new Document.OutputSettings().prettyPrint(false));

			if (formattedText.length() > MAX_TOC_TEXT_BLOCK_SIZE || plainText.length() > MAX_TOC_TEXT_BLOCK_SIZE) {
				throw localizableException(BCsLocalizator.getText(BCrgSDBPBundle.TEXTBLOCK_FACADE_TEXTBLOCKEXCEEDSLIMIT), BCnMessageType.ERROR);
			}

			changed = updateValue(
					plainText,
					aTocTextBlockEO.getPlainText(),
					aTocTextBlockEO::setPlainText,
					changed);
			changed = updateValue(
					formattedText,
					aTocTextBlockEO.getFormattedText(),
					aTocTextBlockEO::setFormattedText,
					changed);
		}

		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			aTocTextBlockEO.setChangedBy(userEO);
			aTocTextBlockEO.setChangedAt(currentDate);
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_TOC_TEXT_BLOCK, paramName = TOC_TEXT_BLOCK_ID_PARAM_NAME)
	public void deleteTocTextBlock(BCcDataId aTocTextBlockId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcTocTextBlockEO tocTextBlockEO = tocTextBlockDAO.getTocTextBlock(aTocTextBlockId, LockMode.PESSIMISTIC_WRITE);
		tocTextBlockEO.setChangeTimestamp(aChangeTimestamp);

		tocTextBlockDAO.deleteTocTextBlock(tocTextBlockEO);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST, paramName = TOC_TEXT_BLOCK_ID_PARAM_NAME)
	public BCiTocTextBlockPromoteActionBrowseViewOTO getTocTextBlockPromoteActionBrowseView(
			BCcDataId aTocTextBlockId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		List<BCiTocTextBlockPromoteActionItemOTO> tocTextBlockPromoteActionItemList = tocTextBlockDAO.getTocTextBlockPromoteActionItemList(
				aTocTextBlockId,
				TOC_TEXT_BLOCK_FILTER_PROMOTE_ACTION_VERSION_STATE_SET,
				aDataFilter);
		Long tocTextBlockPromoteActionItemCount = tocTextBlockDAO.getTocTextBlockPromoteActionItemCount(
				aTocTextBlockId,
				TOC_TEXT_BLOCK_FILTER_PROMOTE_ACTION_VERSION_STATE_SET,
				aDataFilter);

		BCnPermissionLevel tocTextBlockPromoteActionListExportPermissionLevel = adminSecurityResolver.resolveTocTextBlockPromoteActionListExportPermissionLevel(
				sessionUser,
				aTocTextBlockId);

		BCiTocTextBlockPromoteActionBrowseViewOTO tocTextBlockPromoteActionBrowseViewOTO = tocTextBlockTOHelper.fillTocTextBlockPromoteActionBrowseViewOTO(
				new BCcgdTocTextBlockPromoteActionBrowseViewOTO(),
				tocTextBlockPromoteActionItemList,
				tocTextBlockPromoteActionItemCount,
				tocTextBlockPromoteActionListExportPermissionLevel);

		return tocTextBlockPromoteActionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST)
	public BCiGridConfigurationOTO modifyTocTextBlockPromoteActionGridConfiguration(
			BCnTocTextBlockPromoteActionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST, paramName = TOC_TEXT_BLOCK_ID_PARAM_NAME)
	public String getTocTextBlockPromoteActionBrowseExportAsyncProcess(BCcDataId aTocTextBlockId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createTocTextBlockPromoteActionBrowseExport(aTocTextBlockId, aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST, paramName = TOC_TEXT_BLOCK_ID_PARAM_NAME)
	public BCcDataId getTocTextBlockPromoteActionBrowseExport(BCcDataId aTocTextBlockId, BCiExportDataFilterITO<?> aFilter) {
		return createTocTextBlockPromoteActionBrowseExport(aTocTextBlockId, aFilter, null);
	}

	private BCcDataId createTocTextBlockPromoteActionBrowseExport(
			BCcDataId aTocTextBlockId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getTocTextBlockDAO().getTocTextBlockPromoteActionItemList(
						aTocTextBlockId,
						TOC_TEXT_BLOCK_FILTER_PROMOTE_ACTION_VERSION_STATE_SET,
						aFilter)));

		return exportDocId;

	}

	/* Supportive methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableTocCategoryList() {
		return getAvailableTocCategoryList(BCcTocCategoryEO::getTocCategoryId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterTocCategoryList() {
		return getAvailableTocCategoryList(BCcTocCategoryEO::getCategoryName);
	}

	private <KeyType> List<BCiKeyValueOTO<KeyType, String>> getAvailableTocCategoryList(Function<BCcTocCategoryEO, KeyType> aKeyResolver) {
		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		List<BCcTocCategoryEO> tocCategoryList = tocTextBlockDAO.getTocCategoryList();

		return tocCategoryList.stream()
				.sorted(Comparator.comparing(BCcTocCategoryEO::getSortOrder))
				.map(tc -> tocTextBlockTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aKeyResolver.apply(tc),
						tc.getCategoryName()))
				.collect(Collectors.toList());
	}
}