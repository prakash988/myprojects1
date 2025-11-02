package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiScoringGroupCarModelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.BCcCarModelTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCcScoringGroupTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdAvailableProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupHistoryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupPromoCodeSelectionTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupProtocolTypeHistoryDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupProtocolTypeModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiAvailableProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiChangedScoringGroupBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiNewScoringGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupHistoryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupPromoCodeSelectionTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeHistoryDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationAttributesITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupFacade}
 * </p>
 * <p>
 * Description: Scoring group facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 8:59
 */
@Service
public class BCcScoringGroupFacade extends BCcCommonFacade implements BCiScoringGroupFacade {

	private static final String SCORING_GROUP_ID_PARAM_NAME = "aScoringGroupId";

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcScoringGroupTOHelper scoringGroupTOHelper;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_GROUP_LIST)
	public BCiScoringGroupBrowseViewOTO getScoringGroupBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition scoringGroupSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				sessionUser,
				false);

		List<BCiScoringGroupItemOTO> scoringGroupItemList = protocolDAO.getScoringGroupItemList(
				scoringGroupSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long scoringGroupCount = protocolDAO.getScoringGroupItemCount(scoringGroupSecurityCondition.getMarketMandantCondition(), aDataFilter);

		BCnPermissionLevel scoringGroupCreationPermissionLevel = protocolSecurityResolver.resolvePromoCodeGroupCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel scoringGroupListExportPermissionLevel = protocolSecurityResolver.resolvePromoCodeGroupListExportPermissionLevel(
				sessionUser);

		BCiScoringGroupBrowseViewOTO scoringGroupBrowseViewOTO = scoringGroupTOHelper.fillScoringGroupBrowseViewOTO(
				new BCcgdScoringGroupBrowseViewOTO(),
				scoringGroupItemList,
				scoringGroupCount,
				scoringGroupCreationPermissionLevel,
				scoringGroupListExportPermissionLevel);

		return scoringGroupBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_GROUP_LIST)
	public BCiGridConfigurationOTO modifyScoringGroupGridConfiguration(
			BCnScoringGroupGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(aGridConfiguration, null, null, null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_SCORING_GROUP_LIST)
	public String getScoringGroupBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createScoringGroupBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createScoringGroupBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition scoringGroupSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getScoringGroupItemList(
						scoringGroupSecurityCondition.getMarketMandantCondition(),
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_GROUP, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public BCiScoringGroupDetailOTO getScoringGroupDetail(BCcDataId aScoringGroupId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupMarketFieldPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupMandantFieldPermissionLevel(
				sessionUser,
				aScoringGroupId);

		BCnPermissionLevel scoringGroupBaseDataViewingPermissionLevel = protocolSecurityResolver.resolveScoringGroupBaseDataViewingPermissionLevel(
				sessionUser, aScoringGroupId);
		BCnPermissionLevel scoringGroupCarModelListViewingPermissionLevel = protocolSecurityResolver.resolveScoringGroupCarModelListViewingPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel scoringGroupHistoryDataViewingPermissionLevel = protocolSecurityResolver.resolveScoringGroupHistoryDataViewingPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel scoringGroupStateModificationPermissionLevel = protocolSecurityResolver.resolveScoringGroupStateModificationPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel scoringGroupDeletionPermissionLevel = protocolSecurityResolver.resolveScoringGroupDeletionPermissionLevel(
				sessionUser, aScoringGroupId);

		BCiScoringGroupDetailOTO scoringGroupDetailOTO = scoringGroupTOHelper.fillScoringGroupDetailOTO(
				new BCcgdScoringGroupDetailOTO(),
				scoringGroupEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				scoringGroupBaseDataViewingPermissionLevel,
				scoringGroupCarModelListViewingPermissionLevel,
				scoringGroupHistoryDataViewingPermissionLevel,
				scoringGroupStateModificationPermissionLevel,
				scoringGroupDeletionPermissionLevel);
		return scoringGroupDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SCORING_GROUP)
	public BCiScoringGroupDetailOTO getScoringGroupDetailForNew() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketMandantSecurityCondition scoringGroupSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, scoringGroupSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, scoringGroupSecurityCondition.getMarketMandantCondition(), marketEO);

		BCnPermissionLevel marketFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel mandantFieldPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel scoringGroupBaseDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel scoringGroupCarModelListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel scoringGroupHistoryDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel scoringGroupStateModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel scoringGroupDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiScoringGroupDetailOTO scoringGroupDetailOTO = scoringGroupTOHelper.fillScoringGroupDetailOTOForNew(
				new BCcgdScoringGroupDetailOTO(),
				marketEO,
				mandantEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				scoringGroupBaseDataViewingPermissionLevel,
				scoringGroupCarModelListViewingPermissionLevel,
				scoringGroupHistoryDataViewingPermissionLevel,
				scoringGroupStateModificationPermissionLevel,
				scoringGroupDeletionPermissionLevel);
		return scoringGroupDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SCORING_GROUP)
	public BCiScoringGroupModificationResultOTO createScoringGroup(
			BCiNewScoringGroupITO aNewScoringGroupITO,
			List<String> aSkippedValidationList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId marketId = aNewScoringGroupITO.getMarketId();
		BCcDataId mandantId = aNewScoringGroupITO.getMandantId();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketId, mandantId);

		BCiGeneralMarketMandantSecurityCondition scoringGroupSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				sessionUser,
				true);
		validateMarketMandant(scoringGroupSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcScoringGroupEO scoringGroupEO = new BCcScoringGroupEO();
		scoringGroupEO.setMarketMandant(marketMandantEO);
		scoringGroupEO.setState(BCnScoringGroupState.IN_PROCESS);

		return updateScoringGroupData(sessionUser, scoringGroupEO, aNewScoringGroupITO, aSkippedValidationList);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_SCORING_GROUP, paramName = SCORING_GROUP_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcScoringGroupEO.class, idParamName = SCORING_GROUP_ID_PARAM_NAME)
	public void deleteScoringGroup(BCcDataId aScoringGroupId, Long aChangeTimestamp) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(
				aScoringGroupId,
				LockMode.PESSIMISTIC_WRITE);
		scoringGroupEO.setChangeTimestamp(aChangeTimestamp);

		protocolDAO.deleteScoringGroup(scoringGroupEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_GROUP_BASE_DATA, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public BCiScoringGroupBaseDataOTO getScoringGroupBaseData(BCcDataId aScoringGroupId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		List<BCiScoringGroupProtocolTypeItemOTO> protocolTypeList = scoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.map(scoringGroupProtocolTypeEO -> {

					List<BCcPromoCodeEO> promoCodeList = resolveEffectivePromoCodeList(
							scoringGroupProtocolTypeEO.getProtocolType(),
							scoringGroupEO.getValidSince(),
							scoringGroupEO.getValidUntil());

					return scoringGroupTOHelper.fillScoringGroupProtocolTypeItemOTO(
							new BCcgdScoringGroupProtocolTypeItemOTO(),
							scoringGroupProtocolTypeEO,
							promoCodeList);

				})
				.collect(Collectors.toList());

		List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> promoCodeSelectionTypeList = resolveScoringGroupPromoCodeSelectionTypeList(
				scoringGroupEO.isAutomaticScoringAllowed(),
				scoringGroupEO.getPromoCodeSelectionType());

		Date minimalValidSince = resolveMinimalScoringGroupValidSince(scoringGroupEO.getValidSince());
		Date maximalValidSince = resolveMaximalScoringGroupValidSince();
		Date minimalValidUntil = resolveMinimalScoringGroupValidUntil();
		Date maximalValidUntil = resolveMaximalScoringGroupValidUntil();
		Integer maximalProtocolTypeCount = resolveMaximalProtocolTypeCount(scoringGroupEO.isAutomaticScoringAllowed());

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupMarketFieldPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupMandantFieldPermissionLevel(
				sessionUser,
				aScoringGroupId);

		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupValidSinceFieldPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel validUntilFieldPermissionLevel = resolveEffectiveValidUntilFieldPermissionLevel(protocolSecurityResolver.resolveScoringGroupValidUntilFieldPermissionLevel(
				sessionUser,
				aScoringGroupId), scoringGroupEO.getScoringGroupProtocolTypeCollection().size(), false);
		BCnPermissionLevel protocolTypeListFieldPermissionLevel = resolveEffectiveProtocolTypeFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupProtocolTypeFieldPermissionLevel(
						sessionUser,
						aScoringGroupId),
				false);
		BCnPermissionLevel carModelSetFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupCarModelSetFieldPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel isAutomaticScoringAllowedFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupIsAutomaticScoringAllowedFieldPermissionLevel(
				sessionUser,
				aScoringGroupId);
		BCnPermissionLevel scoringGroupBaseDataModificationPermissionLevel = protocolSecurityResolver.resolveScoringGroupBaseDataModificationPermissionLevel(
				sessionUser, aScoringGroupId);

		BCiScoringGroupBaseDataOTO scoringGroupBaseDataOTO = scoringGroupTOHelper.fillScoringGroupBaseDataOTO(
				new BCcgdScoringGroupBaseDataOTO(),
				scoringGroupEO,
				protocolTypeList,
				promoCodeSelectionTypeList,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				maximalProtocolTypeCount,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				protocolTypeListFieldPermissionLevel,
				carModelSetFieldPermissionLevel,
				isAutomaticScoringAllowedFieldPermissionLevel,
				scoringGroupBaseDataModificationPermissionLevel);

		return scoringGroupBaseDataOTO;
	}

	private List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> resolveScoringGroupPromoCodeSelectionTypeList(
			boolean aIsAutomaticScoringAllowed,
			BCnScoringGroupPromoCodeSelectionType aPromoCodeSelectionType) {

		List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> promoCodeSelectionTypeList = Stream.of(BCnScoringGroupPromoCodeSelectionType.values())
				.map(e -> scoringGroupTOHelper.fillScoringGroupPromoCodeSelectionTypeItemOTO(
						new BCcgdScoringGroupPromoCodeSelectionTypeItemOTO(),
						BCsObjectUtils.objectsEqual(aPromoCodeSelectionType, e),
						e,
						aIsAutomaticScoringAllowed && !BCnScoringGroupPromoCodeSelectionType.AUTOMATIC.equals(e)
								? BCnPermissionLevel.DISABLED
								: BCnPermissionLevel.ENABLED))
				.collect(Collectors.toList());

		return promoCodeSelectionTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SCORING_GROUP)
	public BCiScoringGroupBaseDataOTO getScoringGroupBaseDataForNew() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketMandantSecurityCondition scoringGroupSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, scoringGroupSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, scoringGroupSecurityCondition.getMarketMandantCondition(), marketEO);

		boolean isAutomaticScoringAllowed = true;
		BCnScoringGroupPromoCodeSelectionType promoCodeSelectionType = BCnScoringGroupPromoCodeSelectionType.AUTOMATIC;
		List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> promoCodeSelectionTypeItemList = resolveScoringGroupPromoCodeSelectionTypeList(
				isAutomaticScoringAllowed,
				promoCodeSelectionType);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupMandantFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupValidSinceFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validUntilFieldPermissionLevel = resolveEffectiveValidUntilFieldPermissionLevel(protocolSecurityResolver.resolveScoringGroupValidUntilFieldPermissionLevel(
				sessionUser,
				null), 0, false);
		BCnPermissionLevel protocolTypeListFieldPermissionLevel = resolveEffectiveProtocolTypeFieldPermissionLevel(protocolSecurityResolver.resolveScoringGroupProtocolTypeFieldPermissionLevel(
				sessionUser,
				null), false);
		BCnPermissionLevel carModelSetFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupCarModelSetFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel isAutomaticScoringAllowedFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupIsAutomaticScoringAllowedFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel scoringGroupBaseDataModificationPermissionLevel = BCnPermissionLevel.HIDDEN;

		Date minimalValidSince = resolveMinimalScoringGroupValidSince(null);
		Date maximalValidSince = resolveMaximalScoringGroupValidSince();
		Date minimalValidUntil = resolveMinimalScoringGroupValidUntil();
		Date maximalValidUntil = resolveMaximalScoringGroupValidUntil();
		Integer protocolTypeCount = resolveMaximalProtocolTypeCount(isAutomaticScoringAllowed);

		BCiScoringGroupBaseDataOTO scoringGroupBaseDataOTO = scoringGroupTOHelper.fillScoringGroupBaseDataOTOForNew(
				new BCcgdScoringGroupBaseDataOTO(),
				marketEO,
				mandantEO,
				isAutomaticScoringAllowed,
				promoCodeSelectionTypeItemList,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				protocolTypeCount,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				protocolTypeListFieldPermissionLevel,
				carModelSetFieldPermissionLevel,
				isAutomaticScoringAllowedFieldPermissionLevel,
				scoringGroupBaseDataModificationPermissionLevel);
		return scoringGroupBaseDataOTO;
	}

	private Date resolveMinimalScoringGroupValidSince(Date aValidSince) {
		Date currentDateValidSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate());
		if (aValidSince == null || aValidSince.compareTo(currentDateValidSince) > 0) {
			return currentDateValidSince;
		}
		else {
			return aValidSince;
		}
	}

	private Date resolveMaximalScoringGroupValidSince() {
		return null;
	}

	private Date resolveMinimalScoringGroupValidUntil() {
		return BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());
	}

	private Date resolveMaximalScoringGroupValidUntil() {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_SCORING_GROUP_BASE_DATA, paramName = "aChangedScoringGroupBaseDataITO.scoringGroupId")
	@EntityLock(entityClass = BCcScoringGroupEO.class, idParamName = "aChangedScoringGroupBaseDataITO.scoringGroupId")
	public BCiScoringGroupModificationResultOTO modifyScoringGroupBaseData(
			BCiChangedScoringGroupBaseDataITO aChangedScoringGroupBaseDataITO,
			List<String> aSkippedValidationList) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(
				aChangedScoringGroupBaseDataITO.getScoringGroupId(),
				LockMode.PESSIMISTIC_WRITE);
		scoringGroupEO.setChangeTimestamp(aChangedScoringGroupBaseDataITO.getChangeTimestamp());

		return updateScoringGroupData(sessionUser, scoringGroupEO, aChangedScoringGroupBaseDataITO, aSkippedValidationList);
	}

	private BCiScoringGroupModificationResultOTO updateScoringGroupData(
			BCiSessionUser aSessionUser,
			BCcScoringGroupEO aScoringGroupEO,
			BCiScoringGroupITO aScoringGroupITO,
			List<String> aSkippedValidationList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Date normalizedValidSince = BCsCommonUtils.normalizeValidSince(aScoringGroupITO.getValidSince());
		Date normalizedValidUntil = BCsCommonUtils.normalizeValidUntil(aScoringGroupITO.getValidUntil());

		List<BCiScoringGroupProtocolTypeITO> protocolTypeList = aScoringGroupITO.getProtocolTypeList();
		List<BCcDataId> protocolTypeIdList = protocolTypeList.stream()
				.map(BCiScoringGroupProtocolTypeITO::getProtocolTypeId)
				.collect(Collectors.toList());

		BCcScoringGroupProtocolTypeValidationResult scoringGroupProtocolTypeValidationResult = validateScoringGroupProtocolTypeList(
				aSessionUser,
				aScoringGroupEO.getMarketMandantId(),
				aScoringGroupEO.getScoringGroupId(),
				normalizedValidSince,
				normalizedValidUntil,
				aScoringGroupITO.getCarModelSetId(),
				aScoringGroupITO.isAutomaticScoringAllowed(),
				aScoringGroupITO.getPromoCodeSelectionType(),
				protocolTypeIdList);

		List<BCcDataId> invalidProtocolTypeIdList = scoringGroupProtocolTypeValidationResult.getInvalidProtocolTypeIdList();
		if (invalidProtocolTypeIdList != null && !invalidProtocolTypeIdList.isEmpty()) {
			throw new IllegalArgumentException("There are some invalid protocol types!");
		}

		if (!BCsObjectUtils.objectsEqual(normalizedValidUntil, scoringGroupProtocolTypeValidationResult.getValidUntil())) {
			throw new IllegalStateException("Unexpected valid until!");
		}

		List<BCiSkippableMessageOTO> skippableMessageList = validateSkippableRules(
				scoringGroupProtocolTypeValidationResult,
				aSkippedValidationList);
		if (!skippableMessageList.isEmpty()) {
			return scoringGroupTOHelper.fillScoringGroupModificationResultOTO(
					new BCcgdScoringGroupModificationResultOTO(),
					false,
					aScoringGroupEO,
					skippableMessageList);
		}

		validateScoringGroupValidityPeriod(aSessionUser, aScoringGroupEO, normalizedValidSince, normalizedValidUntil);
		validateReleasedScoringGroupData(
				aScoringGroupEO,
				aScoringGroupEO.isAutomaticScoringAllowed(),
				normalizedValidSince,
				normalizedValidUntil,
				aScoringGroupEO.getState(),
				aScoringGroupITO.getSolicitationOrder(),
				protocolTypeIdList,
				true);

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aScoringGroupITO.getCarModelSetId(), LockMode.NONE);
		boolean changed = updateValue(
				aScoringGroupITO.getScoringGroupName(),
				aScoringGroupEO.getScoringGroupName(),
				aScoringGroupEO::setScoringGroupName,
				false);
		changed = validateAndUpdateValue(
				carModelSetEO,
				aScoringGroupEO.getCarModelSet(),
				!BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.CAR_MODEL_SET_ID_NULLABLE,
				() -> protocolSecurityResolver.resolveScoringGroupCarModelSetFieldPermissionLevel(
						aSessionUser,
						aScoringGroupEO.getScoringGroupId()),
				BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.CAR_MODEL_SET,
				aScoringGroupEO::setCarModelSet,
				changed);
		changed = updateValue(normalizedValidSince, aScoringGroupEO.getValidSince(), aScoringGroupEO::setValidSince, changed);
		changed = updateValue(normalizedValidUntil, aScoringGroupEO.getValidUntil(), aScoringGroupEO::setValidUntil, changed);
		changed = updateValue(
				aScoringGroupITO.getSolicitationOrder(),
				aScoringGroupEO.getSolicitationOrder(),
				aScoringGroupEO::setSolicitationOrder,
				changed);
		changed = validateAndUpdateValue(
				aScoringGroupITO.isAutomaticScoringAllowed(),
				aScoringGroupEO.isAutomaticScoringAllowed(),
				!BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_NULLABLE,
				() -> protocolSecurityResolver.resolveScoringGroupIsAutomaticScoringAllowedFieldPermissionLevel(
						aSessionUser,
						aScoringGroupEO.getScoringGroupId()),
				BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.AUTOMATIC_SCORING_ALLOWED,
				aScoringGroupEO::setAutomaticScoringAllowed,
				changed);
		changed = updateValue(
				aScoringGroupITO.isAutomaticProtocolApprovalForDefaultLevelAllowed(),
				aScoringGroupEO.isAutomaticProtocolApprovalForDefaultLevelAllowed(),
				aScoringGroupEO::setAutomaticProtocolApprovalForDefaultLevelAllowed,
				changed);
		changed = updateValue(
				aScoringGroupITO.getMinForcedManualSolicitationScoringPointThreshold(),
				aScoringGroupEO.getMinForcedManualSolicitationScoringPointThreshold(),
				aScoringGroupEO::setMinForcedManualSolicitationScoringPointThreshold,
				changed);
		changed = updateValue(
				scoringGroupProtocolTypeValidationResult.getPromoCodeSelectionType(),
				aScoringGroupEO.getPromoCodeSelectionType(),
				aScoringGroupEO::setPromoCodeSelectionType,
				changed);
		changed = updateValue(
				aScoringGroupITO.getDefaultProtocolValidityType(),
				aScoringGroupEO.getDefaultProtocolValidityType(),
				aScoringGroupEO::setDefaultProtocolValidityType,
				changed);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		if (aScoringGroupEO.getScoringGroupId() == null) {
			Integer year = BCsDateTimeUtils.createYearOfDate(
					modificationContext.getModificationDate(),
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			String scoringGroupCode = getBusinessCodeGeneratorProvider().generateScoringGroupCode(aScoringGroupEO.getMarketMandantId(), year);
			aScoringGroupEO.setScoringGroupCode(scoringGroupCode);

			aScoringGroupEO.setCreatedBy(modificationContext.getModificationUser());
			aScoringGroupEO.setCreatedAt(modificationContext.getModificationDate());
			aScoringGroupEO.setChangedBy(modificationContext.getModificationUser());
			aScoringGroupEO.setChangedAt(modificationContext.getModificationDate());

			protocolDAO.insertScoringGroup(aScoringGroupEO);
		}

		//scoring group protocol type update

		Map<BCcDataId, BCcScoringGroupProtocolTypeEO> scoringGroupProtocolTypeMap = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.collect(Collectors.toMap(
						scoringGroupProtocolTypeEO -> scoringGroupProtocolTypeEO.getProtocolType().getProtocolTypeId(),
						scoringGroupProtocolTypeEO -> scoringGroupProtocolTypeEO));

		Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> protocolBaseConditionMap = scoringGroupProtocolTypeValidationResult.getProtocolBaseConditionMap();

		int nextScoringLevel = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.mapToInt(BCcScoringGroupProtocolTypeEO::getScoringLevel).max()
				.orElse(0);
		nextScoringLevel++;

		BigDecimal nextPointsTo;
		boolean protocolTypesChanged = false;
		int counter = 0;
		BCnPermissionLevel scoringGroupProtocolTypeFieldPermissionLevel = protocolSecurityResolver.resolveScoringGroupProtocolTypeFieldPermissionLevel(
				aSessionUser,
				aScoringGroupEO.getScoringGroupId());
		for (BCiScoringGroupProtocolTypeITO scoringGroupProtocolTypeITO : protocolTypeList) {
			if (counter == 0) {
				if (!BCsCommonUtils.bigDecimalsEqual(BigDecimal.ZERO, scoringGroupProtocolTypeITO.getPointsFrom())) {
					throw new IllegalArgumentException("First scoring level must be defined for 0 points");
				}
			}
			counter++;
			if (protocolTypeList.size() > counter) {
				BCiScoringGroupProtocolTypeITO nextProtocolTypeITO = protocolTypeList.get(counter);
				nextPointsTo = BCsCommonUtils.sumBigDecimals(nextProtocolTypeITO.getPointsFrom(), new BigDecimal("0.01").negate());
			}
			else {
				nextPointsTo = new BigDecimal("9999.99");
			}

			if (scoringGroupProtocolTypeITO.getPointsFrom().compareTo(nextPointsTo) >= 0) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.FACADE_SCORINGGROUP_INVALIDSCORINGLEVELORDER),
						BCnMessageType.ERROR);
			}

			Set<BCcProtocolBaseConditionEO> protocolBaseConditionSet = protocolBaseConditionMap.get(scoringGroupProtocolTypeITO.getProtocolTypeId());
			BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = scoringGroupProtocolTypeMap.remove(scoringGroupProtocolTypeITO.getProtocolTypeId());
			if (scoringGroupProtocolTypeEO != null) {
				protocolTypesChanged = updateScoringGroupProtocolType(
						scoringGroupProtocolTypeEO,
						scoringGroupProtocolTypeITO,
						nextScoringLevel,
						nextPointsTo,
						protocolBaseConditionSet,
						scoringGroupProtocolTypeFieldPermissionLevel,
						protocolTypesChanged);
			}
			else {
				BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(scoringGroupProtocolTypeITO.getProtocolTypeId(), LockMode.NONE);

				scoringGroupProtocolTypeEO = new BCcScoringGroupProtocolTypeEO();
				scoringGroupProtocolTypeEO.setScoringGroup(aScoringGroupEO);
				scoringGroupProtocolTypeEO.setProtocolType(protocolTypeEO);

				protocolTypesChanged = updateScoringGroupProtocolType(
						scoringGroupProtocolTypeEO,
						scoringGroupProtocolTypeITO,
						nextScoringLevel,
						nextPointsTo,
						protocolBaseConditionSet,
						scoringGroupProtocolTypeFieldPermissionLevel,
						protocolTypesChanged);
			}
			nextScoringLevel++;
		}

		if (!scoringGroupProtocolTypeMap.isEmpty()) {
			protocolTypesChanged = true;
			if (!BCnPermissionLevel.ENABLED.equals(scoringGroupProtocolTypeFieldPermissionLevel)) {
				throw new BCxInvalidDataException("Scoring group protocol types cannot be updated!");
			}
			scoringGroupProtocolTypeMap.values().forEach(protocolDAO::deleteScoringGroupProtocolType);
		}

		protocolDAO.flush();

		AtomicInteger scoringLevelCounter = new AtomicInteger();
		aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.sorted(Comparator.comparing(BCcScoringGroupProtocolTypeEO::getPointsFrom))
				.forEach(e -> e.setScoringLevel(scoringLevelCounter.incrementAndGet()));

		if (changed || protocolTypesChanged) {
			aScoringGroupEO.setChangedBy(modificationContext.getModificationUser());
			aScoringGroupEO.setChangedAt(modificationContext.getModificationDate());

			protocolCoreService.generateScoringGroupHistory(aScoringGroupEO.getScoringGroupId());
		}

		return scoringGroupTOHelper.fillScoringGroupModificationResultOTO(
				new BCcgdScoringGroupModificationResultOTO(),
				true,
				aScoringGroupEO,
				null);
	}

	private List<BCiSkippableMessageOTO> validateSkippableRules(
			BCcScoringGroupProtocolTypeValidationResult aValidationResult,
			List<String> aSkippedValidationList) {

		List<BCiSkippableMessageOTO> skippableMessageList = new ArrayList<>();
		if (aValidationResult.isValidUntilManual() && !aValidationResult.getProtocolBaseConditionMap().isEmpty()) {
			String messageCode = "MVU";
			if (aSkippedValidationList == null || !aSkippedValidationList.contains(messageCode)) {
				skippableMessageList.add(scoringGroupTOHelper.fillSkippableMessageOTO(
						new BCcgdSkippableMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.FACADE_SCORINGGROUP_MSG_BASECONDITIONSVALIDITYWILLBEUPDATED),
						true,
						messageCode));
			}
		}
		return skippableMessageList;
	}

	private void validateScoringGroupValidityPeriod(
			BCiSessionUser aSessionUser,
			BCcScoringGroupEO aScoringGroupEO,
			Date aValidSince,
			Date aValidUntil) {

		if (aValidSince.after(aValidUntil)) {
			String validSinceValue = BCsCommonUtils.formatShortDate(
					aValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());
			String validSinceUntil = BCsCommonUtils.formatShortDate(
					aValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_SCORINGGROUP_SCORINGGROUPSTARTARTER,
							validSinceValue,
							validSinceUntil),
					BCnMessageType.ERROR);
		}

		validateScoringGroupValidSince(aSessionUser, aScoringGroupEO, aValidSince);
		validateScoringGroupValidUntil(aSessionUser, aScoringGroupEO, aValidUntil);

	}

	private boolean updateScoringGroupProtocolType(
			BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO,
			BCiScoringGroupProtocolTypeITO aScoringGroupProtocolTypeITO,
			Integer aScoringLevel,
			BigDecimal aPointsTo,
			Set<BCcProtocolBaseConditionEO> aProtocolBaseConditionSet,
			BCnPermissionLevel aScoringGroupProtocolTypeFieldPermissionLevel,
			boolean aChanged) {

		aScoringGroupProtocolTypeEO.setScoringLevel(aScoringLevel);

		BigDecimal normalizedPointsFrom = BCsCommonUtils.normalizeBigDecimal(
				aScoringGroupProtocolTypeITO.getPointsFrom(),
				BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_SCALE);
		boolean changed = updateValue(
				normalizedPointsFrom,
				aScoringGroupProtocolTypeEO.getPointsFrom(),
				aScoringGroupProtocolTypeEO::setPointsFrom,
				aChanged);

		BigDecimal normalizedPointsTo = BCsCommonUtils.normalizeBigDecimal(
				aPointsTo,
				BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_TO_SCALE);
		aScoringGroupProtocolTypeEO.setPointsTo(normalizedPointsTo);

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		if (aScoringGroupProtocolTypeEO.getScoringGroupProtocolTypeId() == null) {
			if (!BCnPermissionLevel.ENABLED.equals(aScoringGroupProtocolTypeFieldPermissionLevel)) {
				throw new BCxInvalidDataException("Scoring group protocol types cannot be created!");
			}
			protocolDAO.insertScoringGroupProtocolType(aScoringGroupProtocolTypeEO);
		}

		Map<BCcProtocolBaseConditionEO, BCcScoringGroupProtocolBaseConditionEO> protocolBaseConditionMap = aScoringGroupProtocolTypeEO.getScoringGroupProtocolBaseConditionCollection().stream()
				.collect(Collectors.toMap(BCcScoringGroupProtocolBaseConditionEO::getProtocolBaseCondition, e -> e));
		BCcProtocolBaseConditionEO lastProtocolBaseConditionEO = null;
		for (BCcProtocolBaseConditionEO protocolBaseConditionEO : aProtocolBaseConditionSet) {
			BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = protocolBaseConditionMap.remove(protocolBaseConditionEO);

			if (lastProtocolBaseConditionEO == null) {
				lastProtocolBaseConditionEO = protocolBaseConditionEO;
			}
			else if (protocolBaseConditionEO.getValidUntil().compareTo(lastProtocolBaseConditionEO.getValidUntil()) > 0) {
				lastProtocolBaseConditionEO = protocolBaseConditionEO;
			}

			if (scoringGroupProtocolBaseConditionEO == null) {
				scoringGroupProtocolBaseConditionEO = new BCcScoringGroupProtocolBaseConditionEO();
				scoringGroupProtocolBaseConditionEO.setScoringGroupProtocolType(aScoringGroupProtocolTypeEO);
				scoringGroupProtocolBaseConditionEO.setProtocolBaseCondition(protocolBaseConditionEO);
				protocolDAO.insertScoringGroupProtocolBaseCondition(scoringGroupProtocolBaseConditionEO);
			}
		}
		protocolBaseConditionMap.values().forEach(aScoringGroupProtocolBaseConditionEO -> {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = aScoringGroupProtocolBaseConditionEO.getProtocolBaseCondition();
			protocolDAO.deleteScoringGroupProtocolBaseCondition(aScoringGroupProtocolBaseConditionEO);

			boolean isProtocolBaseConditionReferenced = protocolDAO.resolveIsProtocolBaseConditionReferenced(protocolBaseConditionEO.getProtocolBaseConditionId());
			if (!isProtocolBaseConditionReferenced) {
				protocolCoreService.deleteProtocolBaseConditionPendingTransactions(protocolBaseConditionEO.getProtocolBaseConditionId());
				protocolDAO.deleteProtocolBaseCondition(protocolBaseConditionEO);
			}
		});

		/* normalize last protocol base condition end date */
		if (lastProtocolBaseConditionEO != null) {
			BCcScoringGroupEO scoringGroupEO = aScoringGroupProtocolTypeEO.getScoringGroup();
			int comparisonResult = lastProtocolBaseConditionEO.getValidUntil().compareTo(scoringGroupEO.getValidUntil());
			if (comparisonResult != 0) {
				if (comparisonResult < 0) {
					BCcProtocolTypeEO protocolTypeEO = lastProtocolBaseConditionEO.getProtocolType();
					List<BCcProtocolBaseConditionEO> protocolBaseConditionList = getDaoManager().getProtocolDAO().getProtocolBaseConditionList(
							null,
							protocolTypeEO.getProtocolTypeId(),
							null,
							null,
							BCcDateRange.of(null, scoringGroupEO.getValidUntil()),
							BCcDateRange.of(scoringGroupEO.getValidSince(), null),
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null);
					protocolBaseConditionList.remove(lastProtocolBaseConditionEO);

					boolean overlappingBaseConditionExists = protocolBaseConditionList.stream().map(BCcProtocolBaseConditionEO::getScoringGroupProtocolBaseCondition)
							.anyMatch(e -> e == null || !BCsObjectUtils.objectsEqual(e.getScoringGroupProtocolType().getScoringGroup(), scoringGroupEO));
					if (overlappingBaseConditionExists) {
						throw new BCxLocalizableException(
								BCsLocalizator.getText(
										BCrgPSAFSBundle.FACADE_SCORINGGROUP_BASECONDITIONCANNOTBEPROLONGED,
										protocolTypeEO.getProtocolTypeName()));
					}
				}
				lastProtocolBaseConditionEO.setValidUntil(scoringGroupEO.getValidUntil());
				protocolCoreService.generateProtocolBaseConditionHistory(lastProtocolBaseConditionEO.getProtocolBaseConditionId());
			}
		}

		return changed;
	}

	private void validateScoringGroupValidSince(
			BCiSessionUser aSessionUser,
			BCcScoringGroupEO aScoringGroupEO,
			Date aNewValidSince) {

		validateValue(
				aNewValidSince,
				aScoringGroupEO.getValidSince(),
				!BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.VALID_SINCE_NULLABLE,
				() -> protocolSecurityResolver.resolveScoringGroupValidSinceFieldPermissionLevel(aSessionUser, aScoringGroupEO.getScoringGroupId()),
				BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.VALID_SINCE);

		Date minimalValidSince = resolveMinimalScoringGroupValidSince(aScoringGroupEO.getValidSince());
		Date maximalValidSince = resolveMaximalScoringGroupValidSince();

		if (minimalValidSince != null && aNewValidSince.before(minimalValidSince)) {
			String minimalValidSinceValue = BCsCommonUtils.formatShortDate(
					minimalValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_SCORINGGROUP_SCORINGGROUPCANTSTARTBEFORE,
							minimalValidSinceValue),
					BCnMessageType.WARNING);
		}

		if (maximalValidSince != null && aNewValidSince.after(maximalValidSince)) {
			String maximalValidSinceValue = BCsCommonUtils.formatShortDate(
					maximalValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_SCORINGGROUP_SCORINGGROUPCANTSTARTAFTER,
							maximalValidSinceValue),
					BCnMessageType.WARNING);
		}
	}

	private void validateScoringGroupValidUntil(
			BCiSessionUser aSessionUser,
			BCcScoringGroupEO aScoringGroupEO,
			Date aNewValidUntil) {

		validateValue(
				aNewValidUntil,
				aScoringGroupEO.getValidUntil(),
				!BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.VALID_UNTIL_NULLABLE,
				() -> protocolSecurityResolver.resolveScoringGroupValidUntilFieldPermissionLevel(aSessionUser, aScoringGroupEO.getScoringGroupId()),
				BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.VALID_UNTIL);

		Date minimalValidUntil = resolveMinimalScoringGroupValidUntil();
		Date maximalValidUntil = resolveMaximalScoringGroupValidUntil();

		if (minimalValidUntil != null && aNewValidUntil.before(minimalValidUntil)) {
			String minimalValidUntilValue = BCsCommonUtils.formatShortDate(
					minimalValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.VALID_UNTIL,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_SCORINGGROUP_SCORINGGROUPCANTENDBEFORE,
							minimalValidUntilValue),
					BCnMessageType.WARNING);
		}

		if (maximalValidUntil != null && aNewValidUntil.after(maximalValidUntil)) {
			String maximalValidUntilValue = BCsCommonUtils.formatShortDate(
					maximalValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_BASE_DATA_OTO.VALID_UNTIL,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_SCORINGGROUP_SCORINGGROUPCANTENDAFTER,
							maximalValidUntilValue),
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiScoringGroupValidationResultOTO validateScoringGroupAttributes(BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId marketId = aScoringGroupValidationAttributesITO.getMarketId();
		BCcDataId mandantId = aScoringGroupValidationAttributesITO.getMandantId();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketId, mandantId);

		List<BCcDataId> protocolTypeIdList = aScoringGroupValidationAttributesITO.getScoringGroupProtocolTypeList().stream()
				.map(BCiScoringGroupProtocolTypeITO::getProtocolTypeId)
				.collect(Collectors.toList());

		BCcScoringGroupProtocolTypeValidationResult scoringGroupProtocolTypeValidationResult = validateScoringGroupProtocolTypeList(
				sessionUser,
				marketMandantEO.getMarketMandantId(),
				aScoringGroupValidationAttributesITO.getScoringGroupId(),
				aScoringGroupValidationAttributesITO.getValidSince(),
				aScoringGroupValidationAttributesITO.getValidUntil(),
				aScoringGroupValidationAttributesITO.getCarModelSetId(),
				aScoringGroupValidationAttributesITO.isAutomaticScoringAllowed(),
				aScoringGroupValidationAttributesITO.getPromoCodeSelectionType(),
				protocolTypeIdList);

		Map<BCcDataId, BigDecimal> scoringGroupProtocolTypePointsMap = aScoringGroupValidationAttributesITO.getScoringGroupProtocolTypeList().stream()
				.collect(Collectors.toMap(BCiScoringGroupProtocolTypeITO::getProtocolTypeId, BCiScoringGroupProtocolTypeITO::getPointsFrom));

		Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> protocolBaseConditionMap = scoringGroupProtocolTypeValidationResult.getProtocolBaseConditionMap();
		AtomicInteger scoringLevel = new AtomicInteger(0);
		List<BCiScoringGroupProtocolTypeItemOTO> protocolTypeList = protocolBaseConditionMap.isEmpty()
				? Collections.emptyList()
				: protocolBaseConditionMap.entrySet().stream()
						.sorted(Comparator.comparing(entry -> scoringGroupProtocolTypePointsMap.get(entry.getKey())))
						.map(entry -> {
							scoringLevel.set(scoringLevel.get() + 1);

							Set<BCcProtocolBaseConditionEO> protocolBaseConditionSet = entry.getValue();
							List<BCcPromoCodeEO> promoCodeList = resolveEffectivePromoCodeList(
									protocolBaseConditionSet,
									scoringGroupProtocolTypeValidationResult.getValidSince(),
									scoringGroupProtocolTypeValidationResult.getValidUntil());

							BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionSet.stream()
									.findAny()
									.map(BCcProtocolBaseConditionEO::getProtocolType)
									.orElseGet(() -> protocolDAO.getProtocolType(entry.getKey(), LockMode.NONE));

							return scoringGroupTOHelper.fillScoringGroupProtocolTypeItemOTO(
									new BCcgdScoringGroupProtocolTypeItemOTO(),
									protocolTypeEO,
									promoCodeList,
									scoringGroupProtocolTypePointsMap.get(entry.getKey()),
									scoringLevel.get());
						})
						.collect(Collectors.toList());

		BCiMessageOTO messageOTO = null;
		if (!scoringGroupProtocolTypeValidationResult.getInvalidProtocolTypeIdList().isEmpty()) {
			messageOTO = scoringGroupTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.INFO,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_SCORINGGROUP_PROTOCOLTYPESDELETED,
							scoringGroupProtocolTypeValidationResult.getInvalidProtocolTypeIdList().size()));
		}

		List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> promoCodeSelectionTypeList = resolveScoringGroupPromoCodeSelectionTypeList(
				aScoringGroupValidationAttributesITO.isAutomaticScoringAllowed(),
				scoringGroupProtocolTypeValidationResult.getPromoCodeSelectionType());

		BCnPermissionLevel validUntilFieldPermissionLevel = resolveEffectiveValidUntilFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupValidUntilFieldPermissionLevel(
						sessionUser,
						aScoringGroupValidationAttributesITO.getScoringGroupId()),
				protocolTypeList.size(),
				scoringGroupProtocolTypeValidationResult.isProtocolTypeChanged());
		BCnPermissionLevel protocolTypeFieldPermissionLevel = resolveEffectiveProtocolTypeFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupProtocolTypeFieldPermissionLevel(
						sessionUser,
						aScoringGroupValidationAttributesITO.getScoringGroupId()),
				scoringGroupProtocolTypeValidationResult.isValidUntilManual());

		return scoringGroupTOHelper.fillScoringGroupValidationResultOTO(
				new BCcgdScoringGroupValidationResultOTO(),
				messageOTO,
				scoringGroupProtocolTypeValidationResult.getMinimalValidSince(),
				scoringGroupProtocolTypeValidationResult.getMaximalValidSince(),
				scoringGroupProtocolTypeValidationResult.getMinimalValidUntil(),
				scoringGroupProtocolTypeValidationResult.getMaximalValidUntil(),
				scoringGroupProtocolTypeValidationResult.getMaximalProtocolTypeCount(),
				promoCodeSelectionTypeList,
				protocolTypeList,
				validUntilFieldPermissionLevel,
				protocolTypeFieldPermissionLevel);
	}

	private boolean resolveIsValidUntilManual(BCcScoringGroupEO aScoringGroupEO, Date aValidUntil, List<BCcDataId> aProtocolTypeIdList) {
		if (aScoringGroupEO == null || aValidUntil == null) {
			return false;
		}

		Date validUntil = normalizeValidUntil(aValidUntil);
		if (BCsObjectUtils.objectsEqual(validUntil, aScoringGroupEO.getValidUntil())) {
			return false;
		}

		Set<BCcDataId> protocolTypeIdSet = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.map(e -> e.getProtocolType().getProtocolTypeId())
				.collect(Collectors.toSet());

		for (BCcDataId protocolTypeId : aProtocolTypeIdList) {
			if (!protocolTypeIdSet.remove(protocolTypeId)) {
				return false;
			}
		}

		if (!protocolTypeIdSet.isEmpty()) {
			return false;
		}

		return true;
	}

	private BCnPermissionLevel resolveEffectiveProtocolTypeFieldPermissionLevel(
			BCnPermissionLevel aFieldPermission,
			boolean aIsValidUntilManual) {

		if (!BCnPermissionLevel.ENABLED.equals(aFieldPermission)) {
			return aFieldPermission;
		}
		return aIsValidUntilManual ? BCnPermissionLevel.DISABLED : aFieldPermission;
	}

	private BCnPermissionLevel resolveEffectiveValidUntilFieldPermissionLevel(
			BCnPermissionLevel aFieldPermission,
			int aProtocolTypeCount,
			boolean aIsProtocolTypeChanged) {

		if (!BCnPermissionLevel.ENABLED.equals(aFieldPermission)) {
			return aFieldPermission;
		}
		return aIsProtocolTypeChanged || aProtocolTypeCount < 1 ? BCnPermissionLevel.DISABLED : aFieldPermission;
	}

	private BCcScoringGroupProtocolTypeValidationResult validateScoringGroupProtocolTypeList(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aScoringGroupId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aCarModelSetId,
			boolean aIsAutomaticScoringAllowed,
			BCnScoringGroupPromoCodeSelectionType aPromoCodeSelectionType,
			List<BCcDataId> aProtocolTypeIdList) {

		BCnScoringGroupPromoCodeSelectionType promoCodeSelectionType = aPromoCodeSelectionType;
		if (aIsAutomaticScoringAllowed && !BCnScoringGroupPromoCodeSelectionType.AUTOMATIC.equals(promoCodeSelectionType)) {
			promoCodeSelectionType = BCnScoringGroupPromoCodeSelectionType.AUTOMATIC;
		}

		Integer maximalProtocolTypeCount = resolveMaximalProtocolTypeCount(aIsAutomaticScoringAllowed);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO;
		Map<BCcDataId, Collection<BCcScoringGroupProtocolBaseConditionEO>> existingProtocolBaseConditionMap;
		if (aScoringGroupId != null) {
			scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);
			existingProtocolBaseConditionMap = scoringGroupEO.getScoringGroupProtocolTypeCollection().stream().collect(
					Collectors.toMap(
							e -> e.getProtocolType().getProtocolTypeId(),
							BCcScoringGroupProtocolTypeEO::getScoringGroupProtocolBaseConditionCollection));
		}
		else {
			scoringGroupEO = null;
			existingProtocolBaseConditionMap = new HashMap<>();
		}

		boolean isValidUntilManual = resolveIsValidUntilManual(scoringGroupEO, aValidUntil, aProtocolTypeIdList);
		if (aProtocolTypeIdList == null || aProtocolTypeIdList.isEmpty()) {
			return new BCcScoringGroupProtocolTypeValidationResult(
					aValidSince,
					aValidUntil,
					resolveMinimalScoringGroupValidSince(aValidSince),
					resolveMaximalScoringGroupValidSince(),
					resolveMinimalScoringGroupValidUntil(),
					resolveMaximalScoringGroupValidUntil(),
					maximalProtocolTypeCount,
					aCarModelSetId,
					null,
					promoCodeSelectionType,
					Collections.emptyMap(),
					Collections.emptyList(),
					isValidUntilManual,
					!existingProtocolBaseConditionMap.isEmpty());
		}

		BCnPermissionLevel scoringGroupProtocolTypeFieldPermissionLevel = resolveEffectiveProtocolTypeFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupProtocolTypeFieldPermissionLevel(
						aSessionUser,
						aScoringGroupId),
				isValidUntilManual);

		Date resultValidSince = aValidSince;
		Date resultValidUntil = isValidUntilManual ? aValidUntil : null;
		BCcDataId carModelSetId = aCarModelSetId;

		int count = 0;
		BCcDateRange protocolBaseConditionDateRange = null;
		Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> protocolBaseConditionMap = new HashMap<>();
		List<BCcDataId> invalidProtocolTypeList = new ArrayList<>();
		boolean protocolTypeChanged = false;
		for (BCcDataId protocolTypeId : aProtocolTypeIdList) {
			count++;
			if (maximalProtocolTypeCount != null && count > maximalProtocolTypeCount) {
				invalidProtocolTypeList.add(protocolTypeId);
				continue;
			}

			Collection<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionCollection = existingProtocolBaseConditionMap.remove(
					protocolTypeId);
			if (scoringGroupProtocolBaseConditionCollection == null) {
				protocolTypeChanged = true;
			}

			if (BCnPermissionLevel.ENABLED.equals(scoringGroupProtocolTypeFieldPermissionLevel)) {
				List<BCcProtocolBaseConditionEO> protocolBaseConditionList = resolveProtocolBaseConditionListForScoringGroup(
						aMarketMandantId,
						protocolTypeId,
						carModelSetId,
						//ScoringGroup period should be inside the protocolBaseCondition period
						resultValidSince,
						resultValidUntil,
						null,
						null,
						resultValidSince == null && resultValidUntil == null ? true : null,
						null);

				boolean isProtocolTypeValid = false;
				if (!protocolBaseConditionList.isEmpty()) {
					isProtocolTypeValid = true;
					protocolBaseConditionList.sort(Comparator.comparing(BCcProtocolBaseConditionEO::getValidSince));

					Date protocolTypeValidSince = null;
					Date protocolTypeValidUntil = null;
					Date nextExpectedStartDate = null;
					for (BCcProtocolBaseConditionEO protocolBaseConditionEO : protocolBaseConditionList) {
						if (carModelSetId == null) {
							carModelSetId = protocolBaseConditionEO.getCarModelSet().getCarModelSetId();
						}
						if (nextExpectedStartDate != null && nextExpectedStartDate.compareTo(protocolBaseConditionEO.getValidSince()) != 0) {
							isProtocolTypeValid = false;
							break;
						}
						if (protocolTypeValidSince == null) {
							protocolTypeValidSince = protocolBaseConditionEO.getValidSince();
						}
						protocolTypeValidUntil = protocolBaseConditionEO.getValidUntil();
						nextExpectedStartDate = normalizeValidSince(protocolTypeValidUntil, 1);

						BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = protocolBaseConditionEO.getScoringGroupProtocolBaseCondition();
						if (scoringGroupProtocolBaseConditionEO != null) {
							if (!BCsObjectUtils.objectsEqual(
									scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroup(),
									scoringGroupEO)) {
								isProtocolTypeValid = false;
								break;
							}
						}
					}

					if (isProtocolTypeValid) {
						if (protocolBaseConditionDateRange == null) {
							protocolBaseConditionDateRange = BCcDateRange.of(protocolTypeValidSince, protocolTypeValidUntil);
						}

						//All protocolBaseConditions should have the same period
						if (protocolBaseConditionDateRange.getStartDate().compareTo(protocolTypeValidSince) != 0
								|| protocolBaseConditionDateRange.getEndDate().compareTo(protocolTypeValidUntil) != 0) {
							isProtocolTypeValid = false;
						}
					}
				}
				if (isProtocolTypeValid) {
					protocolBaseConditionMap.put(protocolTypeId, new HashSet<>(protocolBaseConditionList));
				}
				else {
					/* If necessary this list could contain messages why each type is invalid... */
					invalidProtocolTypeList.add(protocolTypeId);
				}
			}
			else {
				if (scoringGroupProtocolBaseConditionCollection == null || scoringGroupProtocolBaseConditionCollection.isEmpty()) {
					invalidProtocolTypeList.add(protocolTypeId);
					continue;
				}

				Date filterValidSince = resultValidSince;
				Date filterValidUntil = resultValidUntil;

				List<BCcProtocolBaseConditionEO> protocolBaseConditionList = scoringGroupProtocolBaseConditionCollection.stream()
						.map(BCcScoringGroupProtocolBaseConditionEO::getProtocolBaseCondition)
						.filter(e -> filterValidSince == null || filterValidSince.compareTo(e.getValidUntil()) <= 0)
						.filter(e -> filterValidUntil == null || filterValidUntil.compareTo(e.getValidSince()) >= 0)
						.sorted(Comparator.comparing(BCcProtocolBaseConditionEO::getValidSince))
						.collect(Collectors.toList());

				if (protocolBaseConditionList.isEmpty()) {
					invalidProtocolTypeList.add(protocolTypeId);
					continue;
				}

				BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolBaseConditionList.get(0);
				if (carModelSetId == null) {
					carModelSetId = protocolBaseConditionEO.getCarModelSet().getCarModelSetId();
				}
				if (protocolBaseConditionDateRange == null) {
					BCcProtocolBaseConditionEO lastProtocolBaseConditionEO = protocolBaseConditionList.get(protocolBaseConditionList.size() - 1);
					protocolBaseConditionDateRange = BCcDateRange.of(
							protocolBaseConditionEO.getValidSince(),
							lastProtocolBaseConditionEO.getValidUntil());
				}

				protocolBaseConditionMap.put(protocolTypeId, new HashSet<>(protocolBaseConditionList));
			}
		}
		if (protocolBaseConditionDateRange != null) {
			if (resultValidSince == null) {
				Date minimalScoringGroupValidSince = resolveMinimalScoringGroupValidSince(null);
				if (protocolBaseConditionDateRange.getStartDate().compareTo(minimalScoringGroupValidSince) < 0) {
					resultValidSince = minimalScoringGroupValidSince;
				}
				else {
					resultValidSince = protocolBaseConditionDateRange.getStartDate();
				}
			}

			if (resultValidUntil == null) {
				resultValidUntil = protocolBaseConditionDateRange.getEndDate();
			}
		}

		protocolTypeChanged = protocolTypeChanged || !existingProtocolBaseConditionMap.isEmpty();

		return new BCcScoringGroupProtocolTypeValidationResult(
				resultValidSince,
				resultValidUntil,
				resolveMinimalScoringGroupValidSince(resultValidSince),
				resolveMaximalScoringGroupValidSince(),
				resolveMinimalScoringGroupValidUntil(),
				resolveMaximalScoringGroupValidUntil(),
				maximalProtocolTypeCount,
				carModelSetId,
				protocolBaseConditionDateRange,
				promoCodeSelectionType,
				protocolBaseConditionMap,
				invalidProtocolTypeList,
				isValidUntilManual,
				protocolTypeChanged);
	}

	private Integer resolveMaximalProtocolTypeCount(boolean aIsAutomaticScoringAllowed) {
		if (!aIsAutomaticScoringAllowed) {
			return 1;
		}
		return null;
	}

	private List<BCcProtocolBaseConditionEO> resolveProtocolBaseConditionListForScoringGroup(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCcDataId aCarModelSetId,
			Date aMaxValidSince, //most of the time => scoringGroupValidSince
			Date aMinValidUntil, //most of the time => scoringGroupValidUntil
			BCcDataId aScoringGroupId,
			Boolean aAssignedToScoringGroup,
			Boolean aIsLastProtocolBaseCondition,
			List<BCcDataId> aExcludedProtocolTypeIdCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Date validUntil = aMinValidUntil == null ? resolveMinimalScoringGroupValidSince(null) : aMinValidUntil;

		return protocolDAO.getProtocolBaseConditionList(
				aMarketMandantId,
				aProtocolTypeId,
				BCnProtocolLevel.LOCAL,
				BCnProtocolSalesType.INDIRECT,
				BCcDateRange.of(null, aMaxValidSince),
				BCcDateRange.of(BCsCommonUtils.resolveMaxValue(validUntil, aMaxValidSince), null),
				aCarModelSetId,
				null,
				null,
				aAssignedToScoringGroup,
				aScoringGroupId,
				aIsLastProtocolBaseCondition,
				BCnProtocolBaseConditionState.getReleasedStateSet(),
				aExcludedProtocolTypeIdCollection);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<BCiAvailableProtocolTypeItemOTO> getAvailableProtocolTypeList(BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId marketId = aScoringGroupValidationAttributesITO.getMarketId();
		BCcDataId mandantId = aScoringGroupValidationAttributesITO.getMandantId();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketId, mandantId);
		BCcDataId marketMandantId = marketMandantEO.getMarketMandantId();

		List<BCcDataId> protocolTypeIdList = aScoringGroupValidationAttributesITO.getScoringGroupProtocolTypeList().stream()
				.map(BCiScoringGroupProtocolTypeITO::getProtocolTypeId)
				.collect(Collectors.toList());

		BCcScoringGroupProtocolTypeValidationResult scoringGroupProtocolTypeValidationResult = validateScoringGroupProtocolTypeList(
				sessionUser,
				marketMandantId,
				aScoringGroupValidationAttributesITO.getScoringGroupId(),
				aScoringGroupValidationAttributesITO.getValidSince(),
				aScoringGroupValidationAttributesITO.getValidUntil(),
				aScoringGroupValidationAttributesITO.getCarModelSetId(),
				aScoringGroupValidationAttributesITO.isAutomaticScoringAllowed(),
				aScoringGroupValidationAttributesITO.getPromoCodeSelectionType(),
				protocolTypeIdList);

		Date validSince = scoringGroupProtocolTypeValidationResult.getValidSince();
		BCcDataId carModelSetId = scoringGroupProtocolTypeValidationResult.getCarModelSetId();

		List<BCcDataId> excludedProtocolTypeIdCollection = aScoringGroupValidationAttributesITO.getScoringGroupProtocolTypeList() == null ? null
				: aScoringGroupValidationAttributesITO.getScoringGroupProtocolTypeList().stream()
						.map(BCiScoringGroupProtocolTypeITO::getProtocolTypeId)
						.collect(Collectors.toList());

		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = resolveProtocolBaseConditionListForScoringGroup(
				marketMandantId,
				null,
				carModelSetId,
				validSince,
				validSince,
				null,
				false,
				true,
				excludedProtocolTypeIdCollection);

		Stream<BCcProtocolBaseConditionEO> protocolBaseConditionStream = protocolBaseConditionList.stream();
		if (aScoringGroupValidationAttributesITO.getScoringGroupId() != null) {
			List<BCcProtocolBaseConditionEO> currentProtocolBaseConditionList = resolveProtocolBaseConditionListForScoringGroup(
					marketMandantId,
					null,
					carModelSetId,
					null,
					validSince,
					aScoringGroupValidationAttributesITO.getScoringGroupId(),
					null,
					true,
					excludedProtocolTypeIdCollection);
			protocolBaseConditionStream = Stream.concat(protocolBaseConditionStream, currentProtocolBaseConditionList.stream()).distinct();
		}

		List<BCiAvailableProtocolTypeItemOTO> availableProtocolTypeItemList = protocolBaseConditionStream
				.map(aProtocolBaseConditionEO -> scoringGroupTOHelper.fillAvailableProtocolTypeItemOTO(
						new BCcgdAvailableProtocolTypeItemOTO(),
						aProtocolBaseConditionEO))
				.collect(Collectors.toList());
		return availableProtocolTypeItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiScoringGroupProtocolTypeModificationResultOTO addScoringGroupProtocolTypes(
			BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO,
			List<BCcDataId> aProtocolBaseConditionIdList) {

		if (aProtocolBaseConditionIdList == null || aProtocolBaseConditionIdList.isEmpty()) {
			throw new IllegalStateException("At least one protocolBasecondition is required!");
		}

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(
				aScoringGroupValidationAttributesITO.getMarketId(),
				aScoringGroupValidationAttributesITO.getMandantId());

		List<BCiScoringGroupProtocolTypeITO> scoringGroupProtocolTypeITOList = aScoringGroupValidationAttributesITO.getScoringGroupProtocolTypeList();
		Stream<BCcDataId> oldProtocolTypeIdStream = scoringGroupProtocolTypeITOList.stream()
				.map(BCiScoringGroupProtocolTypeITO::getProtocolTypeId);

		Stream<BCcDataId> newProtocolTypeIdStream = aProtocolBaseConditionIdList.stream()
				.map(protocolBaseConditionId -> protocolDAO.getProtocolBaseCondition(protocolBaseConditionId, LockMode.NONE))
				.map(BCcProtocolBaseConditionEO::getProtocolType)
				.map(BCcProtocolTypeEO::getProtocolTypeId);

		List<BCcDataId> protocolTypeWithDuplicatesList = Stream.concat(
				oldProtocolTypeIdStream,
				newProtocolTypeIdStream).collect(Collectors.toList());
		List<BCcDataId> protocolTypeIdList = protocolTypeWithDuplicatesList.stream().distinct().collect(Collectors.toList());
		BCcScoringGroupProtocolTypeValidationResult scoringGroupProtocolTypeValidationResult = validateScoringGroupProtocolTypeList(
				sessionUser,
				marketMandantEO.getMarketMandantId(),
				aScoringGroupValidationAttributesITO.getScoringGroupId(),
				aScoringGroupValidationAttributesITO.getValidSince(),
				aScoringGroupValidationAttributesITO.getValidUntil(),
				aScoringGroupValidationAttributesITO.getCarModelSetId(),
				aScoringGroupValidationAttributesITO.isAutomaticScoringAllowed(),
				aScoringGroupValidationAttributesITO.getPromoCodeSelectionType(),
				protocolTypeIdList);

		List<BCcDataId> invalidProtocolTypeIdList = scoringGroupProtocolTypeValidationResult.getInvalidProtocolTypeIdList();
		if (!invalidProtocolTypeIdList.isEmpty()) {
			for (BCiScoringGroupProtocolTypeITO scoringGroupProtocolTypeITO : scoringGroupProtocolTypeITOList) {
				//current protocol types are not consistent
				if (invalidProtocolTypeIdList.contains(scoringGroupProtocolTypeITO.getProtocolTypeId())) {
					throw new IllegalStateException("Some current protocol types are not compatible with current settings!");
				}
			}

			//selected protocol types are not consistent
			BCiMessageOTO messageOTO = scoringGroupTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.ERROR,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_SCORINGGROUP_NOTCOMPATIBLEPROTOCOLTYPE));
			return resolveUnsuccessfulAddScoringGroupProtocolTypeResult(
					sessionUser,
					aScoringGroupValidationAttributesITO,
					scoringGroupProtocolTypeValidationResult,
					messageOTO);
		}

		// check duplicates
		if (protocolTypeWithDuplicatesList.size() != protocolTypeIdList.size()) {
			throw new IllegalStateException("There are some duplicates in selected protocol types!");
		}

		List<BCcProtocolBaseConditionEO> newProtocolBaseConditionList = aProtocolBaseConditionIdList.stream()
				.map(protocolBaseConditionId -> protocolDAO.getProtocolBaseCondition(protocolBaseConditionId, LockMode.NONE))
				.collect(Collectors.toList());

		// check that selected protocol base condition is valid
		Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> protocolBaseConditionMap = scoringGroupProtocolTypeValidationResult.getProtocolBaseConditionMap();
		for (BCcProtocolBaseConditionEO protocolBaseConditionEO : newProtocolBaseConditionList) {
			Set<BCcProtocolBaseConditionEO> protocolBaseConditionSet = protocolBaseConditionMap.get(protocolBaseConditionEO.getProtocolType().getProtocolTypeId());
			if (!protocolBaseConditionSet.contains(protocolBaseConditionEO)) {
				throw new IllegalStateException("Selected protocol base condition is not the last for the protocol type!");
			}
		}

		//OTO creation from existing protocolTypes
		List<BCiScoringGroupProtocolTypeItemOTO> scoringGroupProtocolTypeItemList = resolveScoringGroupProtocolTypeList(
				aScoringGroupValidationAttributesITO,
				scoringGroupProtocolTypeValidationResult.getValidSince(),
				scoringGroupProtocolTypeValidationResult.getValidUntil(),
				protocolBaseConditionMap);

		int maxScoringLevel = scoringGroupProtocolTypeItemList.stream()
				.map(BCiScoringGroupProtocolTypeItemOTO::getScoringLevel)
				.max(Integer::compareTo)
				.orElse(0);

		BigDecimal maxPointsTo = scoringGroupProtocolTypeItemList.stream()
				.map(BCiScoringGroupProtocolTypeItemOTO::getPointsFrom)
				.max(BigDecimal::compareTo)
				.orElse(new BigDecimal(-1));

		//OTO creation from new protocolTypes
		AtomicInteger nextScoringLevel = new AtomicInteger(maxScoringLevel);
		AtomicReference<BigDecimal> nextPointsFrom = new AtomicReference<>(maxPointsTo);
		List<BCiScoringGroupProtocolTypeItemOTO> protocolTypeList = newProtocolBaseConditionList.stream()
				.map(protocolBaseConditionEO -> {
					nextScoringLevel.set(nextScoringLevel.get() + 1);
					nextPointsFrom.set(BCsCommonUtils.sumBigDecimals(nextPointsFrom.get(), BigDecimal.ONE));

					List<BCcPromoCodeEO> promoCodeList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
							.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode).collect(Collectors.toList());

					return scoringGroupTOHelper.fillScoringGroupProtocolTypeItemOTO(
							new BCcgdScoringGroupProtocolTypeItemOTO(),
							protocolBaseConditionEO.getProtocolType(),
							promoCodeList,
							nextPointsFrom.get(),
							nextScoringLevel.get());
				})
				.collect(Collectors.toList());

		//all old and new protocolTypes together
		scoringGroupProtocolTypeItemList.addAll(protocolTypeList);

		List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> promoCodeSelectionTypeList = resolveScoringGroupPromoCodeSelectionTypeList(
				aScoringGroupValidationAttributesITO.isAutomaticScoringAllowed(),
				scoringGroupProtocolTypeValidationResult.getPromoCodeSelectionType());

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(scoringGroupProtocolTypeValidationResult.carModelSetId, LockMode.NONE);

		BCnPermissionLevel validUntilFieldPermissionLevel = resolveEffectiveValidUntilFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupValidUntilFieldPermissionLevel(
						sessionUser,
						aScoringGroupValidationAttributesITO.getScoringGroupId()),
				scoringGroupProtocolTypeItemList.size(),
				scoringGroupProtocolTypeValidationResult.isProtocolTypeChanged());
		BCnPermissionLevel protocolTypeFieldPermissionLevel = resolveEffectiveProtocolTypeFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupProtocolTypeFieldPermissionLevel(
						sessionUser,
						aScoringGroupValidationAttributesITO.getScoringGroupId()),
				scoringGroupProtocolTypeValidationResult.isValidUntilManual());

		return scoringGroupTOHelper.fillScoringGroupProtocolTypeModificationResultOTO(
				new BCcgdScoringGroupProtocolTypeModificationResultOTO(),
				carModelSetEO,
				scoringGroupProtocolTypeValidationResult.getValidSince(),
				scoringGroupProtocolTypeValidationResult.getValidUntil(),
				true,
				null,
				scoringGroupProtocolTypeValidationResult.getMinimalValidSince(),
				scoringGroupProtocolTypeValidationResult.getMaximalValidSince(),
				scoringGroupProtocolTypeValidationResult.getMinimalValidUntil(),
				scoringGroupProtocolTypeValidationResult.getMaximalValidUntil(),
				scoringGroupProtocolTypeValidationResult.getMaximalProtocolTypeCount(),
				promoCodeSelectionTypeList,
				scoringGroupProtocolTypeItemList,
				validUntilFieldPermissionLevel,
				protocolTypeFieldPermissionLevel);
	}

	private List<BCiScoringGroupProtocolTypeItemOTO> resolveScoringGroupProtocolTypeList(
			BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO,
			Date aValidSince,
			Date aValidUntil,
			Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> aProtocolBaseConditionMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		AtomicInteger scoringLevel = new AtomicInteger(0);
		List<BCiScoringGroupProtocolTypeItemOTO> scoringGroupProtocolTypeItemList = aScoringGroupValidationAttributesITO.getScoringGroupProtocolTypeList().stream()
				.sorted(Comparator.comparing(BCiScoringGroupProtocolTypeITO::getPointsFrom))
				.map(scoringGroupProtocolTypeITO -> {
					Set<BCcProtocolBaseConditionEO> protocolBaseConditionSet = aProtocolBaseConditionMap.get(scoringGroupProtocolTypeITO.getProtocolTypeId());
					List<BCcPromoCodeEO> promoCodeList = resolveEffectivePromoCodeList(protocolBaseConditionSet, aValidSince, aValidUntil);

					BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(scoringGroupProtocolTypeITO.getProtocolTypeId(), LockMode.NONE);
					scoringLevel.set(scoringLevel.get() + 1);
					return scoringGroupTOHelper.fillScoringGroupProtocolTypeItemOTO(
							new BCcgdScoringGroupProtocolTypeItemOTO(),
							protocolTypeEO,
							promoCodeList,
							scoringGroupProtocolTypeITO.getPointsFrom(),
							scoringLevel.get());
				}).collect(Collectors.toList());

		return scoringGroupProtocolTypeItemList;
	}

	private List<BCcPromoCodeEO> resolveEffectivePromoCodeList(
			Set<BCcProtocolBaseConditionEO> aProtocolBaseConditionSet,
			Date aValidSince,
			Date aValidUntil) {

		Date referenceDate = resolvePromoCodeReferenceDate(aValidSince, aValidUntil);
		BCcDateRange dateRange = BCcDateRange.of(aValidSince, aValidUntil);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolBaseConditionSet.stream().filter(e -> BCsCommonUtils.resolveIsInDateRange(
				dateRange,
				referenceDate)).findFirst().orElse(null);

		if (protocolBaseConditionEO == null) {
			return List.of();
		}
		List<BCcPromoCodeEO> promoCodeList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream().map(
				BCcProtocolBaseConditionPromoCodeEO::getPromoCode).collect(Collectors.toList());

		return promoCodeList;
	}

	private List<BCcPromoCodeEO> resolveEffectivePromoCodeList(BCcProtocolTypeEO aProtocolTypeEO, Date aValidSince, Date aValidUntil) {

		Date referenceDate = resolvePromoCodeReferenceDate(aValidSince, aValidUntil);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				aProtocolTypeEO.getProtocolTypeId(),
				referenceDate);
		if (protocolBaseConditionEO == null) {
			return List.of();
		}
		List<BCcPromoCodeEO> promoCodeList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream().map(
				BCcProtocolBaseConditionPromoCodeEO::getPromoCode).collect(Collectors.toList());

		return promoCodeList;
	}

	private Date resolvePromoCodeReferenceDate(Date aValidSince, Date aValidUntil) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date referenceDate;
		if (aValidSince != null && aValidSince.after(currentDate)) {
			referenceDate = aValidSince;
		}
		else if (aValidUntil != null && aValidUntil.before(currentDate)) {
			referenceDate = aValidUntil;
		}
		else {
			referenceDate = currentDate;
		}
		return referenceDate;
	}

	private BCiScoringGroupProtocolTypeModificationResultOTO resolveUnsuccessfulAddScoringGroupProtocolTypeResult(
			BCiSessionUser aSessionUser,
			BCiScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO,
			BCcScoringGroupProtocolTypeValidationResult aScoringGroupProtocolTypeValidationResult,
			BCiMessageOTO aMessageOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcDataId carModelSetId = aScoringGroupValidationAttributesITO.getCarModelSetId();
		BCcCarModelSetEO carModelSetEO = carModelSetId != null ? carModelDAO.getCarModelSet(carModelSetId, LockMode.NONE) : null;

		List<BCiScoringGroupProtocolTypeItemOTO> scoringGroupProtocolTypeItemList = resolveScoringGroupProtocolTypeList(
				aScoringGroupValidationAttributesITO,
				aScoringGroupProtocolTypeValidationResult.getValidSince(),
				aScoringGroupProtocolTypeValidationResult.getValidUntil(),
				aScoringGroupProtocolTypeValidationResult.getProtocolBaseConditionMap());

		List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> promoCodeSelectionTypeList = resolveScoringGroupPromoCodeSelectionTypeList(
				aScoringGroupValidationAttributesITO.isAutomaticScoringAllowed(),
				aScoringGroupProtocolTypeValidationResult.getPromoCodeSelectionType());

		BCnPermissionLevel validUntilFieldPermissionLevel = resolveEffectiveValidUntilFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupValidUntilFieldPermissionLevel(
						aSessionUser,
						aScoringGroupValidationAttributesITO.getScoringGroupId()),
				scoringGroupProtocolTypeItemList.size(),
				aScoringGroupProtocolTypeValidationResult.isProtocolTypeChanged());
		BCnPermissionLevel protocolTypeFieldPermissionLevel = resolveEffectiveProtocolTypeFieldPermissionLevel(
				protocolSecurityResolver.resolveScoringGroupProtocolTypeFieldPermissionLevel(
						aSessionUser,
						aScoringGroupValidationAttributesITO.getScoringGroupId()),
				aScoringGroupProtocolTypeValidationResult.isValidUntilManual());

		return scoringGroupTOHelper.fillScoringGroupProtocolTypeModificationResultOTO(
				new BCcgdScoringGroupProtocolTypeModificationResultOTO(),
				carModelSetEO,
				aScoringGroupValidationAttributesITO.getValidSince(),
				aScoringGroupValidationAttributesITO.getValidUntil(),
				false,
				aMessageOTO,
				aScoringGroupProtocolTypeValidationResult.getMinimalValidSince(),
				aScoringGroupProtocolTypeValidationResult.getMaximalValidSince(),
				aScoringGroupProtocolTypeValidationResult.getMinimalValidUntil(),
				aScoringGroupProtocolTypeValidationResult.getMaximalValidUntil(),
				aScoringGroupProtocolTypeValidationResult.getMaximalProtocolTypeCount(),
				promoCodeSelectionTypeList,
				scoringGroupProtocolTypeItemList,
				validUntilFieldPermissionLevel,
				protocolTypeFieldPermissionLevel);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_SCORING_GROUP_BASE_DATA, paramName = SCORING_GROUP_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcScoringGroupEO.class, idParamName = SCORING_GROUP_ID_PARAM_NAME)
	public BCiModificationResultOTO modifyScoringGroupState(
			BCcDataId aScoringGroupId,
			BCnScoringGroupState aScoringGroupState,
			Long aChangeTimeStamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.PESSIMISTIC_WRITE);
		scoringGroupEO.setChangeTimestamp(aChangeTimeStamp);

		BCnScoringGroupState currentState = scoringGroupEO.getState();

		boolean isSuccess = true;
		BCiMessageOTO messageOTO = null;
		if (!BCsObjectUtils.objectsEqual(scoringGroupEO.getState(), aScoringGroupState)) {
			List<BCnScoringGroupState> scoringGroupStateList = resolveAvailableScoringGroupStateList(scoringGroupEO);
			if (!scoringGroupStateList.contains(aScoringGroupState)) {
				throw new IllegalStateException("Invalid state!");
			}

			if (BCnScoringGroupState.IN_PROCESS.equals(currentState) && aScoringGroupState.isReleased()) {

				Date normalizedCurrentDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate());
				String message = null;
				if (normalizedCurrentDate.compareTo(scoringGroupEO.getValidSince()) > 0) {
					message = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_SCORINGGROUP_WRONGSTARTSCORINGGROUP);
				}
				if (message == null) {
					message = validateReleasedScoringGroupData(
							scoringGroupEO,
							scoringGroupEO.isAutomaticScoringAllowed(),
							scoringGroupEO.getValidSince(),
							scoringGroupEO.getValidUntil(),
							aScoringGroupState,
							scoringGroupEO.getSolicitationOrder(),
							scoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
									.map(e -> e.getProtocolType().getProtocolTypeId())
									.collect(Collectors.toList()),
							false);
				}
				if (message != null) {
					isSuccess = false;
					messageOTO = scoringGroupTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.ERROR, message);
				}
			}
			if (isSuccess) {
				scoringGroupEO.setState(aScoringGroupState);

				BCcDataModificationContext modificationContext = createModificationContext(getSessionUser());
				scoringGroupEO.setChangedBy(modificationContext.getModificationUser());
				scoringGroupEO.setChangedAt(modificationContext.getModificationDate());

				protocolCoreService.generateScoringGroupHistory(aScoringGroupId);
				protocolCoreService.updateScoringGroupState(modificationContext, aScoringGroupId);
			}
		}

		return scoringGroupTOHelper.fillModificationResultOTO(new BCcgdModificationResultOTO(), isSuccess, messageOTO);
	}

	private String validateReleasedScoringGroupData(
			BCcScoringGroupEO aScoringGroupEO,
			boolean aIsAutomaticScoringAllowed,
			Date aValidSince,
			Date aValidUntil,
			BCnScoringGroupState aScoringGroupState,
			Integer aSolicitationOrder,
			Collection<BCcDataId> aProtocolTypeIdCollection,
			boolean aThrowException) {

		if (aScoringGroupState == null || !aScoringGroupState.isReleased()) {
			return null;
		}

		String message = validateScoringGroupOverlapping(
				aScoringGroupEO,
				aIsAutomaticScoringAllowed,
				aValidSince,
				aValidUntil,
				aSolicitationOrder);

		if (message == null && aProtocolTypeIdCollection == null || aProtocolTypeIdCollection.isEmpty()) {
			message = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_SCORINGGROUP_NOPROTOCOLTYPEDEFINED);
		}
		if (message != null && aThrowException) {
			throw BCsExceptionFactory.localizableException(message, BCnMessageType.WARNING);
		}
		else {
			return message;
		}

	}

	private String validateScoringGroupOverlapping(
			BCcScoringGroupEO aScoringGroupEO,
			boolean aIsAutomaticScoringAllowed,
			Date aValidSince,
			Date aValidUntil,
			Integer aSolicitationOrder) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDateRange validSinceRange = BCcDateRange.of(null, aValidUntil);
		BCcDateRange validUntilRange = BCcDateRange.of(aValidSince, null);

		if (aIsAutomaticScoringAllowed) {

			List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
					null,
					null,
					List.of(aScoringGroupEO.getMarketMandantId()),
					true,
					validSinceRange,
					validUntilRange,
					null,
					BCnScoringGroupState.getReleasedStateSet());
			scoringGroupList.remove(aScoringGroupEO);

			if (!scoringGroupList.isEmpty()) {
				String scoringGroupCodes = scoringGroupList.stream().map(BCcScoringGroupEO::getScoringGroupCode).collect(Collectors.joining(";"));
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.FACADE_SCORINGGROUP_SCORINGGROUPOVERLAPPING,
						scoringGroupCodes);
				return message;
			}
		}

		if (aSolicitationOrder != null) {
			List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
					null,
					null,
					List.of(aScoringGroupEO.getMarketMandantId()),
					null,
					validSinceRange,
					validUntilRange, aSolicitationOrder, BCnScoringGroupState.getReleasedStateSet());
			scoringGroupList.remove(aScoringGroupEO);

			if (!scoringGroupList.isEmpty()) {
				String scoringGroupCodes = scoringGroupList.stream().map(BCcScoringGroupEO::getScoringGroupCode).collect(Collectors.joining(";"));
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.FACADE_SCORINGGROUP_SCORINGGROUPORDEROVERLAPPING,
						scoringGroupCodes);
				return message;
			}
		}

		return null;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_GROUP_HISTORY_DATA, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public BCiScoringGroupHistoryDataOTO getScoringGroupHistoryData(BCcDataId aScoringGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		Map<Integer, BCiScoringGroupProtocolTypeHistoryDescriptionOTO> protocolTypeHistoryDescriptionMap = new HashMap<>();
		List<BCiScoringGroupHistoryItemOTO> scoringGroupHistoryItemList = new ArrayList<>();
		for (BCcScoringGroupHistoryEO scoringGroupHistoryEO : scoringGroupEO.getScoringGroupHistoryCollection()) {

			Map<String, String> protocolTypeNameValueMap = new HashMap<>();
			Map<String, BigDecimal> protocolTypePointsFromValueMap = new HashMap<>();
			scoringGroupHistoryEO.getScoringGroupProtocolTypeHistoryCollection().forEach(scoringGroupProtocolTypeHistory -> {

				BCiScoringGroupProtocolTypeHistoryDescriptionOTO scoringGroupProtocolTypeHistoryDescriptionOTO = resolveScoringGroupProtocolTypeHistoryDescriptionOTO(
						scoringGroupProtocolTypeHistory.getScoringLevel(),
						protocolTypeHistoryDescriptionMap);

				protocolTypeNameValueMap.put(
						scoringGroupProtocolTypeHistoryDescriptionOTO.getProtocolTypeNameFieldCode(),
						scoringGroupProtocolTypeHistory.getProtocolType().getProtocolTypeName());
				protocolTypePointsFromValueMap.put(
						scoringGroupProtocolTypeHistoryDescriptionOTO.getPointsFromFieldCode(),
						scoringGroupProtocolTypeHistory.getPointsFrom());
			});

			scoringGroupHistoryItemList.add(scoringGroupTOHelper.fillScoringGroupHistoryItemOTO(
					new BCcgdScoringGroupHistoryItemOTO(),
					scoringGroupHistoryEO,
					protocolTypeNameValueMap,
					protocolTypePointsFromValueMap));
		}

		List<BCiScoringGroupProtocolTypeHistoryDescriptionOTO> protocolTypeHistoryDescriptionList = protocolTypeHistoryDescriptionMap.entrySet().stream()
				.sorted(Map.Entry.comparingByKey())
				.map(Map.Entry::getValue)
				.collect(Collectors.toList());

		BCiScoringGroupHistoryDataOTO scoringGroupHistoryDataOTO = scoringGroupTOHelper.fillScoringGroupHistoryDataOTO(
				new BCcgdScoringGroupHistoryDataOTO(),
				scoringGroupHistoryItemList,
				protocolTypeHistoryDescriptionList);
		return scoringGroupHistoryDataOTO;
	}

	private BCiScoringGroupProtocolTypeHistoryDescriptionOTO resolveScoringGroupProtocolTypeHistoryDescriptionOTO(
			Integer aScoringLevel,
			Map<Integer, BCiScoringGroupProtocolTypeHistoryDescriptionOTO> aProtocolTypeHistoryDescriptionMap) {

		BCiScoringGroupProtocolTypeHistoryDescriptionOTO scoringGroupProtocolTypeHistoryDescriptionOTO =
				aProtocolTypeHistoryDescriptionMap.get(aScoringLevel);

		if (scoringGroupProtocolTypeHistoryDescriptionOTO == null) {
			scoringGroupProtocolTypeHistoryDescriptionOTO = scoringGroupTOHelper.fillScoringGroupProtocolTypeHistoryDescriptionOTO(
					new BCcgdScoringGroupProtocolTypeHistoryDescriptionOTO(),
					aScoringLevel,
					"protocol_type_name_" + aScoringLevel,
					"points_from_" + aScoringLevel);
			aProtocolTypeHistoryDescriptionMap.put(aScoringLevel, scoringGroupProtocolTypeHistoryDescriptionOTO);
		}

		return scoringGroupProtocolTypeHistoryDescriptionOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.UPDATE_SCORING_GROUPS)
	public void updateScoringGroups() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataModificationContext dataModificationContext = createModificationContext(getSessionUser());

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(null, null, null, null, null, true);
		Set<BCcDataId> marketMandantIdSet = systemConfigurationList.stream().map(BCiMarketMandantDependentEO::getMarketMandantId)
				.collect(Collectors.toSet());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		getParallelStreamProvider().executeParallelOperations(
				marketMandantIdSet,
				aMarketMandantId -> getTransactionalConcurrencyMediator().execute(
						() ->
								BCnScoringGroupState.getReleasedStateSet().forEach(e -> updateScoringGroupStates(
										dataModificationContext,
										aMarketMandantId,
										currentDate,
										e)),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Scoring Group update!"),
				aMarketMandantId -> "Scoring group update [" + aMarketMandantId + "]!");
	}

	private void updateScoringGroupStates(
			BCcDataModificationContext aModificationContext,
			BCcDataId aMarketMandantId,
			Date aCurrentDate,
			BCnScoringGroupState aScoringGroupState) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDateRange validSince;
		BCcDateRange validUntil;
		Set<BCnScoringGroupState> scoringGroupStateSet;
		if (BCnScoringGroupState.RELEASED.equals(aScoringGroupState)) {
			scoringGroupStateSet = Set.of(BCnScoringGroupState.ACTIVE, BCnScoringGroupState.EXPIRED);
			validSince = BCcDateRange.of(aCurrentDate, null);
			validUntil = null;
		}
		else if (BCnScoringGroupState.ACTIVE.equals(aScoringGroupState)) {
			scoringGroupStateSet = Set.of(BCnScoringGroupState.RELEASED, BCnScoringGroupState.EXPIRED);
			validSince = BCcDateRange.of(null, aCurrentDate);
			validUntil = BCcDateRange.of(aCurrentDate, null);
		}
		else if (BCnScoringGroupState.EXPIRED.equals(aScoringGroupState)) {
			scoringGroupStateSet = Set.of(BCnScoringGroupState.RELEASED, BCnScoringGroupState.ACTIVE);
			validSince = null;
			validUntil = BCcDateRange.of(null, aCurrentDate);
		}
		else {
			return;
		}

		List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
				null,
				null,
				List.of(aMarketMandantId),
				null,
				validSince,
				validUntil,
				null,
				scoringGroupStateSet);

		for (BCcScoringGroupEO scoringGroupEO : scoringGroupList) {
			protocolCoreService.updateScoringGroupState(aModificationContext, scoringGroupEO.getScoringGroupId());
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_GROUP_CAR_MODEL_LIST, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public BCiScoringGroupCarModelBrowseViewOTO getScoringGroupCarModelBrowseView(
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			BCiDataFilterITO<?> aDataFilter) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		Date referenceDate = resolveDefaultReferenceDate(scoringGroupEO, aReferenceDate);

		List<BCiScoringGroupCarModelFieldDefinition> scoringGroupCarModelFieldDefinitionList = resolveScoringGroupFieldDefinitionList(
				aScoringGroupId);

		List<BCiScoringGroupCarModelItemOTO> scoringGroupCarModelItemList = protocolDAO.getScoringGroupCarModelItemList(
				scoringGroupEO.getScoringGroupId(),
				referenceDate,
				scoringGroupCarModelFieldDefinitionList,
				aDataFilter);
		Long scoringGroupCarModelItemCount = protocolDAO.getScoringGroupCarModelItemCount(
				scoringGroupEO.getScoringGroupId(),
				referenceDate,
				scoringGroupCarModelFieldDefinitionList,
				aDataFilter);

		BCnPermissionLevel scoringGroupCarModelListExportPermissionLevel = protocolSecurityResolver.resolveScoringGroupCarModelListExportPermissionLevel(
				getSessionUser(),
				aScoringGroupId);

		return scoringGroupTOHelper.fillScoringGroupCarModelBrowseViewOTO(
				new BCcgdScoringGroupCarModelBrowseViewOTO(),
				referenceDate,
				scoringGroupEO,
				scoringGroupCarModelItemList,
				scoringGroupCarModelItemCount,
				scoringGroupCarModelListExportPermissionLevel);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_GROUP_CAR_MODEL_LIST, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public BCiScoringGroupCarModelGridConfigurationOTO modifyScoringGroupCarModelGridConfiguration(
			BCcDataId aScoringGroupId,
			BCnScoringGroupCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		List<BCiScoringGroupCarModelFieldDefinition> fieldDefinitionList = resolveScoringGroupFieldDefinitionList(aScoringGroupId);
		List<BCiGridFieldDefinitionOTO> gridFieldDefinitionList = new ArrayList<>();
		for (BCiScoringGroupCarModelFieldDefinition fieldDefinition : fieldDefinitionList) {

			BCiGridFieldDefinitionOTO gridFieldDefinitionOTO = scoringGroupTOHelper.fillScoringGroupCarModelGridFieldDefinitionOTO(
					new BCcgdGridFieldDefinitionOTO(),
					fieldDefinition);
			gridFieldDefinitionList.add(gridFieldDefinitionOTO);

			BCigdGridConfigFieldOTO gridConfigFieldOTO = scoringGroupTOHelper.fillGridConfigFieldOTO(
					new BCcgdGridConfigFieldOTO(),
					gridFieldDefinitionOTO);
			aGridConfiguration.getFields().add(gridConfigFieldOTO);
		}

		return scoringGroupTOHelper.fillScoringGroupCarModelGridConfigurationOTO(
				new BCcgdScoringGroupCarModelGridConfigurationOTO(),
				aGridConfiguration,
				gridFieldDefinitionList);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_SCORING_GROUP_CAR_MODEL_LIST, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public String getScoringGroupCarModelBrowseExportAsyncProcess(
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			BCiExportDataFilterITO<?> aFilter) {
		List<BCiScoringGroupCarModelFieldDefinition> scoringGroupCarModelFieldDefinitionList = resolveScoringGroupFieldDefinitionList(
				aScoringGroupId);
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createScoringGroupCarModelBrowseExport(
				scoringGroupCarModelFieldDefinitionList, aScoringGroupId, aReferenceDate, aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createScoringGroupCarModelBrowseExport(
			List<BCiScoringGroupCarModelFieldDefinition> aScoringGroupCarModelFieldDefinitionList,
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getScoringGroupCarModelItemList(
						aScoringGroupId,
						aReferenceDate,
						aScoringGroupCarModelFieldDefinitionList,
						aFilter)));
		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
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
		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				sessionUser,
				true);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelSetList(
			BCcDataId aScoringGroupId,
			BCcDataId aMarketId,
			BCcDataId aMandantId) {

		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		List<BCcCarModelSetEO> carModelSetList = carModelDAO.getCarModelSetList(
				marketMandantEO.getMarketMandantId(),
				null,
				null,
				BCnCarModelType.MANUAL,
				BCnCarModelType.IMPORT);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = carModelSetList.stream()
				.sorted(Comparator.comparing(BCcCarModelSetEO::getYear).thenComparing(BCcCarModelSetEO::getCarModelSetName))
				.map(e -> carModelTOHelper.fillCarModelSetKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				protocolSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveScoringGroupSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				protocolSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnScoringGroupState> getAvailableScoringGroupStateList(BCcDataId aScoringGroupId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = aScoringGroupId != null ? protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE) : null;
		List<BCnScoringGroupState> stateList = resolveAvailableScoringGroupStateList(scoringGroupEO);
		return stateList;
	}

	private List<BCnScoringGroupState> resolveAvailableScoringGroupStateList(BCcScoringGroupEO aScoringGroupEO) {
		BCnScoringGroupState currentState = aScoringGroupEO != null ? aScoringGroupEO.getState() : null;

		List<BCnScoringGroupState> stateList = new ArrayList<>();
		if (currentState == null) {
			stateList.add(BCnScoringGroupState.IN_PROCESS);
		}
		else if (BCnScoringGroupState.IN_PROCESS.equals(currentState)) {
			stateList.add(BCnScoringGroupState.IN_PROCESS);
			stateList.add(BCnScoringGroupState.RELEASED);
		}
		else {
			stateList.add(currentState);
		}

		return stateList;
	}

	/**
	 * calculates default reference date
	 *
	 * @param aScoringGroupEO scoring group
	 * @param aReferenceDate reference date
	 * @return default date if aReferenceDate is null else return aReferenceDate
	 */
	private Date resolveDefaultReferenceDate(BCcScoringGroupEO aScoringGroupEO, Date aReferenceDate) {

		if (aReferenceDate != null) {
			return aReferenceDate;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (currentDate.after(aScoringGroupEO.getValidUntil())) {
			return aScoringGroupEO.getValidUntil();
		}
		else if (currentDate.before(aScoringGroupEO.getValidSince())) {
			return aScoringGroupEO.getValidSince();
		}
		else {
			return currentDate;
		}
	}

	private List<BCiScoringGroupCarModelFieldDefinition> resolveScoringGroupFieldDefinitionList(BCcDataId aScoringGroupId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcScoringGroupEO scoringGroup = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		return scoringGroup.getScoringGroupProtocolTypeCollection().stream()
				.sorted(Comparator.comparing(BCcScoringGroupProtocolTypeEO::getScoringLevel))
				.map(scoringGroupProtocolTypeEO -> new BCcScoringGroupCarModelFieldDefinition(
						"scoring_level_" + scoringGroupProtocolTypeEO.getScoringLevel(),
						scoringGroupProtocolTypeEO.getProtocolType().getProtocolTypeId(),
						scoringGroupProtocolTypeEO.getScoringLevel()))
				.collect(Collectors.toList());
	}

	private static final class BCcScoringGroupCarModelFieldDefinition implements BCiScoringGroupCarModelFieldDefinition {
		private final String fieldIndent;
		private final BCcDataId protocolTypeId;
		private final Integer scoringLevel;

		private BCcScoringGroupCarModelFieldDefinition(String aFieldIndent, BCcDataId aProtocolTypeId, Integer aScoringLevel) {
			fieldIndent = aFieldIndent;
			protocolTypeId = aProtocolTypeId;
			scoringLevel = aScoringLevel;
		}

		@Override
		public String getFieldIndent() {
			return fieldIndent;
		}

		@Override
		public BCcDataId getProtocolTypeId() {
			return protocolTypeId;
		}

		@Override
		public Integer getScoringLevel() {
			return scoringLevel;
		}
	}

	private static final class BCcScoringGroupProtocolTypeValidationResult {

		private final Date validSince;
		private final Date validUntil;
		private final Date minimalValidSince;
		private final Date maximalValidSince;
		private final Date minimalValidUntil;
		private final Date maximalValidUntil;
		private final Integer maximalProtocolTypeCount;
		private final BCcDataId carModelSetId;
		private final BCcDateRange protocolBaseConditionRange;
		private final BCnScoringGroupPromoCodeSelectionType promoCodeSelectionType;
		private final Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> protocolBaseConditionMap;
		private final List<BCcDataId> invalidProtocolTypeIdList;
		private final boolean isValidUntilManual;
		private final boolean protocolTypeChanged;

		private BCcScoringGroupProtocolTypeValidationResult(
				Date aValidSince,
				Date aValidUntil,
				Date aMinimalValidSince,
				Date aMaximalValidSince,
				Date aMinimalValidUntil,
				Date aMaximalValidUntil,
				Integer aMaximalProtocolTypeCount,
				BCcDataId aCarModelSetId,
				BCcDateRange aProtocolBaseConditionRange,
				BCnScoringGroupPromoCodeSelectionType aPromoCodeSelectionType,
				Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> aProtocolBaseConditionMap,
				List<BCcDataId> aWrongProtocolTypeList,
				boolean aIsValidUntilManual,
				boolean aProtocolTypeChanged) {
			validSince = aValidSince;
			validUntil = aValidUntil;
			minimalValidSince = aMinimalValidSince;
			maximalValidSince = aMaximalValidSince;
			minimalValidUntil = aMinimalValidUntil;
			maximalValidUntil = aMaximalValidUntil;
			maximalProtocolTypeCount = aMaximalProtocolTypeCount;
			carModelSetId = aCarModelSetId;
			protocolBaseConditionRange = aProtocolBaseConditionRange;
			promoCodeSelectionType = aPromoCodeSelectionType;
			protocolBaseConditionMap = aProtocolBaseConditionMap;
			invalidProtocolTypeIdList = aWrongProtocolTypeList;
			isValidUntilManual = aIsValidUntilManual;
			protocolTypeChanged = aProtocolTypeChanged;
		}

		/**
		 * @return the validSince
		 */
		public Date getValidSince() {
			return validSince;
		}

		/**
		 * @return the validUntil
		 */
		public Date getValidUntil() {
			return validUntil;
		}

		/**
		 * @return the minimalValidSince
		 */
		public Date getMinimalValidSince() {
			return minimalValidSince;
		}

		/**
		 * @return the maximalValidSince
		 */
		public Date getMaximalValidSince() {
			return maximalValidSince;
		}

		/**
		 * @return the minimalValidUntil
		 */
		public Date getMinimalValidUntil() {
			return minimalValidUntil;
		}

		/**
		 * @return the maximalValidUntil
		 */
		public Date getMaximalValidUntil() {
			return maximalValidUntil;
		}

		/**
		 * @return maximal protocol type count
		 */
		public Integer getMaximalProtocolTypeCount() {
			return maximalProtocolTypeCount;
		}

		/**
		 * @return the carModelSetId
		 */
		public BCcDataId getCarModelSetId() {
			return carModelSetId;
		}

		/**
		 * @return the protocolBaseConditionRange
		 */
		public BCcDateRange getProtocolBaseConditionRange() {
			return protocolBaseConditionRange;
		}

		/**
		 * @return the promoCodeSelectionType
		 */
		public BCnScoringGroupPromoCodeSelectionType getPromoCodeSelectionType() {
			return promoCodeSelectionType;
		}

		/**
		 * @return the protocolBaseConditionMap
		 */
		public Map<BCcDataId, Set<BCcProtocolBaseConditionEO>> getProtocolBaseConditionMap() {
			return protocolBaseConditionMap;
		}

		/**
		 * @return the wrongProtocolTypeIdList
		 */
		public List<BCcDataId> getInvalidProtocolTypeIdList() {
			return invalidProtocolTypeIdList;
		}

		/**
		 * @return is valid until manual
		 */
		public boolean isValidUntilManual() {
			return isValidUntilManual;
		}

		/**
		 * @return is protocol type changed
		 */
		public boolean isProtocolTypeChanged() {
			return protocolTypeChanged;
		}
	}

}