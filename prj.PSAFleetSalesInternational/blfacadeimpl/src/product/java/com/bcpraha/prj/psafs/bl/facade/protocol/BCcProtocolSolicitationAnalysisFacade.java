package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCcgdDataFilterITO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationAnalysisCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisFieldType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisTreeItemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupChangeRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisManualSolicitationCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisNewDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisTreeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.BCcCarModelTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCcProtocolSolicitationAnalysisTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdScoringGroupChangeRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdScoringGroupChangeRequestExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisFacade}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.11.2023 14:58
 */
@Service
public class BCcProtocolSolicitationAnalysisFacade extends BCcCommonFacade implements BCiProtocolSolicitationAnalysisFacade {

	private static final String SCORING_GROUP_CHANGE_REQUEST_ID_PARAM_NAME = "aScoringGroupChangeRequestId";

	private static final String SCORING_GROUP_ID_PARAM_NAME = "aScoringGroupId";

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcProtocolSolicitationAnalysisTOHelper protocolSolicitationAnalysisTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationAnalysisFilterOTO getProtocolSolicitationAnalysisFilter(BCiProtocolSolicitationAnalysisFilterITO aProtocolSolicitationAnalysisFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolSolicitationAnalysisDataViewingPermissionLevel(
				sessionUser,
				aProtocolSolicitationAnalysisFilterITO != null ? aProtocolSolicitationAnalysisFilterITO.getScoringGroupId() : null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view protocol solicitation analysis data!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition protocolSolicitationAnalysisSecurityCondition = protocolSecurityResolver.resolveProtocolSolicitationAnalysisSecurityCondition(
				sessionUser,
				false);

		BCcMarketEO marketEO = null;
		BCcMandantEO mandantEO = null;
		BCcScoringGroupEO scoringGroupEO = null;
		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = null;
		if (aProtocolSolicitationAnalysisFilterITO == null) {
			marketEO = resolveDefaultMarket(sessionUser, protocolSolicitationAnalysisSecurityCondition.getMarketMandantCondition());
			if (marketEO != null) {
				mandantEO = resolveDefaultMandant(sessionUser, protocolSolicitationAnalysisSecurityCondition.getMarketMandantCondition(), marketEO);

				if (mandantEO != null) {
					List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
							marketEO.getMarketId(),
							mandantEO.getMandantId(),
							null,
							true,
							null,
							null,
							null,
							List.of(BCnScoringGroupState.ACTIVE));
					if (!scoringGroupList.isEmpty()) {
						scoringGroupEO = scoringGroupList.get(0);
					}
				}
			}
		}
		else {
			scoringGroupEO = protocolDAO.getScoringGroup(
					aProtocolSolicitationAnalysisFilterITO.getScoringGroupId(),
					LockMode.NONE);

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(
					aProtocolSolicitationAnalysisFilterITO.getMarketId(),
					aProtocolSolicitationAnalysisFilterITO.getMandantId());

			validateMarketMandant(protocolSolicitationAnalysisSecurityCondition.getMarketMandantCondition(), marketMandantEO);
			BCsFacadeValidationUtils.validateMarketMandantContext(marketMandantEO, scoringGroupEO);

			if (aProtocolSolicitationAnalysisFilterITO.getScoringGroupChangeRequestId() != null) {
				scoringGroupChangeRequestEO = protocolDAO.getScoringGroupChangeRequest(
						aProtocolSolicitationAnalysisFilterITO.getScoringGroupChangeRequestId(),
						LockMode.NONE);

				if (!BCsObjectUtils.objectsEqual(scoringGroupEO, scoringGroupChangeRequestEO.getScoringGroup())) {
					throw new IllegalArgumentException("Invalid scoring group change request!");
				}
			}
		}

		if (scoringGroupEO != null && scoringGroupChangeRequestEO == null) {
			scoringGroupChangeRequestEO = scoringGroupEO.getScoringGroupChangeRequestCollection().stream()
					.filter(e -> BCnScoringGroupChangeRequestState.IN_PROCESS.equals(e.getState()))
					.findFirst()
					.orElse(null);
		}

		Pair<BCcScoringGroupChangeRequestEO, Date> followUpBaseConditionData = null;
		BCnPermissionLevel scoringGroupChangeRequestCreationPermissionLevel;
		BCnPermissionLevel protocolSolicitationAnalysisTreeDataViewingPermissionLevel;
		if (scoringGroupEO != null) {
			marketEO = scoringGroupEO.getMarket();
			mandantEO = scoringGroupEO.getMandant();
			followUpBaseConditionData = resolveFollowupProtocolBaseConditionData(scoringGroupEO);
			scoringGroupChangeRequestCreationPermissionLevel = protocolSecurityResolver.resolveScoringGroupChangeRequestCreationPermissionLevel(
					sessionUser, scoringGroupEO.getScoringGroupId());
			protocolSolicitationAnalysisTreeDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationAnalysisTreeDataViewingPermissionLevel(
					sessionUser, scoringGroupEO.getScoringGroupId());
		}
		else {
			scoringGroupChangeRequestCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolSolicitationAnalysisTreeDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel scoringGroupChangeRequestViewingPermissionLevel;
		if (scoringGroupChangeRequestEO != null) {
			scoringGroupChangeRequestViewingPermissionLevel = protocolSecurityResolver.resolveScoringGroupChangeRequestViewingPermissionLevel(
					sessionUser,
					scoringGroupChangeRequestEO.getScoringGroupChangeRequestId());
			if (!BCnPermissionLevel.ENABLED.equals(scoringGroupChangeRequestViewingPermissionLevel)) {
				scoringGroupChangeRequestEO = null;
				scoringGroupChangeRequestViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			scoringGroupChangeRequestViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel scoringGroupChangeRequestExecutionPermissionLevel;
		BCnPermissionLevel scoringGroupChangeRequestCancellationPermissionLevel;
		if (scoringGroupChangeRequestEO != null) {
			scoringGroupChangeRequestExecutionPermissionLevel = protocolSecurityResolver.resolveScoringGroupChangeRequestExecutionPermissionLevel(
					sessionUser,
					scoringGroupChangeRequestEO.getScoringGroupChangeRequestId());
			scoringGroupChangeRequestCancellationPermissionLevel = protocolSecurityResolver.resolveScoringGroupChangeRequestCancellationPermissionLevel(
					sessionUser,
					scoringGroupChangeRequestEO.getScoringGroupChangeRequestId());
		}
		else {
			scoringGroupChangeRequestExecutionPermissionLevel = BCnPermissionLevel.HIDDEN;
			scoringGroupChangeRequestCancellationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationAnalysisMarketFieldPermissionLevel(
				sessionUser);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationAnalysisMandantFieldPermissionLevel(
				sessionUser);

		BCiProtocolSolicitationAnalysisFilterOTO protocolSolicitationAnalysisFilterOTO = protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisFilterOTO(
				new BCcgdProtocolSolicitationAnalysisFilterOTO(),
				marketEO,
				mandantEO,
				scoringGroupEO,
				scoringGroupChangeRequestEO,
				followUpBaseConditionData != null ? followUpBaseConditionData.getLeft() : null,
				followUpBaseConditionData != null ? followUpBaseConditionData.getRight() : null,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				scoringGroupChangeRequestViewingPermissionLevel,
				scoringGroupChangeRequestCreationPermissionLevel,
				scoringGroupChangeRequestExecutionPermissionLevel,
				scoringGroupChangeRequestCancellationPermissionLevel,
				protocolSolicitationAnalysisTreeDataViewingPermissionLevel);
		return protocolSolicitationAnalysisFilterOTO;
	}

	private Pair<BCcScoringGroupChangeRequestEO, Date> resolveFollowupProtocolBaseConditionData(BCcScoringGroupEO aScoringGroupEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcScoringGroupChangeRequestEO> scoringGroupChangeRequestList = protocolDAO.getScoringGroupChangeRequestList(
				aScoringGroupEO.getScoringGroupId(),
				List.of(BCnScoringGroupChangeRequestState.EXECUTED));

		if (scoringGroupChangeRequestList.isEmpty()) {
			return Pair.of(null, null);
		}

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = scoringGroupChangeRequestList.stream()
				.max(Comparator.comparing(BCcScoringGroupChangeRequestEO::getChangedAt)).orElse(null);

		Set<BCcDataId> protocolTypeIdSet = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.map(e -> e.getProtocolType().getProtocolTypeId())
				.collect(Collectors.toSet());

		Date tomorrowDate = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = protocolDAO.getScoringGroupProtocolBaseConditionList(
				null,
				protocolTypeIdSet,
				BCcDateRange.of(tomorrowDate, null),
				null,
				null);

		Date followupProtocolBaseConditionValidSince = scoringGroupProtocolBaseConditionList.stream()
				.map(e -> e.getProtocolBaseCondition().getValidSince())
				.min(Comparator.naturalOrder())
				.orElse(null);
		return Pair.of(
				followupProtocolBaseConditionValidSince != null ? scoringGroupChangeRequestEO : null,
				followupProtocolBaseConditionValidSince);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO getProtocolSolicitationAnalysisCarModelBrowseView(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel protocolSolicitationAnalysisCarModelListViewingPermissionLevel =
				protocolSecurityResolver.resolveProtocolSolicitationAnalysisCarModelListViewingPermissionLevel(
						sessionUser,
						aScoringGroupId,
						aScoringGroupChangeRequestId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolSolicitationAnalysisCarModelListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view protocol solicitation analysis car model list!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> fieldDefinitionList =
				resolveProtocolSolicitationAnalysisScoringLevelFieldDefinitionList(aScoringGroupId, aScoringGroupChangeRequestId);
		Set<BCnScoringGroupCarModelState> scoringGroupCarModelStateSet = resolveScoringGroupCarModelStateSet(aScoringGroupChangeRequestId);

		List<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> protocolSolicitationAnalysisCarModelFlatItemList = protocolDAO.getProtocolSolicitationAnalysisCarModelFlatItemList(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				scoringGroupCarModelStateSet,
				fieldDefinitionList,
				aDataFilter);
		Long protocolSolicitationAnalysisCarModelItemCount = protocolDAO.getProtocolSolicitationAnalysisCarModelItemCount(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				scoringGroupCarModelStateSet,
				fieldDefinitionList,
				aDataFilter);

		List<BCiProtocolSolicitationAnalysisCarModelItemOTO> protocolSolicitationAnalysisCarModelItemList =
				protocolSolicitationAnalysisCarModelFlatItemList.stream()
						.map(aProtocolSolicitationAnalysisCarModelFlatItemOTO -> convertProtocolSolicitationAnalysisCarModelItemOTO(
								sessionUser,
								aScoringGroupChangeRequestId,
								aProtocolSolicitationAnalysisCarModelFlatItemOTO,
								fieldDefinitionList
						))
						.collect(Collectors.toList());

		BCnPermissionLevel getProtocolSolicitationAnalysisCarModelListExportPermissionLevel =
				protocolSecurityResolver.resolveProtocolSolicitationAnalysisCarModelListExportPermissionLevel(
						sessionUser,
						aScoringGroupId,
						aScoringGroupChangeRequestId);

		BCigdProtocolSolicitationAnalysisCarModelBrowseViewOTO protocolSolicitationAnalysisCarModelBrowseViewOTO = protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisCarModelBrowseViewOTO(
				new BCcgdProtocolSolicitationAnalysisCarModelBrowseViewOTO(),
				protocolSolicitationAnalysisCarModelItemList,
				protocolSolicitationAnalysisCarModelItemCount,
				getProtocolSolicitationAnalysisCarModelListExportPermissionLevel);

		return protocolSolicitationAnalysisCarModelBrowseViewOTO;
	}

	private BCiProtocolSolicitationAnalysisCarModelItemOTO convertProtocolSolicitationAnalysisCarModelItemOTO(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId,
			BCiProtocolSolicitationAnalysisCarModelFlatItemOTO aProtocolSolicitationAnalysisCarModelFlatItemOTO,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcProtocolSolicitationAnalysisMapDefinition protocolSolicitationAnalysisMapDefinition = convertProtocolSolicitationAnalysisMapDefinition(
				aSessionUser,
				aScoringGroupChangeRequestId,
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelId(),
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getProtocolSolicitationAnalysisCurrentDiscountFlatCellValueMap(),
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getProtocolSolicitationAnalysisNewDiscountFlatCellValueMap(),
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getProtocolSolicitationAnalysisDataFlatCellValueOTO(),
				aFieldDefinitionList);

		BCnScoringGroupCarModelState effectiveCarModelState =
				aScoringGroupChangeRequestId != null ? aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelState() : null;

		BCiProtocolSolicitationAnalysisCarModelItemOTO protocolSolicitationAnalysisCarModelItemOTO = protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisCarModelItemOTO(
				new BCcgdProtocolSolicitationAnalysisCarModelItemOTO(),
				aProtocolSolicitationAnalysisCarModelFlatItemOTO,
				effectiveCarModelState,
				protocolSolicitationAnalysisMapDefinition.getAnalysisCurrentDiscountValueMap(),
				protocolSolicitationAnalysisMapDefinition.getAnalysisManualSolicitationValueMap(),
				protocolSolicitationAnalysisMapDefinition.getAnalysisAverageRequestedDiscountValueMap(),
				protocolSolicitationAnalysisMapDefinition.getAnalysisAverageApprovedDiscountValueMap(),
				protocolSolicitationAnalysisMapDefinition.getAnalysisNewDiscountValueMap());

		return protocolSolicitationAnalysisCarModelItemOTO;
	}

	private BCcProtocolSolicitationAnalysisMapDefinition convertProtocolSolicitationAnalysisMapDefinition(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId,
			BCcDataId aCarModelId,
			Map<BCcDataId, BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> aCurrentDiscountFlatMap,
			Map<BCcDataId, BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> aNewDiscountFlatMap,
			Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisDataFlatCellValueOTO>> aAnalysisDataFlatMap,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> analysisCurrentDiscountValueMap = new HashMap<>();
		Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> analysisManualSolicitationValueMap = new HashMap<>();
		Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> analysisAverageRequestedDiscountValueMap = new HashMap<>();
		Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> analysisAverageApprovedDiscountValueMap = new HashMap<>();
		Map<String, BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO> analysisNewDiscountValueMap = new HashMap<>();

		for (BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition protocolSolicitationAnalysisScoringLevelFieldDefinition : aFieldDefinitionList) {
			BCnProtocolSolicitationAnalysisFieldType analysisFieldType = protocolSolicitationAnalysisScoringLevelFieldDefinition.getAnalysisFieldType();
			String fieldIdent = protocolSolicitationAnalysisScoringLevelFieldDefinition.getFieldIdent();

			switch (analysisFieldType) {
			case CURRENT_DISCOUNT:
				BCcDataId protocolBaseConditionId = protocolSolicitationAnalysisScoringLevelFieldDefinition.getProtocolBaseConditionId();
				BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO currentDiscountFlatCellValueOTO =
						aCurrentDiscountFlatMap.get(protocolBaseConditionId);

				analysisCurrentDiscountValueMap.put(
						fieldIdent,
						protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisCellValueOTO(
								new BCcgdProtocolSolicitationAnalysisCellValueOTO(),
								analysisFieldType,
								currentDiscountFlatCellValueOTO != null ? currentDiscountFlatCellValueOTO.getDefaultDiscount() : null,
								BCnPermissionLevel.DISABLED));
				break;
			case MANUAL_SOLICITATION_RATIO:
			case AVERAGE_REQUESTED_DISCOUNT:
			case AVERAGE_APPROVED_DISCOUNT:
				BCcDataId scoringGroupProtocolBaseConditionId = protocolSolicitationAnalysisScoringLevelFieldDefinition.getScoringGroupProtocolBaseConditionId();
				BCcDataId protocolSolicitationAnalysisKpiId = protocolSolicitationAnalysisScoringLevelFieldDefinition.getProtocolSolicitationAnalysisKpiId();
				Map<BCcDataId, BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> analysisDataFlatCellValueOTOMap =
						aAnalysisDataFlatMap.get(scoringGroupProtocolBaseConditionId);
				BCiProtocolSolicitationAnalysisDataFlatCellValueOTO analysisDataFlatCellValueOTO = analysisDataFlatCellValueOTOMap != null ?
						analysisDataFlatCellValueOTOMap.get(protocolSolicitationAnalysisKpiId) : null;

				if (BCnProtocolSolicitationAnalysisFieldType.AVERAGE_REQUESTED_DISCOUNT.equals(analysisFieldType)) {
					analysisAverageRequestedDiscountValueMap.put(
							fieldIdent,
							protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisCellValueOTO(
									new BCcgdProtocolSolicitationAnalysisCellValueOTO(),
									analysisFieldType,
									analysisDataFlatCellValueOTO != null ? analysisDataFlatCellValueOTO.getAverageRequestedDiscount() : null,
									BCnPermissionLevel.DISABLED));
				}
				else if (BCnProtocolSolicitationAnalysisFieldType.AVERAGE_APPROVED_DISCOUNT.equals(analysisFieldType)) {
					analysisAverageApprovedDiscountValueMap.put(
							fieldIdent,
							protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisCellValueOTO(
									new BCcgdProtocolSolicitationAnalysisCellValueOTO(),
									analysisFieldType,
									analysisDataFlatCellValueOTO != null ? analysisDataFlatCellValueOTO.getAverageApprovedDiscount() : null,
									BCnPermissionLevel.DISABLED));
				}
				else {
					analysisManualSolicitationValueMap.put(
							fieldIdent,
							protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisManualSolicitationCellValueOTO(
									new BCcgdProtocolSolicitationAnalysisManualSolicitationCellValueOTO(),
									analysisFieldType,
									analysisDataFlatCellValueOTO,
									BCnPermissionLevel.DISABLED));
				}
				break;
			case NEW_DISCOUNT:
				if (aScoringGroupChangeRequestId == null) {
					throw new IllegalStateException("Scoring group change request missing!");
				}

				BCcDataId scoringGroupProtocolTypeId = protocolSolicitationAnalysisScoringLevelFieldDefinition.getScoringGroupProtocolTypeId();
				BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO newDiscountFlatCellValueOTO =
						aNewDiscountFlatMap == null ? null : aNewDiscountFlatMap.get(scoringGroupProtocolTypeId);

				BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO protocolSolicitationAnalysisNewDiscountCellValueOTO;
				if (newDiscountFlatCellValueOTO != null) {
					protocolSolicitationAnalysisNewDiscountCellValueOTO = protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisNewDiscountCellValueOTO(
							new BCcgdProtocolSolicitationAnalysisNewDiscountCellValueOTO(),
							analysisFieldType,
							newDiscountFlatCellValueOTO,
							scoringGroupProtocolTypeId,
							protocolSecurityResolver.resolveScoringGroupChangeRequestCarModelDiscountModificationPermissionLevel(
									aSessionUser, aScoringGroupChangeRequestId, aCarModelId));
				}
				else {
					BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO defaultDiscountFlatCellValueOTO =
							aCurrentDiscountFlatMap.get(protocolSolicitationAnalysisScoringLevelFieldDefinition.getProtocolBaseConditionId());

					protocolSolicitationAnalysisNewDiscountCellValueOTO = protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisNewDiscountCellValueOTO(
							new BCcgdProtocolSolicitationAnalysisNewDiscountCellValueOTO(),
							analysisFieldType,
							defaultDiscountFlatCellValueOTO,
							scoringGroupProtocolTypeId,
							protocolSecurityResolver.resolveScoringGroupChangeRequestCarModelDiscountModificationPermissionLevel(
									aSessionUser,
									aScoringGroupChangeRequestId,
									aCarModelId));
				}

				analysisNewDiscountValueMap.put(
						fieldIdent,
						protocolSolicitationAnalysisNewDiscountCellValueOTO);
				break;
			default:
				throw new IllegalStateException("Unexpected value: " + analysisFieldType);
			}
		}

		BCcProtocolSolicitationAnalysisMapDefinition protocolSolicitationAnalysisMapDefinition = new BCcProtocolSolicitationAnalysisMapDefinition(
				analysisCurrentDiscountValueMap,
				analysisManualSolicitationValueMap,
				analysisAverageRequestedDiscountValueMap,
				analysisAverageApprovedDiscountValueMap,
				analysisNewDiscountValueMap);

		return protocolSolicitationAnalysisMapDefinition;
	}

	private Set<BCnScoringGroupCarModelState> resolveScoringGroupCarModelStateSet(BCcDataId aScoringGroupRequestId) {
		if (aScoringGroupRequestId == null) {
			return Set.of(BCnScoringGroupCarModelState.ACTIVE, BCnScoringGroupCarModelState.OUTDATED);
		}
		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO modifyProtocolSolicitationAnalysisCarModelGridConfiguration(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			BCnProtocolSolicitationAnalysisCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCnPermissionLevel protocolSolicitationAnalysisCarModelListViewingPermissionLevel =
				protocolSecurityResolver.resolveProtocolSolicitationAnalysisCarModelListViewingPermissionLevel(
						getSessionUser(),
						aScoringGroupId,
						aScoringGroupChangeRequestId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolSolicitationAnalysisCarModelListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view protocol solicitation analysis car model list!");
		}

		List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> scoringLevelFieldDefinitionList =
				resolveProtocolSolicitationAnalysisScoringLevelFieldDefinitionList(aScoringGroupId, aScoringGroupChangeRequestId);

		BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO protocolSolicitationAnalysisCarModelGridConfigurationOTO =
				createProtocolSolicitationAnalysisCarModelGridConfigurationOTO(
						scoringLevelFieldDefinitionList,
						aGridConfigurationOTO);

		return protocolSolicitationAnalysisCarModelGridConfigurationOTO;
	}

	private BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO createProtocolSolicitationAnalysisCarModelGridConfigurationOTO(
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aScoringLevelFieldDefinitionList,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		Integer scoringLevel = null;
		Integer analysisPeriodInDays = null;
		List<BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO> scoringLevelGroupFieldDefinitionList = new ArrayList<>();
		List<BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO> groupFieldDefinitionList = new ArrayList<>();
		List<BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO> fieldDefinitionList = new ArrayList<>();
		for (BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition fieldDefinition : aScoringLevelFieldDefinitionList) {
			if (!BCsObjectUtils.objectsEqual(fieldDefinition.getScoringLevel(), scoringLevel)) {
				scoringLevel = fieldDefinition.getScoringLevel();
				groupFieldDefinitionList = new ArrayList<>();
				scoringLevelGroupFieldDefinitionList.add(protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO(
						new BCcgdProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO(),
						scoringLevel,
						groupFieldDefinitionList));
				analysisPeriodInDays = null;
			}

			if (groupFieldDefinitionList.isEmpty()
					|| !BCsObjectUtils.objectsEqual(analysisPeriodInDays, fieldDefinition.getAnalysisPeriodInDays())) {
				analysisPeriodInDays = fieldDefinition.getAnalysisPeriodInDays();
				fieldDefinitionList = new ArrayList<>();
				groupFieldDefinitionList.add(protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisGroupFieldDefinitionOTO(
						new BCcgdProtocolSolicitationAnalysisGroupFieldDefinitionOTO(),
						fieldDefinition.getAnalysisFieldType(),
						analysisPeriodInDays,
						fieldDefinitionList));
			}

			BCigdProtocolSolicitationAnalysisGridFieldDefinitionOTO gridConfigField = protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisGridFieldDefinitionOTO(
					new BCcgdProtocolSolicitationAnalysisGridFieldDefinitionOTO(),
					fieldDefinition);

			fieldDefinitionList.add(gridConfigField);
			aGridConfigurationOTO.getFields().add(protocolSolicitationAnalysisTOHelper.fillGridConfigFieldOTO(
					new BCcgdGridConfigFieldOTO(),
					gridConfigField));
		}

		BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO protocolSolicitationAnalysisCarModelGridConfigurationOTO =
				protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisCarModelGridConfigurationOTO(
						new BCcgdProtocolSolicitationAnalysisCarModelGridConfigurationOTO(),
						aGridConfigurationOTO,
						scoringLevelGroupFieldDefinitionList);

		modifyGridConfiguration(protocolSolicitationAnalysisCarModelGridConfigurationOTO, null, null, null);

		return protocolSolicitationAnalysisCarModelGridConfigurationOTO;
	}

	private List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> resolveProtocolSolicitationAnalysisScoringLevelFieldDefinitionList(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionCollection;
		if (scoringGroupEO.getValidUntil().compareTo(currentDate) > 0) {
			scoringGroupProtocolBaseConditionCollection = protocolDAO.getScoringGroupProtocolBaseConditionList(
					scoringGroupEO.getScoringGroupId(),
					null,
					BCcDateRange.of(null, currentDate),
					BCcDateRange.of(currentDate, null),
					null);
		}
		else {
			scoringGroupProtocolBaseConditionCollection = protocolDAO.getScoringGroupProtocolBaseConditionList(
					scoringGroupEO.getScoringGroupId(),
					null,
					null,
					null,
					true);
		}

		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = scoringGroupProtocolBaseConditionCollection.stream()
				// SORTED BY SCORING LEVEL
				.sorted(Comparator.comparing(a -> a.getScoringGroupProtocolType().getScoringLevel()))
				.collect(Collectors.toList());

		List<BCcProtocolSolicitationAnalysisKpiEO> protocolSolicitationAnalysisKpiList = scoringGroupEO.getProtocolSolicitationAnalysisKpiCollection().stream()
				// SORTED BY KPI
				.sorted(Comparator.comparing(BCcProtocolSolicitationAnalysisKpiEO::getAnalysisPeriodInDays))
				.collect(Collectors.toList());

		List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> definitionList = new ArrayList<>();
		AtomicInteger counter = new AtomicInteger(0);
		for (BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO : scoringGroupProtocolBaseConditionList) {

			definitionList.add(resolveProtocolSolicitationAnalysisScoringLevelFieldDefinition(
					scoringGroupProtocolBaseConditionEO, null, BCnProtocolSolicitationAnalysisFieldType.CURRENT_DISCOUNT, counter));

			for (BCcProtocolSolicitationAnalysisKpiEO protocolSolicitationAnalysisKpiEO : protocolSolicitationAnalysisKpiList) {
				definitionList.add(resolveProtocolSolicitationAnalysisScoringLevelFieldDefinition(
						scoringGroupProtocolBaseConditionEO,
						protocolSolicitationAnalysisKpiEO,
						BCnProtocolSolicitationAnalysisFieldType.MANUAL_SOLICITATION_RATIO,
						counter));
				definitionList.add(resolveProtocolSolicitationAnalysisScoringLevelFieldDefinition(
						scoringGroupProtocolBaseConditionEO,
						protocolSolicitationAnalysisKpiEO,
						BCnProtocolSolicitationAnalysisFieldType.AVERAGE_REQUESTED_DISCOUNT,
						counter));
				definitionList.add(resolveProtocolSolicitationAnalysisScoringLevelFieldDefinition(
						scoringGroupProtocolBaseConditionEO,
						protocolSolicitationAnalysisKpiEO,
						BCnProtocolSolicitationAnalysisFieldType.AVERAGE_APPROVED_DISCOUNT,
						counter));
			}

			if (aScoringGroupChangeRequestId != null) {
				definitionList.add(resolveProtocolSolicitationAnalysisScoringLevelFieldDefinition(
						scoringGroupProtocolBaseConditionEO, null, BCnProtocolSolicitationAnalysisFieldType.NEW_DISCOUNT, counter));
			}
		}

		return definitionList;
	}

	private BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition resolveProtocolSolicitationAnalysisScoringLevelFieldDefinition(
			BCcScoringGroupProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpiEO,
			BCnProtocolSolicitationAnalysisFieldType aProtocolSolicitationAnalysisFieldType,
			AtomicInteger aCounter) {

		return new BCcProtocolSolicitationAnalysisScoringLevelFieldDefinition(
				aProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroupProtocolTypeId(),
				aProtocolBaseConditionEO.getScoringGroupProtocolBaseConditionId(),
				aProtocolBaseConditionEO.getProtocolBaseCondition().getProtocolBaseConditionId(),
				aProtocolSolicitationAnalysisKpiEO == null ? null : aProtocolSolicitationAnalysisKpiEO.getProtocolSolicitationAnalysisKpiId(),
				"solicitation_analysis_" + aCounter.getAndIncrement(),
				aProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringLevel(),
				aProtocolSolicitationAnalysisKpiEO == null ? null : aProtocolSolicitationAnalysisKpiEO.getAnalysisPeriodInDays(),
				aProtocolSolicitationAnalysisFieldType);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			BCiExportDataFilterITO<?> aFilter) {

		BCnPermissionLevel protocolSolicitationAnalysisCarModelListExportPermissionLevel =
				protocolSecurityResolver.resolveProtocolSolicitationAnalysisCarModelListExportPermissionLevel(
						getSessionUser(),
						aScoringGroupId,
						aScoringGroupChangeRequestId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolSolicitationAnalysisCarModelListExportPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to export protocol solicitation analysis car model list!");
		}

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolSolicitationAnalysisCarModelBrowseExport(
						getSessionUser(), aScoringGroupId, aScoringGroupChangeRequestId, aFilter, aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolSolicitationAnalysisCarModelBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> fieldDefinitionList =
				resolveProtocolSolicitationAnalysisScoringLevelFieldDefinitionList(aScoringGroupId, aScoringGroupChangeRequestId);
		Set<BCnScoringGroupCarModelState> scoringGroupCarModelStateSet = resolveScoringGroupCarModelStateSet(aScoringGroupChangeRequestId);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					List<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> protocolSolicitationAnalysisCarModelFlatItemList =
							protocolDAO.getProtocolSolicitationAnalysisCarModelFlatItemList(
									aScoringGroupId, aScoringGroupChangeRequestId, scoringGroupCarModelStateSet, fieldDefinitionList, filter);

					return protocolSolicitationAnalysisCarModelFlatItemList.stream()
							.map(aProtocolSolicitationAnalysisCarModelFlatItemOTO -> convertProtocolSolicitationAnalysisCarModelItemOTO(
									aSessionUser,
									aScoringGroupChangeRequestId,
									aProtocolSolicitationAnalysisCarModelFlatItemOTO,
									fieldDefinitionList))
							.collect(Collectors.toList());
				}));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_TREE_DATA, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public BCiProtocolSolicitationAnalysisTreeDataOTO getProtocolSolicitationAnalysisTreeData(BCcDataId aScoringGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> fieldDefinitionList =
				resolveProtocolSolicitationAnalysisScoringLevelFieldDefinitionList(aScoringGroupId, null);
		Set<BCnScoringGroupCarModelState> scoringGroupCarModelStateSet = resolveScoringGroupCarModelStateSet(null);

		BCiDataFilterITO<Object> dataFilterITO = createEmptyDataFilterITO();

		List<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> protocolSolicitationAnalysisCarModelFlatItemList = protocolDAO.getProtocolSolicitationAnalysisCarModelFlatItemList(
				aScoringGroupId,
				null,
				scoringGroupCarModelStateSet,
				fieldDefinitionList,
				dataFilterITO);

		List<BCiProtocolSolicitationAnalysisTreeItemOTO> protocolSolicitationAnalysisTreeItemList =
				protocolSolicitationAnalysisCarModelFlatItemList.stream()
						.map(aProtocolSolicitationAnalysisCarModelFlatItemOTO -> convertProtocolSolicitationAnalysisTreeItemOTO(
								getSessionUser(),
								aProtocolSolicitationAnalysisCarModelFlatItemOTO,
								fieldDefinitionList
						))
						.collect(Collectors.toList());

		BCiGridConfigurationOTO gridConfigurationOTO = createProtocolSolicitationAnalysisTreeDataGridConfigurationOTO();

		BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO protocolSolicitationAnalysisCarModelGridConfigurationOTO =
				createProtocolSolicitationAnalysisCarModelGridConfigurationOTO(
						fieldDefinitionList,
						gridConfigurationOTO);

		BCigdProtocolSolicitationAnalysisTreeDataOTO protocolSolicitationAnalysisTreeDataOTO = protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisTreeDataOTO(
				new BCcgdProtocolSolicitationAnalysisTreeDataOTO(),
				protocolSolicitationAnalysisCarModelGridConfigurationOTO,
				protocolSolicitationAnalysisTreeItemList);

		return protocolSolicitationAnalysisTreeDataOTO;
	}

	private BCiDataFilterITO<Object> createEmptyDataFilterITO() {
		BCigdDataFilterITO<Object> dataFilterITO = new BCcgdDataFilterITO<>();
		dataFilterITO.setAdvancedCriteria(null);
		dataFilterITO.setFields(Collections.emptyList());
		dataFilterITO.setGridConfigCode(null);
		dataFilterITO.setIdGridConfig(null);
		dataFilterITO.setName(null);
		dataFilterITO.setRecordCount(null);
		dataFilterITO.setSimpleCriteria(null);
		dataFilterITO.setSort(null);
		dataFilterITO.setStartIndex(0);
		return dataFilterITO;
	}

	private BCiProtocolSolicitationAnalysisTreeItemOTO convertProtocolSolicitationAnalysisTreeItemOTO(
			BCiSessionUser aSessionUser,
			BCiProtocolSolicitationAnalysisCarModelFlatItemOTO aProtocolSolicitationAnalysisCarModelFlatItemOTO,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcProtocolSolicitationAnalysisMapDefinition protocolSolicitationAnalysisMapDefinition = convertProtocolSolicitationAnalysisMapDefinition(
				aSessionUser,
				null,
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelId(),
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getProtocolSolicitationAnalysisCurrentDiscountFlatCellValueMap(),
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getProtocolSolicitationAnalysisNewDiscountFlatCellValueMap(),
				aProtocolSolicitationAnalysisCarModelFlatItemOTO.getProtocolSolicitationAnalysisDataFlatCellValueOTO(),
				aFieldDefinitionList);

		BCnProtocolSolicitationAnalysisTreeItemType protocolSolicitationAnalysisTreeItemType = BCnProtocolSolicitationAnalysisTreeItemType.CAR_MODEL;

		BCiProtocolSolicitationAnalysisTreeItemOTO protocolSolicitationAnalysisCarModelItemOTO =
				protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisTreeItemOTO(
						new BCcgdProtocolSolicitationAnalysisTreeItemOTO(),
						aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelId(),
						aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelName(),
						protocolSolicitationAnalysisTreeItemType,
						aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelId(),
						aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelCode(),
						resolveIsProtocolSolicitationAnalysisTreeItemLeaf(
								protocolSolicitationAnalysisTreeItemType,
								protocolSolicitationAnalysisMapDefinition.getAnalysisManualSolicitationValueMap().values()),
						false,
						protocolSolicitationAnalysisMapDefinition.getAnalysisCurrentDiscountValueMap(),
						protocolSolicitationAnalysisMapDefinition.getAnalysisManualSolicitationValueMap(),
						protocolSolicitationAnalysisMapDefinition.getAnalysisAverageRequestedDiscountValueMap(),
						protocolSolicitationAnalysisMapDefinition.getAnalysisAverageApprovedDiscountValueMap());

		return protocolSolicitationAnalysisCarModelItemOTO;
	}

	private BCiGridConfigurationOTO createProtocolSolicitationAnalysisTreeDataGridConfigurationOTO() {
		BCigdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(null);
		gridConfigurationOTO.setRecordCount(null);
		gridConfigurationOTO.setAdvancedCriteria(null);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());
		gridConfigurationOTO.setName("Protocol Solicitation Analysis Tree Data - default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_TREE_ITEM_OTO.ITEM_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfigurationOTO.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();

		BCigdGridConfigFieldOTO field = new BCcgdGridConfigFieldOTO();
		field.setName(BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_TREE_ITEM_OTO.ITEM_NAME);
		field.setIsSelected(true);
		field.setWidth(150);
		fields.add(field);

		gridConfigurationOTO.setFields(fields);

		return gridConfigurationOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_TREE_DATA, paramName = SCORING_GROUP_ID_PARAM_NAME)
	public List<BCiProtocolSolicitationAnalysisTreeItemOTO> getProtocolSolicitationAnalysisTreeItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aCarModelId,
			BCnProtocolSolicitationAnalysisTreeItemType aParentItemType,
			BCcDataId aParentItemId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> fieldDefinitionList =
				resolveProtocolSolicitationAnalysisScoringLevelFieldDefinitionList(aScoringGroupId, null);

		BCnProtocolSolicitationAnalysisTreeItemType itemType;
		List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> protocolSolicitationAnalysisTreeFlatItemList;
		switch (aParentItemType) {
		case CAR_MODEL:
			itemType = BCnProtocolSolicitationAnalysisTreeItemType.ZONE_MANAGER_SALES_AREA;
			protocolSolicitationAnalysisTreeFlatItemList = protocolDAO.getProtocolSolicitationAnalysisZoneManagerSalesAreaTreeFlatItemList(
					aScoringGroupId,
					aCarModelId,
					fieldDefinitionList);
			break;
		case ZONE_MANAGER_SALES_AREA:
			itemType = BCnProtocolSolicitationAnalysisTreeItemType.DEALER_SALES_AREA;
			protocolSolicitationAnalysisTreeFlatItemList = protocolDAO.getProtocolSolicitationAnalysisDealerSalesAreaTreeFlatItemList(
					aScoringGroupId,
					aCarModelId,
					aParentItemId,
					fieldDefinitionList);
			break;
		case DEALER_SALES_AREA:
			itemType = BCnProtocolSolicitationAnalysisTreeItemType.DEALER;
			protocolSolicitationAnalysisTreeFlatItemList = protocolDAO.getProtocolSolicitationAnalysisDealerTreeFlatItemList(
					aScoringGroupId,
					aCarModelId,
					aParentItemId,
					fieldDefinitionList);
			break;
		case DEALER:
			itemType = BCnProtocolSolicitationAnalysisTreeItemType.DEALER_PERSON;
			protocolSolicitationAnalysisTreeFlatItemList = protocolDAO.getProtocolSolicitationAnalysisDealerPersonTreeFlatItemList(
					aScoringGroupId,
					aCarModelId,
					aParentItemId,
					fieldDefinitionList);
			break;
		case DEALER_PERSON:
			itemType = null;
			protocolSolicitationAnalysisTreeFlatItemList = Collections.emptyList();
			break;
		default:
			throw new IllegalStateException("Unexpected BCnProtocolSolicitationAnalysisTreeItemType value: " + aParentItemType);
		}

		List<BCiProtocolSolicitationAnalysisTreeItemOTO> protocolSolicitationAnalysisTreeItemList = protocolSolicitationAnalysisTreeFlatItemList.stream()
				.map(a -> {
					BCcProtocolSolicitationAnalysisMapDefinition protocolSolicitationAnalysisMapDefinition = convertProtocolSolicitationAnalysisMapDefinition(
							sessionUser,
							null,
							null,
							a.getProtocolSolicitationAnalysisCurrentDiscountFlatCellValueMap(),
							null,
							a.getProtocolSolicitationAnalysisDataFlatCellValueOTO(),
							fieldDefinitionList);

					return protocolSolicitationAnalysisTOHelper.fillProtocolSolicitationAnalysisTreeItemOTO(
							new BCcgdProtocolSolicitationAnalysisTreeItemOTO(),
							a.getItemId(),
							a.getItemName(),
							itemType,
							carModelEO.getCarModelId(),
							carModelEO.getCarModelCode(),
							resolveIsProtocolSolicitationAnalysisTreeItemLeaf(
									itemType, protocolSolicitationAnalysisMapDefinition.getAnalysisManualSolicitationValueMap().values()),
							false,
							protocolSolicitationAnalysisMapDefinition.getAnalysisCurrentDiscountValueMap(),
							protocolSolicitationAnalysisMapDefinition.getAnalysisManualSolicitationValueMap(),
							protocolSolicitationAnalysisMapDefinition.getAnalysisAverageRequestedDiscountValueMap(),
							protocolSolicitationAnalysisMapDefinition.getAnalysisAverageApprovedDiscountValueMap());
				})
				.collect(Collectors.toList());

		return protocolSolicitationAnalysisTreeItemList;
	}

	private boolean resolveIsProtocolSolicitationAnalysisTreeItemLeaf(
			BCnProtocolSolicitationAnalysisTreeItemType aProtocolSolicitationAnalysisTreeItemType,
			Collection<BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> aManualSolicitationCellValueList) {

		if (BCnProtocolSolicitationAnalysisTreeItemType.DEALER_PERSON.equals(aProtocolSolicitationAnalysisTreeItemType)) {
			return true;
		}

		boolean noChild = aManualSolicitationCellValueList.stream()
				.map(BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO::getProtocolSolicitationCount)
				.allMatch(protocolSolicitationCount -> protocolSolicitationCount == null || protocolSolicitationCount.equals(0));

		if (noChild) {
			return true;
		}

		return false;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SCORING_GROUP_CHANGE_REQUEST, paramName = "aScoringGroupChangeRequestITO.scoringGroupId")
	public BCcDataId createScoringGroupChangeRequest(BCiScoringGroupChangeRequestITO aScoringGroupChangeRequestITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupChangeRequestITO.getScoringGroupId(), LockMode.NONE);

		BCcCarModelSetEO carModelSetEO;
		if (aScoringGroupChangeRequestITO.getCarModelSetId() != null) {
			carModelSetEO = carModelDAO.getCarModelSet(aScoringGroupChangeRequestITO.getCarModelSetId(), LockMode.NONE);
			validateCarModelSet(scoringGroupEO, carModelSetEO);
		}
		else {
			carModelSetEO = scoringGroupEO.getCarModelSet();
		}

		BCcDataModificationContext dataModificationContext = createModificationContext(getSessionUser());

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = new BCcScoringGroupChangeRequestEO();
		scoringGroupChangeRequestEO.setScoringGroup(scoringGroupEO);
		scoringGroupChangeRequestEO.setCarModelSet(carModelSetEO);
		scoringGroupChangeRequestEO.setState(BCnScoringGroupChangeRequestState.IN_PROCESS);
		scoringGroupChangeRequestEO.setCreatedAt(dataModificationContext.getModificationDate());
		scoringGroupChangeRequestEO.setCreatedBy(dataModificationContext.getModificationUser());
		scoringGroupChangeRequestEO.setChangedAt(dataModificationContext.getModificationDate());
		scoringGroupChangeRequestEO.setChangedBy(dataModificationContext.getModificationUser());

		protocolDAO.insertScoringGroupChangeRequest(scoringGroupChangeRequestEO);

		return scoringGroupChangeRequestEO.getScoringGroupChangeRequestId();
	}

	private void validateCarModelSet(BCcScoringGroupEO aScoringGroupEO, BCcCarModelSetEO aCarModelSetEO) {
		boolean carModelSetValid = aCarModelSetEO.getMarketMandantId().equals(aScoringGroupEO.getMarketMandantId())
				&& (aCarModelSetEO.getCarModelSetType() == BCnCarModelType.MANUAL || aCarModelSetEO.getCarModelSetType() == BCnCarModelType.IMPORT);

		if (!carModelSetValid) {
			throw new IllegalArgumentException(String.format(
					"Car model set %s isn't available for the scoring group %s!",
					aCarModelSetEO.getCarModelSetName() + " (" + aCarModelSetEO.getYear() + ")",
					aScoringGroupEO.getScoringGroupName()));
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXECUTE_SCORING_GROUP_CHANGE_REQUEST, paramName = SCORING_GROUP_CHANGE_REQUEST_ID_PARAM_NAME)
	public BCiScoringGroupChangeRequestExecutionDataOTO getScoringGroupChangeRequestExecutionData(BCcDataId aScoringGroupChangeRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = protocolDAO.getScoringGroupChangeRequest(
				aScoringGroupChangeRequestId,
				LockMode.NONE);
		BCcScoringGroupEO scoringGroupEO = scoringGroupChangeRequestEO.getScoringGroup();

		Date minimalValidSince = resolveScoringGroupChangeRequestMinimalValidSince(scoringGroupEO);
		Date maximalValidSince = resolveScoringGroupChangeRequestMaximalValidSince(scoringGroupEO);

		Date minimalValidUntil = resolveScoringGroupChangeRequestMinimalValidUntil(scoringGroupEO);
		Date maximalValidUntil = resolveScoringGroupChangeRequestMaximalValidUntil(scoringGroupEO);

		BCiScoringGroupChangeRequestExecutionDataOTO scoringGroupChangeRequestExecutionDataOTO = protocolSolicitationAnalysisTOHelper.fillScoringGroupChangeRequestExecutionDataOTO(
				new BCcgdScoringGroupChangeRequestExecutionDataOTO(),
				scoringGroupChangeRequestEO,
				minimalValidSince,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				minimalValidUntil,
				maximalValidUntil);
		return scoringGroupChangeRequestExecutionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXECUTE_SCORING_GROUP_CHANGE_REQUEST, paramName = "aScoringGroupChangeRequestExecutionDataITO.scoringGroupChangeRequestId")
	@EntityLock(entityClass = BCcScoringGroupChangeRequestEO.class, useAuthorizationParameter = true)
	public BCiModificationResultOTO executeScoringGroupChangeRequest(BCiScoringGroupChangeRequestExecutionDataITO aScoringGroupChangeRequestExecutionDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = protocolDAO.getScoringGroupChangeRequest(
				aScoringGroupChangeRequestExecutionDataITO.getScoringGroupChangeRequestId(),
				LockMode.PESSIMISTIC_WRITE);
		scoringGroupChangeRequestEO.setChangeTimestamp(aScoringGroupChangeRequestExecutionDataITO.getChangeTimestamp());
		scoringGroupChangeRequestEO.setState(BCnScoringGroupChangeRequestState.EXECUTED);

		Date validSince = normalizeValidSince(aScoringGroupChangeRequestExecutionDataITO.getValidSince());
		Date validUntil = normalizeValidUntil(aScoringGroupChangeRequestExecutionDataITO.getValidUntil());

		validateScoringGroupChangeRequestValidityPeriod(
				scoringGroupChangeRequestEO.getScoringGroup(),
				validSince,
				validUntil);
		validateProtocolBaseConditionOverlapping(scoringGroupChangeRequestEO.getScoringGroup(), validSince, validUntil);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		protocolCoreService.executeScoringGroupChangeRequest(
				modificationContext,
				scoringGroupChangeRequestEO.getScoringGroupChangeRequestId(),
				validSince,
				validUntil);

		BCigdModificationResultOTO modificationResultOTO = protocolSolicitationAnalysisTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				null);
		return modificationResultOTO;
	}

	private void validateScoringGroupChangeRequestValidityPeriod(BCcScoringGroupEO aScoringGroupEO, Date aValidSince, Date aValidUntil) {
		Date minimalValidSince = resolveScoringGroupChangeRequestMinimalValidSince(aScoringGroupEO);
		Date maximalValidSince = resolveScoringGroupChangeRequestMaximalValidSince(aScoringGroupEO);

		validateDate(aValidSince, null, aValidUntil, "valid since");

		validateDate(aValidSince, minimalValidSince, maximalValidSince, "valid since");
		validateDate(aValidUntil, minimalValidSince, maximalValidSince, "valid since");

		Date minimalValidUntil = resolveScoringGroupChangeRequestMinimalValidUntil(aScoringGroupEO);
		Date maximalValidUntil = resolveScoringGroupChangeRequestMaximalValidUntil(aScoringGroupEO);

		validateDate(aValidUntil, minimalValidUntil, maximalValidUntil, "valid until");
		validateDate(aValidUntil, minimalValidUntil, maximalValidUntil, "valid until");

	}

	private Date resolveScoringGroupChangeRequestMinimalValidSince(BCcScoringGroupEO aScoringGroupEO) {
		return normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
	}

	private Date resolveScoringGroupChangeRequestMaximalValidSince(BCcScoringGroupEO aScoringGroupEO) {
		return null;
	}

	private Date resolveScoringGroupChangeRequestMinimalValidUntil(BCcScoringGroupEO aScoringGroupEO) {
		return aScoringGroupEO.getValidUntil();
	}

	private Date resolveScoringGroupChangeRequestMaximalValidUntil(BCcScoringGroupEO aScoringGroupEO) {
		return null;
	}

	private void validateProtocolBaseConditionOverlapping(BCcScoringGroupEO aScoringGroupEO, Date aValidSince, Date aValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = protocolDAO.getScoringGroupProtocolBaseConditionList(
				aScoringGroupEO.getScoringGroupId(),
				null,
				null,
				null,
				true);
		Set<BCcProtocolBaseConditionEO> protocolBaseConditionSet = scoringGroupProtocolBaseConditionList.stream().map(
				BCcScoringGroupProtocolBaseConditionEO::getProtocolBaseCondition).collect(
				Collectors.toSet());

		for (BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO : aScoringGroupEO.getScoringGroupProtocolTypeCollection()) {
			BCcProtocolTypeEO protocolTypeEO = scoringGroupProtocolTypeEO.getProtocolType();

			List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
					null,
					protocolTypeEO.getProtocolTypeId(),
					null,
					null,
					BCcDateRange.of(null, aValidUntil),
					BCcDateRange.of(aValidSince, null),
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null);
			protocolBaseConditionList.removeAll(protocolBaseConditionSet);

			if (!protocolBaseConditionList.isEmpty()) {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLSOLICITATIONANALYSIS_FACADE_MSG_OVERLAPPINGBASECOND),
						BCnMessageType.ERROR);
			}
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CANCEL_SCORING_GROUP_CHANGE_REQUEST, paramName = SCORING_GROUP_CHANGE_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcScoringGroupChangeRequestEO.class, useAuthorizationParameter = true)
	public void cancelScoringGroupChangeRequest(BCcDataId aScoringGroupChangeRequestId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = protocolDAO.getScoringGroupChangeRequest(
				aScoringGroupChangeRequestId,
				LockMode.NONE);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		scoringGroupChangeRequestEO.setState(BCnScoringGroupChangeRequestState.CANCELED);
		scoringGroupChangeRequestEO.setChangeTimestamp(aChangeTimestamp);
		scoringGroupChangeRequestEO.setChangedAt(modificationContext.getModificationDate());
		scoringGroupChangeRequestEO.setChangedBy(modificationContext.getModificationUser());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiScoringGroupChangeRequestCarModelModificationResultOTO modifyScoringGroupChangeRequestCarModelDiscount(
			BCcDataId aScoringGroupChangeRequestId,
			BCcDataId aScoringGroupProtocolTypeId,
			BCcDataId aCarModelId,
			BigDecimal aDiscount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel scoringGroupChangeRequestCarModelDiscountFieldModificationPermissionLevel =
				protocolSecurityResolver.resolveScoringGroupChangeRequestCarModelDiscountModificationPermissionLevel(
						sessionUser,
						aScoringGroupChangeRequestId,
						aCarModelId);

		if (!BCnPermissionLevel.ENABLED.equals(scoringGroupChangeRequestCarModelDiscountFieldModificationPermissionLevel)) {
			throw new AccessDeniedException(
					"The user is not allowed to modify the discount field of the scoring group change request car model!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = protocolDAO.getScoringGroupChangeRequest(
				aScoringGroupChangeRequestId,
				LockMode.NONE);
		BCcScoringGroupChangeRequestCarModelEO scoringGroupChangeRequestCarModelEO = protocolDAO.findScoringGroupChangeRequestCarModel(
				aScoringGroupChangeRequestId,
				aScoringGroupProtocolTypeId,
				aCarModelId);

		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = protocolDAO.getScoringGroupProtocolType(
				aScoringGroupProtocolTypeId,
				LockMode.NONE);

		BigDecimal defaultDiscount = null;

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				scoringGroupProtocolTypeEO.getProtocolType().getProtocolTypeId(),
				BCsDateTimeUtils.createCurrentDate());
		if (protocolBaseConditionEO != null) {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.findProtocolBaseConditionCarModel(
					protocolBaseConditionEO.getProtocolBaseConditionId(),
					aCarModelId);
			defaultDiscount = protocolBaseConditionCarModelEO == null ? null : protocolBaseConditionCarModelEO.getDefaultDiscount();
		}

		if (scoringGroupChangeRequestCarModelEO == null) {
			if (!BCsCommonUtils.bigDecimalsEqual(aDiscount, defaultDiscount)) {
				BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

				boolean partOfNewCarModelSet = scoringGroupChangeRequestEO.getCarModelSet().getCarModelSetItemCollection().stream()
						.anyMatch(item -> item.getCarModel().equals(carModelEO));

				if (!partOfNewCarModelSet) {
					throw new IllegalArgumentException("Car model is not part of the new car model set!");
				}

				if (!scoringGroupProtocolTypeEO.getScoringGroup().equals(scoringGroupChangeRequestEO.getScoringGroup())) {
					throw new IllegalArgumentException(
							"Scoring group protocol type and scoring group change request belong to different scoring groups!");
				}

				scoringGroupChangeRequestCarModelEO = new BCcScoringGroupChangeRequestCarModelEO();
				scoringGroupChangeRequestCarModelEO.setScoringGroupChangeRequest(scoringGroupChangeRequestEO);
				scoringGroupChangeRequestCarModelEO.setScoringGroupProtocolType(scoringGroupProtocolTypeEO);
				scoringGroupChangeRequestCarModelEO.setCarModel(carModelEO);
				scoringGroupChangeRequestCarModelEO.setDiscount(aDiscount);

				protocolDAO.insertScoringGroupChangeRequestCarModel(scoringGroupChangeRequestCarModelEO);
			}
		}
		else {
			scoringGroupChangeRequestCarModelEO.setChangeTimestamp(aChangeTimestamp);
			if (!BCsCommonUtils.bigDecimalsEqual(aDiscount, defaultDiscount)) {
				scoringGroupChangeRequestCarModelEO.setDiscount(aDiscount);
			}
			else {
				protocolDAO.deleteScoringGroupChangeRequestCarModel(scoringGroupChangeRequestCarModelEO);
			}
		}

		protocolDAO.flush();

		List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> fieldDefinitionList = resolveProtocolSolicitationAnalysisScoringLevelFieldDefinitionList(
				scoringGroupChangeRequestEO.getScoringGroup().getScoringGroupId(),
				aScoringGroupChangeRequestId);
		Set<BCnScoringGroupCarModelState> scoringGroupCarModelStateSet = resolveScoringGroupCarModelStateSet(aScoringGroupChangeRequestId);

		BCiProtocolSolicitationAnalysisCarModelFlatItemOTO protocolSolicitationAnalysisCarModelFlatItem = protocolDAO.getProtocolSolicitationAnalysisCarModelFlatItem(
				scoringGroupChangeRequestEO.getScoringGroup().getScoringGroupId(),
				aScoringGroupChangeRequestId,
				scoringGroupCarModelStateSet,
				aCarModelId,
				fieldDefinitionList);

		BCiProtocolSolicitationAnalysisCarModelItemOTO protocolSolicitationAnalysisCarModelItemOTO = convertProtocolSolicitationAnalysisCarModelItemOTO(
				sessionUser,
				aScoringGroupChangeRequestId,
				protocolSolicitationAnalysisCarModelFlatItem,
				fieldDefinitionList);

		BCnPermissionLevel scoringGroupChangeRequestExecutionPermissionLevel = protocolSecurityResolver.resolveScoringGroupChangeRequestExecutionPermissionLevel(
				sessionUser, scoringGroupChangeRequestEO.getScoringGroupChangeRequestId());

		BCiScoringGroupChangeRequestCarModelModificationResultOTO scoringGroupChangeRequestCarModelModificationResultOTO =
				protocolSolicitationAnalysisTOHelper.fillScoringGroupChangeRequestCarModelModificationResultOTO(
						new BCcgdScoringGroupChangeRequestCarModelModificationResultOTO(),
						protocolSolicitationAnalysisCarModelItemOTO,
						scoringGroupChangeRequestExecutionPermissionLevel,
						true,
						null);

		return scoringGroupChangeRequestCarModelModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.UPDATE_PROTOCOL_SOLICITATION_ANALYSIS_DATA)
	public void updateProtocolSolicitationAnalysisData() {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcDataId> activeScoringGroupIdList = protocolDAO.getScoringGroupIdList(
				true,
				BCcDateRange.of(null, currentDate),
				BCcDateRange.of(currentDate, null),
				null,
				BCnScoringGroupState.getReleasedStateSet());
		List<BCcDataId> expiredScoringGroupIdList = protocolDAO.getScoringGroupIdList(
				true,
				null,
				BCcDateRange.of(null, currentDate),
				true,
				BCnScoringGroupState.getReleasedStateSet());

		Set<BCcDataId> scoringGroupIdSet = Stream.of(activeScoringGroupIdList, expiredScoringGroupIdList)
				.flatMap(Collection::stream)
				.collect(Collectors.toSet());

		getParallelStreamProvider().executeParallelOperations(
				scoringGroupIdSet,
				aScoringGroupId -> getTransactionalConcurrencyMediator().execute(
						() -> protocolCoreService.updateProtocolSolicitationAnalysisData(aScoringGroupId),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						""), aScoringGroupId -> "Protocol solicitation analysis update for [" + aScoringGroupId + "]");

	}

	/* Support methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolSolicitationAnalysisSecurityCondition(
				getSessionUser(),
				false);
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolSolicitationAnalysisSecurityCondition(
				getSessionUser(),
				false);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableScoringGroupList(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
				aMarketId,
				aMandantId,
				null,
				true,
				null,
				null,
				null,
				List.of(BCnScoringGroupState.EXPIRED, BCnScoringGroupState.ACTIVE));

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = scoringGroupList.stream()
				.map(e -> protocolSolicitationAnalysisTOHelper.createLibraryItemOTO(e))
				.collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelSetList(BCcDataId aScoringGroupId) {

		BCiDaoManager daoManager = getDaoManager();

		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);

		List<BCcCarModelSetEO> carModelSetList = carModelDAO.getCarModelSetList(
				scoringGroupEO.getMarketMandantId(),
				null,
				null,
				BCnCarModelType.MANUAL,
				BCnCarModelType.IMPORT);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = carModelSetList.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(scoringGroupEO.getCarModelSet(), e))
				.sorted(Comparator.comparing(BCcCarModelSetEO::getYear).thenComparing(BCcCarModelSetEO::getCarModelSetName))
				.map(e -> carModelTOHelper.fillCarModelSetKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	private static final class BCcProtocolSolicitationAnalysisScoringLevelFieldDefinition
			implements BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition {

		private final BCcDataId scoringGroupProtocolTypeId;
		private final BCcDataId scoringGroupProtocolBaseConditionId;
		private final BCcDataId protocolBaseConditionId;
		private final BCcDataId protocolSolicitationAnalysisKpiId;
		private final String fieldIdent;
		private final Integer scoringLevel;
		private final Integer analysisPeriodInDays;
		private final BCnProtocolSolicitationAnalysisFieldType analysisFieldType;

		public BCcProtocolSolicitationAnalysisScoringLevelFieldDefinition(
				BCcDataId aScoringGroupProtocolTypeId,
				BCcDataId aScoringGroupProtocolBaseConditionId,
				BCcDataId aProtocolBaseConditionId,
				BCcDataId aProtocolSolicitationAnalysisKpiId,
				String aFieldIdent,
				Integer aScoringLevel,
				Integer aAnalysisPeriodInDays,
				BCnProtocolSolicitationAnalysisFieldType aAnalysisFieldType) {
			scoringGroupProtocolTypeId = aScoringGroupProtocolTypeId;
			scoringGroupProtocolBaseConditionId = aScoringGroupProtocolBaseConditionId;
			protocolBaseConditionId = aProtocolBaseConditionId;
			protocolSolicitationAnalysisKpiId = aProtocolSolicitationAnalysisKpiId;
			fieldIdent = aFieldIdent;
			scoringLevel = aScoringLevel;
			analysisPeriodInDays = aAnalysisPeriodInDays;
			analysisFieldType = aAnalysisFieldType;
		}

		/**
		 * @return the scoringGroupProtocolTypeId
		 */
		@Override
		public BCcDataId getScoringGroupProtocolTypeId() {
			return scoringGroupProtocolTypeId;
		}

		/**
		 * @return the scoringGroupProtocolBaseConditionId
		 */
		@Override
		public BCcDataId getScoringGroupProtocolBaseConditionId() {
			return scoringGroupProtocolBaseConditionId;
		}

		@Override
		public BCcDataId getProtocolBaseConditionId() {
			return protocolBaseConditionId;
		}

		/**
		 * @return the protocolSolicitationAnalysisKpiId
		 */
		@Override
		public BCcDataId getProtocolSolicitationAnalysisKpiId() {
			return protocolSolicitationAnalysisKpiId;
		}

		/**
		 * @return the fieldIdent
		 */
		@Override
		public String getFieldIdent() {
			return fieldIdent;
		}

		/**
		 * @return the scoringLevel
		 */
		@Override
		public Integer getScoringLevel() {
			return scoringLevel;
		}

		/**
		 * @return the analysisPeriodInDays
		 */
		@Override
		public Integer getAnalysisPeriodInDays() {
			return analysisPeriodInDays;
		}

		/**
		 * @return the analysisFieldType
		 */
		@Override
		public BCnProtocolSolicitationAnalysisFieldType getAnalysisFieldType() {
			return analysisFieldType;
		}
	}

	private static final class BCcProtocolSolicitationAnalysisMapDefinition {

		private final Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> analysisCurrentDiscountValueMap;
		private final Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> analysisManualSolicitationValueMap;
		private final Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> analysisAverageRequestedDiscountValueMap;
		private final Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> analysisAverageApprovedDiscountValueMap;
		private final Map<String, BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO> analysisNewDiscountValueMap;

		public BCcProtocolSolicitationAnalysisMapDefinition(
				Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisCurrentDiscountValueMap,
				Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> aAnalysisManualSolicitationValueMap,
				Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageRequestedDiscountValueMap,
				Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageApprovedDiscountValueMap,
				Map<String, BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO> aAnalysisNewDiscountValueMap) {
			analysisCurrentDiscountValueMap = aAnalysisCurrentDiscountValueMap;
			analysisManualSolicitationValueMap = aAnalysisManualSolicitationValueMap;
			analysisAverageRequestedDiscountValueMap = aAnalysisAverageRequestedDiscountValueMap;
			analysisAverageApprovedDiscountValueMap = aAnalysisAverageApprovedDiscountValueMap;
			analysisNewDiscountValueMap = aAnalysisNewDiscountValueMap;
		}

		/**
		 * @return the analysisCurrentDiscountValueMap
		 */
		public Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> getAnalysisCurrentDiscountValueMap() {
			return analysisCurrentDiscountValueMap;
		}

		/**
		 * @return the analysisManualSolicitationValueMap
		 */
		public Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> getAnalysisManualSolicitationValueMap() {
			return analysisManualSolicitationValueMap;
		}

		/**
		 * @return the analysisAverageRequestedDiscountValueMap
		 */
		public Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> getAnalysisAverageRequestedDiscountValueMap() {
			return analysisAverageRequestedDiscountValueMap;
		}

		/**
		 * @return the analysisAverageApprovedDiscountValueMap
		 */
		public Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> getAnalysisAverageApprovedDiscountValueMap() {
			return analysisAverageApprovedDiscountValueMap;
		}

		/**
		 * @return the analysisNewDiscountValueMap
		 */
		public Map<String, BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO> getAnalysisNewDiscountValueMap() {
			return analysisNewDiscountValueMap;
		}
	}

}