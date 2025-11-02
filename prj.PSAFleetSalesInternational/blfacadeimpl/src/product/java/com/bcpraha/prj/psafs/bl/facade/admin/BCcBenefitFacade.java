package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Date;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBenefitGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.admin.benefit.BCiBenefitItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.benefit.BCcBenefitTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCcgdBenefitBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCcgdBenefitDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiChangedBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiNewBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcBenefitFacade}
 * </p>
 * <p>
 * Description: Benefit Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 12:09
 */
@Service
public class BCcBenefitFacade extends BCcCommonFacade implements BCiBenefitFacade {

	private static final String BENEFIT_ID_PARAM_NAME = "aBenefitId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcBenefitTOHelper benefitTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENEFIT_LIST)
	public BCiBenefitBrowseViewOTO getBenefitBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveBenefitSecurityCondition(
				sessionUser,
				false);

		List<BCiBenefitItemOTO> benefitItemList = systemDAO.getBenefitItemList(
				marketSecurityCondition.getMarketCondition(),
				aDataFilter);
		Long benefitItemCount = systemDAO.getBenefitItemCount(marketSecurityCondition.getMarketCondition(), aDataFilter);

		BCnPermissionLevel benefitCreationPermissionLevel = adminSecurityResolver.resolveBenefitCreationPermissionLevel(sessionUser);
		BCnPermissionLevel benefitListExportPermissionLevel = adminSecurityResolver.resolveBenefitListExportPermissionLevel(
				sessionUser);

		BCiBenefitBrowseViewOTO benefitBrowseViewOTO = benefitTOHelper.fillBenefitBrowseViewOTO(
				new BCcgdBenefitBrowseViewOTO(),
				benefitItemList,
				benefitItemCount,
				benefitCreationPermissionLevel,
				benefitListExportPermissionLevel);

		return benefitBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENEFIT_LIST)
	public BCiGridConfigurationOTO modifyBenefitGridConfiguration(
			BCnBenefitGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();
		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.MARKET_NAME,
				null);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_BENEFIT_LIST)
	public String getBenefitBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createBenefitBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createBenefitBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveBenefitSecurityCondition(
							sessionUser, false);
					return systemDAO.getBenefitItemList(marketSecurityCondition.getMarketCondition(), filter);
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENEFIT, paramName = BENEFIT_ID_PARAM_NAME)
	public BCiBenefitDetailOTO getBenefitDetail(BCcDataId aBenefitId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcBenefitEO benefitEO = systemDAO.getBenefit(aBenefitId, LockMode.NONE);

		BCnPermissionLevel benefitModificationPermissionLevel = adminSecurityResolver.resolveBenefitModificationPermissionLevel(
				sessionUser,
				aBenefitId);
		BCnPermissionLevel benefitDeletionPermissionLevel = adminSecurityResolver.resolveBenefitDeletionPermissionLevel(
				sessionUser,
				aBenefitId);

		BCnPermissionLevel benefitMarketFieldPermissionLevel = adminSecurityResolver.resolveBenefitMarketFieldPermissionLevel(
				sessionUser,
				aBenefitId);

		BCiBenefitDetailOTO benefitDetailOTO = benefitTOHelper.fillBenefitDetailOTO(
				new BCcgdBenefitDetailOTO(),
				benefitEO,
				benefitMarketFieldPermissionLevel,
				benefitModificationPermissionLevel,
				benefitDeletionPermissionLevel);
		return benefitDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_BENEFIT)
	public BCiBenefitDetailOTO getBenefitDetailForNew() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveBenefitSecurityCondition(sessionUser, true);
		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketSecurityCondition.getMarketCondition());

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveBenefitMarketFieldPermissionLevel(sessionUser, null);

		BCnPermissionLevel benefitModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel benefitDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiBenefitDetailOTO benefitDetailOTO = benefitTOHelper.fillBenefitDetailOTOForNew(
				new BCcgdBenefitDetailOTO(),
				marketEO,
				marketFieldPermissionLevel,
				benefitModificationPermissionLevel,
				benefitDeletionPermissionLevel);
		return benefitDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_BENEFIT)
	public BCcDataId createBenefit(BCiNewBenefitITO aNewBenefitITO) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveBenefitSecurityCondition(
				sessionUser, true);

		BCcMarketEO marketEO = systemDAO.getMarket(aNewBenefitITO.getMarketId());
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		BCcBenefitEO newBenefitEO = new BCcBenefitEO();
		newBenefitEO.setMarket(marketEO);

		updateBenefitData(sessionUser, newBenefitEO, aNewBenefitITO);

		newBenefitEO = systemDAO.insertBenefit(newBenefitEO);

		return newBenefitEO.getBenefitId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_BENEFIT, paramName = "aChangedBenefitITO.benefitId")
	@EntityLock(entityClass = BCcBenefitEO.class, idParamName = "aChangedBenefitITO.benefitId")
	public void modifyBenefit(BCiChangedBenefitITO aChangedBenefitITO) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcBenefitEO benefitEO = systemDAO.getBenefit(aChangedBenefitITO.getBenefitId(), LockMode.PESSIMISTIC_WRITE);

		benefitEO.setChangeTimestamp(aChangedBenefitITO.getChangeTimestamp());
		updateBenefitData(sessionUser, benefitEO, aChangedBenefitITO);

	}

	private void updateBenefitData(BCiSessionUser aSessionUser, BCcBenefitEO aBenefitEO, BCiBenefitITO aBenefitITO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aBenefitEO,
				aBenefitITO.getBenefitName(),
				(value) -> systemDAO.getBenefitList(aBenefitEO.getMarketId(), value, null),
				BCrgPSAFSBundle.BENEFIT_FACADE_DUPLICATEDBENEFITNAME,
				BCcgFacadeTOMetadata.ADMIN_BENEFIT_BENEFIT_DETAIL_OTO.BENEFIT_NAME);
		boolean changed = updateValue(
				aBenefitITO.getBenefitName(),
				aBenefitEO.getBenefitName(),
				aBenefitEO::setBenefitName,
				false);

		BCsFacadeValidationUtils.validateDuplicity(
				aBenefitEO,
				aBenefitITO.getBenefitCode(),
				(value) -> systemDAO.getBenefitList(aBenefitEO.getMarketId(), null, value),
				BCrgPSAFSBundle.BENEFIT_FACADE_DUPLICATEDBENEFITCODE,
				BCcgFacadeTOMetadata.ADMIN_BENEFIT_BENEFIT_DETAIL_OTO.BENEFIT_CODE);
		changed = updateValue(
				aBenefitITO.getBenefitCode(),
				aBenefitEO.getBenefitCode(),
				aBenefitEO::setBenefitCode,
				changed);

		changed = updateValue(
				aBenefitITO.getDefaultDescription(),
				aBenefitEO.getDefaultDescription(),
				aBenefitEO::setDefaultDescription,
				changed);

		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (aBenefitEO.getBenefitId() == null) {
				aBenefitEO.setCreatedBy(userEO);
				aBenefitEO.setCreatedAt(currentDate);
			}

			aBenefitEO.setChangedBy(userEO);
			aBenefitEO.setChangedAt(currentDate);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_BENEFIT, paramName = BENEFIT_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcBenefitEO.class, idParamName = BENEFIT_ID_PARAM_NAME)
	public void deleteBenefit(BCcDataId aBenefitId, Long aChangeTimestamp) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcBenefitEO benefitEO = systemDAO.getBenefit(aBenefitId, LockMode.PESSIMISTIC_WRITE);
		systemDAO.deleteBenefit(benefitEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveBenefitSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveBenefitSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return availableMarketNameList;
	}
}
