package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnExternalBankProductGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiExternalBankProductItemOTO;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.report.BCiKamSalesAreaReportService;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdExternalBankProductBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdSystemContactPersonOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiExternalBankProductBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemContactPersonOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemContactPersonEO;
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
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCiKamSalesAreaReportService kamSalesAreaReportService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiSecurityCoreService securityCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.CLEAN_DATABASE)
	public void cleanDatabase(int aTemporaryDataMaxAge) {
		systemCoreService.cleanDatabase(aTemporaryDataMaxAge);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				sessionUser.getCurrentMandantId(),
				null,
				null,
				null,
				null,
				aSearchPattern);

		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiKeyValueOTO<BCcDataId, String> findResponsibleUserForSalesArea(BCcDataId aSalesAreaId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.findResponsibleUserForSalesArea(
				sessionUser.getCurrentMandantId(),
				aSalesAreaId,
				BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);

		BCiKeyValueOTO<BCcDataId, String> userOTO = systemTOHelper.createUserOTO(userEO);
		return userOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.CHANGE_USER_PASSWORD)
	public void changeUserPassword(String aOriginalPassword, String aNewPassword) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.PESSIMISTIC_WRITE);

		boolean verifyUserPassword = securityCoreService.verifyUserPassword(userEO.getUserId(), aOriginalPassword);

		if (!verifyUserPassword) {
			String localizedMessage = BCsLocalizator.getText(BCrgPSAFSBundle.SYSTEM_FACADE_ADMINORIGINALPASSWORDDOESNOTMATCH);
			throw new BCxLocalizableException(localizedMessage, null);
		}

		systemTOResolver.changeUserPassword(userEO, aNewPassword);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.GIVE_CONSENT_TO_PERSONAL_DATA_PROCESSING)
	public void giveConsentToPersonalDataProcessing() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		// only customer user supported
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.PESSIMISTIC_WRITE);
		BCcCustomerUserEO customerUserEO = resolveCustomerUser(sessionUser);

		customerUserEO.setConsentToPersonDataProcessingGiven(true);
		customerUserEO.setConsentToPersonDataProcessingGivenAt(BCsDateTimeUtils.createCurrentDate());
		customerUserEO.setConsentToPersonDataProcessingGivenBy(userEO);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.WITHDRAW_CONSENT_TO_PERSONAL_DATA_PROCESSING)
	public void withdrawConsentToPersonalDataProcessing() {

		BCiSessionUser sessionUser = getSessionUser();

		// only customer user supported
		BCcCustomerUserEO customerUserEO = resolveCustomerUser(sessionUser);
		customerCoreService.deleteCustomerUser(customerUserEO.getCustomerUserId());

	}

	private BCcCustomerUserEO resolveCustomerUser(BCiSessionUser aSessionUser) {
		if (aSessionUser.getCurrentCustomerId() == null) {
			throw new UnsupportedOperationException("Unsupported user type!");
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerUserEO customerUserEO = customerDAO.findCustomerUser(aSessionUser.getCurrentCustomerId(), aSessionUser.getUserId());

		if (customerUserEO == null) {
			throw new UnsupportedOperationException("Unsupported user type!");
		}

		return customerUserEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiSalesAreaOTO findKamSalesArea(String aZipCode, boolean aIncludeSalesAreaResponsibleKamUsers) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSalesAreaEO kamSalesAreaEO = systemDAO.findKamSalesArea(sessionUser.getCurrentMandantId(), aZipCode);
		if (kamSalesAreaEO == null) {
			return null;
		}

		BCcMandantEO mandantEO = systemDAO.getMandant(sessionUser.getCurrentMandantId());

		BCiSalesAreaOTO salesAreaOTO = resolveSalesArea(mandantEO, kamSalesAreaEO, aIncludeSalesAreaResponsibleKamUsers, false);

		return salesAreaOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiSalesAreaOTO getSalesArea(
			BCcDataId aSalesAreaId,
			boolean aIncludeSalesAreaResponsibleKamUsers,
			boolean aIncludeSalesAreaResponsibleB2bUsers) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(sessionUser.getCurrentMandantId());
		BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(aSalesAreaId);

		BCiSalesAreaOTO salesAreaOTO = resolveSalesArea(
				mandantEO,
				salesAreaEO,
				aIncludeSalesAreaResponsibleKamUsers,
				aIncludeSalesAreaResponsibleB2bUsers);

		return salesAreaOTO;
	}

	/**
	 * Resolves the sales area
	 *
	 * @param aMandantEO the mandant EO
	 * @param aSalesAreaEO the sales area EO
	 * @param aIncludeSalesAreaResponsibleKamUsers Indicates whether "KAM" user is included
	 * @param aIncludeSalesAreaResponsibleB2bUsers Indicates whether "B2B" user is included
	 * @return the sales area
	 */
	private BCiSalesAreaOTO resolveSalesArea(
			BCcMandantEO aMandantEO,
			BCcSalesAreaEO aSalesAreaEO,
			boolean aIncludeSalesAreaResponsibleKamUsers,
			boolean aIncludeSalesAreaResponsibleB2bUsers) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO salesAreaResponsibleKamUserEO;
		if (aIncludeSalesAreaResponsibleKamUsers) {
			salesAreaResponsibleKamUserEO = systemDAO.findResponsibleUserForSalesArea(
					aMandantEO.getMandantId(),
					aSalesAreaEO.getSalesAreaId(),
					BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);
		}
		else {
			salesAreaResponsibleKamUserEO = null;
		}

		BCcUserEO salesAreaResponsibleB2bUserEO;
		if (aIncludeSalesAreaResponsibleB2bUsers) {
			salesAreaResponsibleB2bUserEO = systemDAO.findResponsibleUserForSalesArea(
					aMandantEO.getMandantId(),
					aSalesAreaEO.getSalesAreaId(),
					BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET);
		}
		else {
			salesAreaResponsibleB2bUserEO = null;
		}

		BCiSalesAreaOTO salesAreaOTO = systemTOHelper.fillSalesAreaOTO(
				new BCcgdSalesAreaOTO(),
				aSalesAreaEO,
				salesAreaResponsibleKamUserEO,
				salesAreaResponsibleB2bUserEO);

		return salesAreaOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiSalesAreaOTO> getSalesAreaList(
			boolean aIncludeSalesAreaResponsibleKamUsers,
			boolean aIncludeSalesAreaResponsibleB2bUsers,
			Boolean aIsKamSalesArea) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiSalesAreaOTO> keyValueList = getSalesAreaList(
				sessionUser.getCurrentMandant(),
				aIncludeSalesAreaResponsibleKamUsers,
				aIncludeSalesAreaResponsibleB2bUsers,
				aIsKamSalesArea);
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiSalesAreaOTO> getSalesAreaList(
			BCnMandant aMandant,
			boolean aIncludeSalesAreaResponsibleKamUsers,
			boolean aIncludeSalesAreaResponsibleB2bUsers,
			Boolean aIsKamSalesArea) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(mandantEO.getMandantId(), false, false, aIsKamSalesArea);

		List<BCiSalesAreaOTO> salesAreaOTOList = new ArrayList<>(salesAreaList.size());
		for (BCcSalesAreaEO salesAreaEO : salesAreaList) {

			BCiSalesAreaOTO salesAreaOTO = resolveSalesArea(
					mandantEO,
					salesAreaEO,
					aIncludeSalesAreaResponsibleKamUsers,
					aIncludeSalesAreaResponsibleB2bUsers);
			salesAreaOTOList.add(salesAreaOTO);
		}

		return salesAreaOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getSalesAreaNameList(boolean aAssignedToActiveDealers, Boolean aIsKamSalesArea) {
		BCiSessionUser sessionUser = getSessionUser();

		List<String> nameList = getSalesAreaNameList(sessionUser.getCurrentMandant(), aAssignedToActiveDealers, aIsKamSalesArea);
		return nameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getSalesAreaNameList(BCnMandant aMandant, boolean aAssignedToActiveDealers, Boolean aIsKamSalesArea) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
				mandantEO.getMandantId(),
				aAssignedToActiveDealers,
				false,
				aIsKamSalesArea);

		List<String> nameList = new ArrayList<>(salesAreaList.size());
		for (BCcSalesAreaEO salesAreaEO : salesAreaList) {
			nameList.add(salesAreaEO.getSalesAreaName());
		}

		return nameList;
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
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getFinancingProviderList(BCcDataId aFinancingTypeId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancingTypeEO financingType = systemDAO.getFinancingType(aFinancingTypeId);
		if (!financingType.isFinancingProviderNecessary()) {
			return Collections.emptyList();
		}

		List<BCcFinancingProviderEO> financingProviderList = systemDAO.getFinancingProviderList(
				sessionUser.getCurrentMandantId(),
				BCnFinancingProviderContext.CUSTOMER);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = systemTOHelper.createLibraryItemList(financingProviderList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getFinancingProviderList(BCnFinancingProviderContext aFinancingProviderContext) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcFinancingProviderEO> financingProviderList = systemDAO.getFinancingProviderList(
				sessionUser.getCurrentMandantId(),
				aFinancingProviderContext);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = systemTOHelper.createLibraryItemList(financingProviderList);

		return keyValueList;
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.VIEW_SYSTEM_CONTACT_PERSON_LIST)
	public List<BCiSystemContactPersonOTO> getSystemContactPersonList() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiSessionUser sessionUser = getSessionUser();

		List<BCcSystemContactPersonEO> systemContactPersonList = systemDAO.getSystemContactPersonList(sessionUser.getCurrentMandantId());
		List<BCiSystemContactPersonOTO> systemContactPersonOTOList = new ArrayList<>(systemContactPersonList.size());

		for (BCcSystemContactPersonEO systemContactPersonEO : systemContactPersonList) {
			BCiSystemContactPersonOTO systemContactPersonOTO = systemTOHelper.fillSystemContactPersonOTO(
					new BCcgdSystemContactPersonOTO(),
					systemContactPersonEO);
			systemContactPersonOTOList.add(systemContactPersonOTO);
		}

		return systemContactPersonOTOList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.GENERATE_KAM_SALES_AREA_REPORT)
	public BCcDataId getKamSalesAreaReport() {
		return createKamSalesAreaReport(null);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.GENERATE_KAM_SALES_AREA_REPORT)
	public String getKamSalesAreaReportAsyncProcess() {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(this::createKamSalesAreaReport);
		return pId;
	}

	/**
	 * Create sales area reports
	 *
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createKamSalesAreaReport(BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				kamSalesAreaReportService,
				aProcessTask,
				() -> systemTOResolver.resolveKamSalesAreaReportData(getSessionUser()));

		return docId;
	}

	/* External bank product */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.VIEW_EXTERNAL_BANK_PRODUCT_LIST)
	public BCiExternalBankProductBrowseViewOTO getExternalBankProductBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCiExternalBankProductItemOTO> externalBankProductItemList =
				systemDAO.getExternalBankProductItemList(sessionUser.getCurrentMandantId(), aDataFilter);

		Long externalBankProductItemCount = systemDAO.getExternalBankProductItemCount(sessionUser.getCurrentMandantId(), aDataFilter);

		BCnPermissionLevel externalBankProductListExportPermissionLevel =
				systemSecurityResolver.resolveExternalBankProductListExportPermissionLevel(sessionUser);

		BCiExternalBankProductBrowseViewOTO externalBankProductBrowseViewOTO = systemTOHelper.fillExternalBankProductBrowseViewOTO(
				new BCcgdExternalBankProductBrowseViewOTO(),
				externalBankProductItemList,
				externalBankProductItemCount,
				externalBankProductListExportPermissionLevel);

		return externalBankProductBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.VIEW_EXTERNAL_BANK_PRODUCT_LIST)
	public BCiGridConfigurationOTO modifyExternalBankProductGridConfiguration(
			BCnExternalBankProductGridViewType aViewType, BCiGridConfigurationOTO aGridConfigurationOTO) {
		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_BANK_PRODUCT_LIST)
	public BCcDataId getExternalBankProductBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createExternalBankProductBrowseExport(aFilter, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_BANK_PRODUCT_LIST)
	public String getExternalBankProductBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createExternalBankProductBrowseExport(aFilter, aProcessTask));

		return pId;
	}

	/**
	 * Generates the export file for external list
	 *
	 * @param aFilter filter
	 * @param aProcessTask process task
	 * @return identifier of the generated file
	 */
	private BCcDataId createExternalBankProductBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		final BCcDataId mandantId = sessionUser.getCurrentMandantId();

		BCcDataId exportDocId = this.getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return systemDAO.getExternalBankProductItemList(mandantId, aExportDataFilterITO);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return systemDAO.getExternalBankProductItemCount(mandantId, aExportDataFilterITO);
					}
				});

		return exportDocId;
	}

}
