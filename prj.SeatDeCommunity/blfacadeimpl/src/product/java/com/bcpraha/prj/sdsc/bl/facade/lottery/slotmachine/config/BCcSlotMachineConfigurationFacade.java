package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSlotMachinePeriodGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSlotMachinePrizeCategoryGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSlotMachineRestrictionGridViewType;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachineRestrictionItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiSlotMachineConfigurationSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.lottery.slotmachine.BCiSlotMachineCoreService;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeCoreService;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportService;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report.BCiSlotMachineDrawReportService;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report.BCiSlotMachinePrizeOverviewReportService;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report.BCiSlotMachineReportTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report.BCiSlotMachineSalesmanReportService;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiImageTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineInfoLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePanelLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiCopiedSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewPuzzleDefinitionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterOptionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCnSlotMachineImageFieldType;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionOptionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineButtonEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePanelEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePrizeOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePuzzleEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachineConfigurationFacade}
 * </p>
 * <p>
 * Description: Slot machine configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2017 10:33
 */
@Service
public class BCcSlotMachineConfigurationFacade extends BCcCommonFacade implements BCiSlotMachineConfigurationFacade {

	private static final String COMPETITION_ID_PARAM_NAME = "aCompetitionId";
	private static final String SLOT_MACHINE_PERIOD_ID_PARAM_NAME = "aSlotMachinePeriodId";
	private static final String SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME = "aSlotMachinePrizeCategoryId";
	private static final String SLOT_MACHINE_PRIZE_PARAMETER_ID_PARAM_NAME = "aSlotMachinePrizeParameterId";
	private static final String SLOT_MACHINE_RESTRICTION_ID_PARAM_NAME = "aSlotMachineRestrictionId";
	private static final int MINIMAL_NO_PRIZE_COUNT_FACTOR = 3;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiSlotMachineConfigurationSecurityResolver slotMachineConfigurationSecurityResolver;

	@Autowired
	private BCcSlotMachineConfigurationTOHelper slotMachineConfigurationTOHelper;

	@Autowired
	private BCiSlotMachineCoreService slotMachineCoreService;

	@Autowired
	private BCiSlotMachineReportTOResolver slotMachineReportTOResolver;

	@Autowired
	private BCiImageTOResolver imageTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiSlotMachineDrawReportService slotMachineDrawReportService;

	@Autowired
	private BCiSlotMachinePrizeOverviewReportService slotMachinePrizeOverviewReportService;

	@Autowired
	private BCiSlotMachineDailyOverviewReportService slotMachineDailyOverviewReportService;

	@Autowired
	private BCiSlotMachineSalesmanReportService slotMachineSalesmanReportService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Autowired
	private BCiPrizeCoreService prizeCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_CONFIGURATION, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSlotMachineConfigurationUrl(BCcDataId aCompetitionId) {

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		String slotMachineConfigurationLink = applicationLinkProvider.createSlotMachineConfigurationLink(
				aCompetitionId,
				competitionEO.getDepartment().getDepartment());

		return slotMachineConfigurationLink;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_CONFIGURATION, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSlotMachineConfigurationViewOTO getSlotMachineConfigurationView(BCcDataId aCompetitionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();

		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCnPermissionLevel slotMachinePeriodListViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);
		BCnPermissionLevel slotMachineRestrictionListViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineRestrictionListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);

		BCiSlotMachineConfigurationViewOTO slotMachineConfigurationViewOTO = slotMachineConfigurationTOHelper.fillSlotMachineConfigurationViewOTO(
				new BCcgdSlotMachineConfigurationViewOTO(),
				competitionEO,
				slotMachinePeriodListViewingPermissionLevel,
				slotMachineRestrictionListViewingPermissionLevel);

		return slotMachineConfigurationViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PERIOD_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSlotMachinePeriodBrowseViewOTO getSlotMachinePeriodBrowseView(
			BCcDataId aCompetitionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aCompetitionId);

		List<BCiSlotMachinePeriodItemOTO> slotMachinePeriodItemList = slotMachineDAO.getSlotMachinePeriodItemList(lotteryId, aDataFilter);
		Long count = slotMachineDAO.getSlotMachinePeriodCount(lotteryId, aDataFilter);

		BCnPermissionLevel slotMachinePeriodCreationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodCreationPermissionLevel(
				sessionUser,
				aCompetitionId);
		BCnPermissionLevel slotMachinePeriodCopyingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodCopyingPermissionLevel(
				sessionUser,
				aCompetitionId);

		BCiSlotMachinePeriodBrowseViewOTO slotMachinePeriodBrowseViewOTO = slotMachineConfigurationTOHelper.fillSlotMachinePeriodBrowseViewOTO(
				new BCcgdSlotMachinePeriodBrowseViewOTO(),
				slotMachinePeriodItemList,
				count,
				slotMachinePeriodCreationPermissionLevel,
				slotMachinePeriodCopyingPermissionLevel);

		return slotMachinePeriodBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PERIOD_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySlotMachinePeriodGridConfiguration(
			BCcDataId aCompetitionId,
			BCnSlotMachinePeriodGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PERIOD_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSlotMachinePeriodBrowseExportAsyncProcess(
			BCcDataId aCompetitionId,
			BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSlotMachinePeriodBrowseExport(aCompetitionId, aFilter, processTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createSlotMachinePeriodBrowseExport(
			BCcDataId aCompetitionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aCompetitionId);
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSlotMachineDAO().getSlotMachinePeriodItemList(lotteryId, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PERIOD, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePeriodDetailOTO getSlotMachinePeriodDetail(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);

		BCiSlotMachinePeriodExtraSecurityActionOTO slotMachinePeriodExtraSecurityActionOTO = resolveSlotMachineExtraSecurityAction(
				sessionUser,
				slotMachinePeriodEO);

		BCnPermissionLevel slotMachinePeriodDeletionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodDeletionPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePeriodPublicationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodPublicationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePeriodWithdrawalPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodWithdrawalPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePeriodValidationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodValidationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePeriodBaseDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodBaseDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachineInfoLayoutDefinitionDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePanelLayoutDefinitionDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachineRulesDefinitionDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineRulesDefinitionDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachineOverviewDefinitionDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineOverviewDefinitionDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePrizeOverviewDefinitionDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePrizeCategoryListViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryListViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);
		BCnPermissionLevel slotMachinePreviewViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePreviewViewingPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachinePeriodDetailOTO slotMachinePeriodDetailOTO = slotMachineConfigurationTOHelper.fillSlotMachinePeriodDetailOTO(
				new BCcgdSlotMachinePeriodDetailOTO(),
				slotMachinePeriodEO,
				slotMachinePeriodExtraSecurityActionOTO,
				slotMachinePeriodDeletionPermissionLevel,
				slotMachinePeriodPublicationPermissionLevel,
				slotMachinePeriodWithdrawalPermissionLevel,
				slotMachinePeriodValidationPermissionLevel,
				slotMachinePeriodBaseDataViewingPermissionLevel,
				slotMachineInfoLayoutDefinitionDataViewingPermissionLevel,
				slotMachinePanelLayoutDefinitionDataViewingPermissionLevel,
				slotMachineRulesDefinitionDataViewingPermissionLevel,
				slotMachineOverviewDefinitionDataViewingPermissionLevel,
				slotMachinePrizeOverviewDefinitionDataViewingPermissionLevel,
				slotMachinePrizeCategoryListViewingPermissionLevel,
				slotMachinePreviewViewingPermissionLevel);

		return slotMachinePeriodDetailOTO;
	}

	private BCiSlotMachinePeriodExtraSecurityActionOTO resolveSlotMachineExtraSecurityAction(
			BCiSessionUser aSessionUser,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO) {

		BCnPermissionLevel slotMachineDrawReportGenerationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineDrawReportGenerationPermissionLevel(
				aSessionUser,
				aSlotMachinePeriodEO.getLotteryPeriodId());
		BCnPermissionLevel slotMachinePrizeOverviewReportGenerationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeOverviewReportGenerationPermissionLevel(
				aSessionUser,
				aSlotMachinePeriodEO.getLotteryPeriodId());
		BCnPermissionLevel slotMachineDailyOverviewReportGenerationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineDailyOverviewReportGenerationPermissionLevel(
				aSessionUser,
				aSlotMachinePeriodEO.getLotteryPeriodId());
		BCnPermissionLevel slotMachineSalesmanReportGenerationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineSalesmanReportGenerationPermissionLevel(
				aSessionUser,
				aSlotMachinePeriodEO.getLotteryPeriodId());

		BCnPermissionLevel slotMachinePrizesDistributionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveNewSlotMachinePrizesDistributionPermissionLevel(
				aSessionUser,
				aSlotMachinePeriodEO.getLotteryPeriodId());
		BCnPermissionLevel slotMachinePrizesRedistributionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveAllSlotMachinePrizesRedistributionPermissionLevel(
				aSessionUser,
				aSlotMachinePeriodEO.getLotteryPeriodId());

		boolean showExtraAction = Stream.of(
						slotMachineDrawReportGenerationPermissionLevel,
						slotMachinePrizeOverviewReportGenerationPermissionLevel,
						slotMachineDailyOverviewReportGenerationPermissionLevel,
						slotMachineSalesmanReportGenerationPermissionLevel,
						slotMachinePrizesDistributionPermissionLevel,
						slotMachinePrizesRedistributionPermissionLevel)
				.anyMatch(e -> !BCnPermissionLevel.HIDDEN.equals(e));

		BCiSlotMachinePeriodExtraSecurityActionOTO slotMachinePeriodExtraSecurityActionOTO = showExtraAction
				? slotMachineConfigurationTOHelper.fillSlotMachinePeriodExtraSecurityActionOTO(
				new BCcgdSlotMachinePeriodExtraSecurityActionOTO(),
				slotMachineDrawReportGenerationPermissionLevel,
				slotMachinePrizeOverviewReportGenerationPermissionLevel,
				slotMachineDailyOverviewReportGenerationPermissionLevel,
				slotMachineSalesmanReportGenerationPermissionLevel,
				slotMachinePrizesDistributionPermissionLevel,
				slotMachinePrizesRedistributionPermissionLevel)
				: null;
		return slotMachinePeriodExtraSecurityActionOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PERIOD, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSlotMachinePeriodDetailOTO getSlotMachinePeriodDetailForNewPeriod(BCcDataId aCompetitionId) {

		BCnPermissionLevel slotMachinePeriodDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePeriodPublicationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePeriodWithdrawalPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePeriodValidationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePeriodBaseDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel slotMachineInfoLayoutDefinitionDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePanelLayoutDefinitionDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachineRulesDefinitionDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachineOverviewDefinitionDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePrizeOverviewDefinitionDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePrizeCategoryListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePreviewViewingPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiSlotMachinePeriodDetailOTO slotMachinePeriodDetailOTOForNew = slotMachineConfigurationTOHelper.fillSlotMachinePeriodDetailOTOForNewPeriod(
				new BCcgdSlotMachinePeriodDetailOTO(),
				slotMachinePeriodDeletionPermissionLevel,
				slotMachinePeriodPublicationPermissionLevel,
				slotMachinePeriodWithdrawalPermissionLevel,
				slotMachinePeriodValidationPermissionLevel,
				slotMachinePeriodBaseDataViewingPermissionLevel,
				slotMachineInfoLayoutDefinitionDataViewingPermissionLevel,
				slotMachinePanelLayoutDefinitionDataViewingPermissionLevel,
				slotMachineRulesDefinitionDataViewingPermissionLevel,
				slotMachineOverviewDefinitionDataViewingPermissionLevel,
				slotMachinePrizeOverviewDefinitionDataViewingPermissionLevel,
				slotMachinePrizeCategoryListViewingPermissionLevel,
				slotMachinePreviewViewingPermissionLevel);

		return slotMachinePeriodDetailOTOForNew;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PERIOD, paramName = "aNewSlotMachinePeriodITO.competitionId")
	public BCcDataId createSlotMachinePeriod(BCiNewSlotMachinePeriodITO aNewSlotMachinePeriodITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aNewSlotMachinePeriodITO.getCompetitionId());
		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(lotteryId, LockMode.PESSIMISTIC_WRITE);

		BCcLotteryPeriodEO lotteryPeriodEO = new BCcLotteryPeriodEO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = new BCcSlotMachinePeriodEO();
		BCcSlotMachineInfoEO slotMachineInfoEO = new BCcSlotMachineInfoEO();

		lotteryPeriodEO.setLottery(lotteryEO);
		lotteryPeriodEO.setNoPrizeCount(0);

		slotMachinePeriodEO.setLotteryPeriod(lotteryPeriodEO);
		slotMachinePeriodEO.setSlotMachineInfo(slotMachineInfoEO);
		slotMachinePeriodEO.setSlotMachinePeriodState(BCnSlotMachinePeriodState.INVALID);
		slotMachinePeriodEO.setMinimalCoinsForWin(0);
		slotMachinePeriodEO.setExtraCoinsPerExtraAttempt(1);
		slotMachinePeriodEO.setCoinsPerAttempt(1);
		slotMachinePeriodEO.setMinimalNoWinningDraws(0);

		updateSlotMachinePeriodData(sessionUser, slotMachinePeriodEO, aNewSlotMachinePeriodITO);

		lotteryPeriodEO = lotteryDAO.insertLotteryPeriod(lotteryPeriodEO);
		// we have to set lottery period id
		slotMachinePeriodEO.setLotteryPeriod(lotteryPeriodEO);

		slotMachineDAO.insertSlotMachineInfo(slotMachineInfoEO);
		slotMachinePeriodEO = slotMachineDAO.insertSlotMachinePeriod(slotMachinePeriodEO);

		return slotMachinePeriodEO.getLotteryPeriodId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.COPY_SLOT_MACHINE_PERIOD, paramName = "aCopiedSlotMachinePeriodITO.competitionId")
	public BCcDataId copySlotMachinePeriod(BCiCopiedSlotMachinePeriodITO aCopiedSlotMachinePeriodITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aCopiedSlotMachinePeriodITO.getSlotMachinePeriodId(),
				LockMode.NONE);
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCopiedSlotMachinePeriodITO.getCompetitionId(), LockMode.NONE);
		BCcDataId lotteryId = resolveSlotMachineLotteryId(aCopiedSlotMachinePeriodITO.getCompetitionId());
		Date validSince = aCopiedSlotMachinePeriodITO.getValidSince();
		Date validUntil = aCopiedSlotMachinePeriodITO.getValidUntil();

		if (BCnSlotMachinePeriodState.INVALID.equals(slotMachinePeriodEO.getSlotMachinePeriodState())) {
			throw new IllegalArgumentException("Invalid slot machine period cant be copied [" + slotMachinePeriodEO.getLotteryPeriodId() + "]");
		}
		validateSlotMachinePeriod(null, competitionEO, lotteryId, validSince, validUntil);
		validateSlotMachinePeriodName(null, lotteryId, aCopiedSlotMachinePeriodITO.getPeriodName());

		BCcDataId copiedSlotMachinePeriodId = slotMachineCoreService.copySlotMachinePeriod(
				slotMachinePeriodEO.getLotteryPeriodId(),
				lotteryId,
				aCopiedSlotMachinePeriodITO.getPeriodName(),
				validSince,
				validUntil);

		slotMachineDAO.flush();

		BCcSlotMachinePeriodEO copiedSlotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				copiedSlotMachinePeriodId,
				LockMode.PESSIMISTIC_WRITE);
		updateSlotMachinePeriodState(copiedSlotMachinePeriodEO, null);

		return copiedSlotMachinePeriodId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.DELETE_SLOT_MACHINE_PERIOD, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public void deleteSlotMachinePeriod(BCcDataId aSlotMachinePeriodId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.PESSIMISTIC_WRITE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();
		slotMachinePeriodEO.setChangeTimestamp(aChangeTimestamp);

		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPeriodEO.getLotteryPrizeCategoryCollection()) {
			deletePrizeDefinition(lotteryPrizeCategoryEO);
		}

		slotMachineDAO.deleteSlotMachinePeriod(slotMachinePeriodEO);
		lotteryDAO.deleteLotteryPeriod(lotteryPeriodEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.PUBLISH_SLOT_MACHINE_PERIOD, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public void publishSlotMachinePeriod(BCcDataId aSlotMachinePeriodId, Long aChangeTimestamp) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.PESSIMISTIC_WRITE);
		slotMachinePeriodEO.setChangeTimestamp(aChangeTimestamp);

		updateSlotMachinePeriodState(slotMachinePeriodEO, BCnSlotMachinePeriodState.PUBLISHED);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.WITHDRAW_SLOT_MACHINE_PERIOD, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public void withdrawSlotMachinePeriod(BCcDataId aSlotMachinePeriodId, Long aChangeTimestamp) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.PESSIMISTIC_WRITE);
		slotMachinePeriodEO.setChangeTimestamp(aChangeTimestamp);

		updateSlotMachinePeriodState(slotMachinePeriodEO, BCnSlotMachinePeriodState.PREVIEW);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VALIDATE_SLOT_MACHINE_PERIOD, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiMessageOTO validateSlotMachinePeriod(BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		List<String> messageList = validateSlotMachinePeriodConsistency(slotMachinePeriodEO);

		String msg = String.join("<br>", messageList);

		BCigdMessageOTO messageOTO = slotMachineConfigurationTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.INFO, msg);

		return messageOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PERIOD_BASE_DATA, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePeriodBaseDataOTO getSlotMachinePeriodBaseData(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCnPermissionLevel slotMachinePeriodBaseDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePeriodBaseDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachinePeriodBaseDataOTO slotMachinePeriodBaseDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePeriodBaseDataOTO(
				new BCcgdSlotMachinePeriodBaseDataOTO(),
				slotMachinePeriodEO,
				slotMachinePeriodBaseDataModificationPermissionLevel);

		return slotMachinePeriodBaseDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PERIOD, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSlotMachinePeriodBaseDataOTO getSlotMachinePeriodBaseDataForNewPeriod(BCcDataId aCompetitionId) {

		BCiSlotMachinePeriodBaseDataOTO slotMachinePeriodBaseDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePeriodBaseDataOTOForNewPeriod(
				new BCcgdSlotMachinePeriodBaseDataOTO(),
				BCnPermissionLevel.ENABLED);

		return slotMachinePeriodBaseDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PERIOD_BASE_DATA, paramName = "aChangedSlotMachinePeriodITO.slotMachinePeriodId")
	public void modifySlotMachinePeriodBaseData(BCiChangedSlotMachinePeriodBaseDataITO aChangedSlotMachinePeriodITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aChangedSlotMachinePeriodITO.getSlotMachinePeriodId(),
				LockMode.PESSIMISTIC_WRITE);

		updateSlotMachinePeriodData(getSessionUser(), slotMachinePeriodEO, aChangedSlotMachinePeriodITO);
		slotMachinePeriodEO.setChangeTimestamp(aChangedSlotMachinePeriodITO.getChangeTimestamp());

		updateSlotMachinePeriodState(slotMachinePeriodEO, null);
	}

	private void updateSlotMachinePeriodData(
			BCiSessionUser aSessionUser,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCiSlotMachinePeriodITO aSlotMachinePeriodITO) {

		Date validSince = BCsDateTimeUtils.resolveStartOfDay(
				aSlotMachinePeriodITO.getValidSince(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Date validUntil = BCsDateTimeUtils.resolveEndOfDay(
				aSlotMachinePeriodITO.getValidUntil(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		BCcLotteryPeriodEO lotteryPeriodEO = aSlotMachinePeriodEO.getLotteryPeriod();
		BCcSalesCompetitionEO salesCompetitionEO = lotteryPeriodEO.getLottery().getLotterySaleEvaluationGroupCollection().stream()
				.findFirst()
				.map(e -> e.getSaleEvaluationGroup().getSalesCompetition())
				.orElse(null);

		if (salesCompetitionEO == null) {
			throw new IllegalStateException("Illegal slot machine period [" + lotteryPeriodEO.getLotteryPeriodId() + "]");
		}

		BCcDataId lotteryId = lotteryPeriodEO.getLottery().getLotteryId();

		validateSlotMachinePeriod(
				aSlotMachinePeriodEO,
				salesCompetitionEO,
				lotteryId,
				validSince,
				validUntil);
		validateSlotMachinePeriodName(aSlotMachinePeriodEO, lotteryId, aSlotMachinePeriodITO.getPeriodName());

		BCcSlotMachineInfoEO slotMachineInfoEO = aSlotMachinePeriodEO.getSlotMachineInfo();

		updateSlotMachineMode(aSlotMachinePeriodEO, aSlotMachinePeriodITO.getSlotMachineMode());

		lotteryPeriodEO.setLotteryPeriodName(aSlotMachinePeriodITO.getPeriodName());
		lotteryPeriodEO.setValidSince(validSince);
		lotteryPeriodEO.setValidUntil(validUntil);
		slotMachineInfoEO.setTitle(aSlotMachinePeriodITO.getTitle());
		slotMachineInfoEO.setTopLine(aSlotMachinePeriodITO.getTopLine());
		slotMachineInfoEO.setDescription(aSlotMachinePeriodITO.getDescription());
		aSlotMachinePeriodEO.setSlotMachineTheme(aSlotMachinePeriodITO.getSlotMachineTheme());
	}

	private void updateSlotMachineMode(BCcSlotMachinePeriodEO aSlotMachinePeriodEO, BCnSlotMachineMode aSlotMachineMode) {
		if (BCnSlotMachineMode.SIMPLE.equals(aSlotMachineMode)) {
			BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

			aSlotMachinePeriodEO.setWonSlotMachinePrizeOverviewActive(false);

			BCcSlotMachinePrizeOverviewEO currentSlotMachinePrizeOverviewEO = aSlotMachinePeriodEO.getCurrentSlotMachinePrizeOverview();
			if (currentSlotMachinePrizeOverviewEO != null) {
				aSlotMachinePeriodEO.setCurrentSlotMachinePrizeOverview(null);
				slotMachineDAO.deleteSlotMachinePrizeOverview(currentSlotMachinePrizeOverviewEO);
			}

			BCcSlotMachinePrizeOverviewEO wonSlotMachinePrizeOverviewEO = aSlotMachinePeriodEO.getWonSlotMachinePrizeOverview();
			if (wonSlotMachinePrizeOverviewEO != null) {
				aSlotMachinePeriodEO.setWonSlotMachinePrizeOverview(null);
				slotMachineDAO.deleteSlotMachinePrizeOverview(wonSlotMachinePrizeOverviewEO);
			}
		}

		aSlotMachinePeriodEO.setSlotMachineMode(aSlotMachineMode);
	}

	private void validateSlotMachinePeriod(
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCcCompetitionEO aSalesCompetitionEO,
			BCcDataId aLotteryId,
			Date aValidSince,
			Date aValidUntil) {

		if (aValidSince.before(aSalesCompetitionEO.getDisplaySince()) || aValidUntil.after(aSalesCompetitionEO.getDisplayUntil())) {
			String message = BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDLOTTERYPERIODCOMPE);
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_BASE_DATA_OTO.VALID_SINCE,
					message,
					BCnMessageType.WARNING);
		}

		if (aValidSince.after(aValidUntil)) {
			String message = BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDLOTTERYPERIODDATES);
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_BASE_DATA_OTO.VALID_SINCE,
					message,
					BCnMessageType.WARNING);
		}

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		List<BCcSlotMachinePeriodEO> slotMachinePeriodList = slotMachineDAO.getSlotMachinePeriodList(
				aLotteryId,
				null,
				aValidUntil,
				aValidSince,
				null);

		boolean slotMachinePeriodOverlapping = slotMachinePeriodList.stream()
				.anyMatch(e -> !BCsObjectUtils.objectsEqual(e, aSlotMachinePeriodEO));

		if (slotMachinePeriodOverlapping) {
			String message = BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDLOTTERYPERIODOVERL);
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_BASE_DATA_OTO.VALID_SINCE,
					message,
					BCnMessageType.WARNING);
		}
	}

	private void validateSlotMachinePeriodName(
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCcDataId aLotteryId,
			String aPeriodName) {

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		List<BCcSlotMachinePeriodEO> slotMachinePeriodList = slotMachineDAO.getSlotMachinePeriodList(
				aLotteryId,
				null,
				null,
				null,
				null);

		Set<String> periodNameSet = slotMachinePeriodList.stream()
				.filter(e -> aSlotMachinePeriodEO == null || !BCsObjectUtils.objectsEqual(aSlotMachinePeriodEO, e))
				.map(e -> StringUtils.lowerCase(e.getLotteryPeriod().getLotteryPeriodName()))
				.collect(Collectors.toSet());

		String periodName = StringUtils.lowerCase(aPeriodName);
		if (periodNameSet.contains(periodName)) {
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_BASE_DATA_OTO.PERIOD_NAME,
					BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_DUPLIACATEDPERIODNAME),
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachineInfoLayoutDefinitionDataOTO getSlotMachineInfoLayoutDefinitionData(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCnPermissionLevel slotMachineInfoLayoutDefinitionDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachineInfoLayoutDefinitionDataOTO slotMachineInfoLayoutDefinitionDataOTO = slotMachineConfigurationTOHelper.fillSlotMachineInfoLayoutDefinitionDataOTO(
				new BCcgdSlotMachineInfoLayoutDefinitionDataOTO(),
				slotMachinePeriodEO,
				slotMachineInfoLayoutDefinitionDataModificationPermissionLevel);

		return slotMachineInfoLayoutDefinitionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA, paramName = "aSlotMachineInfoLayoutDefinitionDataITO.slotMachinePeriodId")
	public void modifySlotMachineInfoLayoutDefinitionData(BCiSlotMachineInfoLayoutDefinitionDataITO aSlotMachineInfoLayoutDefinitionDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachineInfoLayoutDefinitionDataITO.getSlotMachinePeriodId(),
				LockMode.PESSIMISTIC_WRITE);

		slotMachinePeriodEO.setForceDirty(true);
		slotMachinePeriodEO.setChangeTimestamp(aSlotMachineInfoLayoutDefinitionDataITO.getChangeTimestamp());

		BCcSlotMachineInfoEO slotMachineInfoEO = slotMachinePeriodEO.getSlotMachineInfo();
		if (slotMachineInfoEO == null) {
			throw new IllegalStateException("There is no slot machine info for [" + slotMachinePeriodEO.getLotteryPeriodId() + "]");
		}

		slotMachineInfoEO.setCurrentPrizeLabel(aSlotMachineInfoLayoutDefinitionDataITO.getCurrentPrizeLabel());
		slotMachineInfoEO.setCurrentPrizeText(aSlotMachineInfoLayoutDefinitionDataITO.getCurrentPrizeText());
		slotMachineInfoEO.setWinningSlotMachineImageLabel(aSlotMachineInfoLayoutDefinitionDataITO.getWinningSlotMachineImageLabel());
		slotMachineInfoEO.setCoinsPerAttemptLabel(aSlotMachineInfoLayoutDefinitionDataITO.getCoinsPerAttemptLabel());
		slotMachineInfoEO.setAvailableCoinsLabel(aSlotMachineInfoLayoutDefinitionDataITO.getAvailableCoinsLabel());
		slotMachineInfoEO.setAvailableExtraCoinsLabel(aSlotMachineInfoLayoutDefinitionDataITO.getAvailableExtraCoinsLabel());

		BCcImageEO winningSlotMachineImageEO = resolveChangedImage(
				aSlotMachineInfoLayoutDefinitionDataITO.getWinningSlotMachineImageId(),
				slotMachineInfoEO.getWinningSlotMachineImage(),
				BCnSlotMachineImageFieldType.WINNING_SLOT_MACHINE);
		slotMachineInfoEO.setWinningSlotMachineImage(winningSlotMachineImageEO);

		createOrUpdateSlotMachineButton(
				slotMachineInfoEO.getStartButton(),
				slotMachineInfoEO::setStartButton,
				aSlotMachineInfoLayoutDefinitionDataITO.getStartButtonEnabledImageId(),
				aSlotMachineInfoLayoutDefinitionDataITO.getStartButtonDisabledImageId(),
				aSlotMachineInfoLayoutDefinitionDataITO.getStartButtonPressedImageId(),
				BCnSlotMachineImageFieldType.START_BUTTON);
		createOrUpdateSlotMachineButton(
				slotMachineInfoEO.getExtraStartButton(),
				slotMachineInfoEO::setExtraStartButton,
				aSlotMachineInfoLayoutDefinitionDataITO.getExtraStartButtonEnabledImageId(),
				aSlotMachineInfoLayoutDefinitionDataITO.getExtraStartButtonDisabledImageId(),
				aSlotMachineInfoLayoutDefinitionDataITO.getExtraStartButtonPressedImageId(),
				BCnSlotMachineImageFieldType.EXTRA_START_BUTTON);
		createOrUpdateSlotMachineButton(
				slotMachineInfoEO.getStopButton(),
				slotMachineInfoEO::setStopButton,
				aSlotMachineInfoLayoutDefinitionDataITO.getStopButtonEnabledImageId(),
				aSlotMachineInfoLayoutDefinitionDataITO.getStopButtonDisabledImageId(),
				aSlotMachineInfoLayoutDefinitionDataITO.getStopButtonPressedImageId(),
				BCnSlotMachineImageFieldType.STOP_BUTTON);

		updateSlotMachinePeriodState(slotMachinePeriodEO, null);
	}

	private void createOrUpdateSlotMachineButton(
			BCcSlotMachineButtonEO aSlotMachineButtonEO,
			Consumer<BCcSlotMachineButtonEO> aSetFunction,
			BCcDataId aEnabledButtonImageId,
			BCcDataId aDisabledButtonId,
			BCcDataId aPressedButtonId,
			BCnSlotMachineImageFieldType aImageFieldType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		if (aEnabledButtonImageId == null && aDisabledButtonId == null && aPressedButtonId == null) {
			aSetFunction.accept(null);

			if (aSlotMachineButtonEO != null) {
				slotMachineDAO.deleteSlotMachineButton(aSlotMachineButtonEO);
			}
		}
		else if (aEnabledButtonImageId == null || aDisabledButtonId == null || aPressedButtonId == null) {
			throw localizableException(
					BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDBUTTONDEFINITION),
					BCnMessageType.WARNING);
		}
		else {
			BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

			BCcSlotMachineButtonEO slotMachineButtonEO = aSlotMachineButtonEO != null ? aSlotMachineButtonEO : new BCcSlotMachineButtonEO();

			if (slotMachineButtonEO.getEnabledButtonImage() == null || !BCsObjectUtils.objectsEqual(
					slotMachineButtonEO.getEnabledButtonImage(),
					aEnabledButtonImageId)) {
				BCcImageEO enabledImageEO = resourceDAO.getImage(aEnabledButtonImageId);
				validateSlotMachineImage(enabledImageEO, aImageFieldType);
				slotMachineButtonEO.setEnabledButtonImage(enabledImageEO);
			}
			if (slotMachineButtonEO.getDisabledButtonImage() == null || !BCsObjectUtils.objectsEqual(
					slotMachineButtonEO.getDisabledButtonImage(),
					aDisabledButtonId)) {
				BCcImageEO disabledImageEO = resourceDAO.getImage(aDisabledButtonId);
				validateSlotMachineImage(disabledImageEO, aImageFieldType);
				slotMachineButtonEO.setDisabledButtonImage(disabledImageEO);
			}
			if (slotMachineButtonEO.getPressedButtonImage() == null || !BCsObjectUtils.objectsEqual(
					slotMachineButtonEO.getPressedButtonImage(),
					aPressedButtonId)) {
				BCcImageEO pressedImageEO = resourceDAO.getImage(aPressedButtonId);
				validateSlotMachineImage(pressedImageEO, aImageFieldType);
				slotMachineButtonEO.setPressedButtonImage(pressedImageEO);
			}

			if (slotMachineButtonEO.getSlotMachineButtonId() == null) {
				Integer x, y;
				if (BCnSlotMachineImageFieldType.START_BUTTON.equals(aImageFieldType)) {
					x = BCsCommonDaoConsts.SLOT_MACHINE_START_BUTTON_X;
					y = BCsCommonDaoConsts.SLOT_MACHINE_START_BUTTON_Y;
				}
				else if (BCnSlotMachineImageFieldType.EXTRA_START_BUTTON.equals(aImageFieldType)) {
					x = BCsCommonDaoConsts.SLOT_MACHINE_EXTRA_START_BUTTON_X;
					y = BCsCommonDaoConsts.SLOT_MACHINE_EXTRA_START_BUTTON_Y;
				}
				else if (BCnSlotMachineImageFieldType.STOP_BUTTON.equals(aImageFieldType)) {
					x = BCsCommonDaoConsts.SLOT_MACHINE_STOP_BUTTON_X;
					y = BCsCommonDaoConsts.SLOT_MACHINE_STOP_BUTTON_Y;
				}
				else {
					throw new IllegalArgumentException("Unsupported field type [" + aImageFieldType + "]");
				}

				slotMachineButtonEO.setX(x);
				slotMachineButtonEO.setY(y);
				slotMachineButtonEO = slotMachineDAO.insertSlotMachineButton(slotMachineButtonEO);
			}

			aSetFunction.accept(slotMachineButtonEO);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePanelLayoutDefinitionDataOTO getSlotMachinePanelLayoutDefinitionData(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);

		BCnPermissionLevel slotMachinePanelLayoutDefinitionDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachinePanelLayoutDefinitionDataOTO slotMachinePanelLayoutDefinitionDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePanelLayoutDefinitionDataOTO(
				new BCcgdSlotMachinePanelLayoutDefinitionDataOTO(),
				slotMachinePeriodEO,
				slotMachinePanelLayoutDefinitionDataModificationPermissionLevel);

		return slotMachinePanelLayoutDefinitionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA, paramName = "aSlotMachinePanelLayoutDefinitionDataITO.slotMachinePeriodId")
	public void modifySlotMachinePanelLayoutDefinitionData(BCiSlotMachinePanelLayoutDefinitionDataITO aSlotMachinePanelLayoutDefinitionDataITO) {

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachinePanelLayoutDefinitionDataITO.getSlotMachinePeriodId(),
				LockMode.PESSIMISTIC_WRITE);

		slotMachinePeriodEO.setForceDirty(true);
		slotMachinePeriodEO.setChangeTimestamp(aSlotMachinePanelLayoutDefinitionDataITO.getChangeTimestamp());

		BCcSlotMachinePanelEO slotMachinePanelEO = slotMachinePeriodEO.getSlotMachinePanel();
		if (slotMachinePanelEO == null) {
			slotMachinePanelEO = new BCcSlotMachinePanelEO();
			slotMachinePanelEO.setSlotMachineBox(new BCcSlotMachineBoxEO());
			slotMachinePeriodEO.setSlotMachinePanel(slotMachinePanelEO);
		}
		BCcSlotMachineBoxEO slotMachineBoxEO = slotMachinePanelEO.getSlotMachineBox();

		BCcImageEO slotMachinePanelBackgroundImageEO = resolveChangedImage(
				aSlotMachinePanelLayoutDefinitionDataITO.getSlotMachinePanelBackgroundImageId(),
				slotMachinePanelEO.getBackgroundImage(),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_PANEL);
		BCcImageEO slotMachineBoxBackgroundImageEO = resolveChangedImage(
				aSlotMachinePanelLayoutDefinitionDataITO.getSlotMachineBoxBackgroundImageId(),
				slotMachineBoxEO.getBackgroundImage(),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_BOX);
		BCcImageEO leverImageEO = resolveChangedImage(
				aSlotMachinePanelLayoutDefinitionDataITO.getLeverImageId(),
				slotMachineBoxEO.getLeverImage(),
				BCnSlotMachineImageFieldType.LEVER);
		BCcImageEO leverAnimationImageEO = resolveChangedImage(
				aSlotMachinePanelLayoutDefinitionDataITO.getLeverAnimationId(),
				slotMachineBoxEO.getLeverAnimation(),
				BCnSlotMachineImageFieldType.LEVER);

		slotMachinePanelEO.setBackgroundImage(slotMachinePanelBackgroundImageEO);
		slotMachineBoxEO.setBackgroundImage(slotMachineBoxBackgroundImageEO);
		slotMachineBoxEO.setX(aSlotMachinePanelLayoutDefinitionDataITO.getSlotMachineX());
		slotMachineBoxEO.setY(aSlotMachinePanelLayoutDefinitionDataITO.getSlotMachineY());
		slotMachineBoxEO.setLeverImage(leverImageEO);
		slotMachineBoxEO.setLeverAnimation(leverAnimationImageEO);
		slotMachineBoxEO.setLeverX(aSlotMachinePanelLayoutDefinitionDataITO.getLeverX());
		slotMachineBoxEO.setLeverY(aSlotMachinePanelLayoutDefinitionDataITO.getLeverY());
		slotMachineBoxEO.setStartDelay(aSlotMachinePanelLayoutDefinitionDataITO.getLeverStartDelay());

		if (slotMachinePanelEO.getSlotMachinePanelId() == null) {
			slotMachineDAO.insertSlotMachinePanel(slotMachinePanelEO);
			slotMachineBoxEO = slotMachineDAO.insertSlotMachineBox(slotMachineBoxEO);
		}

		Collection<BCcSlotMachineImageEO> slotMachineImageCollection = slotMachineBoxEO.getSlotMachineImageCollection();
		Map<BCcDataId, BCcSlotMachineImageEO> slotMachineImageMap = slotMachineImageCollection.stream()
				.collect(Collectors.toMap(BCcSlotMachineImageEO::getSlotMachineImageId, e -> e));

		int maxSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(slotMachineImageCollection);

		for (BCiSlotMachineImageITO slotMachineImageITO : aSlotMachinePanelLayoutDefinitionDataITO.getSlotMachineImageList()) {
			BCcDataId slotMachineImageId = slotMachineImageITO.getSlotMachineImageId();

			BCcSlotMachineImageEO slotMachineImageEO =
					slotMachineImageId != null ? slotMachineImageMap.remove(slotMachineImageId) : new BCcSlotMachineImageEO();

			if (slotMachineImageEO == null) {
				throw new IllegalStateException("Invalid slot machine image [" + slotMachineImageId + "] !");
			}
			BCcImageEO imageEO = resolveChangedImage(
					slotMachineImageITO.getImageId(),
					slotMachineImageEO.getImage(),
					BCnSlotMachineImageFieldType.SLOT_MACHINE_IMAGE);

			slotMachineImageEO.setTitle(slotMachineImageITO.getTitle());
			slotMachineImageEO.setSortOrder(++maxSortOrder);
			slotMachineImageEO.setImage(imageEO);
			slotMachineImageEO.setSlotMachineBox(slotMachineBoxEO);

			if (slotMachineImageEO.getSlotMachineImageId() == null) {
				slotMachineDAO.insertSlotMachineImage(slotMachineImageEO);
			}
		}

		slotMachineDAO.flush();

		for (BCcSlotMachineImageEO slotMachineImageEO : slotMachineImageMap.values()) {
			slotMachineDAO.deleteSlotMachineImage(slotMachineImageEO);
		}

		updateSlotMachinePeriodState(slotMachinePeriodEO, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_RULES_DEFINITION_DATA, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachineRulesDefinitionDataOTO getSlotMachineRulesDefinitionData(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachinePeriodId,
				LockMode.NONE);

		Integer minimalNoPrizeCount = calculateMinimalNoPrizeCount(slotMachinePeriodEO.getLotteryPeriodId());
		BCnPermissionLevel slotMachineRulesDefinitionDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineRulesDefinitionDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachineRulesDefinitionDataOTO slotMachineRulesDefinitionDataOTO = slotMachineConfigurationTOHelper.fillSlotMachineRulesDefinitionDataOTO(
				new BCcgdSlotMachineRulesDefinitionDataOTO(),
				slotMachinePeriodEO,
				minimalNoPrizeCount,
				slotMachineRulesDefinitionDataModificationPermissionLevel);

		return slotMachineRulesDefinitionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_RULES_DEFINITION_DATA, paramName = "aSlotMachineRulesDefinitionDataITO.slotMachinePeriodId")
	public void modifySlotMachineRulesDefinitionData(BCiSlotMachineRulesDefinitionDataITO aSlotMachineRulesDefinitionDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachineRulesDefinitionDataITO.getSlotMachinePeriodId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();

		validateNoPrizeCount(lotteryPeriodEO.getLotteryPeriodId(), aSlotMachineRulesDefinitionDataITO.getNoPrizeCount(), (aMessage) -> {
			throw validationException(
					BCcgFacadeTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RULES_DEFINITION_DATA_OTO.NO_PRIZE_COUNT,
					aMessage,
					BCnMessageType.ERROR);
		});

		slotMachinePeriodEO.setMaximalDrawsPerDay(aSlotMachineRulesDefinitionDataITO.getMaximalDrawsPerDay());
		slotMachinePeriodEO.setMaximalWonPrizes(aSlotMachineRulesDefinitionDataITO.getMaximalWonPrizes());
		slotMachinePeriodEO.setCoinsPerAttempt(aSlotMachineRulesDefinitionDataITO.getCoinsPerAttempt());
		slotMachinePeriodEO.setMinimalCoinsForWin(aSlotMachineRulesDefinitionDataITO.getMinimalCoinsForWin());
		slotMachinePeriodEO.setMinimalNoWinningDraws(aSlotMachineRulesDefinitionDataITO.getMinimalNoWinningDraws());

		slotMachinePeriodEO.setForceDirty(true);
		slotMachinePeriodEO.setChangeTimestamp(aSlotMachineRulesDefinitionDataITO.getChangeTimestamp());

		lotteryPeriodEO.setNoPrizeCount(aSlotMachineRulesDefinitionDataITO.getNoPrizeCount());

		updateSlotMachinePeriodState(slotMachinePeriodEO, null);
	}

	private void validateNoPrizeCount(BCcDataId aLotteryPeriodId, Integer aNoPrizeCount, Consumer<String> aErrorConsumer) {
		int minimalNoPrizeCount = calculateMinimalNoPrizeCount(aLotteryPeriodId);
		if (aNoPrizeCount < minimalNoPrizeCount) {
			String message = BCsLocalizator.getText(
					BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDNOPRIZECOUNTVALUE,
					minimalNoPrizeCount);
			aErrorConsumer.accept(message);
		}
	}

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

		Integer wonPrizeCount = BCsCommonUtils.coalesce(lotteryDAO.resolveLotteryWonPrizeCount(
				aLotteryPeriodId,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				},
				null,
				null,
				null), 0);

		Integer minimalNoPrizeCount = alreadyPlayedDraws + (Math.max((prizeTotalCount - wonPrizeCount), 0) + 1) * MINIMAL_NO_PRIZE_COUNT_FACTOR;

		return minimalNoPrizeCount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachineOverviewDefinitionDataOTO getSlotMachineOverviewDefinitionData(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachinePeriodId,
				LockMode.NONE);

		BCnPermissionLevel slotMachineOverviewDefinitionDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineOverviewDefinitionDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachineOverviewDefinitionDataOTO slotMachineOverviewDefinitionDataOTO = slotMachineConfigurationTOHelper.fillSlotMachineOverviewDefinitionDataOTO(
				new BCcgdSlotMachineOverviewDefinitionDataOTO(),
				slotMachinePeriodEO,
				slotMachineOverviewDefinitionDataModificationPermissionLevel);

		return slotMachineOverviewDefinitionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA, paramName = "aSlotMachineOverviewDefinitionDataITO.slotMachinePeriodId")
	public void modifySlotMachineOverviewDefinitionData(BCiSlotMachineOverviewDefinitionDataITO aSlotMachineOverviewDefinitionDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachineOverviewDefinitionDataITO.getSlotMachinePeriodId(),
				LockMode.PESSIMISTIC_WRITE);

		slotMachinePeriodEO.setChangeTimestamp(aSlotMachineOverviewDefinitionDataITO.getChangeTimestamp());
		slotMachinePeriodEO.setForceDirty(true);

		BCcSlotMachineOverviewEO slotMachineOverviewEO = slotMachinePeriodEO.getSlotMachineOverview();
		if (slotMachineOverviewEO == null) {
			slotMachineOverviewEO = new BCcSlotMachineOverviewEO();
			slotMachinePeriodEO.setSlotMachineOverview(slotMachineOverviewEO);
		}

		BCcImageEO backgroundImageEO = resolveChangedImage(
				aSlotMachineOverviewDefinitionDataITO.getBackgroundImageId(),
				slotMachineOverviewEO.getBackgroundImage(),
				BCnSlotMachineImageFieldType.OVERVIEW_BACKGROUND);

		slotMachineOverviewEO.setTitle(aSlotMachineOverviewDefinitionDataITO.getTitle());
		slotMachineOverviewEO.setBackgroundImage(backgroundImageEO);
		slotMachineOverviewEO.setPuzzleActive(aSlotMachineOverviewDefinitionDataITO.isPuzzleActive());

		if (slotMachineOverviewEO.getSlotMachineOverviewId() == null) {
			slotMachineDAO.insertSlotMachineOverview(slotMachineOverviewEO);
		}

		Map<Integer, BCcSlotMachinePuzzleEO> puzzleMap = slotMachineOverviewEO.getSlotMachinePuzzleCollection().stream()
				.collect(Collectors.toMap(BCcSlotMachinePuzzleEO::getPuzzlePosition, e -> e));

		updatePuzzleImage(sessionUser, slotMachineOverviewEO, puzzleMap, 1, aSlotMachineOverviewDefinitionDataITO.getPuzzleDefinition1());
		updatePuzzleImage(sessionUser, slotMachineOverviewEO, puzzleMap, 2, aSlotMachineOverviewDefinitionDataITO.getPuzzleDefinition2());
		updatePuzzleImage(sessionUser, slotMachineOverviewEO, puzzleMap, 3, aSlotMachineOverviewDefinitionDataITO.getPuzzleDefinition3());
		updatePuzzleImage(sessionUser, slotMachineOverviewEO, puzzleMap, 4, aSlotMachineOverviewDefinitionDataITO.getPuzzleDefinition4());
		updatePuzzleImage(sessionUser, slotMachineOverviewEO, puzzleMap, 5, aSlotMachineOverviewDefinitionDataITO.getPuzzleDefinition5());
		updatePuzzleImage(sessionUser, slotMachineOverviewEO, puzzleMap, 6, aSlotMachineOverviewDefinitionDataITO.getPuzzleDefinition6());

		for (BCcSlotMachinePuzzleEO slotMachinePuzzleEO : puzzleMap.values()) {
			slotMachineDAO.deleteSlotMachinePuzzle(slotMachinePuzzleEO);
		}

		updateSlotMachinePeriodState(slotMachinePeriodEO, null);
	}

	private void updatePuzzleImage(
			BCiSessionUser aSessionUser,
			BCcSlotMachineOverviewEO aSlotMachineOverviewEO,
			Map<Integer, BCcSlotMachinePuzzleEO> aSlotMachinePuzzleMap,
			int aPosition,
			BCiSlotMachineOverviewPuzzleDefinitionITO aSlotMachineOverviewPuzzleDefinitionITO) {

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePuzzleEO slotMachinePuzzleEO = aSlotMachinePuzzleMap.remove(aPosition);

		if (aSlotMachineOverviewPuzzleDefinitionITO == null) {
			if (slotMachinePuzzleEO != null) {
				slotMachineDAO.deleteSlotMachinePuzzle(slotMachinePuzzleEO);
			}
			return;
		}

		slotMachinePuzzleEO = slotMachinePuzzleEO != null ? slotMachinePuzzleEO : new BCcSlotMachinePuzzleEO();
		slotMachinePuzzleEO.setSlotMachineOverview(aSlotMachineOverviewEO);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.setTime(aSlotMachineOverviewPuzzleDefinitionITO.getActiveSince());
		Date activeSince = BCsDateTimeUtils.getStartOfDay(calendar);

		BCcImageEO activeImageEO = resolveChangedImage(
				aSlotMachineOverviewPuzzleDefinitionITO.getActiveImageId(),
				slotMachinePuzzleEO.getActiveImage(),
				BCnSlotMachineImageFieldType.PUZZLE);
		BCcImageEO defaultImageEO = resolveChangedImage(
				aSlotMachineOverviewPuzzleDefinitionITO.getDefaultImageId(),
				slotMachinePuzzleEO.getDefaultImage(),
				BCnSlotMachineImageFieldType.PUZZLE);

		slotMachinePuzzleEO.setPuzzlePosition(aPosition);
		slotMachinePuzzleEO.setTitle(aSlotMachineOverviewPuzzleDefinitionITO.getTitle());
		slotMachinePuzzleEO.setActiveSince(activeSince);
		slotMachinePuzzleEO.setActiveImage(activeImageEO);
		slotMachinePuzzleEO.setDefaultImage(defaultImageEO);

		if (slotMachinePuzzleEO.getSlotMachinePuzzleId() == null) {
			slotMachineDAO.insertSlotMachinePuzzle(slotMachinePuzzleEO);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePrizeOverviewDefinitionDataOTO getSlotMachinePrizeOverviewDefinitionData(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachinePeriodId,
				LockMode.NONE);

		BCnPermissionLevel slotMachinePrizeOverviewDefinitionDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachinePrizeOverviewDefinitionDataOTO slotMachinePrizeOverviewDefinitionOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeOverviewDefinitionDataOTO(
				new BCcgdSlotMachinePrizeOverviewDefinitionDataOTO(),
				slotMachinePeriodEO,
				slotMachinePrizeOverviewDefinitionDataModificationPermissionLevel);

		return slotMachinePrizeOverviewDefinitionOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA, paramName = "aSlotMachinePrizeOverviewDefinitionDataITO.slotMachinePeriodId")
	public void modifySlotMachinePrizeOverviewDefinitionData(BCiSlotMachinePrizeOverviewDefinitionDataITO aSlotMachinePrizeOverviewDefinitionDataITO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aSlotMachinePrizeOverviewDefinitionDataITO.getSlotMachinePeriodId(),
				LockMode.PESSIMISTIC_WRITE);

		slotMachinePeriodEO.setChangeTimestamp(aSlotMachinePrizeOverviewDefinitionDataITO.getChangeTimestamp());
		slotMachinePeriodEO.setForceDirty(true);

		BCcSlotMachinePrizeOverviewEO currentSlotMachinePrizeOverviewEO = slotMachinePeriodEO.getCurrentSlotMachinePrizeOverview();
		if (currentSlotMachinePrizeOverviewEO == null) {
			currentSlotMachinePrizeOverviewEO = new BCcSlotMachinePrizeOverviewEO();
			slotMachinePeriodEO.setCurrentSlotMachinePrizeOverview(currentSlotMachinePrizeOverviewEO);
		}
		BCcImageEO currentOverviewBackgroundImageEO = resolveChangedImage(
				aSlotMachinePrizeOverviewDefinitionDataITO.getCurrentPrizeOverviewBackgroundImageId(),
				currentSlotMachinePrizeOverviewEO.getBackgroundImage(),
				BCnSlotMachineImageFieldType.PRIZE_OVERVIEW_BACKGROUND);
		currentSlotMachinePrizeOverviewEO.setBackgroundImage(currentOverviewBackgroundImageEO);

		if (currentSlotMachinePrizeOverviewEO.getSlotMachinePrizeOverviewId() == null) {
			slotMachineDAO.insertSlotMachinePrizeOverview(currentSlotMachinePrizeOverviewEO);
		}

		boolean wonPrizeOverviewActive = aSlotMachinePrizeOverviewDefinitionDataITO.isWonPrizeOverviewActive();
		if (wonPrizeOverviewActive == (aSlotMachinePrizeOverviewDefinitionDataITO.getWonPrizeOverviewBackgroundImageId() == null)) {
			throw new IllegalArgumentException("Won prize overview background can be set only when won prize overview is active");
		}
		slotMachinePeriodEO.setWonSlotMachinePrizeOverviewActive(wonPrizeOverviewActive);

		BCcSlotMachinePrizeOverviewEO wonSlotMachinePrizeOverviewEO = slotMachinePeriodEO.getWonSlotMachinePrizeOverview();
		if (wonPrizeOverviewActive) {
			if (wonSlotMachinePrizeOverviewEO == null) {
				wonSlotMachinePrizeOverviewEO = new BCcSlotMachinePrizeOverviewEO();
				slotMachinePeriodEO.setWonSlotMachinePrizeOverview(wonSlotMachinePrizeOverviewEO);
			}

			BCcImageEO wonOverviewBackgroundImageEO = resolveChangedImage(
					aSlotMachinePrizeOverviewDefinitionDataITO.getWonPrizeOverviewBackgroundImageId(),
					wonSlotMachinePrizeOverviewEO.getBackgroundImage(),
					BCnSlotMachineImageFieldType.PRIZE_OVERVIEW_BACKGROUND);
			wonSlotMachinePrizeOverviewEO.setBackgroundImage(wonOverviewBackgroundImageEO);

			if (wonSlotMachinePrizeOverviewEO.getSlotMachinePrizeOverviewId() == null) {
				slotMachineDAO.insertSlotMachinePrizeOverview(wonSlotMachinePrizeOverviewEO);
			}
		}
		else if (wonSlotMachinePrizeOverviewEO != null) {
			slotMachinePeriodEO.setWonSlotMachinePrizeOverview(null);
			slotMachineDAO.deleteSlotMachinePrizeOverview(wonSlotMachinePrizeOverviewEO);
		}

		updateSlotMachinePeriodState(slotMachinePeriodEO, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_LIST, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePrizeCategoryBrowseViewOTO getSlotMachinePrizeCategoryBrowseView(
			BCcDataId aSlotMachinePeriodId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		List<BCiSlotMachinePrizeCategoryItemOTO> slotMachinePrizeCategoryItemList = slotMachineDAO.getSlotMachinePrizeCategoryItemList(
				aSlotMachinePeriodId,
				aDataFilter);
		Long totalCount = slotMachineDAO.getSlotMachinePrizeCategoryCount(aSlotMachinePeriodId, aDataFilter);

		BCnPermissionLevel slotMachinePrizeCategoryCreationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryCreationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachinePrizeCategoryBrowseViewOTO slotMachinePrizeCategoryBrowseViewOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeCategoryBrowseViewOTO(
				new BCcgdSlotMachinePrizeCategoryBrowseViewOTO(),
				slotMachinePrizeCategoryItemList,
				totalCount,
				slotMachinePrizeCategoryCreationPermissionLevel);

		return slotMachinePrizeCategoryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_LIST, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySlotMachinePrizeCategoryGridConfiguration(
			BCcDataId aSlotMachinePeriodId,
			BCnSlotMachinePrizeCategoryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_LIST, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public String getSlotMachinePrizeCategoryBrowseExportAsyncProcess(BCcDataId aSlotMachinePeriodId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSlotMachinePrizeCategoryBrowseExport(aSlotMachinePeriodId, aFilter, processTask));
		return pId;
	}

	/**
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createSlotMachinePrizeCategoryBrowseExport(
			BCcDataId aSlotMachinePeriodId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSlotMachineDAO().getSlotMachinePrizeCategoryItemList(
						aSlotMachinePeriodId,
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_CATEGORY, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSlotMachinePrizeCategoryDetailOTO getSlotMachinePrizeCategoryDetail(BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);

		BCnPermissionLevel slotMachinePrizeCategoryDeletionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryDeletionPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);
		BCnPermissionLevel slotMachinePrizeCategoryBaseDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryBaseDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);
		BCnPermissionLevel slotMachinePrizeCategorySettingsDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategorySettingsDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCnPermissionLevel slotMachinePrizeCategoryMonetaryDataViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryMonetaryDataViewingPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCnPermissionLevel slotMachinePrizeParameterListViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeParameterListViewingPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCigdSlotMachinePrizeCategoryDetailOTO slotMachinePrizeCategoryDetailOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeCategoryDetailOTO(
				new BCcgdSlotMachinePrizeCategoryDetailOTO(),
				lotteryPrizeCategoryEO,
				slotMachinePrizeCategoryDeletionPermissionLevel,
				slotMachinePrizeCategoryBaseDataViewingPermissionLevel,
				slotMachinePrizeCategoryMonetaryDataViewingPermissionLevel,
				slotMachinePrizeCategorySettingsDataViewingPermissionLevel,
				slotMachinePrizeParameterListViewingPermissionLevel);

		return slotMachinePrizeCategoryDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PRIZE_CATEGORY, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePrizeCategoryDetailOTO getSlotMachinePrizeCategoryDetailForNewCategory(BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel slotMachinePrizeCategoryDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePrizeCategoryBaseDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel slotMachinePrizeCategoryMonetaryDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePrizeCategorySettingsDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePrizeParameterListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCigdSlotMachinePrizeCategoryDetailOTO slotMachinePrizeCategoryDetailOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeCategoryDetailOTO(
				new BCcgdSlotMachinePrizeCategoryDetailOTO(),
				null,
				slotMachinePrizeCategoryDeletionPermissionLevel,
				slotMachinePrizeCategoryBaseDataViewingPermissionLevel,
				slotMachinePrizeCategoryMonetaryDataViewingPermissionLevel,
				slotMachinePrizeCategorySettingsDataViewingPermissionLevel,
				slotMachinePrizeParameterListViewingPermissionLevel);

		return slotMachinePrizeCategoryDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PRIZE_CATEGORY, paramName = "aNewSlotMachinePrizeCategoryITO.slotMachinePeriodId")
	public BCcDataId createSlotMachinePrizeCategory(BCiNewSlotMachinePrizeCategoryITO aNewSlotMachinePrizeCategoryITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aNewSlotMachinePrizeCategoryITO.getSlotMachinePeriodId(),
				LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();
		int sortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(lotteryPeriodEO.getLotteryPrizeCategoryCollection()) + 1;

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = new BCcLotteryPrizeCategoryEO();
		lotteryPrizeCategoryEO.setLotteryPeriod(lotteryPeriodEO);

		lotteryPrizeCategoryEO.setPrizeCategoryCode(BCsCommonDaoUtils.resolveLotteryPrizeCategoryCode(lotteryPrizeCategoryEO, sortOrder));
		lotteryPrizeCategoryEO.setSalesmanPossibleWins(1);
		lotteryPrizeCategoryEO.setMinimalCoinsForWin(slotMachinePeriodEO.getMinimalCoinsForWin());
		lotteryPrizeCategoryEO.setMinimalNoWinningDraws(slotMachinePeriodEO.getMinimalNoWinningDraws());
		lotteryPrizeCategoryEO.setPrizeCategoryNumber(1);
		lotteryPrizeCategoryEO.setSortOrder(sortOrder);

		BCcLotteryPrizeEO lotteryPrizeEO = new BCcLotteryPrizeEO();
		lotteryPrizeEO.setLotteryPrizeCategory(lotteryPrizeCategoryEO);
		lotteryPrizeEO.setPrizeCode(lotteryPrizeCategoryEO.getPrizeCategoryCode());
		lotteryPrizeEO.setSalesmanPossibleWins(lotteryPrizeCategoryEO.getSalesmanPossibleWins());
		lotteryPrizeEO.setSortOrder(1);

		updateSlotMachinePrizeCategoryData(lotteryPrizeCategoryEO, lotteryPrizeEO, null, aNewSlotMachinePrizeCategoryITO);

		lotteryPrizeCategoryEO = lotteryDAO.insertLotteryPrizeCategory(lotteryPrizeCategoryEO);
		lotteryDAO.insertLotteryPrize(lotteryPrizeEO);

		updateSlotMachinePeriodState(slotMachinePeriodEO, null);

		return lotteryPrizeCategoryEO.getLotteryPrizeCategoryId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.DELETE_SLOT_MACHINE_PRIZE_CATEGORY, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public void deleteSlotMachinePrizeCategory(BCcDataId aSlotMachinePrizeCategoryId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(
				aSlotMachinePrizeCategoryId,
				LockMode.PESSIMISTIC_WRITE);
		lotteryPrizeCategoryEO.setChangeTimestamp(aChangeTimestamp);

		BCcSlotMachineImageEO slotMachineImageEO = slotMachineDAO.findSlotMachineImage(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
		if (slotMachineImageEO != null) {
			slotMachineImageEO.setLotteryPrizeCategory(null);
		}

		for (BCcSlotMachinePreviewDrawEO slotMachinePreviewDrawEO : slotMachineDAO.getSlotMachinePreviewDrawList(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId())) {
			slotMachineDAO.deleteSlotMachinePreviewDraw(slotMachinePreviewDrawEO);
		}

		deletePrizeDefinition(lotteryPrizeCategoryEO);
		lotteryDAO.deleteLotteryPrizeCategory(lotteryPrizeCategoryEO);

		updateSlotMachinePeriodState(resolveSlotMachinePeriod(lotteryPrizeCategoryEO.getLotteryPeriod()), null);
	}

	private void deletePrizeDefinition(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(aLotteryPrizeCategoryEO);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinitionByLotteryPrize(lotteryPrizeEO.getLotteryPrizeId());
		if (prizeDefinitionEO != null) {
			prizeDAO.deletePrizeDefinition(prizeDefinitionEO);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_CATEGORY, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSlotMachinePrizeCategoryBaseDataOTO getSlotMachinePrizeCategoryBaseData(BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);
		BCcSlotMachineImageEO slotMachineImageEO = slotMachineDAO.findSlotMachineImage(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId());

		BCnPermissionLevel slotMachinePrizeCategoryBaseDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryBaseDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCnPermissionLevel slotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCiSlotMachinePrizeCategoryBaseDataOTO slotMachinePrizeCategoryBaseDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeCategoryBaseDataOTO(
				new BCcgdSlotMachinePrizeCategoryBaseDataOTO(),
				lotteryPrizeCategoryEO,
				slotMachineImageEO,
				slotMachinePrizeCategoryBaseDataModificationPermissionLevel,
				slotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel);

		return slotMachinePrizeCategoryBaseDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PRIZE_CATEGORY, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePrizeCategoryBaseDataOTO getSlotMachinePrizeCategoryBaseDataForNewCategory(BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel slotMachinePrizeCategoryBaseDataModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiSlotMachinePrizeCategoryBaseDataOTO slotMachinePrizeCategoryBaseDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeCategoryBaseDataOTOForNewCategory(
				new BCcgdSlotMachinePrizeCategoryBaseDataOTO(),
				slotMachinePrizeCategoryBaseDataModificationPermissionLevel,
				slotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel);

		return slotMachinePrizeCategoryBaseDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_BASE_DATA, paramName = "aChangedSlotMachinePrizeCategoryBaseDataITO.slotMachinePrizeCategoryId")
	public void modifySlotMachinePrizeCategoryBaseData(BCiChangedSlotMachinePrizeCategoryBaseDataITO aChangedSlotMachinePrizeCategoryBaseDataITO) {

		BCcDataId slotMachinePrizeCategoryId = aChangedSlotMachinePrizeCategoryBaseDataITO.getSlotMachinePrizeCategoryId();

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(
				slotMachinePrizeCategoryId,
				LockMode.PESSIMISTIC_WRITE);

		BCnPermissionLevel permissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel(
				getSessionUser(),
				slotMachinePrizeCategoryId);

		BCsCommonUtils.validateValue(
				aChangedSlotMachinePrizeCategoryBaseDataITO.isExtraDraw(),
				lotteryPrizeCategoryEO.isExtraDrawPrize(),
				!BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.IS_EXTRA_DRAW_PRIZE_NULLABLE,
				permissionLevel,
				"isExtraDraw");

		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinitionByLotteryPrize(lotteryPrizeEO.getLotteryPrizeId());

		updateSlotMachinePrizeCategoryData(
				lotteryPrizeCategoryEO,
				lotteryPrizeEO,
				prizeDefinitionEO,
				aChangedSlotMachinePrizeCategoryBaseDataITO);
		lotteryPrizeCategoryEO.setChangeTimestamp(aChangedSlotMachinePrizeCategoryBaseDataITO.getChangeTimestamp());

		updateSlotMachinePeriodState(resolveSlotMachinePeriod(lotteryPrizeCategoryEO.getLotteryPeriod()), null);
	}

	private void updateSlotMachinePrizeCategoryData(
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			BCcLotteryPrizeEO aLotteryPrizeEO,
			BCcPrizeDefinitionEO aPrizeDefinitionEO,
			BCiSlotMachinePrizeCategoryITO aSlotMachinePrizeCategoryITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		aLotteryPrizeCategoryEO.setPrizeCategoryName(aSlotMachinePrizeCategoryITO.getPrizeCategoryName());
		aLotteryPrizeEO.setPrizeName(aSlotMachinePrizeCategoryITO.getPrizeCategoryName());

		if (aPrizeDefinitionEO != null) {
			if (aSlotMachinePrizeCategoryITO.isExtraDraw()) {
				prizeDAO.deletePrizeDefinition(aPrizeDefinitionEO);
			}
			else {
				aPrizeDefinitionEO.setPrizeName(aSlotMachinePrizeCategoryITO.getPrizeCategoryName());
			}
		}

		aLotteryPrizeCategoryEO.setPrizeCategoryDescription(aSlotMachinePrizeCategoryITO.getPrizeCategoryDescription());
		aLotteryPrizeCategoryEO.setExtraDrawPrize(aSlotMachinePrizeCategoryITO.isExtraDraw());
		aLotteryPrizeCategoryEO.setPrizeTotalCount(aSlotMachinePrizeCategoryITO.getPrizeTotalCount());
		aLotteryPrizeCategoryEO.setBusinessSalesmanPrizeTotalCount(aSlotMachinePrizeCategoryITO.getBusinessSalesmanPrizeTotalCount());
		aLotteryPrizeEO.setPrizeCount(aSlotMachinePrizeCategoryITO.getPrizeTotalCount());
		aLotteryPrizeCategoryEO.setFirstWin(aSlotMachinePrizeCategoryITO.isFirstWin());
		aLotteryPrizeCategoryEO.setMinimalCoinsForWin(aSlotMachinePrizeCategoryITO.getMinimalCoinsForWin());
		aLotteryPrizeCategoryEO.setMinimalNoWinningDraws(aSlotMachinePrizeCategoryITO.getMinimalNoWinningDraws());

		BCcDataId slotMachineImageId = aSlotMachinePrizeCategoryITO.getSlotMachineImageId();
		BCcSlotMachineImageEO newSlotMachineImageEO =
				slotMachineImageId != null ? slotMachineDAO.getSlotMachineImage(slotMachineImageId, LockMode.NONE) : null;
		BCcSlotMachineImageEO oldSlotMachineImageEO = aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId() != null
				? slotMachineDAO.findSlotMachineImage(aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId())
				: null;

		if (!BCsObjectUtils.objectsEqual(newSlotMachineImageEO, oldSlotMachineImageEO, true)) {
			if (oldSlotMachineImageEO != null) {
				oldSlotMachineImageEO.setLotteryPrizeCategory(null);
			}
			if (newSlotMachineImageEO != null) {
				newSlotMachineImageEO.setLotteryPrizeCategory(aLotteryPrizeCategoryEO);
			}
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSlotMachinePrizeCategoryMonetaryDataOTO getSlotMachinePrizeCategoryMonetaryData(BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);
		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinitionByLotteryPrize(lotteryPrizeEO.getLotteryPrizeId());

		ArrayList<BCnPrizeRefusalDeadlineType> prizeRefusalDeadlineTypeList = new ArrayList<>(Arrays.asList(
				BCnPrizeRefusalDeadlineType.HOURS,
				BCnPrizeRefusalDeadlineType.DAYS,
				BCnPrizeRefusalDeadlineType.ABSOLUTE));

		BCnPermissionLevel slotMachinePrizeCategoryMonetaryDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCnPermissionLevel slotMachinePrizeCategoryPriceModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryPriceModificationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);
		BCnPermissionLevel slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCiSlotMachinePrizeCategoryMonetaryDataOTO slotMachinePrizeCategoryMonetaryDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeCategoryMonetaryData(
				new BCcgdSlotMachinePrizeCategoryMonetaryDataOTO(),
				prizeRefusalDeadlineTypeList,
				lotteryPrizeCategoryEO,
				prizeDefinitionEO,
				slotMachinePrizeCategoryPriceModificationPermissionLevel,
				slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
				slotMachinePrizeCategoryMonetaryDataModificationPermissionLevel
		);

		return slotMachinePrizeCategoryMonetaryDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA, paramName = "aSlotMachinePrizeCategoryMonetaryDataITO.slotMachinePrizeCategoryId")
	public void modifySlotMachinePrizeCategoryMonetaryData(BCiSlotMachinePrizeCategoryMonetaryDataITO aSlotMachinePrizeCategoryMonetaryDataITO) {

		BCnPrizeRefusalDeadlineType prizeRefusalDeadlineType = aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeRefusalDeadlineType();
		Date prizeRefusalDeadline = aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeRefusalDeadline();
		Integer refusalDecisionPeriod = aSlotMachinePrizeCategoryMonetaryDataITO.getRefusalDecisionPeriod();

		if (BCnPrizeRefusalDeadlineType.HOURS.equals(prizeRefusalDeadlineType) || BCnPrizeRefusalDeadlineType.DAYS.equals(
				prizeRefusalDeadlineType)) {
			if (prizeRefusalDeadline != null || refusalDecisionPeriod == null) {
				throw new IllegalStateException("PrizeRefusalDeadline has to be NULL and RefusalDecisionPeriod can not be NULL!");
			}
		}
		else if (BCnPrizeRefusalDeadlineType.ABSOLUTE.equals(prizeRefusalDeadlineType)) {
			if (prizeRefusalDeadline == null || refusalDecisionPeriod != null) {
				throw new IllegalStateException("PrizeRefusalDeadline can not be NULL and RefusalDecisionPeriod has to be NULL!");
			}
		}
		else {
			throw new IllegalStateException("Unsupported deadline typ [" + prizeRefusalDeadlineType + "]!");
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId slotMachinePrizeCategoryId = aSlotMachinePrizeCategoryMonetaryDataITO.getSlotMachinePrizeCategoryId();
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(slotMachinePrizeCategoryId, LockMode.NONE);
		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinitionByLotteryPrize(lotteryPrizeEO.getLotteryPrizeId());

		if (prizeDefinitionEO == null) {

			BCcDepartmentEO departmentEO = systemDAO.getDepartment(sessionUser.getCurrentDepartmentId());

			BCcLotteryPeriodEO lotteryPeriodEO = lotteryPrizeCategoryEO.getLotteryPeriod();
			BCcLotteryEO lotteryEO = lotteryPeriodEO.getLottery();

			Integer year = slotMachineCoreService.resolvePrizeDefinitionYear(lotteryEO.getLotteryId());

			prizeDefinitionEO = new BCcPrizeDefinitionEO();

			prizeDefinitionEO.setDepartment(departmentEO);
			prizeDefinitionEO.setYear(year);
			prizeDefinitionEO.setPrizeCode(lotteryPrizeEO.getPrizeCode());
			prizeDefinitionEO.setPrizeName(lotteryPrizeEO.getPrizeName());
			prizeDefinitionEO.setPrizeType(BCnPrizeType.LOTTERY);
			prizeDefinitionEO.setLotteryPrize(lotteryPrizeEO);
			prizeDefinitionEO.setTrophySaleEvaluationGroup(null);
		}

		BCnPermissionLevel slotMachinePrizeCategoryPriceModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryPriceModificationPermissionLevel(
				sessionUser,
				slotMachinePrizeCategoryId);

		BCsCommonUtils.validateValue(
				aSlotMachinePrizeCategoryMonetaryDataITO.getPrice(),
				prizeDefinitionEO.getPrice(),
				!BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_NULLABLE,
				slotMachinePrizeCategoryPriceModificationPermissionLevel,
				"price");

		BCnPermissionLevel slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel(
				sessionUser,
				slotMachinePrizeCategoryId);

		BCsCommonUtils.validateValue(
				aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeCount(),
				prizeDefinitionEO.getPrizeCount(),
				!BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_COUNT_NULLABLE,
				slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
				"prizeCount");
		BCsCommonUtils.validateValue(
				aSlotMachinePrizeCategoryMonetaryDataITO.isPrizeSplitPossible(),
				prizeDefinitionEO.isPrizeSplitPossible(),
				!BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.IS_PRIZE_SPLIT_POSSIBLE_NULLABLE,
				slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
				"isPrizeSplitPossible");
		BCsCommonUtils.validateValue(
				aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeAvailableAt(),
				prizeDefinitionEO.getPrizeAvailableAt(),
				!BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE,
				slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
				"prizeAvailableAt");
		BCsCommonUtils.validateValue(
				aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeRefusalDeadlineType(),
				prizeDefinitionEO.getPrizeRefusalDeadlineType(),
				!BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_REFUSAL_DEADLINE_TYPE_NULLABLE,
				slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
				"prizeRefusalDeadlineType");
		BCsCommonUtils.validateValue(
				aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeRefusalDeadline(),
				prizeDefinitionEO.getRefusalDeadline(),
				!BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DEADLINE_NULLABLE,
				slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
				"refusalDeadline");
		BCsCommonUtils.validateValue(
				aSlotMachinePrizeCategoryMonetaryDataITO.getRefusalDecisionPeriod(),
				prizeDefinitionEO.getRefusalDecisionPeriod(),
				!BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_NULLABLE,
				slotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
				"refusalDecisionPeriod");

		boolean priceUpdated = false;
		if (prizeDefinitionEO.getPrizeDefinitionId() != null
				&& prizeDefinitionEO.getPrice().compareTo(aSlotMachinePrizeCategoryMonetaryDataITO.getPrice()) != 0) {
			priceUpdated = true;
		}

		prizeDefinitionEO.setPrizeCount(aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeCount());
		prizeDefinitionEO.setPrice(aSlotMachinePrizeCategoryMonetaryDataITO.getPrice());
		prizeDefinitionEO.setPrizeSplitPossible(aSlotMachinePrizeCategoryMonetaryDataITO.isPrizeSplitPossible());
		prizeDefinitionEO.setPrizeAvailableAt(aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeAvailableAt());
		prizeDefinitionEO.setPrizeRefusalDeadlineType(aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeRefusalDeadlineType());
		prizeDefinitionEO.setRefusalDeadline(aSlotMachinePrizeCategoryMonetaryDataITO.getPrizeRefusalDeadline());
		prizeDefinitionEO.setRefusalDecisionPeriod(aSlotMachinePrizeCategoryMonetaryDataITO.getRefusalDecisionPeriod());

		if (prizeDefinitionEO.getPrizeDefinitionId() == null) {
			prizeDAO.insertPrizeDefinition(prizeDefinitionEO);
		}

		updateSlotMachinePeriodState(resolveSlotMachinePeriod(lotteryPrizeCategoryEO.getLotteryPeriod()), null);

		if (priceUpdated) {
			prizeCoreService.updatePrizesTaxation(sessionUser, prizeDefinitionEO.getPrizeDefinitionId());
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSlotMachinePrizeCategorySettingsDataOTO getSlotMachinePrizeCategorySettingsData(BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);
		BCnSlotMachineImageFieldType imageFieldType = resolveSlotMachinePrizeCategoryImageFieldType(lotteryPrizeCategoryEO);

		BCnPermissionLevel slotMachinePrizeCategorySettingsDataModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeCategorySettingsDataModificationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCiSlotMachinePrizeCategorySettingsDataOTO slotMachinePrizeCategorySettingsDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeCategorySettingsDataOTO(
				new BCcgdSlotMachinePrizeCategorySettingsDataOTO(),
				lotteryPrizeCategoryEO,
				imageFieldType,
				slotMachinePrizeCategorySettingsDataModificationPermissionLevel);

		return slotMachinePrizeCategorySettingsDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA, paramName = "aSlotMachinePrizeCategorySettingsDataITO.slotMachinePrizeCategoryId")
	public void modifySlotMachinePrizeCategorySettingsData(BCiSlotMachinePrizeCategorySettingsDataITO aSlotMachinePrizeCategorySettingsDataITO) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(
				aSlotMachinePrizeCategorySettingsDataITO.getSlotMachinePrizeCategoryId(),
				LockMode.PESSIMISTIC_WRITE);

		lotteryPrizeCategoryEO.setChangeTimestamp(aSlotMachinePrizeCategorySettingsDataITO.getChangeTimestamp());
		lotteryPrizeCategoryEO.setPrizeWinnerTitle(aSlotMachinePrizeCategorySettingsDataITO.getPrizeWinnerTitle());
		lotteryPrizeCategoryEO.setPrizeWinnerDescription(aSlotMachinePrizeCategorySettingsDataITO.getPrizeWinnerDescription());
		lotteryPrizeCategoryEO.setPrizeCategoryImageX(aSlotMachinePrizeCategorySettingsDataITO.getX());
		lotteryPrizeCategoryEO.setPrizeCategoryImageY(aSlotMachinePrizeCategorySettingsDataITO.getY());

		BCnSlotMachineImageFieldType imageFieldType = resolveSlotMachinePrizeCategoryImageFieldType(lotteryPrizeCategoryEO);

		BCcImageEO prizeCategoryImageEO = resolveChangedImage(
				aSlotMachinePrizeCategorySettingsDataITO.getPrizeCategoryImageId(),
				lotteryPrizeCategoryEO.getPrizeCategoryImage(),
				imageFieldType);
		BCcImageEO wonPrizeCategoryImageEO = resolveChangedImage(
				aSlotMachinePrizeCategorySettingsDataITO.getWonPrizeCategoryImageId(),
				lotteryPrizeCategoryEO.getWonPrizeCategoryImage(),
				imageFieldType);

		lotteryPrizeCategoryEO.setPrizeCategoryImage(prizeCategoryImageEO);
		lotteryPrizeCategoryEO.setWonPrizeCategoryImage(wonPrizeCategoryImageEO);

		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);

		BCcImageEO prizeImageEO = resolveChangedImage(
				aSlotMachinePrizeCategorySettingsDataITO.getPrizeImageId(),
				lotteryPrizeEO.getPrizeImage(),
				BCnSlotMachineImageFieldType.PRIZE);
		lotteryPrizeEO.setPrizeImage(prizeImageEO);
		lotteryPrizeEO.setWonPrizeImage(prizeImageEO);

		updateSlotMachinePeriodState(resolveSlotMachinePeriod(lotteryPrizeCategoryEO.getLotteryPeriod()), null);
	}

	private BCnSlotMachineImageFieldType resolveSlotMachinePrizeCategoryImageFieldType(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(
				aLotteryPrizeCategoryEO.getLotteryPeriod().getLotteryPeriodId(),
				LockMode.NONE);

		BCnSlotMachineMode slotMachineMode = slotMachinePeriodEO.getSlotMachineMode();
		BCnSlotMachineImageFieldType imageFieldType;
		if (BCnSlotMachineMode.SIMPLE.equals(slotMachineMode)) {
			imageFieldType = BCnSlotMachineImageFieldType.PRIZE_OVERVIEW_BACKGROUND;
		}
		else if (BCnSlotMachineMode.COMPLEX.equals(slotMachineMode)) {
			imageFieldType = BCnSlotMachineImageFieldType.PRIZE_CATEGORY_ICON;
		}
		else {
			throw new IllegalStateException("Unsupported slot machine mode [" + slotMachineMode + "]");
		}

		return imageFieldType;
	}

	/* Slot machine prize parameter */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_PARAMETER_LIST, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSlotMachinePrizeParameterBrowseViewOTO getSlotMachinePrizeParameterBrowseView(
			BCcDataId aSlotMachinePrizeCategoryId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);
		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);

		List<BCiSlotMachinePrizeParameterItemOTO> itemList = slotMachineDAO.getSlotMachinePrizeParameterItemList(
				lotteryPrizeEO.getLotteryPrizeId(),
				aDataFilter);
		Long count = slotMachineDAO.getSlotMachinePrizeParameterCount(
				lotteryPrizeEO.getLotteryPrizeId(),
				aDataFilter);

		BCnPermissionLevel slotMachinePrizeParameterCreationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeParameterCreationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeCategoryId);

		BCiSlotMachinePrizeParameterBrowseViewOTO slotMachinePrizeParameterBrowseViewOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeParameterBrowseViewOTO(
				new BCcgdSlotMachinePrizeParameterBrowseViewOTO(),
				itemList,
				count,
				slotMachinePrizeParameterCreationPermissionLevel);

		return slotMachinePrizeParameterBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_PARAMETER_LIST, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySlotMachinePrizeParameterGridConfiguration(
			BCcDataId aSlotMachinePrizeCategoryId,
			BCnSlotMachinePrizeCategoryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_PARAMETER_LIST, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public String getSlotMachinePrizeParameterBrowseExportAsyncProcess(
			BCcDataId aSlotMachinePrizeCategoryId,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSlotMachinePrizeParameterBrowseExport(aSlotMachinePrizeCategoryId, aFilter, processTask));

		return pId;
	}

	/**
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createSlotMachinePrizeParameterBrowseExport(
			BCcDataId aSlotMachinePrizeCategoryId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);
		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> slotMachineDAO.getSlotMachinePrizeParameterItemList(
						lotteryPrizeEO.getLotteryPrizeId(),
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PRIZE_PARAMETER, paramName = SLOT_MACHINE_PRIZE_PARAMETER_ID_PARAM_NAME)
	public BCiSlotMachinePrizeParameterDetailOTO getSlotMachinePrizeParameterDetail(BCcDataId aSlotMachinePrizeParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = lotteryDAO.getLotteryPrizeParameterDefinition(
				aSlotMachinePrizeParameterId,
				LockMode.NONE);

		BCnPermissionLevel slotMachinePrizeParameterModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeParameterModificationPermissionLevel(
				sessionUser,
				aSlotMachinePrizeParameterId);
		BCnPermissionLevel slotMachinePrizeParameterDeletionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePrizeParameterDeletionPermissionLevel(
				sessionUser,
				aSlotMachinePrizeParameterId);

		BCiSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeParameterDetailOTO(
				new BCcgdSlotMachinePrizeParameterDetailOTO(),
				lotteryPrizeParameterDefinitionEO,
				slotMachinePrizeParameterModificationPermissionLevel,
				slotMachinePrizeParameterDeletionPermissionLevel);

		return slotMachinePrizeParameterDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PRIZE_PARAMETER, paramName = SLOT_MACHINE_PRIZE_CATEGORY_ID_PARAM_NAME)
	public BCiSlotMachinePrizeParameterDetailOTO getSlotMachinePrizeParameterDetailForNewParameter(BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel slotMachinePrizeParameterModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel slotMachinePrizeParameterDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCigdSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = slotMachineConfigurationTOHelper.fillSlotMachinePrizeParameterDetailOTOForNewParameter(
				new BCcgdSlotMachinePrizeParameterDetailOTO(),
				slotMachinePrizeParameterModificationPermissionLevel,
				slotMachinePrizeParameterDeletionPermissionLevel);

		return slotMachinePrizeParameterDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_PRIZE_PARAMETER, paramName = "aNewSlotMachinePrizeParameterITO.slotMachinePrizeCategoryId")
	public BCcDataId createSlotMachinePrizeParameter(BCiNewSlotMachinePrizeParameterITO aNewSlotMachinePrizeParameterITO) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(
				aNewSlotMachinePrizeParameterITO.getSlotMachinePrizeCategoryId(),
				LockMode.NONE);
		BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);

		int maxSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(lotteryPrizeEO.getLotteryPrizeParameterDefinitionCollection());

		BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = new BCcLotteryPrizeParameterDefinitionEO();
		lotteryPrizeParameterDefinitionEO.setSortOrder(++maxSortOrder);
		lotteryPrizeParameterDefinitionEO.setLotteryPrize(lotteryPrizeEO);

		createOrUpdateSlotMachinePrizeParameterData(lotteryPrizeParameterDefinitionEO, aNewSlotMachinePrizeParameterITO);

		lotteryPrizeParameterDefinitionEO = lotteryDAO.insertLotteryPrizeParameterDefinition(lotteryPrizeParameterDefinitionEO);

		return lotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PRIZE_PARAMETER, paramName = "aChangedSlotMachinePrizeParameterITO.slotMachinePrizeParameterId")
	public void modifySlotMachinePrizeParameter(BCiChangedSlotMachinePrizeParameterITO aChangedSlotMachinePrizeParameterITO) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = lotteryDAO.getLotteryPrizeParameterDefinition(
				aChangedSlotMachinePrizeParameterITO.getSlotMachinePrizeParameterId(),
				LockMode.PESSIMISTIC_WRITE);
		lotteryPrizeParameterDefinitionEO.setChangeTimestamp(aChangedSlotMachinePrizeParameterITO.getChangeTimestamp());

		createOrUpdateSlotMachinePrizeParameterData(lotteryPrizeParameterDefinitionEO, aChangedSlotMachinePrizeParameterITO);
	}

	private void createOrUpdateSlotMachinePrizeParameterData(
			BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinitionEO,
			BCiSlotMachinePrizeParameterITO aSlotMachinePrizeParameterITO) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		validateSlotMachinePrizeParameterData(aSlotMachinePrizeParameterITO);

		aLotteryPrizeParameterDefinitionEO.setParameterName(aSlotMachinePrizeParameterITO.getParameterName());
		aLotteryPrizeParameterDefinitionEO.setParameterType(aSlotMachinePrizeParameterITO.getParameterType());
		aLotteryPrizeParameterDefinitionEO.setMandatory(aSlotMachinePrizeParameterITO.getIsMandatory());

		if (aLotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionId() == null) {
			lotteryDAO.insertLotteryPrizeParameterDefinition(aLotteryPrizeParameterDefinitionEO);
		}

		Collection<BCcLotteryPrizeParameterDefinitionOptionEO> lotteryPrizeParameterDefinitionOptionCollection = aLotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionOptionCollection();
		int maxSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(lotteryPrizeParameterDefinitionOptionCollection);

		Map<BCcDataId, BCcLotteryPrizeParameterDefinitionOptionEO> prizeParameterMap = lotteryPrizeParameterDefinitionOptionCollection.stream()
				.collect(Collectors.toMap(BCcLotteryPrizeParameterDefinitionOptionEO::getLotteryPrizeParameterDefinitionOptionId, e -> e));
		Set<String> valueSet = new HashSet<>();

		for (BCiSlotMachinePrizeParameterOptionITO slotMachinePrizeParameterOptionITO : aSlotMachinePrizeParameterITO.getParameterOptionList()) {
			BCcDataId prizeParameterDefinitionOptionId = slotMachinePrizeParameterOptionITO.getPrizeParameterDefinitionOptionId();
			String value = slotMachinePrizeParameterOptionITO.getValue();

			BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOptionEO = prizeParameterDefinitionOptionId != null
					? prizeParameterMap.remove(prizeParameterDefinitionOptionId)
					: new BCcLotteryPrizeParameterDefinitionOptionEO();

			if (!valueSet.add(value)) {
				throw new IllegalArgumentException("Duplicated value!");
			}

			lotteryPrizeParameterDefinitionOptionEO.setValue(value);
			lotteryPrizeParameterDefinitionOptionEO.setSortOrder(++maxSortOrder);

			if (lotteryPrizeParameterDefinitionOptionEO.getLotteryPrizeParameterDefinitionOptionId() == null) {
				lotteryPrizeParameterDefinitionOptionEO.setLotteryPrizeParameterDefinition(aLotteryPrizeParameterDefinitionEO);

				lotteryDAO.insertLotteryPrizeParameterDefinitionOption(lotteryPrizeParameterDefinitionOptionEO);
			}

		}

		lotteryDAO.flush();

		for (BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOptionEO : prizeParameterMap.values()) {
			lotteryDAO.deleteLotteryPrizeParameterDefinitionOption(lotteryPrizeParameterDefinitionOptionEO);
		}

	}

	private void validateSlotMachinePrizeParameterData(BCiSlotMachinePrizeParameterITO aSlotMachinePrizeParameterITO) {

		BCnLotteryPrizeParameterType parameterType = aSlotMachinePrizeParameterITO.getParameterType();
		List<BCiSlotMachinePrizeParameterOptionITO> parameterOptionList = aSlotMachinePrizeParameterITO.getParameterOptionList();

		if (BCnLotteryPrizeParameterType.OPTION.equals(parameterType) && parameterOptionList.isEmpty()) {
			throw new IllegalArgumentException("There are no parameter options!");
		}
		else if (!BCnLotteryPrizeParameterType.OPTION.equals(parameterType) && !parameterOptionList.isEmpty()) {
			throw new IllegalArgumentException("There cant be any parameter option!");
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.DELETE_SLOT_MACHINE_PRIZE_PARAMETER, paramName = SLOT_MACHINE_PRIZE_PARAMETER_ID_PARAM_NAME)
	public void deleteSlotMachinePrizeParameter(BCcDataId aSlotMachinePrizeParameterId, Long aChangeTimestamp) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = lotteryDAO.getLotteryPrizeParameterDefinition(
				aSlotMachinePrizeParameterId,
				LockMode.PESSIMISTIC_WRITE);
		lotteryPrizeParameterDefinitionEO.setChangeTimestamp(aChangeTimestamp);

		lotteryDAO.deleteLotteryPrizeParameterDefinition(lotteryPrizeParameterDefinitionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.GENERATE_SLOT_MACHINE_DRAW_REPORT, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public String getSlotMachineDrawReportAsyncProcess(BCcDataId aSlotMachinePeriodId) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				aProcessTask -> createSlotMachineDrawReport(aSlotMachinePeriodId, aProcessTask));

		return pId;
	}

	private BCcDataId createSlotMachineDrawReport(BCcDataId aSlotMachinePeriodId, BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId dataId = getDataReportExecutor().generateReport(
				slotMachineDrawReportService,
				aProcessTask,
				() -> slotMachineReportTOResolver.getSlotMachineDrawReportData(aSlotMachinePeriodId));
		return dataId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.GENERATE_SLOT_MACHINE_PRIZE_OVERVIEW_REPORT, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public String getSlotMachinePrizeOverviewReportAsyncProcess(BCcDataId aSlotMachinePeriodId) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				aProcessTask -> createSlotMachinePrizeOverviewReport(aSlotMachinePeriodId, aProcessTask));

		return pId;
	}

	private BCcDataId createSlotMachinePrizeOverviewReport(BCcDataId aSlotMachinePeriodId, BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId dataId = getDataReportExecutor().generateReport(
				slotMachinePrizeOverviewReportService,
				aProcessTask,
				() -> slotMachineReportTOResolver.getSlotMachinePrizeOverviewReportData(aSlotMachinePeriodId));
		return dataId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.GENERATE_SLOT_MACHINE_DAILY_OVERVIEW_REPORT, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public String getSlotMachineDailyOverviewReportAsyncProcess(BCcDataId aSlotMachinePeriodId) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				aProcessTask -> createSlotMachineDailyOverviewReport(aSlotMachinePeriodId, aProcessTask));

		return pId;
	}

	private BCcDataId createSlotMachineDailyOverviewReport(BCcDataId aSlotMachinePeriodId, BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId dataId = getDataReportExecutor().generateReport(
				slotMachineDailyOverviewReportService,
				aProcessTask,
				() -> slotMachineReportTOResolver.getSlotMachineDailyOverviewReportData(getSessionUser(), aSlotMachinePeriodId));
		return dataId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.GENERATE_SLOT_MACHINE_SALESMAN_REPORT, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public String getSlotMachineSalesmanReportAsyncProcess(BCcDataId aSlotMachinePeriodId) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				aProcessTask -> createSlotMachineSalesmanReport(aSlotMachinePeriodId, aProcessTask));

		return pId;
	}

	private BCcDataId createSlotMachineSalesmanReport(BCcDataId aSlotMachinePeriodId, BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId dataId = getDataReportExecutor().generateReport(
				slotMachineSalesmanReportService,
				aProcessTask,
				() -> slotMachineReportTOResolver.getSlotMachineSalesmanReportData(getSessionUser(), aSlotMachinePeriodId));
		return dataId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.DISTRIBUTE_NEW_SLOT_MACHINE_PRIZES, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public String getDistributeNewSlotMachinePrizesAsyncProcess(BCcDataId aSlotMachinePeriodId) {

		validatePrizeDistribution(aSlotMachinePeriodId);
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> distributeLotteryPrizes(aSlotMachinePeriodId, false));

		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.REDISTRIBUTE_ALL_SLOT_MACHINE_PRIZES, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public String getRedistributeAllSlotMachinePrizesAsyncProcess(BCcDataId aSlotMachinePeriodId) {

		validatePrizeDistribution(aSlotMachinePeriodId);
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> distributeLotteryPrizes(aSlotMachinePeriodId, true));

		return pId;
	}

	private void validatePrizeDistribution(BCcDataId aSlotMachinePeriodId) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();

		validateNoPrizeCount(lotteryPeriodEO.getLotteryPeriodId(), lotteryPeriodEO.getNoPrizeCount(), (aMessage) -> {
			throw localizableException(aMessage, BCnMessageType.ERROR);
		});

	}

	private void distributeLotteryPrizes(BCcDataId aSlotMachinePeriodId, boolean aRegenerateNotUsedPrizes) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();

		BCcLotteryEO lotteryEO = lotteryPeriodEO.getLottery();
		Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = lotteryEO.getLotterySaleEvaluationGroupCollection();

		BCcDataId competitionId = lotterySaleEvaluationGroupCollection
				.stream()
				.findFirst()
				.map(e -> e.getSaleEvaluationGroup().getSalesCompetition().getCompetitionId())
				.orElseThrow(() -> new IllegalStateException("Illegal slot machine period [" + aSlotMachinePeriodId + "]"));

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(competitionId);

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotterySaleEvaluationGroupCollection.stream()
				.filter(e -> {
					BCcDataId currentLotteryPeriodId = provider.resolveCurrentLotteryPeriodId(e.getLotterySaleEvaluationGroupId(), null);
					return BCsObjectUtils.objectsEqual(lotteryPeriodEO.getLotteryPeriodId(), currentLotteryPeriodId);
				})
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("Illegal slot machine period [" + aSlotMachinePeriodId + "]"));

		provider.distributeLotteryPrizes(
				lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
				aSlotMachinePeriodId,
				aRegenerateNotUsedPrizes);
	}

	/* Slot machine restriction */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_RESTRICTION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSlotMachineRestrictionBrowseViewOTO getSlotMachineRestrictionBrowseView(
			BCcDataId aCompetitionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aCompetitionId);

		List<BCiSlotMachineRestrictionItemOTO> slotMachineRestrictionItemList = slotMachineDAO.getSlotMachineRestrictionItemList(
				lotteryId,
				aDataFilter);
		Long totalCount = slotMachineDAO.getSlotMachineRestrictionCount(lotteryId, aDataFilter);

		BCnPermissionLevel slotMachineRestrictionCreationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineRestrictionCreationPermissionLevel(
				sessionUser,
				aCompetitionId);

		BCiSlotMachineRestrictionBrowseViewOTO slotMachineRestrictionBrowseViewOTO = slotMachineConfigurationTOHelper.fillSlotMachineRestrictionBrowseViewOTO(
				new BCcgdSlotMachineRestrictionBrowseViewOTO(),
				slotMachineRestrictionItemList,
				totalCount,
				slotMachineRestrictionCreationPermissionLevel);

		return slotMachineRestrictionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_RESTRICTION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySlotMachineRestrictionGridConfiguration(
			BCcDataId aCompetitionId,
			BCnSlotMachineRestrictionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_RESTRICTION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSlotMachineRestrictionBrowseExportAsyncProcess(BCcDataId aCompetitionId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSlotMachineRestrictionBrowseExport(aCompetitionId, aFilter, processTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createSlotMachineRestrictionBrowseExport(
			BCcDataId aCompetitionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aCompetitionId);
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSlotMachineDAO().getSlotMachineRestrictionItemList(lotteryId, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_RESTRICTION, paramName = SLOT_MACHINE_RESTRICTION_ID_PARAM_NAME)
	public BCiSlotMachineRestrictionDetailOTO getSlotMachineRestrictionDetail(BCcDataId aSlotMachineRestrictionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryRestrictionEO lotteryRestrictionEO = lotteryDAO.getLotteryRestriction(aSlotMachineRestrictionId, LockMode.NONE);

		BCnPermissionLevel slotMachineRestrictionModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineRestrictionModificationPermissionLevel(
				sessionUser,
				aSlotMachineRestrictionId);
		BCnPermissionLevel slotMachineRestrictionDeletionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineRestrictionDeletionPermissionLevel(
				sessionUser,
				aSlotMachineRestrictionId);

		BCiSlotMachineRestrictionDetailOTO slotMachineRestrictionDetailOTO = slotMachineConfigurationTOHelper.fillSlotMachineRestrictionDetailOTOForNewRestriction(
				new BCcgdSlotMachineRestrictionDetailOTO(),
				lotteryRestrictionEO,
				slotMachineRestrictionModificationPermissionLevel,
				slotMachineRestrictionDeletionPermissionLevel);

		return slotMachineRestrictionDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_RESTRICTION, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSlotMachineRestrictionDetailOTO getSlotMachineRestrictionDetailForNewRestriction(BCcDataId aCompetitionId) {

		BCiSlotMachineRestrictionDetailOTO slotMachineRestrictionDetailOTO = slotMachineConfigurationTOHelper.fillSlotMachineRestrictionDetailOTOForNewRestriction(
				new BCcgdSlotMachineRestrictionDetailOTO(),
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN);

		return slotMachineRestrictionDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.CREATE_SLOT_MACHINE_RESTRICTION, paramName = "aNewSlotMachineRestrictionITO.competitionId")
	public BCcDataId createSlotMachineRestriction(BCiNewSlotMachineRestrictionITO aNewSlotMachineRestrictionITO) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aNewSlotMachineRestrictionITO.getCompetitionId());
		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(lotteryId, LockMode.PESSIMISTIC_WRITE);

		BCcLotteryRestrictionEO lotteryRestrictionEO = new BCcLotteryRestrictionEO();
		lotteryRestrictionEO.setLottery(lotteryEO);

		updateLotteryRestriction(lotteryRestrictionEO, aNewSlotMachineRestrictionITO);

		lotteryRestrictionEO = lotteryDAO.insertLotteryRestriction(lotteryRestrictionEO);

		return lotteryRestrictionEO.getLotteryRestrictionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_RESTRICTION, paramName = "aChangedSlotMachineRestrictionITO.slotMachineRestrictionId")
	public void modifySlotMachineRestriction(BCiChangedSlotMachineRestrictionITO aChangedSlotMachineRestrictionITO) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryRestrictionEO lotteryRestrictionEO = lotteryDAO.getLotteryRestriction(
				aChangedSlotMachineRestrictionITO.getSlotMachineRestrictionId(),
				LockMode.PESSIMISTIC_WRITE);

		lotteryRestrictionEO.setChangeTimestamp(aChangedSlotMachineRestrictionITO.getChangeTimestamp());
		updateLotteryRestriction(lotteryRestrictionEO, aChangedSlotMachineRestrictionITO);

	}

	private void updateLotteryRestriction(
			BCcLotteryRestrictionEO aLotteryRestrictionEO,
			BCiSlotMachineRestrictionITO aSlotMachineRestrictionITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCnLotteryRestrictionType restrictionType = aSlotMachineRestrictionITO.getRestrictionType();
		BCnLotteryRestrictionMode restrictionMode = aSlotMachineRestrictionITO.getRestrictionMode();
		BCcDataId salesmanId = aSlotMachineRestrictionITO.getSalesmanId();
		BCcDataId prizeCategoryId = aSlotMachineRestrictionITO.getPrizeCategoryId();
		BCcDataId slotMachinePeriodId = aSlotMachineRestrictionITO.getSlotMachinePeriodId();

		if (BCnLotteryRestrictionType.LOTTERY.equals(restrictionType) && (prizeCategoryId != null || slotMachinePeriodId != null)) {
			throw new IllegalArgumentException("Prize category/period id have to be null");
		}
		if (BCnLotteryRestrictionType.LOTTERY_PERIOD.equals(restrictionType) && (prizeCategoryId != null || slotMachinePeriodId == null)) {
			throw new IllegalArgumentException("Prize category id have to be null/period id cant be null");
		}
		if (BCnLotteryRestrictionType.LOTTERY_PRIZE_CATEGORY.equals(restrictionType) && (prizeCategoryId == null
				|| slotMachinePeriodId == null)) {
			throw new IllegalArgumentException("Prize category/period id cant be null");
		}
		if (BCnLotteryRestrictionType.LOTTERY_PRIZE_CATEGORY.equals(restrictionType)
				&& !BCnLotteryRestrictionMode.NO_WIN.equals(restrictionMode)) {
			throw new IllegalArgumentException("There is only allowed NO_WIN restriction mode for the restriction type LOTTERY_PRIZE_CATEGORY!");
		}

		List<BCcLotteryRestrictionEO> lotteryRestrictionList = lotteryDAO.getLotteryRestrictionList(
				aLotteryRestrictionEO.getLotteryId(),
				salesmanId,
				slotMachinePeriodId,
				prizeCategoryId,
				restrictionType,
				null);
		boolean duplicatedRestriction = lotteryRestrictionList.stream()
				.anyMatch(e -> !BCsObjectUtils.objectsEqual(aLotteryRestrictionEO, e));

		if (duplicatedRestriction) {
			String msg = BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_DUPLICATEDRESTRICTION);

			throw localizableException(msg, BCnMessageType.WARNING);
		}

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(salesmanId, LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO =
				slotMachinePeriodId != null ? lotteryDAO.getLotteryPeriod(slotMachinePeriodId, LockMode.NONE) : null;
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO =
				prizeCategoryId != null ? lotteryDAO.getLotteryPrizeCategory(prizeCategoryId, LockMode.NONE) : null;

		if (lotteryPeriodEO != null && lotteryPrizeCategoryEO != null && !BCsObjectUtils.objectsEqual(
				lotteryPeriodEO,
				lotteryPrizeCategoryEO.getLotteryPeriod())) {

			throw new IllegalArgumentException(
					"Invalid prize category [" + lotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "] for [" + lotteryPeriodEO.getLotteryPeriodId()
							+ "]");
		}

		aLotteryRestrictionEO.setSalesman(salesmanEO);
		aLotteryRestrictionEO.setRestrictionType(restrictionType);
		aLotteryRestrictionEO.setRestrictionMode(restrictionMode);
		aLotteryRestrictionEO.setLotteryPeriod(lotteryPeriodEO);
		aLotteryRestrictionEO.setLotteryPrizeCategory(lotteryPrizeCategoryEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.DELETE_SLOT_MACHINE_RESTRICTION, paramName = SLOT_MACHINE_RESTRICTION_ID_PARAM_NAME)
	public void deleteSlotMachineRestriction(BCcDataId aSlotMachineRestrictionId, Long aChangeTimestamp) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryRestrictionEO lotteryRestrictionEO = lotteryDAO.getLotteryRestriction(
				aSlotMachineRestrictionId,
				LockMode.PESSIMISTIC_WRITE);
		lotteryRestrictionEO.setChangeTimestamp(aChangeTimestamp);

		lotteryDAO.deleteLotteryRestriction(lotteryRestrictionEO);

	}

	/* Support methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineRestrictionSalesmanList(String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> salesmanList = systemTOResolver.getSalesmanList(aSearchPattern, false, null);

		return salesmanList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineRestrictionPeriodList(BCcDataId aCompetitionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aCompetitionId);
		List<BCcSlotMachinePeriodEO> slotMachinePeriodList = slotMachineDAO.getSlotMachinePeriodList(lotteryId, null, null, null, null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = slotMachinePeriodList.stream()
				.map(e -> slotMachineConfigurationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getLotteryPeriodId(),
						e.getLotteryPeriod().getLotteryPeriodName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineRestrictionPrizeCategoryList(BCcDataId aSlotMachinePeriodId) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = lotteryPeriodEO.getLotteryPrizeCategoryCollection().stream()
				.map(e -> slotMachineConfigurationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getLotteryPrizeCategoryId(),
						e.getPrizeCategoryName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineImageList(
			BCcDataId aSlotMachinePeriodId,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);

		Collection<BCcSlotMachineImageEO> slotMachineImageList = Optional.of(slotMachinePeriodEO)
				.map(BCcSlotMachinePeriodEO::getSlotMachinePanel)
				.map(BCcSlotMachinePanelEO::getSlotMachineBox)
				.map(BCcSlotMachineBoxEO::getSlotMachineImageCollection)
				.orElse(Collections.emptyList());

		List<BCiKeyValueOTO<BCcDataId, String>> availableSlotMachineImageList = slotMachineImageList.stream()
				.filter(e -> e.getLotteryPrizeCategory() == null || BCsObjectUtils.objectsEqual(
						aSlotMachinePrizeCategoryId,
						e.getLotteryPrizeCategory()))
				.map(e -> slotMachineConfigurationTOHelper.fillSlotMachineImageKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());
		availableSlotMachineImageList.add(0, slotMachineConfigurationTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), null, null));

		return availableSlotMachineImageList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineCopyingCompetitionList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		List<BCcSlotMachinePeriodEO> slotMachinePeriodList = slotMachineDAO.getSlotMachinePeriodList(
				null,
				null,
				null,
				null,
				null,
				BCnSlotMachinePeriodState.PUBLISHED,
				BCnSlotMachinePeriodState.PREVIEW);

		List<BCiKeyValueOTO<BCcDataId, String>> list = slotMachinePeriodList.stream()
				.collect(Collectors.groupingBy(e -> e.getLotteryPeriod().getLottery().getLotterySaleEvaluationGroupCollection()
						.stream()
						.findFirst()
						.map(d -> d.getSaleEvaluationGroup().getSalesCompetition())
						.orElse(null)))
				.keySet().stream()
				.sorted(Comparator.comparing(BCcCompetitionEO::getDisplaySince))
				.map(e -> slotMachineConfigurationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCompetitionId(),
						e.getCompetitionName()))
				.collect(Collectors.toList());

		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineCopyingPeriodList(BCcDataId aCompetitionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcDataId lotteryId = resolveSlotMachineLotteryId(aCompetitionId);
		List<BCcSlotMachinePeriodEO> slotMachinePeriodList = slotMachineDAO.getSlotMachinePeriodList(
				lotteryId,
				null,
				null,
				null,
				null,
				BCnSlotMachinePeriodState.PUBLISHED,
				BCnSlotMachinePeriodState.PREVIEW);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = slotMachinePeriodList.stream()
				.sorted(Comparator.comparing(e -> e.getLotteryPeriod().getValidSince()))
				.map(e -> slotMachineConfigurationTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getLotteryPeriodId(),
						e.getLotteryPeriod().getLotteryPeriodName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiSlotMachineImageFieldKeyValueOTO uploadSlotMachineImage(BCiDocumentITO aNewImageITO, BCnSlotMachineImageFieldType aFieldType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcImageEO imageEO = imageTOResolver.uploadImage(
				sessionUser,
				aNewImageITO,
				null,
				BCnImageType.ORIGINAL);

		validateSlotMachineImage(imageEO, aFieldType);

		BCiSlotMachineImageFieldKeyValueOTO slotMachineImageFieldKeyValueOTO = slotMachineConfigurationTOHelper.fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				imageEO,
				aFieldType);

		return slotMachineImageFieldKeyValueOTO;
	}

	private BCcImageEO resolveChangedImage(
			BCcDataId aNewImageId,
			BCcImageEO aExpectedImageEO,
			BCnSlotMachineImageFieldType aSlotMachineImageFieldType) {

		BCiDaoManager daoManager = getDaoManager();

		if (aNewImageId == null) {
			return null;
		}

		if (aExpectedImageEO == null || !BCsObjectUtils.objectsEqual(aNewImageId, aExpectedImageEO.getImageId())) {
			BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
			BCcImageEO imageEO = resourceDAO.getImage(aNewImageId);
			validateSlotMachineImage(imageEO, aSlotMachineImageFieldType);

			return imageEO;
		}

		return aExpectedImageEO;
	}

	private void validateSlotMachineImage(BCcImageEO aImageEO, BCnSlotMachineImageFieldType aFieldType) {
		BCcResponsiveImageEO responsiveImageEO = aImageEO.getResponsiveImageCollection()
				.stream()
				.filter(e -> BCnImageType.ORIGINAL.equals(e.getImageType()))
				.findFirst()
				.orElse(null);

		if (responsiveImageEO == null) {
			throw new IllegalStateException("There are no responsive image for image [" + aImageEO.getImageId() + "]");
		}

		Integer requiredHeight = aFieldType.getHeight();
		Integer requiredWidth = aFieldType.getWidth();
		Integer height = responsiveImageEO.getHeight();
		Integer width = responsiveImageEO.getWidth();

		/* HPTASK roman.kunovsky 08.11.2017 19:57 Show only one type of message */
		if (requiredHeight != null && !BCsObjectUtils.objectsEqual(requiredHeight, height)) {
			String msg = BCsLocalizator.getText(
					BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDIMAGEHEIGHT,
					height,
					requiredHeight);

			throw localizableException(msg, BCnMessageType.WARNING);
		}

		if (requiredWidth != null && !BCsObjectUtils.objectsEqual(requiredWidth, width)) {
			String msg = BCsLocalizator.getText(
					BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDIMAGEWIDTH,
					width,
					requiredWidth);
			throw localizableException(msg, BCnMessageType.WARNING);
		}
	}

	/**
	 * Resolves the slot machine lottery identifier
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return the lottery identifier
	 */
	private BCcDataId resolveSlotMachineLotteryId(BCcDataId aCompetitionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(aCompetitionId);

		BCcDataId lotterySaleEvaluationGroupId = competitionProvider.resolveSalesmanLotterySaleEvaluationGroupId(
				null,
				BCnLotteryType.SLOT_MACHINE);

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				lotterySaleEvaluationGroupId,
				LockMode.NONE);

		BCcDataId lotteryId = lotterySaleEvaluationGroupEO.getLotteryId();
		return lotteryId;
	}

	private BCcSlotMachinePeriodEO resolveSlotMachinePeriod(BCcLotteryPeriodEO aLotteryPeriodEO) {
		return getDaoManager().getSlotMachineDAO().getSlotMachinePeriod(aLotteryPeriodEO.getLotteryPeriodId(), LockMode.NONE);
	}

	private void updateSlotMachinePeriodState(
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCnSlotMachinePeriodState aNewState) {

		BCnSlotMachinePeriodState oldState = aSlotMachinePeriodEO.getSlotMachinePeriodState();
		BCnSlotMachinePeriodState newState = aNewState == null
				? resolveSlotMachinePeriodState(aSlotMachinePeriodEO, aSlotMachinePeriodEO.getSlotMachinePeriodState())
				: resolveSlotMachinePeriodState(aSlotMachinePeriodEO, aNewState);

		if (BCnSlotMachinePeriodState.PUBLISHED.equals(newState) || BCnSlotMachinePeriodState.PUBLISHED.equals(oldState)) {
			competitionProviders.invalidate();
		}

		aSlotMachinePeriodEO.setSlotMachinePeriodState(newState);
	}

	private BCnSlotMachinePeriodState resolveSlotMachinePeriodState(
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCnSlotMachinePeriodState aSuggestedState) {
		List<String> messageList = validateSlotMachinePeriodConsistency(aSlotMachinePeriodEO);
		boolean valid = messageList.isEmpty();

		BCnSlotMachinePeriodState newState;
		if (BCnSlotMachinePeriodState.INVALID.equals(aSuggestedState)) {
			newState = valid ? BCnSlotMachinePeriodState.PREVIEW : BCnSlotMachinePeriodState.INVALID;
		}
		else if (BCnSlotMachinePeriodState.PREVIEW.equals(aSuggestedState)) {
			newState = valid ? BCnSlotMachinePeriodState.PREVIEW : BCnSlotMachinePeriodState.INVALID;
		}
		else if (BCnSlotMachinePeriodState.PUBLISHED.equals(aSuggestedState)) {
			if (!valid) {
				String msg = String.join("<br>", messageList);
				throw localizableException(msg, BCnMessageType.WARNING);
			}
			newState = aSuggestedState;
		}
		else {
			throw new IllegalStateException("Unsupported slot machine period state");
		}

		return newState;
	}

	private BCcLotteryPrizeEO resolveLotteryPrize(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO) {
		Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = aLotteryPrizeCategoryEO.getLotteryPrizeCollection();

		if (lotteryPrizeCollection.size() > 1) {
			throw new IllegalStateException(
					"There are multiple prizes for this category[" + aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "]!");
		}

		BCcLotteryPrizeEO lotteryPrizeEO = lotteryPrizeCollection.stream().findFirst().orElseThrow(() -> new IllegalStateException(
				"There is not any prize for this category[" + aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "]!"));

		return lotteryPrizeEO;

	}

	private List<String> validateSlotMachinePeriodConsistency(BCcSlotMachinePeriodEO aSlotMachinePeriodEO) {

		List<String> messageList = new ArrayList<>();

		validateSlotMachineInfo(aSlotMachinePeriodEO.getSlotMachineInfo(), messageList);
		validateSlotMachinePanel(aSlotMachinePeriodEO.getSlotMachinePanel(), messageList);
		validateSlotMachineOverview(aSlotMachinePeriodEO.getSlotMachineOverview(), messageList);
		validateSlotMachinePrizeOverview(
				aSlotMachinePeriodEO.getCurrentSlotMachinePrizeOverview(),
				BCnSlotMachineMode.COMPLEX.equals(aSlotMachinePeriodEO.getSlotMachineMode()),
				messageList);
		validateSlotMachinePrizeOverview(
				aSlotMachinePeriodEO.getWonSlotMachinePrizeOverview(),
				BCnSlotMachineMode.COMPLEX.equals(aSlotMachinePeriodEO.getSlotMachineMode())
						&& aSlotMachinePeriodEO.isWonSlotMachinePrizeOverviewActive(),
				messageList);
		validateSlotMachinePrizeCategories(aSlotMachinePeriodEO, messageList);

		return messageList;
	}

	private void validateSlotMachineInfo(BCcSlotMachineInfoEO aSlotMachineInfoEO, List<String> aMessageList) {
		if (aSlotMachineInfoEO == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEINFO));
		}
		else {
			if (aSlotMachineInfoEO.getStartButton() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSTARTBUTTON));
			}
			if (aSlotMachineInfoEO.getExtraStartButton() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOEXTRASTARTBUTTON));
			}
			if (aSlotMachineInfoEO.getStopButton() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSTOPBUTTON));
			}
			if (aSlotMachineInfoEO.getWinningSlotMachineImage() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSWINNINSLOTMACHINEIMAGE));
			}

		}
	}

	private void validateSlotMachinePanel(BCcSlotMachinePanelEO aSlotMachinePanelEO, List<String> aMessageList) {
		if (aSlotMachinePanelEO == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEPANLE));

			return;
		}
		if (aSlotMachinePanelEO.getBackgroundImage() == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEPANELBACKGRO));
		}

		BCcSlotMachineBoxEO slotMachineBoxEO = aSlotMachinePanelEO.getSlotMachineBox();
		if (slotMachineBoxEO == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEBOX));
		}
		else {
			if (slotMachineBoxEO.getBackgroundImage() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEBOXBACKGROUND));
			}

			if (slotMachineBoxEO.getLeverImage() != null || slotMachineBoxEO.getLeverAnimation() != null) {
				if (slotMachineBoxEO.getLeverX() == null) {
					aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOLEVERX));
				}
				if (slotMachineBoxEO.getLeverY() == null) {
					aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOLEVERY));
				}
				if (slotMachineBoxEO.getStartDelay() == null) {
					aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOLEVERDELAY));
				}
			}

			Collection<BCcSlotMachineImageEO> slotMachineImageCollection = slotMachineBoxEO.getSlotMachineImageCollection();
			if (slotMachineImageCollection.isEmpty()) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEIMAGE));
			}
		}

	}

	private void validateSlotMachineOverview(BCcSlotMachineOverviewEO aSlotMachineOverviewEO, List<String> aMessageList) {
		if (aSlotMachineOverviewEO == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEOVERVIEW));
		}
		else if (aSlotMachineOverviewEO.getBackgroundImage() == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEOVERVIEWBACK));
		}

	}

	private void validateSlotMachinePrizeOverview(
			BCcSlotMachinePrizeOverviewEO aSlotMachinePrizeOverviewEO,
			boolean aIsMandatory,
			List<String> aMessageList) {

		if (!aIsMandatory) {
			return;
		}

		if (aSlotMachinePrizeOverviewEO == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEPRIZEOVERVIEW));

		}
		else if (aSlotMachinePrizeOverviewEO.getBackgroundImage() == null) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEPRIZEOVERVIE));
		}
	}

	private void validateSlotMachinePrizeCategories(BCcSlotMachinePeriodEO aSlotMachinePeriodEO, List<String> aMessageList) {

		BCcLotteryPeriodEO lotteryPeriodEO = aSlotMachinePeriodEO.getLotteryPeriod();
		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = lotteryPeriodEO.getLotteryPrizeCategoryCollection();
		BCnSlotMachineMode slotMachineMode = aSlotMachinePeriodEO.getSlotMachineMode();

		if (lotteryPrizeCategoryCollection.isEmpty()) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOPRIZEDEFINED));
		}

		if (BCnSlotMachineMode.SIMPLE.equals(slotMachineMode) && lotteryPrizeCategoryCollection.size() > 1) {
			aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_INVALIDPRIZECOUNTFORMODE));
		}

		boolean firstWinDefined = false;
		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPrizeCategoryCollection) {
			if (BCnSlotMachineMode.SIMPLE.equals(slotMachineMode) && lotteryPrizeCategoryEO.getPrizeCategoryImage() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOPRIZECATEGORYIAMAGE));
			}
			if (lotteryPrizeCategoryEO.getWonPrizeCategoryImage() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOWONPRIZECATEGORYIMAGE));
			}
			boolean firstWin = lotteryPrizeCategoryEO.isFirstWin();
			if (firstWin && firstWinDefined) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_FIRSTWINDUPLICITY));
			}
			else if (firstWin) {
				firstWinDefined = true;
			}

			BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
			BCcSlotMachineImageEO slotMachineImageEO = slotMachineDAO.findSlotMachineImage(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId());

			if (slotMachineImageEO == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOSLOTMACHINEIMAGE1));
			}

			BCcLotteryPrizeEO lotteryPrizeEO = resolveLotteryPrize(lotteryPrizeCategoryEO);

			if (lotteryPrizeEO.getPrizeImage() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOPRIZEIMAGE));
			}
			if (lotteryPrizeEO.getWonPrizeImage() == null) {
				aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOPRIZEIMAGE1));
			}

			if (!lotteryPrizeCategoryEO.isExtraDrawPrize()) {
				BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
				BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinitionByLotteryPrize(lotteryPrizeEO.getLotteryPrizeId());
				if (prizeDefinitionEO == null) {
					aMessageList.add(BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_NOPRIZEDEFINITIONDEFINED));
				}
			}
		}
	}
}
