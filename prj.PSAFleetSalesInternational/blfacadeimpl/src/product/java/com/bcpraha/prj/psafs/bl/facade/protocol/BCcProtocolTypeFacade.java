package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Arrays;
import java.util.Collections;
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
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBonusType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.type.BCiProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.type.BCcProtocolTypeTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdProtocolTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiChangedProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiNewProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCigdProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolTypeFacade}
 * </p>
 * <p>
 * Description: protocol type facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/18/2020 3:24 PM
 */
@Service
public class BCcProtocolTypeFacade extends BCcCommonFacade implements BCiProtocolTypeFacade {

	private static final String PROTOCOL_TYPE_ID_PARAM_NAME = "aProtocolTypeId";

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcProtocolTypeTOHelper protocolTypeTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_TYPE_LIST)
	public BCiProtocolTypeBrowseViewOTO getProtocolTypeBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition protocolTypeSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
				sessionUser,
				false);

		List<BCiProtocolTypeItemOTO> protocolTypeList = protocolDAO.getProtocolTypeItemList(
				protocolTypeSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long protocolTypeCount = protocolDAO.getProtocolTypeItemCount(protocolTypeSecurityCondition.getMarketMandantCondition(), aDataFilter);

		BCnPermissionLevel protocolTypeCreationPermissionLevel = protocolSecurityResolver.resolveProtocolTypeCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel protocolTypeListExportPermissionLevel = protocolSecurityResolver.resolveProtocolTypeListExportPermissionLevel(
				sessionUser);

		BCiProtocolTypeBrowseViewOTO protocolTypeBrowseViewOTO = protocolTypeTOHelper.fillProtocolTypeBrowseViewOTO(
				new BCcgdProtocolTypeBrowseViewOTO(),
				protocolTypeList,
				protocolTypeCount,
				protocolTypeCreationPermissionLevel,
				protocolTypeListExportPermissionLevel);

		return protocolTypeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_TYPE_LIST)
	public BCiGridConfigurationOTO modifyProtocolTypeGridConfiguration(
			BCnProtocolTypeGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = createProtocolTypeGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createProtocolTypeGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_TYPE_LIST)
	public String getProtocolTypeBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolTypeBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}


	private BCcDataId createProtocolTypeBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiGeneralMarketMandantSecurityCondition protocolTypeSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
							sessionUser, false);

					return protocolDAO.getProtocolTypeItemList(
							protocolTypeSecurityCondition.getMarketMandantCondition(),
							filter);
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_TYPE, paramName = PROTOCOL_TYPE_ID_PARAM_NAME)
	public BCiProtocolTypeDetailOTO getProtocolTypeDetail(BCcDataId aProtocolTypeId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		BCnPermissionLevel protocolTypeModificationPermissionLevel = protocolSecurityResolver.resolveProtocolTypeModificationPermissionLevel(
				sessionUser, aProtocolTypeId);
		BCnPermissionLevel protocolTypeDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolTypeDeletionPermissionLevel(
				sessionUser, aProtocolTypeId);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolTypeMarketFieldPermissionLevel(
				sessionUser,
				aProtocolTypeId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolTypeMandantFieldPermissionLevel(
				sessionUser,
				aProtocolTypeId);

		BCnPermissionLevel protocolLevelFieldPermissionLevel = protocolSecurityResolver.resolveProtocolLevelFieldPermissionLevel(
				sessionUser,
				aProtocolTypeId);
		BCnPermissionLevel protocolSalesTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolSalesTypeFieldPermissionLevel(
				sessionUser,
				aProtocolTypeId);
		BCnPermissionLevel protocolBuybackTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBuybackTypeFieldPermissionLevel(
				sessionUser,
				aProtocolTypeId);
		BCnPermissionLevel protocolBehaviorFieldsPermissionLevel = protocolSecurityResolver.resolveProtocolBehaviorFieldsPermissionLevel(
				sessionUser,
				aProtocolTypeId);

		BCiProtocolTypeDetailOTO protocolTypeDetailOTO = protocolTypeTOHelper.fillProtocolTypeDetailOTO(
				new BCcgdProtocolTypeDetailOTO(),
				protocolTypeEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolLevelFieldPermissionLevel,
				protocolSalesTypeFieldPermissionLevel,
				protocolBuybackTypeFieldPermissionLevel,
				protocolBehaviorFieldsPermissionLevel,
				protocolTypeModificationPermissionLevel,
				protocolTypeDeletionPermissionLevel);
		return protocolTypeDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_TYPE, paramName = PROTOCOL_TYPE_ID_PARAM_NAME)
	public BCiProtocolTypeDetailOTO getProtocolTypeDetailForNew() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolTypeMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolTypeMandantFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel protocolLevelFieldPermissionLevel = protocolSecurityResolver.resolveProtocolLevelFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel protocolSalesTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolSalesTypeFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel protocolBuybackTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBuybackTypeFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel protocolBehaviorFieldsPermissionLevel = protocolSecurityResolver.resolveProtocolBehaviorFieldsPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel protocolTypeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolTypeDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCigdProtocolTypeDetailOTO protocolTypeDetailOTO = protocolTypeTOHelper.fillProtocolTypeDetailOTOForNew(
				new BCcgdProtocolTypeDetailOTO(),
				marketEO,
				mandantEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolLevelFieldPermissionLevel,
				protocolSalesTypeFieldPermissionLevel,
				protocolBuybackTypeFieldPermissionLevel,
				protocolBehaviorFieldsPermissionLevel,
				protocolTypeModificationPermissionLevel,
				protocolTypeDeletionPermissionLevel);

		return protocolTypeDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_TYPE)
	public BCcDataId createProtocolType(BCiNewProtocolTypeITO aNewProtocolTypeITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aNewProtocolTypeITO.getMarketId(), aNewProtocolTypeITO.getMandantId());
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Integer year = BCsDateTimeUtils.createYearOfDate(currentDate, sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());

		String protocolTypeCode = getBusinessCodeGeneratorProvider().generateProtocolTypeCode(marketMandantEO.getMarketMandantId(), year);

		BCcProtocolTypeEO newProtocolTypeEO = new BCcProtocolTypeEO();
		newProtocolTypeEO.setMarketMandant(marketMandantEO);
		newProtocolTypeEO.setOriginType(BCnDataOriginType.APPLICATION);
		newProtocolTypeEO.setProtocolTypeCode(protocolTypeCode);

		newProtocolTypeEO.setProtocolBonusType(BCnProtocolBonusType.DISCOUNT_DEPENDENT_BONUS);
		newProtocolTypeEO.setCreatedBy(userEO);
		newProtocolTypeEO.setCreatedAt(currentDate);
		newProtocolTypeEO.setChangedBy(userEO);
		newProtocolTypeEO.setChangedAt(currentDate);

		updateProtocolTypeData(sessionUser, newProtocolTypeEO, aNewProtocolTypeITO);

		newProtocolTypeEO = protocolDAO.insertProtocolType(newProtocolTypeEO);
		return newProtocolTypeEO.getProtocolTypeId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_TYPE, paramName = "aChangedProtocolTypeITO.protocolTypeId")
	@EntityLock(entityClass = BCcProtocolTypeEO.class, idParamName= "aChangedProtocolTypeITO.protocolTypeId")
	public void modifyProtocolType(BCiChangedProtocolTypeITO aChangedProtocolTypeITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aChangedProtocolTypeITO.getProtocolTypeId(), LockMode.PESSIMISTIC_WRITE);

		boolean protocolTypeDataChanged = updateProtocolTypeData(sessionUser, protocolTypeEO, aChangedProtocolTypeITO);

		if (protocolTypeDataChanged) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			protocolTypeEO.setChangedBy(userEO);
			protocolTypeEO.setChangedAt(currentDate);
		}

		protocolTypeEO.setChangeTimestamp(aChangedProtocolTypeITO.getChangeTimestamp());
	}

	/**
	 * Updates protocol type
	 *
	 * @param aProtocolTypeEO Protocol type EO
	 * @param aProtocolTypeITO Input data
	 */
	private boolean updateProtocolTypeData(
			BCiSessionUser aSessionUser,
			BCcProtocolTypeEO aProtocolTypeEO,
			BCiProtocolTypeITO aProtocolTypeITO) {

		BCcDataId protocolTypeId = aProtocolTypeEO.getProtocolTypeId();

		validateProtocolTypeName(aProtocolTypeEO, aProtocolTypeITO);
		validateProtocolBehaviorData(aProtocolTypeITO);

		boolean changed = updateValue(
				aProtocolTypeITO.getProtocolTypeName(),
				aProtocolTypeEO.getProtocolTypeName(),
				aProtocolTypeEO::setProtocolTypeName,
				false);

		validateProtocolLevelAndSalesType(aSessionUser, aProtocolTypeEO, aProtocolTypeITO);

		changed = updateValue(
				aProtocolTypeITO.getProtocolLevel(),
				aProtocolTypeEO.getProtocolLevel(),
				aProtocolTypeEO::setProtocolLevel,
				changed);

		changed = updateValue(
				aProtocolTypeITO.getProtocolSalesType(),
				aProtocolTypeEO.getProtocolSalesType(),
				aProtocolTypeEO::setProtocolSalesType,
				changed);

		changed = validateAndUpdateValue(
				aProtocolTypeITO.getProtocolBuybackType(),
				aProtocolTypeEO.getProtocolBuybackType(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBuybackTypeFieldPermissionLevel(aSessionUser, protocolTypeId),
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.PROTOCOL_BUYBACK_TYPE,
				aProtocolTypeEO::setProtocolBuybackType,
				changed);

		BCnPermissionLevel protocolBehaviorFieldsPermissionLevel = protocolSecurityResolver.resolveProtocolBehaviorFieldsPermissionLevel(
				aSessionUser,
				protocolTypeId);

		BCnProtocolCarModelSetType carModelSetType = aProtocolTypeITO.getCarModelSetType();

		changed = validateAndUpdateValue(
				carModelSetType,
				aProtocolTypeEO.getCarModelSetType(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.CAR_MODEL_SET_TYPE_NULLABLE,
				() -> protocolBehaviorFieldsPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.CAR_MODEL_SET_TYPE,
				aProtocolTypeEO::setCarModelSetType,
				changed);

		BCnProtocolCreationStrategy protocolCreationStrategy = aProtocolTypeITO.getProtocolCreationStrategy();
		if (BCnProtocolCarModelSetType.CUSTOM.equals(carModelSetType)) {
			protocolCreationStrategy = BCnProtocolCreationStrategy.CAR_MODELS_ON_REQUEST;
		}

		changed = validateAndUpdateValue(
				protocolCreationStrategy,
				aProtocolTypeEO.getProtocolCreationStrategy(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_CREATION_STRATEGY_NULLABLE,
				() -> protocolBehaviorFieldsPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.PROTOCOL_CREATION_STRATEGY,
				aProtocolTypeEO::setProtocolCreationStrategy,
				changed);

		boolean importedCarModelSupported = aProtocolTypeITO.isImportedCarModelSupported();
		boolean customCarModelSupported = aProtocolTypeITO.isCustomCarModelSupported();

		if (BCnProtocolCarModelSetType.STANDARD.equals(carModelSetType)) {
			importedCarModelSupported = false;
			customCarModelSupported = false;
		}

		changed = validateAndUpdateValue(
				importedCarModelSupported,
				aProtocolTypeEO.isImportedCarModelSupported(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_IMPORTED_CAR_MODEL_SUPPORTED_NULLABLE,
				() -> protocolBehaviorFieldsPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.IMPORTED_CAR_MODEL_SUPPORTED,
				aProtocolTypeEO::setImportedCarModelSupported,
				changed);

		changed = validateAndUpdateValue(
				customCarModelSupported,
				aProtocolTypeEO.isCustomCarModelSupported(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CUSTOM_CAR_MODEL_SUPPORTED_NULLABLE,
				() -> protocolBehaviorFieldsPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.CUSTOM_CAR_MODEL_SUPPORTED,
				aProtocolTypeEO::setCustomCarModelSupported,
				changed);

		changed = validateAndUpdateValue(
				aProtocolTypeITO.isCarCountRequired(),
				aProtocolTypeEO.isCarCountRequired(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_NULLABLE,
				() -> protocolBehaviorFieldsPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.CAR_COUNT_REQUIRED,
				aProtocolTypeEO::setCarCountRequired,
				changed);

		changed = updateValue(
				aProtocolTypeITO.isActive(),
				aProtocolTypeEO.isActive(),
				aProtocolTypeEO::setActive,
				changed);

		return changed;
	}

	/**
	 * Validate protocol type name
	 *
	 * @param aProtocolTypeEO protocol type EO
	 * @param aProtocolTypeITO Protocol type data
	 */
	private void validateProtocolTypeName(BCcProtocolTypeEO aProtocolTypeEO, BCiProtocolTypeITO aProtocolTypeITO) {

		String newProtocolTypeName = aProtocolTypeITO.getProtocolTypeName();
		validateValue(
				newProtocolTypeName,
				aProtocolTypeEO.getProtocolTypeName(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.PROTOCOL_TYPE_NAME);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aProtocolTypeEO,
				newProtocolTypeName,
				(aValue) -> protocolDAO.getProtocolTypeList(aProtocolTypeEO.getMarketMandantId(), aValue),
				BCrgPSAFSBundle.PROTOCOLTYPE_FACADE_PROTOCOLTYPENAMEALREADYEXIST,
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.PROTOCOL_TYPE_NAME);
	}

	private void validateProtocolLevelAndSalesType(
			BCiSessionUser aSessionUser,
			BCcProtocolTypeEO aProtocolTypeEO,
			BCiProtocolTypeITO aProtocolTypeITO) {

		BCcDataId protocolTypeId = aProtocolTypeEO.getProtocolTypeId();

		validateValue(
				aProtocolTypeITO.getProtocolLevel(),
				aProtocolTypeEO.getProtocolLevel(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolLevelFieldPermissionLevel(aSessionUser, protocolTypeId),
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.PROTOCOL_LEVEL);

		validateValue(
				aProtocolTypeITO.getProtocolSalesType(),
				aProtocolTypeEO.getProtocolSalesType(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolSalesTypeFieldPermissionLevel(aSessionUser, protocolTypeId),
				BCcgFacadeTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_DETAIL_OTO.PROTOCOL_SALES_TYPE);

		BCnProtocolLevel protocolLevel = aProtocolTypeITO.getProtocolLevel();
		BCnProtocolSalesType protocolSalesType = aProtocolTypeITO.getProtocolSalesType();

		if (!BCnProtocolLevel.NATIONAL.equals(protocolLevel)
				&& !(BCnProtocolLevel.LOCAL.equals(protocolLevel) && BCnProtocolSalesType.INDIRECT.equals(protocolSalesType))
				&& !(BCnProtocolLevel.DELEGATION_GRID.equals(protocolLevel) && BCnProtocolSalesType.INDIRECT.equals(protocolSalesType))) {
			throw new IllegalStateException(
					"Illegal combination of protocol level [" + protocolLevel + "] and protocol sales type [" + protocolSalesType + "]!");
		}
	}

	private void validateProtocolBehaviorData(BCiProtocolTypeITO aProtocolTypeITO) {

		BCnProtocolCarModelSetType carModelSetType = aProtocolTypeITO.getCarModelSetType();
		if (BCnProtocolCarModelSetType.CUSTOM.equals(carModelSetType)) {
			if (!aProtocolTypeITO.isImportedCarModelSupported() && !aProtocolTypeITO.isCustomCarModelSupported()) {
				throw new IllegalArgumentException(
						"Protocol type with CUSTOM protocol car model set has to support imported car model or custom car model!");
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL_TYPE, paramName = PROTOCOL_TYPE_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolTypeEO.class, idParamName= PROTOCOL_TYPE_ID_PARAM_NAME)
	public void deleteProtocolType(BCcDataId aProtocolTypeId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.PESSIMISTIC_WRITE);
		protocolTypeEO.setChangeTimestamp(aChangeTimestamp);

		protocolDAO.deleteProtocolType(protocolTypeEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketMandantSecurityCondition protocolTypeSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				protocolTypeSecurityCondition.getMarketMandantCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition protocolTypeSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
				getSessionUser(),
				true);
		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				protocolTypeSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnProtocolSalesType> getAvailableProtocolSalesTypeList(BCnProtocolLevel aProtocolLevel) {

		if (BCnProtocolLevel.NATIONAL.equals(aProtocolLevel)) {
			return Arrays.asList(BCnProtocolSalesType.values());
		}
		else if (BCnProtocolLevel.LOCAL.equals(aProtocolLevel)) {
			return Collections.singletonList(BCnProtocolSalesType.INDIRECT);
		}
		else if (BCnProtocolLevel.DELEGATION_GRID.equals(aProtocolLevel)) {
			return Collections.singletonList(BCnProtocolSalesType.INDIRECT);
		}
		else {
			throw new IllegalArgumentException("Unknown protocol level [" + aProtocolLevel + "]!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition protocolTypeSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				protocolTypeSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition protocolTypeSecurityCondition = protocolSecurityResolver.resolveProtocolTypeSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				protocolTypeSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

}
