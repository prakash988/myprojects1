package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCentralAccountGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCiCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.centralaccount.BCcCentralAccountTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCcgdCentralAccountBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCcgdCentralAccountDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCcgdCentralAccountRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiChangedCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiNewCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadWebDacReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountProtocolSalesTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcCentralAccountFacade}
 * </p>
 * <p>
 * Description: Central account facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 13:00
 */
@Service
public class BCcCentralAccountFacade extends BCcCommonFacade implements BCiCentralAccountFacade {

	private static final String CENTRAL_ACCOUNT_ID_PARAM_NAME = "aCentralAccountId";
	private static final int RRDI_NUMBER_SELECTION_LIST_SIZE = 100;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcCentralAccountTOHelper centralAccountTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CENTRAL_ACCOUNT_LIST)
	public BCiCentralAccountBrowseViewOTO getCentralAccountBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnPermissionLevel centralAccountCreationPermissionLevel = adminSecurityResolver.resolveCentralAccountCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel centralAccountExportListPermissionLevel = adminSecurityResolver.resolveCentralAccountListExportPermissionLevel(
				sessionUser);

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = adminSecurityResolver.resolveCentralAccountSecurityCondition(
				getSessionUser(),
				false);
		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		List<BCiCentralAccountItemOTO> itemList = systemDAO.getCentralAccountItemList(marketMandantCondition, aDataFilter);
		Long itemCount = systemDAO.getCentralAccountItemCount(marketMandantCondition, aDataFilter);

		BCiCentralAccountBrowseViewOTO browseViewOTO = centralAccountTOHelper.fillCentralAccountBrowseViewOTO(
				new BCcgdCentralAccountBrowseViewOTO(),
				itemList,
				itemCount,
				centralAccountCreationPermissionLevel,
				centralAccountExportListPermissionLevel);
		return browseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CENTRAL_ACCOUNT_LIST)
	public BCiGridConfigurationOTO modifyCentralAccountGridConfiguration(
			BCnCentralAccountGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CENTRAL_ACCOUNT_LIST)
	public String getCentralAccountExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createCentralAccountBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCentralAccountBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = adminSecurityResolver.resolveCentralAccountSecurityCondition(
				getSessionUser(),
				false);
		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> systemDAO.getCentralAccountItemList(marketMandantCondition, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CENTRAL_ACCOUNT, paramName = CENTRAL_ACCOUNT_ID_PARAM_NAME)
	public BCiCentralAccountDetailOTO getCentralAccountDetail(BCcDataId aCentralAccountId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCentralAccountEO centralAccountEO = systemDAO.getCentralAccount(aCentralAccountId, LockMode.NONE);

		List<BCnProtocolSalesType> availableProtocolSalesTypeList = resolveAvailableProtocolSalesTypeList();

		BCnPermissionLevel centralAccountModificationPermissionLevel = adminSecurityResolver.resolveCentralAccountModificationPermissionLevel(
				sessionUser,
				aCentralAccountId);
		BCnPermissionLevel centralAccountDeletionPermissionLevel = adminSecurityResolver.resolveCentralAccountDeletionPermissionLevel(
				sessionUser,
				aCentralAccountId);

		BCnPermissionLevel centralAccountMarketFieldPermissionLevel = adminSecurityResolver.resolveCentralAccountMarketFieldPermissionLevel(
				sessionUser,
				aCentralAccountId);
		BCnPermissionLevel centralAccountMandantFieldPermissionLevel = adminSecurityResolver.resolveCentralAccountMandantFieldPermissionLevel(
				sessionUser,
				aCentralAccountId);

		BCiCentralAccountDetailOTO detailOTO = centralAccountTOHelper.fillCentralAccountDetailOTO(
				new BCcgdCentralAccountDetailOTO(),
				centralAccountEO,
				availableProtocolSalesTypeList,
				centralAccountModificationPermissionLevel,
				centralAccountDeletionPermissionLevel,
				centralAccountMarketFieldPermissionLevel,
				centralAccountMandantFieldPermissionLevel);

		return detailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CENTRAL_ACCOUNT)
	public BCiCentralAccountDetailOTO getCentralAccountDetailForNew() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCentralAccountSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);

		List<BCnProtocolSalesType> protocolSalesTypes = List.of();
		List<BCnProtocolSalesType> availableProtocolSalesTypes = resolveAvailableProtocolSalesTypeList();

		BCnPermissionLevel centralAccountModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel centralAccountDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel centralAccountMarketFieldPermissionLevel = adminSecurityResolver.resolveCentralAccountMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel centralAccountMandantFieldPermissionLevel = adminSecurityResolver.resolveCentralAccountMandantFieldPermissionLevel(
				sessionUser,
				null);

		BCiCentralAccountDetailOTO detailOTO = centralAccountTOHelper.fillCentralAccountDetailOTOForNew(
				new BCcgdCentralAccountDetailOTO(),
				marketEO,
				mandantEO,
				protocolSalesTypes,
				availableProtocolSalesTypes,
				centralAccountModificationPermissionLevel,
				centralAccountDeletionPermissionLevel,
				centralAccountMarketFieldPermissionLevel,
				centralAccountMandantFieldPermissionLevel);

		return detailOTO;
	}

	private List<BCnProtocolSalesType> resolveAvailableProtocolSalesTypeList() {
		return List.of(BCnProtocolSalesType.values());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CENTRAL_ACCOUNT)
	public BCcDataId createCentralAccount(BCiNewCentralAccountITO aNewCentralAccountITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(
				aNewCentralAccountITO.getMarketId(),
				aNewCentralAccountITO.getMandantId());
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcArcadActorEO arcadActorEO = arcadDAO.findArcadActor(marketMandantEO.getMarketMandantId(), aNewCentralAccountITO.getRrdiNumber());
		if (arcadActorEO == null) {
			throw new IllegalStateException(String.format(
					"Could not find arcad actor for market mandant [%s] and RRDI number [%s].",
					marketMandantEO.getMarketMandantId(),
					aNewCentralAccountITO.getRrdiNumber()));
		}

		Collection<String> arcadActorTypeCollection = resolveSupportedArcadActorTypeCollection(marketMandantEO);
		if (!arcadActorTypeCollection.contains(arcadActorEO.getRefTypeActeur())) {
			throw new IllegalArgumentException("Invalid arcad actor type [" + arcadActorEO.getRefTypeActeur() + "]!");
		}

		BCsFacadeValidationUtils.validateDuplicity2(
				null,
				aNewCentralAccountITO.getRrdiNumber(),
				(aValue) -> systemDAO.findCentralAccountByRrdiNumber(marketMandantEO.getMarketMandantId(), aValue),
				BCrgPSAFSBundle.CENTRALACCOUNT_FACADE_CENTRALACCOUNTDUPLICITY,
				BCcgFacadeTOMetadata.ADMIN_CENTRALACCOUNT_NEW_CENTRAL_ACCOUNT_ITO.RRDI_NUMBER);


		BCcArcadWebDacReferenceEO arcadWebDacReferenceEO = arcadDAO.findArcadWebDacReference(
				marketMandantEO.getMarketMandantId(),
				aNewCentralAccountITO.getRrdiNumber());

		BCcCentralAccountEO centralAccountEO = new BCcCentralAccountEO();
		centralAccountEO.setMarketMandant(marketMandantEO);
		centralAccountEO.setRrdiNumber(aNewCentralAccountITO.getRrdiNumber());
		centralAccountEO.setWebdacNumber(arcadWebDacReferenceEO == null ? null : arcadWebDacReferenceEO.getWebDacNumber());
		centralAccountEO.setAccountName(arcadActorEO.getNomCommercial());
		centralAccountEO.setActorType(arcadActorEO.getRefTypeActeur());
		centralAccountEO.setCity(arcadActorEO.getVillePrinc());
		centralAccountEO.setZip(arcadActorEO.getCodePostalPrinc());

		centralAccountEO = systemDAO.insertCentralAccount(centralAccountEO);

		updateCentralAccountProtocolSalesTypes(centralAccountEO, aNewCentralAccountITO.getProtocolSalesTypeList());

		return centralAccountEO.getCentralAccountId();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CENTRAL_ACCOUNT)
	public List<BCiCentralAccountRrdiNumberKeyValueOTO> findRrdiNumbers(BCcDataId aMarketId, BCcDataId aMandantId, String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);
		Collection<String> arcadActorTypeCollection = resolveSupportedArcadActorTypeCollection(marketMandantEO);

		Map<BCcArcadActorEO, Boolean> arcadActorMap = arcadDAO.getArcadActorCentralAccountRelationActivityMap(
				marketMandantEO.getMarketMandantId(),
				arcadActorTypeCollection,
				aSearchPattern,
				RRDI_NUMBER_SELECTION_LIST_SIZE);

		List<BCiCentralAccountRrdiNumberKeyValueOTO> ret = new ArrayList<>();
		for (Map.Entry<BCcArcadActorEO, Boolean> entry : arcadActorMap.entrySet()) {
			BCcArcadActorEO arcadActorEO = entry.getKey();
			Boolean active = entry.getValue();

			BCcArcadWebDacReferenceEO arcadWebDacReferenceEO = arcadDAO.findArcadWebDacReference(
					marketMandantEO.getMarketMandantId(),
					arcadActorEO.getRrdiNumber());

			List<String> itemList = new ArrayList<>();
			if (StringUtils.isNotEmpty(arcadActorEO.getRrdiNumber())) {
				itemList.add(arcadActorEO.getRrdiNumber());
			}
			if (arcadWebDacReferenceEO != null && StringUtils.isNotEmpty(arcadWebDacReferenceEO.getWebDacNumber())) {
				itemList.add(arcadWebDacReferenceEO.getWebDacNumber());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getNomCommercial())) {
				itemList.add(arcadActorEO.getNomCommercial());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getCodePostalPrinc())) {
				itemList.add(arcadActorEO.getCodePostalPrinc());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getVillePrinc())) {
				itemList.add(arcadActorEO.getVillePrinc());
			}
			String text = String.join(" ", itemList);

			BCiCentralAccountRrdiNumberKeyValueOTO centralAccountRrdiNumberKeyValueOTO = centralAccountTOHelper.fillCentralAccountRrdiNumberKeyValueOTO(
					new BCcgdCentralAccountRrdiNumberKeyValueOTO(),
					arcadActorEO.getRrdiNumber(),
					text,
					arcadWebDacReferenceEO == null ? null : arcadWebDacReferenceEO.getWebDacNumber(),
					arcadActorEO.getNomCommercial(),
					active);

			ret.add(centralAccountRrdiNumberKeyValueOTO);
		}

		return ret;

	}

	private Collection<String> resolveSupportedArcadActorTypeCollection(BCcMarketMandantEO aMarketMandantEO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketMandantEO.getMarketMandantId());
		Set<String> arcadActorTypeSet = systemConfigurationEO.getCentralAccountSystemConfigurationCollection().stream()
				.map(BCcCentralAccountSystemConfigurationEO::getActorType)
				.collect(Collectors.toSet());

		return arcadActorTypeSet;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CENTRAL_ACCOUNT, paramName = "aChangedCentralAccountITO.centralAccountId")
	public void modifyCentralAccount(BCiChangedCentralAccountITO aChangedCentralAccountITO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCentralAccountEO centralAccountEO = systemDAO.getCentralAccount(
				aChangedCentralAccountITO.getCentralAccountId(),
				LockMode.PESSIMISTIC_WRITE);

		updateCentralAccountProtocolSalesTypes(centralAccountEO, aChangedCentralAccountITO.getProtocolSalesTypeList());
		centralAccountEO.setChangeTimestamp(aChangedCentralAccountITO.getChangeTimestamp());
	}

	private boolean updateCentralAccountProtocolSalesTypes(
			BCcCentralAccountEO aCentralAccountEO,
			List<BCnProtocolSalesType> aProtocolSalesTypeList) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		boolean changed = false;

		Map<BCnProtocolSalesType, BCcCentralAccountProtocolSalesTypeEO> map = aCentralAccountEO.getCentralAccountProtocolSalesTypeCollection().stream()
				.collect(Collectors.toMap(
						BCcCentralAccountProtocolSalesTypeEO::getProtocolSalesType,
						e -> e));
		List<BCnProtocolSalesType> protocolSalesTypeList = resolveAvailableProtocolSalesTypeList();
		for (BCnProtocolSalesType protocolSalesType : aProtocolSalesTypeList) {

			BCcCentralAccountProtocolSalesTypeEO centralAccountProtocolSalesTypeEO = map.remove(protocolSalesType);

			if (centralAccountProtocolSalesTypeEO == null) {
				if (!protocolSalesTypeList.contains(protocolSalesType)) {
					throw new IllegalArgumentException("Invalid protocol sales type [" + protocolSalesType + "]");
				}

				changed = true;
				centralAccountProtocolSalesTypeEO = new BCcCentralAccountProtocolSalesTypeEO();
				centralAccountProtocolSalesTypeEO.setCentralAccount(aCentralAccountEO);
				centralAccountProtocolSalesTypeEO.setProtocolSalesType(protocolSalesType);
				systemDAO.insertCentralAccountProtocolSalesType(centralAccountProtocolSalesTypeEO);
			}
		}

		if (!map.values().isEmpty()) {
			changed = true;
			map.values().forEach(systemDAO::deleteCentralAccountProtocolSalesType);
		}

		return changed;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CENTRAL_ACCOUNT, paramName = CENTRAL_ACCOUNT_ID_PARAM_NAME)
	public void deleteCentralAccount(BCcDataId aCentralAccountId, Long aChangeTimestamp) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCentralAccountEO centralAccountEO = systemDAO.getCentralAccount(aCentralAccountId, LockMode.PESSIMISTIC_WRITE);

		centralAccountEO.setChangeTimestamp(aChangeTimestamp);
		systemDAO.deleteCentralAccount(centralAccountEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCentralAccountSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCentralAccountSecurityCondition(
				getSessionUser(),
				true);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = adminSecurityResolver.resolveCentralAccountSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				generalMarketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = adminSecurityResolver.resolveCentralAccountSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				generalMarketMandantSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnProtocolSalesType> getAvailableFilterProtocolSaleTypeList() {
		List<BCnProtocolSalesType> protocolSalesTypes = resolveAvailableProtocolSalesTypeList();
		return protocolSalesTypes;
	}
}