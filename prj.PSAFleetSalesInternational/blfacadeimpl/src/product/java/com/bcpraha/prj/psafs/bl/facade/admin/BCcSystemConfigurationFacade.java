package com.bcpraha.prj.psafs.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketMandantSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiExternalSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketMandantSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.bl.facade.admin.system.BCcSystemConfigurationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdExternalSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdExternalSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketMandantSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketMandantSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketMandantSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketSystemConfigurationBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationFacade}
 * </p>
 * <p>
 * Description: system configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 8:31
 */
@Service
public class BCcSystemConfigurationFacade extends BCcCommonFacade implements BCiSystemConfigurationFacade {

	private static final String SYSTEM_CONFIGURATION_ID_PARAM_NAME = "aSystemConfigurationId";
	private static final String MARKET_ID_PARAM_NAME = "aMarketId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcSystemConfigurationTOHelper systemConfigurationTOHelper;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MARKET_SYSTEM_CONFIGURATION_LIST)
	public BCiMarketSystemConfigurationBrowseViewOTO getMarketSystemConfigurationBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiGeneralMarketMandantSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
				sessionUser,
				false);

		List<BCiMarketSystemConfigurationItemOTO> marketSystemConfigurationItemList = systemDAO.getMarketSystemConfigurationItemList(
				marketSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long marketSystemConfigurationCount = systemDAO.getMarketSystemConfigurationItemCount(
				marketSecurityCondition.getMarketMandantCondition(),
				aDataFilter);

		BCnPermissionLevel marketSystemConfigurationListExportPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationListExportPermissionLevel(
				sessionUser);

		BCiMarketSystemConfigurationBrowseViewOTO marketSystemConfigurationBrowseViewOTO = systemConfigurationTOHelper.fillMarketSystemConfigurationBrowseViewOTO(
				new BCcgdMarketSystemConfigurationBrowseViewOTO(),
				marketSystemConfigurationItemList,
				marketSystemConfigurationCount,
				marketSystemConfigurationListExportPermissionLevel);

		return marketSystemConfigurationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MARKET_SYSTEM_CONFIGURATION_LIST)
	public BCiGridConfigurationOTO modifyMarketSystemConfigurationGridConfiguration(
			BCnMarketSystemConfigurationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				null);

		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_MARKET_SYSTEM_CONFIGURATION_LIST)
	public String getMarketSystemConfigurationBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createMarketSystemConfigurationBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createMarketSystemConfigurationBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiGeneralMarketMandantSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
							sessionUser,
							false);
					return systemDAO.getMarketSystemConfigurationItemList(
							marketSecurityCondition.getMarketMandantCondition(),
							filter);
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MARKET_SYSTEM_CONFIGURATION, paramName = MARKET_ID_PARAM_NAME)
	public BCiMarketSystemConfigurationDetailOTO getMarketSystemConfigurationDetail(BCcDataId aMarketId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId, LockMode.NONE);

		BCnPermissionLevel marketSystemConfigurationBaseDataViewingPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationBaseDataViewingPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel marketMandantSystemConfigurationListViewingPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel externalSystemConfigurationListViewingPermissionLevel = adminSecurityResolver.resolveExternalSystemConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationMarketFieldPermissionLevel(
				sessionUser,
				aMarketId);

		BCiMarketSystemConfigurationDetailOTO marketSystemConfigurationDetailOTO = systemConfigurationTOHelper.fillMarketSystemConfigurationDetailOTO(
				new BCcgdMarketSystemConfigurationDetailOTO(),
				marketEO,
				marketFieldPermissionLevel,
				marketSystemConfigurationBaseDataViewingPermissionLevel,
				marketMandantSystemConfigurationListViewingPermissionLevel,
				externalSystemConfigurationListViewingPermissionLevel);
		return marketSystemConfigurationDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MARKET_SYSTEM_CONFIGURATION_BASE_DATA, paramName = MARKET_ID_PARAM_NAME)
	public BCiMarketSystemConfigurationBaseDataOTO getMarketSystemConfigurationBaseData(BCcDataId aMarketId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId, LockMode.NONE);

		BCiExternalProviderManager externalProviderManager = getExternalProviderManager();
		BCiExternalIfdbProvider ifdbProvider = externalProviderManager.getIfdbProvider();

		boolean isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen = ifdbProvider.resolveIsIProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(
				aMarketId);

		BCnPermissionLevel marketSystemConfigurationModificationPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationModificationPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationMarketFieldPermissionLevel(
				sessionUser,
				aMarketId);

		BCnPermissionLevel preferredLanguageFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationPreferredLanguageFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel distanceUnitTypeFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationDistanceUnitTypeFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel customerNationalIdentNameFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationCustomerNationalIdentNameFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel remainingDaysThresholdFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationProtocolRemainingDaysThresholdFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel customerWithoutProtocolInDaysFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationCustomerWithoutProtocolInDaysFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel shortTermSolicitationAnalysisInDaysFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationShortTermSolicitationAnalysisInDaysFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel longTermSolicitationAnalysisInDaysFieldPermissionLevel = adminSecurityResolver.resolveLongTermSolicitationAnalysisInDaysFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel scoringPointsValidityInDaysFieldPermissionLevel = adminSecurityResolver.resolveScoringPointsValidityInDaysFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel protocolManagementSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isCustomerProtocolMassCreationSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsMultiMandantProtocolCreationSupportedFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isFinancialApprovalSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isAlphanumericZipCodeSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsAlphanumericZipCodeSupportedFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isDvlaSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsDvlaSupportedFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isCapReferenceSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsCapReferenceSupportedFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isLoginEnabledFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsLoginEnabledFieldPermissionLevel(
				sessionUser,
				aMarketId);

		BCiMarketSystemConfigurationBaseDataOTO marketSystemConfigurationBaseDataOTO = systemConfigurationTOHelper.fillMarketSystemConfigurationBaseDataOTO(
				new BCcgdMarketSystemConfigurationBaseDataOTO(),
				marketEO,
				isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen,
				marketSystemConfigurationModificationPermissionLevel,
				marketFieldPermissionLevel,
				preferredLanguageFieldPermissionLevel,
				distanceUnitTypeFieldPermissionLevel,
				isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel,
				customerNationalIdentNameFieldPermissionLevel,
				remainingDaysThresholdFieldPermissionLevel,
				customerWithoutProtocolInDaysFieldPermissionLevel,
				shortTermSolicitationAnalysisInDaysFieldPermissionLevel,
				longTermSolicitationAnalysisInDaysFieldPermissionLevel,
				scoringPointsValidityInDaysFieldPermissionLevel,
				isScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel,
				protocolManagementSupportedFieldPermissionLevel,
				isCustomerProtocolMassCreationSupportedFieldPermissionLevel,
				isDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel,
				isFinancialApprovalSupportedFieldPermissionLevel,
				isAlphanumericZipCodeSupportedFieldPermissionLevel,
				isDvlaSupportedFieldPermissionLevel,
				isCapReferenceSupportedFieldPermissionLevel,
				isLoginEnabledFieldPermissionLevel);

		return marketSystemConfigurationBaseDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_MARKET_SYSTEM_CONFIGURATION, paramName = "aMarketSystemConfigurationITO.marketId")
	@EntityLock(entityClass = BCcMarketEO.class, idParamName = "aMarketSystemConfigurationITO.marketId")
	public void modifyMarketSystemConfiguration(BCiMarketSystemConfigurationITO aMarketSystemConfigurationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId marketId = aMarketSystemConfigurationITO.getMarketId();
		BCcMarketEO marketEO = systemDAO.getMarket(marketId, LockMode.PESSIMISTIC_WRITE);

		BCiExternalIfdbProvider ifdbProvider = getExternalProviderManager().getIfdbProvider();

		marketEO.setChangeTimestamp(aMarketSystemConfigurationITO.getChangeTimestamp());

		BCcLanguageEO preferredLanguageEO = aMarketSystemConfigurationITO.getPreferredLanguageId() != null
				? systemDAO.getLanguage(aMarketSystemConfigurationITO.getPreferredLanguageId())
				: null;
		if (preferredLanguageEO != null) {
			if (!BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET.contains(preferredLanguageEO.getIso2Code())) {
				throw new IllegalArgumentException("Unsupported language! [" + preferredLanguageEO.getIso2Code() + "]!");
			}
		}

		if (!aMarketSystemConfigurationITO.isProtocolManagementSupported()
				&& (aMarketSystemConfigurationITO.isMultiMandantProtocolCreationSupported()
				|| aMarketSystemConfigurationITO.isDefaultDiscountGeneratedInProtocolSolicitation())) {

			throw new IllegalArgumentException("isMultiMandantProtocolCreationSupported and isDefaultDiscountGeneratedInProtocolSolicitation "
					+ "can't be set to true, if the isProtocolManagementSupported is false!");
		}

		boolean changed = validateAndUpdateValue(
				preferredLanguageEO,
				marketEO.getPreferredLanguage(),
				!BCcgMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationPreferredLanguageFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.PREFERRED_LANGUAGE,
				marketEO::setPreferredLanguage,
				false);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.getDistanceUnitType(),
				marketEO.getDistanceUnitType(),
				!BCcgMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationDistanceUnitTypeFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.DISTANCE_UNIT_TYPE,
				marketEO::setDistanceUnitType,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(),
				ifdbProvider.resolveIsIProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(marketId),
				true,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.IS_IFDB_PROTOCOL_ACCOUNTING_DEFINITION_DS_MANDANT_CODE_INDEPENDENT_ON_CITROEN_FIELD_PERMISSION,
				aValue -> ifdbProvider.updateIsProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(marketId, aValue),
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.getCustomerNationalIdentName(),
				marketEO.getCustomerNationalIdentName(),
				!BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationCustomerNationalIdentNameFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.CUSTOMER_NATIONAL_IDENT_NAME,
				marketEO::setCustomerNationalIdentName,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.getProtocolRemainingDaysThreshold(),
				marketEO.getProtocolRemainingDaysThreshold(),
				!BCcgMetadata.LSY_MARKET_ENTITY.PROTOCOL_REMAINING_DAYS_THRESHOLD_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationProtocolRemainingDaysThresholdFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.PROTOCOL_REMAINING_DAYS_THRESHOLD,
				marketEO::setProtocolRemainingDaysThreshold,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.getCustomerWithoutProtocolInDays(),
				marketEO.getCustomerWithoutProtocolInDays(),
				!BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationCustomerWithoutProtocolInDaysFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS,
				marketEO::setCustomerWithoutProtocolInDays,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isAlphanumericZipCodeSupported(),
				marketEO.isAlphanumericZipCodeSupported(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_ALPHANUMERIC_ZIP_CODE_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsAlphanumericZipCodeSupportedFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.ALPHANUMERIC_ZIP_CODE_SUPPORTED,
				marketEO::setAlphanumericZipCodeSupported,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isDvlaSupported(),
				marketEO.isDvlaSupported(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_DVLA_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsDvlaSupportedFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.DVLA_SUPPORTED,
				marketEO::setDvlaSupported,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isCapReferenceSupported(),
				marketEO.isCapReferenceSupported(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_CAP_REFERENCE_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsCapReferenceSupportedFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.CAP_REFERENCE_SUPPORTED,
				marketEO::setCapReferenceSupported,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isLoginEnabled(),
				marketEO.isLoginEnabled(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_LOGIN_ENABLED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsLoginEnabledFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.LOGIN_ENABLED,
				marketEO::setLoginEnabled,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.getShortTermSolicitationAnalysisInDays(),
				marketEO.getShortTermSolicitationAnalysisInDays(),
				!BCcgMetadata.LSY_MARKET_ENTITY.SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationShortTermSolicitationAnalysisInDaysFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS,
				marketEO::setShortTermSolicitationAnalysisInDays,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.getLongTermSolicitationAnalysisInDays(),
				marketEO.getLongTermSolicitationAnalysisInDays(),
				!BCcgMetadata.LSY_MARKET_ENTITY.LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE,
				() -> adminSecurityResolver.resolveLongTermSolicitationAnalysisInDaysFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS,
				marketEO::setLongTermSolicitationAnalysisInDays,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.getScoringPointsValidityInDays(),
				marketEO.getScoringPointsValidityInDays(),
				!BCcgMetadata.LSY_MARKET_ENTITY.SCORING_POINTS_VALIDITY_IN_DAYS_NULLABLE,
				() -> adminSecurityResolver.resolveScoringPointsValidityInDaysFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.SCORING_POINTS_VALIDITY_IN_DAYS,
				marketEO::setScoringPointsValidityInDays,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isScoringToolProtocolSolicitationDocumentMandatory(),
				marketEO.isScoringToolProtocolSolicitationDocumentMandatory(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_SCORING_TOOL_PROTOCOL_SOLICITATION_DOCUMENT_MANDATORY_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.SCORING_TOOL_PROTOCOL_SOLICITATION_DOCUMENT_MANDATORY,
				marketEO::setScoringToolProtocolSolicitationDocumentMandatory,
				changed);
		changed = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isMultiMandantProtocolCreationSupported(),
				marketEO.isMultiMandantProtocolCreationSupported(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_MULTI_MANDANT_PROTOCOL_CREATION_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsMultiMandantProtocolCreationSupportedFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.MULTI_MANDANT_PROTOCOL_CREATION_SUPPORTED,
				marketEO::setMultiMandantProtocolCreationSupported,
				changed);
		validateAndUpdateValue(
				aMarketSystemConfigurationITO.isDefaultDiscountGeneratedInProtocolSolicitation(),
				marketEO.isDefaultDiscountGeneratedInProtocolSolicitation(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_DEFAULT_DISCOUNT_GENERATED_IN_PROTOCOL_SOLICITATION_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.DEFAULT_DISCOUNT_GENERATED_IN_PROTOCOL_SOLICITATION,
				marketEO::setDefaultDiscountGeneratedInProtocolSolicitation,
				changed);

		boolean financialApprovalSupportedChanged = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isFinancialApprovalSupported(),
				marketEO.isFinancialApprovalSupported(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.FINANCIAL_APPROVAL_SUPPORTED,
				marketEO::setFinancialApprovalSupported,
				false);
		boolean updateFinancialApprovalSystemConfigurations = financialApprovalSupportedChanged && !marketEO.isFinancialApprovalSupported();

		boolean protocolManagementSupportedChanged = validateAndUpdateValue(
				aMarketSystemConfigurationITO.isProtocolManagementSupported(),
				marketEO.isProtocolManagementSupported(),
				!BCcgMetadata.LSY_MARKET_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
						sessionUser,
						marketId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_BASE_DATA_OTO.PROTOCOL_MANAGEMENT_SUPPORTED,
				marketEO::setProtocolManagementSupported,
				false);
		boolean updateProtocolSystemConfigurations = protocolManagementSupportedChanged && !marketEO.isProtocolManagementSupported();

		if (updateFinancialApprovalSystemConfigurations || updateProtocolSystemConfigurations) {

			List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
					null, marketId, null, null, null, null);
			boolean clearCacheNeeded = false;
			for (BCcSystemConfigurationEO systemConfigurationEO : systemConfigurationList) {
				if (updateProtocolSystemConfigurations) {
					clearCacheNeeded = updateValue(
							marketEO.isProtocolManagementSupported(),
							systemConfigurationEO.isProtocolManagementSupported(),
							systemConfigurationEO::setProtocolManagementSupported,
							clearCacheNeeded);
				}

				if (updateFinancialApprovalSystemConfigurations) {
					clearCacheNeeded = updateValue(
							marketEO.isFinancialApprovalSupported(),
							systemConfigurationEO.isFinancialApprovalSupported(),
							systemConfigurationEO::setFinancialApprovalSupported,
							clearCacheNeeded);
					if (!systemConfigurationEO.isFinancialApprovalSupported()
							&& systemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval()) {
						clearCacheNeeded = updateValue(
								false,
								systemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval(),
								systemConfigurationEO::setProfitabilityStudyMandatoryForFinancialApproval,
								clearCacheNeeded);
					}
				}
			}

			if (clearCacheNeeded) {
				systemCoreService.clearSystemConfigurationCaches();
			}
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_MARKET_SYSTEM_CONFIGURATION, paramName = MARKET_ID_PARAM_NAME)
	public BCiMarketSystemConfigurationValidationResultOTO validateMarketSystemConfigurationAttributes(
			BCcDataId aMarketId,
			boolean aIsProtocolManagementSupported,
			boolean aIsMultiMandantProtocolCreationSupported,
			boolean aIsDefaultDiscountGeneratedInProtocolSolicitation) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel isMultiMandantProtocolCreationSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsMultiMandantProtocolCreationSupportedFieldPermissionLevel(
				sessionUser,
				aMarketId);
		BCnPermissionLevel isDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel(
				sessionUser,
				aMarketId);

		BCiMarketSystemConfigurationValidationResultOTO marketSystemConfigurationValidationResultOTO = systemConfigurationTOHelper.fillMarketSystemConfigurationValidationResultOTO(
				new BCcgdMarketSystemConfigurationValidationResultOTO(),
				aIsProtocolManagementSupported && aIsMultiMandantProtocolCreationSupported,
				aIsProtocolManagementSupported && aIsDefaultDiscountGeneratedInProtocolSolicitation,
				resolveEffectiveFieldPermissionLevel(isMultiMandantProtocolCreationSupportedFieldPermissionLevel, aIsProtocolManagementSupported),
				resolveEffectiveFieldPermissionLevel(
						isDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel,
						aIsProtocolManagementSupported));

		return marketSystemConfigurationValidationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST)
	public BCiMarketMandantSystemConfigurationBrowseViewOTO getMarketMandantSystemConfigurationBrowseView(
			BCcDataId aMarketId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
				sessionUser,
				false);

		List<BCiMarketMandantSystemConfigurationItemOTO> marketMandantSystemConfigurationItemList = systemDAO.getMarketMandantSystemConfigurationItemList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId,
				aDataFilter);
		Long marketMandantSystemConfigurationCount = systemDAO.getMarketMandantSystemConfigurationItemCount(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId,
				aDataFilter);

		BCnPermissionLevel marketMandantSystemConfigurationListExportPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationListExportPermissionLevel(
				sessionUser);

		BCiMarketMandantSystemConfigurationBrowseViewOTO marketMandantSystemConfigurationBrowseViewOTO = systemConfigurationTOHelper.fillMarketMandantSystemConfigurationBrowseViewOTO(
				new BCcgdMarketMandantSystemConfigurationBrowseViewOTO(),
				marketMandantSystemConfigurationItemList,
				marketMandantSystemConfigurationCount,
				marketMandantSystemConfigurationListExportPermissionLevel);

		return marketMandantSystemConfigurationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST)
	public BCiGridConfigurationOTO modifyMarketMandantSystemConfigurationGridConfiguration(
			BCcDataId aMarketId,
			BCnMarketMandantSystemConfigurationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT);

		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST)
	public String getMarketMandantSystemConfigurationBrowseExportAsyncProcess(BCcDataId aMarketId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createMarketMandantSystemConfigurationBrowseExport(
						aMarketId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createMarketMandantSystemConfigurationBrowseExport(
			BCcDataId aMarketId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
							sessionUser,
							false);
					return systemDAO.getMarketMandantSystemConfigurationItemList(
							marketMandantSecurityCondition.getMarketMandantCondition(),
							aMarketId,
							filter);
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION, paramName = SYSTEM_CONFIGURATION_ID_PARAM_NAME)
	public BCiMarketMandantSystemConfigurationDetailOTO getMarketMandantSystemConfigurationDetail(BCcDataId aSystemConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aSystemConfigurationId, LockMode.NONE);

		BCnPermissionLevel isProtocolManagementSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel isFinancialApprovalSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
				sessionUser, aSystemConfigurationId);
		BCnPermissionLevel isProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel financialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationFinancialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel isPassengerCarSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsPassengerCarSupportedFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel isCommercialCarSupportedFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsCommercialCarSupportedFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel ftExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevelFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel isScoringToolSupportedPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsScoringToolSupportedFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel isScoringToolSupportedForAllDealersPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsScoringToolSupportedForAllDealersFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel maxAutomaticSolicitationCarPoolsRatioThresholdPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel maxAutomaticSolicitationCarPoolCarCountRatioThresholdPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel minAutomaticSolicitationCarCountThresholdPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel centralAccountActorTypeFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationCentralAccountActorTypeFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel marketMandantSystemConfigurationModificationPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationModificationPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMarketFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel mandantFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMandantFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);

		BCiMarketMandantSystemConfigurationDetailOTO marketMandantSystemConfigurationDetailOTO = systemConfigurationTOHelper.fillMarketMandantSystemConfigurationDetailOTO(
				new BCcgdMarketMandantSystemConfigurationDetailOTO(),
				systemConfigurationEO,
				isProtocolManagementSupportedFieldPermissionLevel,
				isFinancialApprovalSupportedFieldPermissionLevel,
				resolveEffectiveFieldPermissionLevel(
						isProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel,
						systemConfigurationEO.isFinancialApprovalSupported()),
				financialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel,
				isPassengerCarSupportedFieldPermissionLevel,
				isCommercialCarSupportedFieldPermissionLevel,
				ftExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel,
				isScoringToolSupportedPermissionLevel,
				resolveEffectiveFieldPermissionLevel(
						isScoringToolSupportedForAllDealersPermissionLevel,
						systemConfigurationEO.isScoringToolSupported()),
				resolveEffectiveFieldPermissionLevel(
						maxAutomaticSolicitationCarPoolsRatioThresholdPermissionLevel,
						systemConfigurationEO.isScoringToolSupported()),
				resolveEffectiveFieldPermissionLevel(
						maxAutomaticSolicitationCarPoolCarCountRatioThresholdPermissionLevel,
						systemConfigurationEO.isScoringToolSupported()),
				resolveEffectiveFieldPermissionLevel(
						minAutomaticSolicitationCarCountThresholdPermissionLevel,
						systemConfigurationEO.isScoringToolSupported()),
				centralAccountActorTypeFieldPermissionLevel,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				marketMandantSystemConfigurationModificationPermissionLevel);
		return marketMandantSystemConfigurationDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_MARKET_MANDANT_SYSTEM_CONFIGURATION, paramName = "aMarketMandantSystemConfigurationITO.systemConfigurationId")
	@EntityLock(entityClass = BCcSystemConfigurationEO.class, idParamName = "aMarketMandantSystemConfigurationITO.systemConfigurationId")
	public void modifyMarketMandantSystemConfiguration(BCiMarketMandantSystemConfigurationITO aMarketMandantSystemConfigurationITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId systemConfigurationId = aMarketMandantSystemConfigurationITO.getSystemConfigurationId();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(
				systemConfigurationId,
				LockMode.PESSIMISTIC_WRITE);
		systemConfigurationEO.setChangeTimestamp(aMarketMandantSystemConfigurationITO.getChangeTimestamp());

		validateProtocolManagementSupportedField(sessionUser, systemConfigurationEO, aMarketMandantSystemConfigurationITO);
		validateFinancialApprovalSupportedField(sessionUser, systemConfigurationEO, aMarketMandantSystemConfigurationITO);
		validateProfitabilityStudyMandatoryForFinancialApprovalField(sessionUser, systemConfigurationEO, aMarketMandantSystemConfigurationITO);
		validateScoringToolFields(aMarketMandantSystemConfigurationITO);

		boolean changed = updateValue(
				aMarketMandantSystemConfigurationITO.isProtocolManagementSupported(),
				systemConfigurationEO.isProtocolManagementSupported(),
				systemConfigurationEO::setProtocolManagementSupported,
				false);
		changed = updateValue(
				aMarketMandantSystemConfigurationITO.isFinancialApprovalSupported(),
				systemConfigurationEO.isFinancialApprovalSupported(),
				systemConfigurationEO::setFinancialApprovalSupported,
				changed);
		changed = updateValue(
				aMarketMandantSystemConfigurationITO.isProfitabilityStudyMandatoryForFinancialApproval(),
				systemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval(),
				systemConfigurationEO::setProfitabilityStudyMandatoryForFinancialApproval,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.getFinancialApprovalOpinionAuthorizationExpirationInHours(),
				systemConfigurationEO.getFinancialApprovalOpinionAuthorizationExpirationInHours(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationFinancialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS,
				systemConfigurationEO::setFinancialApprovalOpinionAuthorizationExpirationInHours,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.isPassengerCarSupported(),
				systemConfigurationEO.isPassengerCarSupported(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PASSENGER_CAR_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationIsPassengerCarSupportedFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.PASSENGER_CAR_SUPPORTED,
				systemConfigurationEO::setPassengerCarSupported,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.isCommercialCarSupported(),
				systemConfigurationEO.isCommercialCarSupported(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_COMMERCIAL_CAR_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationIsCommercialCarSupportedFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.COMMERCIAL_CAR_SUPPORTED,
				systemConfigurationEO::setCommercialCarSupported,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.getFtExportTerminatedProtocolsThresholdInMonths(),
				systemConfigurationEO.getFtExportTerminatedProtocolsThresholdInMonths(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FT_EXPORT_TERMINATED_PROTOCOLS_THRESHOLD_IN_MONTHS_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevelFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.FT_EXPORT_TERMINATED_PROTOCOLS_THRESHOLD_IN_MONTHS,
				systemConfigurationEO::setFtExportTerminatedProtocolsThresholdInMonths,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.isScoringToolSupported(),
				systemConfigurationEO.isScoringToolSupported(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_SCORING_TOOL_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationIsScoringToolSupportedFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.SCORING_TOOL_SUPPORTED,
				systemConfigurationEO::setScoringToolSupported,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.isScoringToolSupportedForAllDealers(),
				systemConfigurationEO.isScoringToolSupportedForAllDealers(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_SCORING_TOOL_SUPPORTED_FOR_ALL_DEALERS_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationIsScoringToolSupportedForAllDealersFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.SCORING_TOOL_SUPPORTED_FOR_ALL_DEALERS,
				systemConfigurationEO::setScoringToolSupportedForAllDealers,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.getMaxAutomaticSolicitationCarPoolsRatioThreshold(),
				systemConfigurationEO.getMaxAutomaticSolicitationCarPoolsRatioThreshold(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD,
				systemConfigurationEO::setMaxAutomaticSolicitationCarPoolsRatioThreshold,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold(),
				systemConfigurationEO.getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD,
				systemConfigurationEO::setMaxAutomaticSolicitationCarPoolCarCountRatioThreshold,
				changed);
		changed = validateAndUpdateValue(
				aMarketMandantSystemConfigurationITO.getMinAutomaticSolicitationCarCountThreshold(),
				systemConfigurationEO.getMinAutomaticSolicitationCarCountThreshold(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel(
						sessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD,
				systemConfigurationEO::setMinAutomaticSolicitationCarCountThreshold,
				changed);
		changed = updateCentralAccountActorTypeList(
				sessionUser,
				systemConfigurationEO,
				aMarketMandantSystemConfigurationITO.getCentralAccountActorTypeList()) || changed;

		if (changed) {
			systemCoreService.clearSystemConfigurationCaches();
		}
	}

	private void validateProtocolManagementSupportedField(
			BCiSessionUser aSessionUser,
			BCcSystemConfigurationEO aSystemConfigurationEO,
			BCiMarketMandantSystemConfigurationITO aMarketMandantSystemConfigurationITO) {

		BCcDataId systemConfigurationId = aSystemConfigurationEO.getSystemConfigurationId();

		validateValue(
				aMarketMandantSystemConfigurationITO.isProtocolManagementSupported(),
				aSystemConfigurationEO.isProtocolManagementSupported(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
						aSessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.PROTOCOL_MANAGEMENT_SUPPORTED);

		if (aMarketMandantSystemConfigurationITO.isProtocolManagementSupported()) {

			BCcMarketEO marketEO = aSystemConfigurationEO.getMarket();

			if (!marketEO.isProtocolManagementSupported()) {
				throw new IllegalArgumentException(
						"System configuration can not support protocol management if market does not support protocol management!");
			}
		}
	}

	private void validateFinancialApprovalSupportedField(
			BCiSessionUser aSessionUser,
			BCcSystemConfigurationEO aSystemConfigurationEO,
			BCiMarketMandantSystemConfigurationITO aMarketMandantSystemConfigurationITO) {

		BCcDataId systemConfigurationId = aSystemConfigurationEO.getSystemConfigurationId();

		validateValue(
				aMarketMandantSystemConfigurationITO.isFinancialApprovalSupported(),
				aSystemConfigurationEO.isFinancialApprovalSupported(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
						aSessionUser,
						systemConfigurationId),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.FINANCIAL_APPROVAL_SUPPORTED);

		if (aMarketMandantSystemConfigurationITO.isFinancialApprovalSupported()) {

			BCcMarketEO marketEO = aSystemConfigurationEO.getMarket();

			if (!marketEO.isFinancialApprovalSupported()) {
				throw new IllegalArgumentException(
						"System configuration can not support financial approval if market does not support financial approval!");
			}
		}
	}

	private void validateScoringToolFields(
			BCiMarketMandantSystemConfigurationITO aMarketMandantSystemConfigurationITO) {

		if (!aMarketMandantSystemConfigurationITO.isScoringToolSupported()) {
			if (aMarketMandantSystemConfigurationITO.isScoringToolSupportedForAllDealers()
					|| aMarketMandantSystemConfigurationITO.getMaxAutomaticSolicitationCarPoolsRatioThreshold() != null
					|| aMarketMandantSystemConfigurationITO.getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold() != null
					|| aMarketMandantSystemConfigurationITO.getMinAutomaticSolicitationCarCountThreshold() != null) {
				throw new IllegalArgumentException(
						"Invalid scoring tool configuration");
			}
		}
	}

	private void validateProfitabilityStudyMandatoryForFinancialApprovalField(
			BCiSessionUser aSessionUser,
			BCcSystemConfigurationEO aSystemConfigurationEO,
			BCiMarketMandantSystemConfigurationITO aMarketMandantSystemConfigurationITO) {

		validateValue(
				aMarketMandantSystemConfigurationITO.isProfitabilityStudyMandatoryForFinancialApproval(),
				aSystemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval(),
				!BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL_NULLABLE,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel(
						aSessionUser,
						aMarketMandantSystemConfigurationITO.getSystemConfigurationId()),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL);

		if (aMarketMandantSystemConfigurationITO.isProfitabilityStudyMandatoryForFinancialApproval()
				&& !aMarketMandantSystemConfigurationITO.isFinancialApprovalSupported()) {
			throw new IllegalArgumentException(
					"Profitability study can not be mandatory for financial approval in system configuration that does not support financial approval!");
		}
	}

	private boolean updateCentralAccountActorTypeList(
			BCiSessionUser aSessionUser,
			BCcSystemConfigurationEO aSystemConfigurationEO,
			List<String> aCentralAccountActorTypeList) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<String> availableCentralAccountActorTypeList = resolveAvailableCentralAccountActorTypeList(aSystemConfigurationEO);

		Map<String, BCcCentralAccountSystemConfigurationEO> centralAccountActorTypeMap = aSystemConfigurationEO
				.getCentralAccountSystemConfigurationCollection().stream()
				.collect(Collectors.toMap(BCcCentralAccountSystemConfigurationEO::getActorType, e -> e));

		Set<String> usedCentralAccountActorTypeSet = new HashSet<>();
		boolean centralAccountActorTypeListChanged = false;

		for (String actorType : aCentralAccountActorTypeList) {

			if (!availableCentralAccountActorTypeList.contains(actorType)) {
				throw new IllegalArgumentException("The actor type [" + actorType + "] is not among available data for the system configuration ["
						+ aSystemConfigurationEO.getSystemConfigurationId() + "]!");
			}

			BCcCentralAccountSystemConfigurationEO centralAccountSystemConfigurationEO = centralAccountActorTypeMap.remove(actorType);
			validateCentralAccountActorType(usedCentralAccountActorTypeSet, actorType);
			usedCentralAccountActorTypeSet.add(actorType);

			if (centralAccountSystemConfigurationEO == null) {
				BCcCentralAccountSystemConfigurationEO newCentralAccountSystemConfigurationEO = new BCcCentralAccountSystemConfigurationEO();
				newCentralAccountSystemConfigurationEO.setSystemConfiguration(aSystemConfigurationEO);
				newCentralAccountSystemConfigurationEO.setActorType(actorType);

				systemDAO.insertCentralAccountSystemConfiguration(newCentralAccountSystemConfigurationEO);
				centralAccountActorTypeListChanged = true;
			}
		}

		for (Map.Entry<String, BCcCentralAccountSystemConfigurationEO> entry : centralAccountActorTypeMap.entrySet()) {
			String actorType = entry.getKey();
			BCcCentralAccountSystemConfigurationEO centralAccountSystemConfigurationEO = entry.getValue();
			boolean centralAccountExists = systemDAO.getCentralAccountCount(aSystemConfigurationEO.getMarketMandantId(), actorType) > 0;

			if (centralAccountExists) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.SYSTEMCONFIGURATION_FASADE_CENTRALACCOUNTEXISTS,
						actorType);
				throw localizableException(message, BCnMessageType.WARNING);
			}
			else {
				systemDAO.deleteCentralAccountSystemConfiguration(centralAccountSystemConfigurationEO);
				centralAccountActorTypeListChanged = true;
			}
		}

		validateValue(
				centralAccountActorTypeListChanged,
				false,
				false,
				() -> adminSecurityResolver.resolveMarketMandantSystemConfigurationCentralAccountActorTypeFieldPermissionLevel(
						aSessionUser,
						aSystemConfigurationEO.getSystemConfigurationId()),
				BCcgFacadeTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_DETAIL_OTO.CENTRAL_ACCOUNT_ACTOR_TYPE_LIST);

		return centralAccountActorTypeListChanged;
	}

	private void validateCentralAccountActorType(Set<String> aUsedAccountActorTypeSet, String aActorType) {
		if (aUsedAccountActorTypeSet.contains(aActorType)) {
			throw new IllegalArgumentException("The actor type [" + aActorType + "] was duplicated!");
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_MARKET_MANDANT_SYSTEM_CONFIGURATION, paramName = SYSTEM_CONFIGURATION_ID_PARAM_NAME)
	public BCiMarketMandantSystemConfigurationValidationResultOTO validateMarketMandantSystemConfigurationAttributes(
			BCcDataId aSystemConfigurationId,
			boolean aIsFinancialApprovalSupported,
			boolean aIsProfitabilityStudyMandatoryForFinancialApproval,
			boolean aIsScoringToolSupported,
			boolean aIsScoringToolSupportedForAllDealers,
			BigDecimal aMaxAutomaticSolicitationCarPoolsRatioThreshold,
			BigDecimal aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold,
			Integer aMinAutomaticSolicitationCarCountThreshold) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel isProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);

		BCnPermissionLevel isScoringToolSupportedForAllDealersPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationIsScoringToolSupportedForAllDealersFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel maxAutomaticSolicitationCarPoolsRatioThresholdPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel maxAutomaticSolicitationCarPoolCarCountRatioThresholdPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);
		BCnPermissionLevel minAutomaticSolicitationCarCountThresholdPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel(
				sessionUser,
				aSystemConfigurationId);

		BCiMarketMandantSystemConfigurationValidationResultOTO marketMandantSystemConfigurationValidationResultOTO =
				systemConfigurationTOHelper.fillMarketMandantSystemConfigurationValidationResultOTO(
						new BCcgdMarketMandantSystemConfigurationValidationResultOTO(),
						aIsScoringToolSupported && aIsScoringToolSupportedForAllDealers,
						aIsScoringToolSupported ? aMaxAutomaticSolicitationCarPoolsRatioThreshold : null,
						aIsScoringToolSupported ? aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold : null,
						aIsScoringToolSupported ? aMinAutomaticSolicitationCarCountThreshold : null,
						aIsFinancialApprovalSupported && aIsProfitabilityStudyMandatoryForFinancialApproval,
						resolveEffectiveFieldPermissionLevel(
								isProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel,
								aIsFinancialApprovalSupported),
						resolveEffectiveFieldPermissionLevel(
								isScoringToolSupportedForAllDealersPermissionLevel,
								aIsScoringToolSupported),
						resolveEffectiveFieldPermissionLevel(
								maxAutomaticSolicitationCarPoolsRatioThresholdPermissionLevel,
								aIsScoringToolSupported),
						resolveEffectiveFieldPermissionLevel(
								maxAutomaticSolicitationCarPoolCarCountRatioThresholdPermissionLevel,
								aIsScoringToolSupported),
						resolveEffectiveFieldPermissionLevel(
								minAutomaticSolicitationCarCountThresholdPermissionLevel,
								aIsScoringToolSupported));

		return marketMandantSystemConfigurationValidationResultOTO;
	}

	private BCnPermissionLevel resolveEffectiveFieldPermissionLevel(BCnPermissionLevel aPermissionLevel, boolean aIsFieldSupported) {
		if (!BCnPermissionLevel.ENABLED.equals(aPermissionLevel)) {
			return aPermissionLevel;
		}
		if (!aIsFieldSupported) {
			return BCnPermissionLevel.DISABLED;
		}
		return aPermissionLevel;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EXTERNAL_SYSTEM_CONFIGURATION_LIST)
	public BCiExternalSystemConfigurationBrowseViewOTO getExternalSystemConfigurationBrowseView(
			BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
				sessionUser,
				false);

		List<BCiExternalSystemConfigurationItemOTO> externalSystemConfigurationItemList = externalSystemDAO.getExternalSystemConfigurationItemList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId,
				aDataFilter);
		Long externalSystemConfigurationCount = externalSystemDAO.getExternalSystemConfigurationItemCount(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId,
				aDataFilter);

		BCnPermissionLevel externalSystemConfigurationListExportPermissionLevel = adminSecurityResolver.resolveExternalSystemConfigurationListExportPermissionLevel(
				sessionUser);

		BCiExternalSystemConfigurationBrowseViewOTO externalSystemConfigurationBrowseViewOTO = systemConfigurationTOHelper.fillExternalSystemConfigurationBrowseViewOTO(
				new BCcgdExternalSystemConfigurationBrowseViewOTO(),
				externalSystemConfigurationItemList,
				externalSystemConfigurationCount,
				externalSystemConfigurationListExportPermissionLevel);

		return externalSystemConfigurationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EXTERNAL_SYSTEM_CONFIGURATION_LIST)
	public BCiGridConfigurationOTO modifyExternalSystemConfigurationGridConfiguration(
			BCcDataId aMarketId,
			BCnExternalSystemConfigurationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT);

		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_EXTERNAL_SYSTEM_CONFIGURATION_LIST)
	public String getExternalSystemConfigurationBrowseExportAsyncProcess(BCcDataId aMarketId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createExternalSystemConfigurationBrowseExport(
						aMarketId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createExternalSystemConfigurationBrowseExport(
			BCcDataId aMarketId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
							sessionUser,
							false);
					return externalSystemDAO.getExternalSystemConfigurationItemList(
							marketMandantSecurityCondition.getMarketMandantCondition(),
							aMarketId,
							filter);
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EXTERNAL_SYSTEM_CONFIGURATION, paramName = "aExternalSystemConfigurationId")
	public BCiExternalSystemConfigurationDetailOTO getExternalSystemConfigurationDetail(BCcDataId aExternalSystemConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.getExternalSystemConfiguration(
				aExternalSystemConfigurationId);

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveExternalSystemConfigurationMarketFieldPermissionLevel(
				sessionUser,
				aExternalSystemConfigurationId);
		BCnPermissionLevel mandantFieldPermissionLevel = adminSecurityResolver.resolveExternalSystemConfigurationMandantFieldPermissionLevel(
				sessionUser,
				aExternalSystemConfigurationId);

		BCiExternalSystemConfigurationDetailOTO externalSystemConfigurationDetailOTO = systemConfigurationTOHelper.fillExternalSystemConfigurationDetailOTO(
				new BCcgdExternalSystemConfigurationDetailOTO(),
				externalSystemConfigurationEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);
		return externalSystemConfigurationDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_MARKET_MANDANT_SYSTEM_CONFIGURATION, paramName = SYSTEM_CONFIGURATION_ID_PARAM_NAME)
	public List<String> getAvailableCentralAccountActorTypeList(BCcDataId aSystemConfigurationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aSystemConfigurationId, LockMode.NONE);

		List<String> availableCentralAccountActorTypeList = resolveAvailableCentralAccountActorTypeList(systemConfigurationEO);

		return availableCentralAccountActorTypeList;
	}

	private List<String> resolveAvailableCentralAccountActorTypeList(BCcSystemConfigurationEO aSystemConfigurationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();

		Set<String> excludedActorTypeSet = BCsCommonDaoConsts.ARCAD_DEALER_ACTOR_TYPE_SET;

		List<String> availableCentralAccountActorTypeList = arcadDAO.getActorTypeList(
				aSystemConfigurationEO.getMarketMandantId(),
				excludedActorTypeSet);

		List<String> centralAccountActorTypeList = aSystemConfigurationEO.getCentralAccountSystemConfigurationCollection().stream()
				.map(BCcCentralAccountSystemConfigurationEO::getActorType)
				.collect(Collectors.toList());

		availableCentralAccountActorTypeList.addAll(centralAccountActorTypeList.stream()
				.filter(actorType -> !availableCentralAccountActorTypeList.contains(actorType))
				.collect(Collectors.toList())
		);

		availableCentralAccountActorTypeList.sort(Comparator.comparing(e -> e));
		return availableCentralAccountActorTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableLanguageList() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcLanguageEO> languageList = systemDAO.getLanguageList(BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = languageList.stream()
				.map(e -> systemConfigurationTOHelper.createLibraryItemOTO(e))
				.collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition securityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				securityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition securityCondition = adminSecurityResolver.resolveGeneralSystemConfigurationSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				securityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}
}