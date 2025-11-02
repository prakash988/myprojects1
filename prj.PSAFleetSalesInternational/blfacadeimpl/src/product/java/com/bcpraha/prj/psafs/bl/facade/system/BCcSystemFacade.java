package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskExecutor;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.report.BCiKamSalesAreaReportService;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSystemMessageEO;

/**
 * <p>
 * Title: {@link BCcSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 658 $
 * @date 7.2.2013 16:41:25
 */
@Service
public class BCcSystemFacade extends BCcCommonFacade implements BCiSystemFacade {

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiKamSalesAreaReportService kamSalesAreaReportService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;


	@Autowired
	private BCiTaskExecutor taskExecutor;

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.CLEAN_DATABASE)
	public void cleanDatabase(int aTemporaryDataMaxAge) {
		systemCoreService.cleanDatabase(aTemporaryDataMaxAge);
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.CLEAN_HISTORY_DATA)
	public void cleanHistoryData() {
		systemCoreService.cleanHistoryData();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				sessionUser.getCurrentMarketId(),
				sessionUser.getCurrentMandantId(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern);

		return userList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.CHANGE_USER_LANGUAGE)
	public void changeUserLanguage(BCcDataId aLanguageId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.PESSIMISTIC_WRITE);
		BCcLanguageEO languageEO = systemDAO.getLanguage(aLanguageId);

		if (!BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET.contains(languageEO.getIso2Code())) {
			throw new IllegalArgumentException("Unsupported language [" + languageEO.getIso2Code() + "]");
		}

		userEO.setLastUsedLanguage(languageEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.CHANGE_USER_LANGUAGE)
	public List<BCiLanguageKeyValueOTO> getAvailableLanguageList() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcLanguageEO> languageList = systemDAO.getLanguageList(BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET);

		List<BCiLanguageKeyValueOTO> keyValueList = languageList.stream()
				.map(e -> systemTOHelper.fillLanguageKeyValueOTO(new BCcgdLanguageKeyValueOTO(), e))
				.collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getRegionList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcRegionEO> regionList = systemDAO.getRegionList(sessionUser.getCurrentMandantId());
		List<BCiKeyValueOTO<BCcDataId, String>> libraryItemList = systemTOHelper.createLibraryItemList(regionList);

		return libraryItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getSalutationList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcSalutationEO> salutationList = systemDAO.getSalutationList();
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = systemTOHelper.createLibraryItemList(salutationList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getJobList(boolean aOnlyDealerJobs) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcJobEO> jobList = systemDAO.getJobList(aOnlyDealerJobs);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = systemTOHelper.createLibraryItemList(jobList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiFinancingTypeOTO> getFinancingTypeList() {

		List<BCiFinancingTypeOTO> financingTypeOTOList = systemTOResolver.resolveFinancingTypeList();

		return financingTypeOTOList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void confirmSystemMessage(BCcDataId aSystemMessageId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSystemMessageEO systemMessageEO = systemDAO.getSystemMessage(aSystemMessageId);
		if (!BCsObjectUtils.objectsEqual(systemMessageEO.getMandantId(), sessionUser.getCurrentMandantId())) {
			throw new IllegalArgumentException("Invalid system message! It belongs to another mandant!");
		}

		BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(aSystemMessageId, sessionUser.getUserId());
		if (userSystemMessageEO != null) {
			return;
		}

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		userSystemMessageEO = new BCcUserSystemMessageEO();
		userSystemMessageEO.setSystemMessage(systemMessageEO);
		userSystemMessageEO.setUser(userEO);
		userSystemMessageEO.setConfirmedAt(BCsDateTimeUtils.createCurrentDate());

		systemDAO.insertUserSystemMessage(userSystemMessageEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.GENERATE_KAM_SALES_AREA_REPORT)
	public BCcDataId getKamSalesAreaReport(BCcDataId aMarketId) {

		return createKamSalesAreaReport(getSessionUser(), aMarketId, null);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.GENERATE_KAM_SALES_AREA_REPORT)
	public String getKamSalesAreaReportAsyncProcess(BCcDataId aMarketId) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createKamSalesAreaReport(
				getSessionUser(),
				aMarketId,
				aProcessTask));
		return pId;
	}

	/* HPTASK simon.kohout 19.08.2020 15:27 rename to kam district */
	private BCcDataId createKamSalesAreaReport(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				kamSalesAreaReportService,
				aProcessTask,
				() -> systemTOResolver.resolveKamSalesAreaReportData(getSessionUser(), aMarketId));

		return docId;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.TASK_UPDATE)
	public void updateTasks() {
		getTaskManager().executeTasksRecovery();
		taskExecutor.executeScheduledTasks();
	}
}
