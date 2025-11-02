package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.NotImplementedException;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnLotteryRestrictionGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSpinningWheelPeriodGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSpinningWheelPrizeCategoryGridViewType;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiSpinningWheelConfigurationSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.lottery.spinningwheel.BCiSpinningWheelCoreService;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiChangedLotteryRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiLotteryRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiLotteryRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiNewLotteryRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelPeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelPeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelPeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelPeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelPrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelPrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiCopiedSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCnSpinningWheelImageFieldType;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSpinningWheelDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCcSpinningWheelConfigurationFacade}
 * </p>
 * <p>
 * Description: Spinning wheel configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 14:20
 */
@Service
public class BCcSpinningWheelConfigurationFacade extends BCcCommonFacade implements BCiSpinningWheelConfigurationFacade {

	private static final String COMPETITION_ID_PARAM_NAME = "aCompetitionId";
	private static final String SPINNING_WHEEL_PERIOD_ID_PARAM_NAME = "aSpinningWheelPeriodId";
	private static final String SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME = "aSpinningWheelPrizeCategoryId";
	private static final String SPINNING_WHEEL_PRIZE_PARAMETER_ID_PARAM_NAME = "aSpinningWheelPrizeParameterId";
	private static final String LOTTERY_RESTRICTION_ID_PARAM_NAME = "aLotteryRestrictionId";
	private static final int MINIMAL_NO_PRIZE_COUNT_FACTOR = 3;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiSpinningWheelConfigurationSecurityResolver spinningWheelConfigurationSecurityResolver;

	@Autowired
	private BCcSpinningWheelConfigurationTOHelper spinningWheelConfigurationTOHelper;

	@Autowired
	private BCiSpinningWheelCoreService spinningWheelCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_CONFIGURATION, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSpinningWheelConfigurationUrl(BCcDataId aCompetitionId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_CONFIGURATION, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSpinningWheelConfigurationViewOTO getSpinningWheelConfigurationView(BCcDataId aCompetitionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();

		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCnPermissionLevel spinningWheelPeriodListViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);
		BCnPermissionLevel lotteryRestrictionListViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveLotteryRestrictionListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);

		BCiSpinningWheelConfigurationViewOTO spinningWheelConfigurationViewOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelConfigurationViewOTO(
				new BCcgdSpinningWheelConfigurationViewOTO(),
				competitionEO,
				spinningWheelPeriodListViewingPermissionLevel,
				lotteryRestrictionListViewingPermissionLevel);

		return spinningWheelConfigurationViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PERIOD_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSpinningWheelPeriodBrowseViewOTO getSpinningWheelPeriodBrowseView(
			BCcDataId aCompetitionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();

		BCcDataId lotteryId = resolveSpinningWheelLotteryId(aCompetitionId);

		List<BCiSpinningWheelPeriodItemOTO> spinningWheelPeriodItemList = spinningWheelDAO.getSpinningWheelPeriodItemList(
				lotteryId,
				aDataFilter);
		Long count = spinningWheelDAO.getSpinningWheelPeriodCount(lotteryId, aDataFilter);

		BCnPermissionLevel spinningWheelPeriodCreationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodCreationPermissionLevel(
				sessionUser,
				aCompetitionId);
		BCnPermissionLevel spinningWheelPeriodCopyingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodCopyingPermissionLevel(
				sessionUser,
				aCompetitionId);

		BCiSpinningWheelPeriodBrowseViewOTO spinningWheelPeriodBrowseViewOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelPeriodBrowseViewOTO(
				new BCcgdSpinningWheelPeriodBrowseViewOTO(),
				spinningWheelPeriodItemList,
				count,
				spinningWheelPeriodCreationPermissionLevel,
				spinningWheelPeriodCopyingPermissionLevel);

		return spinningWheelPeriodBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PERIOD_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySpinningWheelPeriodGridConfiguration(
			BCcDataId aCompetitionId,
			BCnSpinningWheelPeriodGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PERIOD_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSpinningWheelPeriodBrowseExportAsyncProcess(
			BCcDataId aCompetitionId,
			BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSpinningWheelPeriodBrowseExport(aCompetitionId, aFilter, processTask));
		return pId;
	}

	private BCcDataId createSpinningWheelPeriodBrowseExport(
			BCcDataId aCompetitionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId lotteryId = resolveSpinningWheelLotteryId(aCompetitionId);
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSpinningWheelDAO().getSpinningWheelPeriodItemList(lotteryId, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PERIOD, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiSpinningWheelPeriodDetailOTO getSpinningWheelPeriodDetail(BCcDataId aSpinningWheelPeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(aSpinningWheelPeriodId, LockMode.NONE);

		BCiSpinningWheelPeriodExtraSecurityActionOTO spinningWheelPeriodExtraSecurityActionOTO = resolveSpinningWheelExtraSecurityAction(
				sessionUser,
				spinningWheelPeriodEO);

		BCnPermissionLevel spinningWheelPeriodDeletionPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodDeletionPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPeriodPublicationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodPublicationPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPeriodWithdrawalPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodWithdrawalPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPeriodValidationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodValidationPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPeriodBaseDataViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodBaseDataViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);
		BCnPermissionLevel spinningWheelRulesDefinitionDataViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelRulesDefinitionDataViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPrizeCategoryListViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeCategoryListViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPreviewViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPreviewViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);

		BCiSpinningWheelPeriodDetailOTO spinningWheelPeriodDetailOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelPeriodDetailOTO(
				new BCcgdSpinningWheelPeriodDetailOTO(),
				spinningWheelPeriodEO,
				spinningWheelPeriodExtraSecurityActionOTO,
				spinningWheelPeriodDeletionPermissionLevel,
				spinningWheelPeriodPublicationPermissionLevel,
				spinningWheelPeriodWithdrawalPermissionLevel,
				spinningWheelPeriodValidationPermissionLevel,
				spinningWheelPeriodBaseDataViewingPermissionLevel,
				spinningWheelRulesDefinitionDataViewingPermissionLevel,
				spinningWheelPrizeCategoryListViewingPermissionLevel,
				spinningWheelPreviewViewingPermissionLevel);

		return spinningWheelPeriodDetailOTO;
	}

	private BCiSpinningWheelPeriodExtraSecurityActionOTO resolveSpinningWheelExtraSecurityAction(
			BCiSessionUser aSessionUser,
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO) {

		BCcDataId spinningWheelPeriodId = aSpinningWheelPeriodEO.getLotteryPeriodId();

		BCnPermissionLevel spinningWheelDrawReportGenerationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelDrawReportGenerationPermissionLevel(
				aSessionUser,
				spinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPrizeOverviewReportGenerationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeOverviewReportGenerationPermissionLevel(
				aSessionUser,
				spinningWheelPeriodId);
		BCnPermissionLevel spinningWheelDailyOverviewReportGenerationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelDailyOverviewReportGenerationPermissionLevel(
				aSessionUser,
				spinningWheelPeriodId);
		BCnPermissionLevel spinningWheelSalesmanReportGenerationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelSalesmanReportGenerationPermissionLevel(
				aSessionUser,
				spinningWheelPeriodId);

		BCnPermissionLevel spinningWheelPrizesDistributionPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveNewSpinningWheelPrizesDistributionPermissionLevel(
				aSessionUser,
				spinningWheelPeriodId);
		BCnPermissionLevel spinningWheelPrizesRedistributionPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveAllSpinningWheelPrizesRedistributionPermissionLevel(
				aSessionUser,
				spinningWheelPeriodId);

		boolean showExtraAction = Stream.of(
						spinningWheelDrawReportGenerationPermissionLevel,
						spinningWheelPrizeOverviewReportGenerationPermissionLevel,
						spinningWheelDailyOverviewReportGenerationPermissionLevel,
						spinningWheelSalesmanReportGenerationPermissionLevel,
						spinningWheelPrizesDistributionPermissionLevel,
						spinningWheelPrizesRedistributionPermissionLevel)
				.anyMatch(e -> !BCnPermissionLevel.HIDDEN.equals(e));

		BCiSpinningWheelPeriodExtraSecurityActionOTO spinningWheelPeriodExtraSecurityActionOTO = showExtraAction
				? spinningWheelConfigurationTOHelper.fillSpinningWheelPeriodExtraSecurityActionOTO(
				new BCcgdSpinningWheelPeriodExtraSecurityActionOTO(),
				spinningWheelDrawReportGenerationPermissionLevel,
				spinningWheelPrizeOverviewReportGenerationPermissionLevel,
				spinningWheelDailyOverviewReportGenerationPermissionLevel,
				spinningWheelSalesmanReportGenerationPermissionLevel,
				spinningWheelPrizesDistributionPermissionLevel,
				spinningWheelPrizesRedistributionPermissionLevel)
				: null;

		return spinningWheelPeriodExtraSecurityActionOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PERIOD, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSpinningWheelPeriodDetailOTO getSpinningWheelPeriodDetailForNewPeriod(BCcDataId aCompetitionId) {

		BCnPermissionLevel spinningWheelPeriodDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel spinningWheelPeriodPublicationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel spinningWheelPeriodWithdrawalPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel spinningWheelPeriodValidationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel spinningWheelPeriodBaseDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel spinningWheelRulesDefinitionDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel spinningWheelPrizeCategoryListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel spinningWheelPreviewViewingPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiSpinningWheelPeriodDetailOTO spinningWheelPeriodDetailOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelPeriodDetailOTOForNewPeriod(
				new BCcgdSpinningWheelPeriodDetailOTO(),
				spinningWheelPeriodDeletionPermissionLevel,
				spinningWheelPeriodPublicationPermissionLevel,
				spinningWheelPeriodWithdrawalPermissionLevel,
				spinningWheelPeriodValidationPermissionLevel,
				spinningWheelPeriodBaseDataViewingPermissionLevel,
				spinningWheelRulesDefinitionDataViewingPermissionLevel,
				spinningWheelPrizeCategoryListViewingPermissionLevel,
				spinningWheelPreviewViewingPermissionLevel);

		return spinningWheelPeriodDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PERIOD, paramName = "aNewSpinningWheelPeriodITO.competitionId")
	public BCcDataId createSpinningWheelPeriod(BCiNewSpinningWheelPeriodITO aNewSpinningWheelPeriodITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();

		BCcDataId lotteryId = resolveSpinningWheelLotteryId(aNewSpinningWheelPeriodITO.getCompetitionId());
		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(lotteryId, LockMode.PESSIMISTIC_WRITE);

		BCcLotteryPeriodEO lotteryPeriodEO = new BCcLotteryPeriodEO();
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = new BCcSpinningWheelPeriodEO();

		lotteryPeriodEO.setLottery(lotteryEO);
		lotteryPeriodEO.setNoPrizeCount(0);

		spinningWheelPeriodEO.setLotteryPeriod(lotteryPeriodEO);
		spinningWheelPeriodEO.setSpinningWheelPeriodState(BCnSpinningWheelPeriodState.INVALID);
		spinningWheelPeriodEO.setCoinsPerAttempt(1);
		spinningWheelPeriodEO.setExtraCoinsPerExtraAttempt(1);
		spinningWheelPeriodEO.setMinimalCoinsForWin(0);
		spinningWheelPeriodEO.setMinimalNoWinningDraws(0);

		updateSpinningWheelPeriodData(sessionUser, spinningWheelPeriodEO, aNewSpinningWheelPeriodITO);

		lotteryPeriodEO = lotteryDAO.insertLotteryPeriod(lotteryPeriodEO);
		spinningWheelPeriodEO.setLotteryPeriod(lotteryPeriodEO);

		spinningWheelPeriodEO = spinningWheelDAO.insertSpinningWheelPeriod(spinningWheelPeriodEO);

		return spinningWheelPeriodEO.getLotteryPeriodId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.COPY_SPINNING_WHEEL_PERIOD, paramName = "aCopiedSpinningWheelPeriodITO.competitionId")
	public BCcDataId copySpinningWheelPeriod(BCiCopiedSpinningWheelPeriodITO aCopiedSpinningWheelPeriodITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(
				aCopiedSpinningWheelPeriodITO.getSpinningWheelPeriodId(),
				LockMode.NONE);
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCopiedSpinningWheelPeriodITO.getCompetitionId(), LockMode.NONE);
		BCcDataId lotteryId = resolveSpinningWheelLotteryId(aCopiedSpinningWheelPeriodITO.getCompetitionId());
		Date validSince = aCopiedSpinningWheelPeriodITO.getValidSince();
		Date validUntil = aCopiedSpinningWheelPeriodITO.getValidUntil();

		if (BCnSpinningWheelPeriodState.INVALID.equals(spinningWheelPeriodEO.getSpinningWheelPeriodState())) {
			throw new IllegalArgumentException(
					"Invalid spinning wheel period cant be copied [" + spinningWheelPeriodEO.getLotteryPeriodId() + "]");
		}

		validateSpinningWheelPeriod(null, competitionEO, lotteryId, validSince, validUntil);
		validateSpinningWheelPeriodName(null, lotteryId, aCopiedSpinningWheelPeriodITO.getPeriodName());

		BCcDataId copiedSpinningWheelPeriodId = spinningWheelCoreService.copySpinningWheelPeriod(
				spinningWheelPeriodEO.getLotteryPeriodId(),
				lotteryId,
				aCopiedSpinningWheelPeriodITO.getPeriodName(),
				validSince,
				validUntil);

		spinningWheelDAO.flush();

		BCcSpinningWheelPeriodEO copiedSpinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(
				copiedSpinningWheelPeriodId,
				LockMode.PESSIMISTIC_WRITE);
		updateSpinningWheelPeriodState(copiedSpinningWheelPeriodEO, null);

		return copiedSpinningWheelPeriodId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.DELETE_SPINNING_WHEEL_PERIOD, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public void deleteSpinningWheelPeriod(BCcDataId aSpinningWheelPeriodId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(
				aSpinningWheelPeriodId,
				LockMode.PESSIMISTIC_WRITE);
		BCcLotteryPeriodEO lotteryPeriodEO = spinningWheelPeriodEO.getLotteryPeriod();
		spinningWheelPeriodEO.setChangeTimestamp(aChangeTimestamp);

		spinningWheelDAO.deleteSpinningWheelPeriod(spinningWheelPeriodEO);
		lotteryDAO.deleteLotteryPeriod(lotteryPeriodEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.PUBLISH_SPINNING_WHEEL_PERIOD, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public void publishSpinningWheelPeriod(BCcDataId aSpinningWheelPeriodId, Long aChangeTimestamp) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.WITHDRAW_SPINNING_WHEEL_PERIOD, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public void withdrawSpinningWheelPeriod(BCcDataId aSpinningWheelPeriodId, Long aChangeTimestamp) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VALIDATE_SPINNING_WHEEL_PERIOD, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiMessageOTO validateSpinningWheelPeriod(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PERIOD_BASE_DATA, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiSpinningWheelPeriodBaseDataOTO getSpinningWheelPeriodBaseData(BCcDataId aSpinningWheelPeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(aSpinningWheelPeriodId, LockMode.NONE);

		BCnPermissionLevel spinningWheelPeriodBaseDataModificationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPeriodBaseDataModificationPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);

		BCiSpinningWheelPeriodBaseDataOTO spinningWheelPeriodBaseDataOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelPeriodBaseDataOTO(
				new BCcgdSpinningWheelPeriodBaseDataOTO(),
				spinningWheelPeriodEO,
				spinningWheelPeriodBaseDataModificationPermissionLevel);

		return spinningWheelPeriodBaseDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PERIOD, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSpinningWheelPeriodBaseDataOTO getSpinningWheelPeriodBaseDataForNewPeriod(BCcDataId aCompetitionId) {

		BCiSpinningWheelPeriodBaseDataOTO spinningWheelPeriodBaseDataOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelPeriodBaseDataOTOForNewPeriod(
				new BCcgdSpinningWheelPeriodBaseDataOTO(),
				BCnPermissionLevel.ENABLED);

		return spinningWheelPeriodBaseDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.MODIFY_SPINNING_WHEEL_PERIOD_BASE_DATA, paramName = "aChangedSpinningWheelPeriodITO.spinningWheelPeriodId")
	public void modifySpinningWheelPeriodBaseData(BCiChangedSpinningWheelPeriodBaseDataITO aChangedSpinningWheelPeriodITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(
				aChangedSpinningWheelPeriodITO.getSpinningWheelPeriodId(),
				LockMode.PESSIMISTIC_WRITE);

		updateSpinningWheelPeriodData(getSessionUser(), spinningWheelPeriodEO, aChangedSpinningWheelPeriodITO);
		spinningWheelPeriodEO.setChangeTimestamp(aChangedSpinningWheelPeriodITO.getChangeTimestamp());

		updateSpinningWheelPeriodState(spinningWheelPeriodEO, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_RULES_DEFINITION_DATA, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiSpinningWheelRulesDefinitionDataOTO getSpinningWheelRulesDefinitionData(BCcDataId aSpinningWheelPeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(aSpinningWheelPeriodId, LockMode.NONE);

		Integer minimalNoPrizeCount = calculateMinimalNoPrizeCount(spinningWheelPeriodEO.getLotteryPeriodId());
		BCnPermissionLevel spinningWheelRulesDefinitionDataModificationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelRulesDefinitionDataModificationPermissionLevel(
				sessionUser,
				aSpinningWheelPeriodId);

		BCiSpinningWheelRulesDefinitionDataOTO spinningWheelRulesDefinitionDataOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelRulesDefinitionDataOTO(
				new BCcgdSpinningWheelRulesDefinitionDataOTO(),
				spinningWheelPeriodEO,
				minimalNoPrizeCount,
				spinningWheelRulesDefinitionDataModificationPermissionLevel);

		return spinningWheelRulesDefinitionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.MODIFY_SPINNING_WHEEL_RULES_DEFINITION_DATA, paramName = "aSpinningWheelRulesDefinitionDataITO.spinningWheelPeriodId")
	public void modifySpinningWheelRulesDefinitionData(BCiSpinningWheelRulesDefinitionDataITO aSpinningWheelRulesDefinitionDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(
				aSpinningWheelRulesDefinitionDataITO.getSpinningWheelPeriodId(),
				LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = spinningWheelPeriodEO.getLotteryPeriod();

		validateNoPrizeCount(lotteryPeriodEO.getLotteryPeriodId(), aSpinningWheelRulesDefinitionDataITO.getNoPrizeCount(), (aMessage) -> {
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SPININGWHEEL_CONFIG_SPINNING_WHEEL_RULES_DEFINITION_DATA_OTO.NO_PRIZE_COUNT,
					aMessage,
					BCnMessageType.ERROR);
		});

		spinningWheelPeriodEO.setMaximalDrawsPerDay(aSpinningWheelRulesDefinitionDataITO.getMaximalDrawsPerDay());
		spinningWheelPeriodEO.setMaximalWonPrizes(aSpinningWheelRulesDefinitionDataITO.getMaximalWonPrizes());
		spinningWheelPeriodEO.setCoinsPerAttempt(aSpinningWheelRulesDefinitionDataITO.getCoinsPerAttempt());
		spinningWheelPeriodEO.setMinimalCoinsForWin(aSpinningWheelRulesDefinitionDataITO.getMinimalCoinsForWin());
		spinningWheelPeriodEO.setMinimalNoWinningDraws(aSpinningWheelRulesDefinitionDataITO.getMinimalNoWinningDraws());

		spinningWheelPeriodEO.setForceDirty(true);
		spinningWheelPeriodEO.setChangeTimestamp(aSpinningWheelRulesDefinitionDataITO.getChangeTimestamp());

		lotteryPeriodEO.setNoPrizeCount(aSpinningWheelRulesDefinitionDataITO.getNoPrizeCount());

		updateSpinningWheelPeriodState(spinningWheelPeriodEO, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_LIST, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeCategoryBrowseViewOTO getSpinningWheelPrizeCategoryBrowseView(
			BCcDataId aSpinningWheelPeriodId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();

		List<BCiSpinningWheelPrizeCategoryItemOTO> spinningWheelPrizeCategoryItemList = spinningWheelDAO.getSpinningWheelPrizeCategoryItemList(
				aSpinningWheelPeriodId,
				aDataFilter);
		Long totalCount = spinningWheelDAO.getSpinningWheelPrizeCategoryCount(aSpinningWheelPeriodId, aDataFilter);

		BCnPermissionLevel spinningWheelPrizeCategoryCreationPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeCategoryCreationPermissionLevel(
				getSessionUser(),
				aSpinningWheelPeriodId);

		BCiSpinningWheelPrizeCategoryBrowseViewOTO spinningWheelPrizeCategoryBrowseViewOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelPrizeCategoryBrowseViewOTO(
				new BCcgdSpinningWheelPrizeCategoryBrowseViewOTO(),
				spinningWheelPrizeCategoryItemList,
				totalCount,
				spinningWheelPrizeCategoryCreationPermissionLevel);

		return spinningWheelPrizeCategoryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_LIST, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySpinningWheelPrizeCategoryGridConfiguration(
			BCcDataId aSpinningWheelPeriodId,
			BCnSpinningWheelPrizeCategoryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_LIST, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public String getSpinningWheelPrizeCategoryBrowseExportAsyncProcess(BCcDataId aSpinningWheelPeriodId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSpinningWheelPrizeCategoryBrowseExport(aSpinningWheelPeriodId, aFilter, processTask));
		return pId;
	}

	private BCcDataId createSpinningWheelPrizeCategoryBrowseExport(
			BCcDataId aSpinningWheelPeriodId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSpinningWheelDAO().getSpinningWheelPrizeCategoryItemList(
						aSpinningWheelPeriodId,
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeCategoryDetailOTO getSpinningWheelPrizeCategoryDetail(BCcDataId aSpinningWheelPrizeCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSpinningWheelPrizeCategoryId, LockMode.NONE);

		BCnPermissionLevel spinningWheelPrizeCategoryDeletionPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeCategoryDeletionPermissionLevel(
				sessionUser,
				aSpinningWheelPrizeCategoryId);
		BCnPermissionLevel spinningWheelPrizeCategoryBaseDataViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeCategoryBaseDataViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPrizeCategoryId);
		BCnPermissionLevel spinningWheelPrizeCategorySettingsDataViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeCategorySettingsDataViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPrizeCategoryId);
		BCnPermissionLevel spinningWheelPrizeCategoryMonetaryDataViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeCategoryMonetaryDataViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPrizeCategoryId);
		BCnPermissionLevel spinningWheelPrizeParameterListViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelPrizeParameterListViewingPermissionLevel(
				sessionUser,
				aSpinningWheelPrizeCategoryId);

		BCiSpinningWheelPrizeCategoryDetailOTO spinningWheelPrizeCategoryDetailOTO = spinningWheelConfigurationTOHelper.fillSpinningWheelPrizeCategoryDetailOTO(
				new BCcgdSpinningWheelPrizeCategoryDetailOTO(),
				lotteryPrizeCategoryEO,
				spinningWheelPrizeCategoryDeletionPermissionLevel,
				spinningWheelPrizeCategoryBaseDataViewingPermissionLevel,
				spinningWheelPrizeCategorySettingsDataViewingPermissionLevel,
				spinningWheelPrizeCategoryMonetaryDataViewingPermissionLevel,
				spinningWheelPrizeParameterListViewingPermissionLevel);

		return spinningWheelPrizeCategoryDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PRIZE_CATEGORY, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeCategoryDetailOTO getSpinningWheelPrizeCategoryDetailForNewCategory(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PRIZE_CATEGORY, paramName = "aNewSpinningWheelPrizeCategoryITO.spinningWheelPeriodId")
	public BCcDataId createSpinningWheelPrizeCategory(BCiNewSpinningWheelPrizeCategoryITO aNewSpinningWheelPrizeCategoryITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.DELETE_SPINNING_WHEEL_PRIZE_CATEGORY, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public void deleteSpinningWheelPrizeCategory(BCcDataId aSpinningWheelPrizeCategoryId, Long aChangeTimestamp) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeCategoryBaseDataOTO getSpinningWheelPrizeCategoryBaseData(BCcDataId aSpinningWheelPrizeCategoryId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PRIZE_CATEGORY, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeCategoryBaseDataOTO getSpinningWheelPrizeCategoryBaseDataForNewCategory(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_BASE_DATA, paramName = "aChangedSpinningWheelPrizeCategoryBaseDataITO.spinningWheelPrizeCategoryId")
	public void modifySpinningWheelPrizeCategoryBaseData(BCiChangedSpinningWheelPrizeCategoryBaseDataITO aChangedSpinningWheelPrizeCategoryBaseDataITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_MONETARY_DATA, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeCategoryMonetaryDataOTO getSpinningWheelPrizeCategoryMonetaryData(BCcDataId aSpinningWheelPrizeCategoryId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_MONETARY_DATA, paramName = "aSpinningWheelPrizeCategoryMonetaryDataITO.spinningWheelPrizeCategoryId")
	public void modifySpinningWheelPrizeCategoryMonetaryData(BCiSpinningWheelPrizeCategoryMonetaryDataITO aSpinningWheelPrizeCategoryMonetaryDataITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_SETTINGS_DATA, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeCategorySettingsDataOTO getSpinningWheelPrizeCategorySettingsData(BCcDataId aSpinningWheelPrizeCategoryId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_SETTINGS_DATA, paramName = "aSpinningWheelPrizeCategorySettingsDataITO.spinningWheelPrizeCategoryId")
	public void modifySpinningWheelPrizeCategorySettingsData(BCiSpinningWheelPrizeCategorySettingsDataITO aSpinningWheelPrizeCategorySettingsDataITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	/* Spinning wheel prize parameter */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER_LIST, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeParameterBrowseViewOTO getSpinningWheelPrizeParameterBrowseView(
			BCcDataId aSpinningWheelPrizeCategoryId,
			BCiDataFilterITO<?> aDataFilter) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER_LIST, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySpinningWheelPrizeParameterGridConfiguration(
			BCcDataId aSpinningWheelPrizeCategoryId,
			BCnSpinningWheelPrizeCategoryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER_LIST, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public String getSpinningWheelPrizeParameterBrowseExportAsyncProcess(
			BCcDataId aSpinningWheelPrizeCategoryId,
			BCiExportDataFilterITO<?> aFilter) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER_LIST, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCcDataId getSpinningWheelPrizeParameterBrowseExport(BCcDataId aSpinningWheelPrizeCategoryId, BCiExportDataFilterITO<?> aFilter) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER, paramName = SPINNING_WHEEL_PRIZE_PARAMETER_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeParameterDetailOTO getSpinningWheelPrizeParameterDetail(BCcDataId aSpinningWheelPrizeParameterId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PRIZE_PARAMETER, paramName = SPINNING_WHEEL_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSpinningWheelPrizeParameterDetailOTO getSpinningWheelPrizeParameterDetailForNewParameter(BCcDataId aSpinningWheelPrizeCategoryId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_SPINNING_WHEEL_PRIZE_PARAMETER, paramName = "aNewSpinningWheelPrizeParameterITO.spinningWheelPrizeCategoryId")
	public BCcDataId createSpinningWheelPrizeParameter(BCiNewSpinningWheelPrizeParameterITO aNewSpinningWheelPrizeParameterITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.MODIFY_SPINNING_WHEEL_PRIZE_PARAMETER, paramName = "aChangedSpinningWheelPrizeParameterITO.spinningWheelPrizeParameterId")
	public void modifySpinningWheelPrizeParameter(BCiChangedSpinningWheelPrizeParameterITO aChangedSpinningWheelPrizeParameterITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.DELETE_SPINNING_WHEEL_PRIZE_PARAMETER, paramName = SPINNING_WHEEL_PRIZE_PARAMETER_ID_PARAM_NAME)
	public void deleteSpinningWheelPrizeParameter(BCcDataId aSpinningWheelPrizeParameterId, Long aChangeTimestamp) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_DRAW_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCcDataId getSpinningWheelDrawReport(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_DRAW_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public String getSpinningWheelDrawReportAsyncProcess(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_PRIZE_OVERVIEW_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCcDataId getSpinningWheelPrizeOverviewReport(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_PRIZE_OVERVIEW_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public String getSpinningWheelPrizeOverviewReportAsyncProcess(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_DAILY_OVERVIEW_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCcDataId getSpinningWheelDailyOverviewReport(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_DAILY_OVERVIEW_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public String getSpinningWheelDailyOverviewReportAsyncProcess(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_SALESMAN_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public BCcDataId getSpinningWheelSalesmanReport(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.GENERATE_SPINNING_WHEEL_SALESMAN_REPORT, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public String getSpinningWheelSalesmanReportAsyncProcess(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.DISTRIBUTE_NEW_SPINNING_WHEEL_PRIZES, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public String getDistributeNewSpinningWheelPrizesAsyncProcess(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.REDISTRIBUTE_ALL_SPINNING_WHEEL_PRIZES, paramName = SPINNING_WHEEL_PERIOD_ID_PARAM_NAME)
	public String getRedistributeAllSpinningWheelPrizesAsyncProcess(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	/* Lottery restriction */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_LOTTERY_RESTRICTION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiLotteryRestrictionBrowseViewOTO getLotteryRestrictionBrowseView(
			BCcDataId aCompetitionId,
			BCiDataFilterITO<?> aDataFilter) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_LOTTERY_RESTRICTION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyLotteryRestrictionGridConfiguration(
			BCcDataId aCompetitionId,
			BCnLotteryRestrictionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_LOTTERY_RESTRICTION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getLotteryRestrictionBrowseExportAsyncProcess(BCcDataId aCompetitionId, BCiExportDataFilterITO<?> aFilter) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_LOTTERY_RESTRICTION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCcDataId getLotteryRestrictionBrowseExport(BCcDataId aCompetitionId, BCiExportDataFilterITO<?> aFilter) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.VIEW_LOTTERY_RESTRICTION, paramName = LOTTERY_RESTRICTION_ID_PARAM_NAME)
	public BCiLotteryRestrictionDetailOTO getLotteryRestrictionDetail(BCcDataId aLotteryRestrictionId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_LOTTERY_RESTRICTION, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiLotteryRestrictionDetailOTO getLotteryRestrictionDetailForNewRestriction(BCcDataId aCompetitionId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.CREATE_LOTTERY_RESTRICTION, paramName = "aNewLotteryRestrictionITO.competitionId")
	public BCcDataId createLotteryRestriction(BCiNewLotteryRestrictionITO aNewLotteryRestrictionITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.MODIFY_LOTTERY_RESTRICTION, paramName = "aChangedLotteryRestrictionITO.lotteryRestrictionId")
	public void modifyLotteryRestriction(BCiChangedLotteryRestrictionITO aChangedLotteryRestrictionITO) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SPINNING_WHEEL_CONFIGURATION_SECURITY_ACTION.DELETE_LOTTERY_RESTRICTION, paramName = LOTTERY_RESTRICTION_ID_PARAM_NAME)
	public void deleteLotteryRestriction(BCcDataId aLotteryRestrictionId, Long aChangeTimestamp) {

		throw new NotImplementedException("Not yet implemented!");
	}

	/* Support methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelRestrictionSalesmanList(String aSearchPattern) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelRestrictionPeriodList(BCcDataId aCompetitionId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelRestrictionPrizeCategoryList(BCcDataId aSpinningWheelPeriodId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelImageList(
			BCcDataId aSpinningWheelPeriodId,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelCopyingCompetitionList() {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelCopyingPeriodList(BCcDataId aCompetitionId) {

		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiSpinningWheelImageFieldKeyValueOTO uploadSpinningWheelImage(
			BCiDocumentITO aNewImageITO,
			BCnSpinningWheelImageFieldType aFieldType) {

		throw new NotImplementedException("Not yet implemented!");
	}

	private void updateSpinningWheelPeriodState(
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO,
			BCnSpinningWheelPeriodState aNewState) {

		BCnSpinningWheelPeriodState oldState = aSpinningWheelPeriodEO.getSpinningWheelPeriodState();
		BCnSpinningWheelPeriodState newState = aNewState == null
				? resolveSpinningWheelPeriodState(aSpinningWheelPeriodEO.getSpinningWheelPeriodState())
				: resolveSpinningWheelPeriodState(aNewState);

		if (BCnSpinningWheelPeriodState.PUBLISHED.equals(newState) || BCnSpinningWheelPeriodState.PUBLISHED.equals(oldState)) {
			competitionProviders.invalidate();
		}

		aSpinningWheelPeriodEO.setSpinningWheelPeriodState(newState);
	}

	private BCnSpinningWheelPeriodState resolveSpinningWheelPeriodState(BCnSpinningWheelPeriodState aSuggestedState) {

		BCnSpinningWheelPeriodState newState;
		if (BCnSpinningWheelPeriodState.INVALID.equals(aSuggestedState)) {
			newState = BCnSpinningWheelPeriodState.PREVIEW;
		}
		else if (BCnSpinningWheelPeriodState.PREVIEW.equals(aSuggestedState)) {
			newState = BCnSpinningWheelPeriodState.PREVIEW;
		}
		else if (BCnSpinningWheelPeriodState.PUBLISHED.equals(aSuggestedState)) {
			newState = aSuggestedState;
		}
		else {
			throw new IllegalStateException("Unsupported spinning wheel period state");
		}

		return newState;
	}

	private void updateSpinningWheelPeriodData(
			BCiSessionUser aSessionUser,
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO,
			BCiSpinningWheelPeriodITO aSpinningWheelPeriodITO) {

		Date validSince = BCsDateTimeUtils.resolveStartOfDay(
				aSpinningWheelPeriodITO.getValidSince(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Date validUntil = BCsDateTimeUtils.resolveEndOfDay(
				aSpinningWheelPeriodITO.getValidUntil(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		BCcLotteryPeriodEO lotteryPeriodEO = aSpinningWheelPeriodEO.getLotteryPeriod();
		BCcSalesCompetitionEO salesCompetitionEO = lotteryPeriodEO.getLottery().getLotterySaleEvaluationGroupCollection().stream()
				.findFirst()
				.map(e -> e.getSaleEvaluationGroup().getSalesCompetition())
				.orElse(null);

		if (salesCompetitionEO == null) {
			throw new IllegalStateException("Illegal spinning wheel period [" + lotteryPeriodEO.getLotteryPeriodId() + "]");
		}

		BCcDataId lotteryId = lotteryPeriodEO.getLottery().getLotteryId();

		validateSpinningWheelPeriod(
				aSpinningWheelPeriodEO,
				salesCompetitionEO,
				lotteryId,
				validSince,
				validUntil);

		validateSpinningWheelPeriodName(aSpinningWheelPeriodEO, lotteryId, aSpinningWheelPeriodITO.getPeriodName());

		lotteryPeriodEO.setLotteryPeriodName(aSpinningWheelPeriodITO.getPeriodName());
		lotteryPeriodEO.setValidSince(validSince);
		lotteryPeriodEO.setValidUntil(validUntil);

		aSpinningWheelPeriodEO.setTopLine(aSpinningWheelPeriodITO.getTopLine());
		aSpinningWheelPeriodEO.setTitle(aSpinningWheelPeriodITO.getTitle());
		aSpinningWheelPeriodEO.setSubtitle(aSpinningWheelPeriodITO.getSubtitle());
		aSpinningWheelPeriodEO.setDescription(aSpinningWheelPeriodITO.getDescription());
		aSpinningWheelPeriodEO.setSpinningWheelTheme(aSpinningWheelPeriodITO.getSpinningWheelTheme());
	}

	private void validateSpinningWheelPeriod(
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO,
			BCcCompetitionEO aSalesCompetitionEO,
			BCcDataId aLotteryId,
			Date aValidSince,
			Date aValidUntil) {

		if (aValidSince.before(aSalesCompetitionEO.getDisplaySince()) || aValidUntil.after(aSalesCompetitionEO.getDisplayUntil())) {
			String message = BCsLocalizator.getText(
					BCsResourceManagementUtils.createDummyResourceKey(
							"spinningwheelconfiguration.fasade.invalidperiodcompetitiondates|||Invalid spinning wheel period dates(Startdatum/Enddatum). Period have to be inside competition span!##"));
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SPININGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_BASE_DATA_OTO.VALID_SINCE,
					message,
					BCnMessageType.WARNING);
		}

		if (aValidSince.after(aValidUntil)) {
			String message = BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
					"spinningwheelconfiguration.fasade.invalidperioddates|||Invalid spinning wheel period dates(Startdatum/Enddatum). The valid until(Enddatum) is before the valid since(Startdatum)!##"));
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SPININGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_BASE_DATA_OTO.VALID_SINCE,
					message,
					BCnMessageType.WARNING);
		}

		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();
		List<BCcSpinningWheelPeriodEO> spinningWheelPeriodList = spinningWheelDAO.getSpinningWheelPeriodList(
				aLotteryId,
				null,
				aValidUntil,
				aValidSince,
				null,
				null);

		boolean spinningWheelPeriodOverlapping = spinningWheelPeriodList.stream()
				.anyMatch(e -> !BCsObjectUtils.objectsEqual(e, aSpinningWheelPeriodEO));

		if (spinningWheelPeriodOverlapping) {
			String message = BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
					"spinningwheelconfiguration.fasade.invalidperiodoverlapping|||Invalid spinning wheel period dates(Startdatum/Enddatum). There exists overlapping periods!##"));
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SPININGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_BASE_DATA_OTO.VALID_SINCE,
					message,
					BCnMessageType.WARNING);
		}
	}

	private void validateSpinningWheelPeriodName(
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO,
			BCcDataId aLotteryId,
			String aPeriodName) {
		/* HPTASK simon.kohout 26.07.2024 16:29 Maybe we can use the BCsFacadeValidationUtils validateDuplicity */
		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();
		List<BCcSpinningWheelPeriodEO> spinningWheelPeriodList = spinningWheelDAO.getSpinningWheelPeriodList(
				aLotteryId,
				null,
				null,
				null,
				null,
				null);

		Set<String> periodNameSet = spinningWheelPeriodList.stream()
				.filter(e -> aSpinningWheelPeriodEO == null || !BCsObjectUtils.objectsEqual(aSpinningWheelPeriodEO, e))
				.map(e -> StringUtils.lowerCase(e.getLotteryPeriod().getLotteryPeriodName()))
				.collect(Collectors.toSet());

		String periodName = StringUtils.lowerCase(aPeriodName);
		if (periodNameSet.contains(periodName)) {
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SPININGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_BASE_DATA_OTO.PERIOD_NAME,
					BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
							"spinningwheelconfiguration.fasade.dupliacatedperiodname|||There already exist period with this name (Periodenname)!##")),
					BCnMessageType.WARNING);
		}
	}

	/* HPTASK marketa.jarkovska 05.08.2024 8:57 duplicity BCcSlotMachineConfigurationFacade */
	private void validateNoPrizeCount(BCcDataId aLotteryPeriodId, Integer aNoPrizeCount, Consumer<String> aErrorConsumer) {
		int minimalNoPrizeCount = calculateMinimalNoPrizeCount(aLotteryPeriodId);
		if (aNoPrizeCount < minimalNoPrizeCount) {
			String message = BCsLocalizator.getText(
					BCsResourceManagementUtils.createDummyResourceKey(
							"spinningwheelconfiguration.fasade.invalidnoprizecountvalue|||The no prize count value is less than the minimal value. %d!##"),
					minimalNoPrizeCount);
			aErrorConsumer.accept(message);
		}
	}

	/* HPTASK marketa.jarkovska 05.08.2024 8:57 duplicity BCcSlotMachineConfigurationFacade */
	private Integer calculateMinimalNoPrizeCount(BCcDataId aLotteryPeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		Integer alreadyPlayedDraws = BCsCommonUtils.coalesce(lotteryDAO.resolveLotteryNoPrizeCount(
				aLotteryPeriodId,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				}), 0);

		Integer prizeTotalCount = BCsCommonUtils.coalesce(lotteryDAO.getLotteryPrizeTotalCount(aLotteryPeriodId), 0);

		Integer wonPrizeCount = BCsCommonUtils.coalesce(
				lotteryDAO.resolveLotteryWonPrizeCount(
						aLotteryPeriodId,
						null,
						new BCnLotteryDrawState[] {
								BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
						},
						null,
						null,
						null),
				0);

		Integer minimalNoPrizeCount = alreadyPlayedDraws + (Math.max((prizeTotalCount - wonPrizeCount), 0) + 1) * MINIMAL_NO_PRIZE_COUNT_FACTOR;
		return minimalNoPrizeCount;
	}

	/* HPTASK marketa.jarkovska 05.08.2024 8:15 duplicity with BCcSlotMachineConfigurationFacade#resolveSlotMachineLotteryId except the BCnLotteryType.SPINNING_WHEEL x BCnLotteryType.SLOT_MACHINE*/
	private BCcDataId resolveSpinningWheelLotteryId(BCcDataId aCompetitionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(aCompetitionId);

		BCcDataId lotterySaleEvaluationGroupId = competitionProvider.resolveSalesmanLotterySaleEvaluationGroupId(
				null,
				BCnLotteryType.SPINNING_WHEEL);

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				lotterySaleEvaluationGroupId,
				LockMode.NONE);

		BCcDataId lotteryId = lotterySaleEvaluationGroupEO.getLotteryId();
		return lotteryId;
	}

}
