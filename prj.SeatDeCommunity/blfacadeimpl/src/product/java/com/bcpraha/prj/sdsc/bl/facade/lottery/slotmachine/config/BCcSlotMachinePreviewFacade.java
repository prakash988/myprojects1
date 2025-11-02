package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiSlotMachineConfigurationSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.BCcSlotMachineTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineGameResultDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineInfoPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineLayoutOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeImageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeParameterOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineInfoPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineLayoutOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeImageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineGameResultDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePreviewDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePreviewDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePreviewITO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePanelEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSlotMachinePreviewFacade}
 * </p>
 * <p>
 * Description: Slot machine preview facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.10.2017 14:27
 */
@Service
public class BCcSlotMachinePreviewFacade extends BCcCommonFacade implements BCiSlotMachinePreviewFacade {

	private static final String SLOT_MACHINE_PERIOD_ID_PARAM_NAME = "aSlotMachinePeriodId";
	private static final String SLOT_MACHINE_PREVIEW_DRAW_ID_PARAM_NAME = "aSlotMachinePreviewDrawId";

	@Autowired
	private BCcSlotMachineTOHelper slotMachineTOHelper;

	@Autowired
	private BCcSlotMachineConfigurationTOHelper slotMachineConfigurationTOHelper;

	@Autowired
	private BCiSlotMachineConfigurationSecurityResolver slotMachineConfigurationSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PREVIEW, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachineViewOTO getSlotMachineView(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePreviewEO slotMachinePreviewEO = resolveSlotMachinePreview(sessionUser, aSlotMachinePeriodId);

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcSlotMachineInfoEO slotMachineInfoEO = slotMachinePeriodEO.getSlotMachineInfo();

		BCiSlotMachineInfoPanelOTO slotMachineInfoPanelOTO = slotMachineTOHelper.fillSlotMachineInfoPanelOTO(
				new BCcgdSlotMachineInfoPanelOTO(),
				slotMachineInfoEO);
		BCiSlotMachinePanelOTO slotMachinePanelOTO = slotMachineTOHelper.fillSlotMachinePanelOTO(
				new BCcgdSlotMachinePanelOTO(),
				slotMachinePeriodEO.getSlotMachinePanel());
		BCiSlotMachineOverviewPanelOTO slotMachineOverviewPanelOTO = slotMachineTOHelper.fillSlotMachineOverviewPanelOTO(
				new BCcgdSlotMachineOverviewPanelOTO(),
				slotMachinePeriodEO.getSlotMachineOverview(),
				slotMachinePreviewEO != null ? slotMachinePreviewEO.getCurrentDate() : BCsDateTimeUtils.createCurrentDate());

		BCiSlotMachinePrizeOverviewPanelOTO slotMachinePrizeOverviewPanelOTO = resolveSlotMachinePrizeOverviewPanel(
				slotMachinePeriodEO, slotMachinePreviewEO);

		BCiSlotMachineLayoutOTO slotMachineLayoutOTO = slotMachineTOHelper.fillSlotMachineLayoutOTO(
				new BCcgdSlotMachineLayoutOTO(),
				slotMachinePeriodEO,
				slotMachineInfoPanelOTO,
				slotMachinePanelOTO,
				slotMachineOverviewPanelOTO,
				slotMachinePrizeOverviewPanelOTO);

		BCiSalesmanLotteryStatus salesmanLotteryStatus = resolveLotteryStatus(slotMachinePreviewEO);

		BCiSlotMachineDataOTO slotMachineDataOTO = resolveSlotMachineData(
				sessionUser,
				slotMachinePeriodEO,
				salesmanLotteryStatus);

		BCiSlotMachineViewOTO slotMachineViewOTO = slotMachineTOHelper.fillSlotMachineViewOTO(
				new BCcgdSlotMachineViewOTO(),
				null,
				aSlotMachinePeriodId,
				slotMachineLayoutOTO,
				slotMachineDataOTO);

		return slotMachineViewOTO;
	}

	/**
	 * Resolves the prize overview panel for the slot machine period
	 *
	 * @param aSlotMachinePeriodEO the slot machine period
	 * @return the prize overview panel
	 */
	private BCiSlotMachinePrizeOverviewPanelOTO resolveSlotMachinePrizeOverviewPanel(
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCcSlotMachinePreviewEO aSlotMachinePreviewEO) {

		Set<BCcLotteryPrizeCategoryEO> prizeCategorySet = resolveWonPrizeCategorySet(aSlotMachinePreviewEO);

		BCcLotteryPeriodEO lotteryPeriodEO = aSlotMachinePeriodEO.getLotteryPeriod();
		List<BCiSlotMachinePrizeImageOTO> prizeComponentList = lotteryPeriodEO.getLotteryPrizeCategoryCollection()
				.stream()
				.map(e -> slotMachineTOHelper.fillSlotMachinePrizeComponentSkinOTO(
						new BCcgdSlotMachinePrizeImageOTO(),
						e,
						prizeCategorySet.contains(e)))
				.collect(Collectors.toList());

		BCiSlotMachinePrizeOverviewOTO slotMachinePrizeOverviewOTO = slotMachineTOHelper.fillSlotMachinePrizeOverviewOTO(
				new BCcgdSlotMachinePrizeOverviewOTO(),
				aSlotMachinePeriodEO.getCurrentSlotMachinePrizeOverview(),
				aSlotMachinePeriodEO,
				prizeComponentList);

		List<BCiSlotMachinePrizeOverviewOTO> slotMachinePrizeOverviewList = new ArrayList<>();
		slotMachinePrizeOverviewList.add(slotMachinePrizeOverviewOTO);

		BCiSlotMachinePrizeOverviewPanelOTO slotMachinePrizeOverviewPanelOTO = slotMachineTOHelper.fillSlotMachinePrizeOverviewPanelOTO(
				new BCcgdSlotMachinePrizeOverviewPanelOTO(),
				slotMachinePrizeOverviewList);
		return slotMachinePrizeOverviewPanelOTO;
	}

	/**
	 * Resolves the slot machine data
	 *
	 * @param aSessionUser session user
	 * @param aSlotMachinePeriodEO the slot machine period
	 * @param aSalesmanLotteryStatus the salesman lottery status
	 * @return the slot machine data
	 */
	private BCiSlotMachineDataOTO resolveSlotMachineData(
			BCiSessionUser aSessionUser, BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus) {

		BCnPermissionLevel slotMachinePlayPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePreviewPlayingPermissionLevel(
				aSessionUser,
				aSlotMachinePeriodEO.getLotteryPeriodId());

		BCiSlotMachineDataOTO slotMachineDataOTO = slotMachineTOHelper.fillSlotMachineDataOTO(
				new BCcgdSlotMachineDataOTO(),
				aSlotMachinePeriodEO,
				aSalesmanLotteryStatus,
				slotMachinePlayPermissionLevel,
				slotMachinePlayPermissionLevel);

		return slotMachineDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PREVIEW, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePrizeDataOTO getSlotMachinePrizeData(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);

		BCcSlotMachinePreviewEO slotMachinePreviewEO = resolveSlotMachinePreview(sessionUser, aSlotMachinePeriodId);
		BCiSalesmanLotteryStatus salesmanLotteryStatus = resolveLotteryStatus(slotMachinePreviewEO);

		BCiSlotMachineDataOTO slotMachineDataOTO = resolveSlotMachineData(
				sessionUser,
				slotMachinePeriodEO,
				salesmanLotteryStatus);

		BCiSlotMachinePrizeOverviewPanelOTO slotMachinePrizeOverviewPanelOTO = resolveSlotMachinePrizeOverviewPanel(
				slotMachinePeriodEO, slotMachinePreviewEO);

		BCiSlotMachinePrizeDataOTO slotMachinePrizeDataOTO = slotMachineTOHelper.fillSlotMachinePrizeDataOTO(
				new BCcgdSlotMachinePrizeDataOTO(),
				slotMachineDataOTO,
				slotMachinePrizeOverviewPanelOTO);

		return slotMachinePrizeDataOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.PLAY_SLOT_MACHINE_PREVIEW, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachineGameResultOTO playSlotMachine(BCcDataId aSlotMachinePeriodId, boolean aUseExtraCoins) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.PESSIMISTIC_WRITE);
		BCcSlotMachinePreviewEO slotMachinePreviewEO = resolveSlotMachinePreview(sessionUser, aSlotMachinePeriodId);
		slotMachinePreviewEO = slotMachineDAO.getSlotMachinePreview(
				slotMachinePreviewEO.getSlotMachinePreviewId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcSlotMachineImageEO slotMachineImageEO = slotMachinePreviewEO.getNextSlotMachineImage();
		List<BCcSlotMachineImageEO> slotMachineImageList = slotMachineImageEO.getSlotMachineBox().getSlotMachineImageCollection().stream()
				.sorted(Comparator.comparing(BCcSlotMachineImageEO::getSortOrder))
				.collect(Collectors.toList());
		int index = slotMachineImageList.indexOf(slotMachineImageEO);

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = slotMachineImageEO.getLotteryPrizeCategory();
		boolean noPrize = lotteryPrizeCategoryEO == null;
		BCcLotteryPrizeEO lotteryPrizeEO = noPrize ? null : lotteryPrizeCategoryEO.getLotteryPrizeCollection().stream()
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("There is no prize for category"));

		BCcSlotMachinePreviewDrawEO slotMachinePreviewDrawEO = new BCcSlotMachinePreviewDrawEO();
		slotMachinePreviewDrawEO.setLotteryPrizeCategory(lotteryPrizeCategoryEO);
		slotMachinePreviewDrawEO.setLotteryPrize(lotteryPrizeEO);
		slotMachinePreviewDrawEO.setNoPrize(noPrize);
		slotMachinePreviewDrawEO.setSlotMachinePreview(slotMachinePreviewEO);

		slotMachinePreviewDrawEO = slotMachineDAO.insertSlotMachinePreviewDraw(slotMachinePreviewDrawEO);

		BCigdSlotMachineGameResultDataOTO slotMachineGameResultDataOTO = slotMachineTOHelper.fillSlotMachineGameResultDataOTO(
				new BCcgdSlotMachineGameResultDataOTO(),
				!noPrize,
				slotMachinePreviewDrawEO.getSlotMachinePreviewDrawId(),
				index,
				index,
				index);

		BCiSalesmanLotteryStatus salesmanLotteryStatus = resolveLotteryStatus(slotMachinePreviewEO);

		BCiSlotMachineDataOTO slotMachineDataOTO = resolveSlotMachineData(
				sessionUser,
				slotMachinePeriodEO,
				salesmanLotteryStatus);

		BCiSlotMachineGameResultOTO slotMachineGameResultOTO = slotMachineTOHelper.fillSlotMachineGameResultOTO(
				new BCcgdSlotMachineGameResultOTO(),
				slotMachineGameResultDataOTO,
				slotMachineDataOTO);

		return slotMachineGameResultOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.SELECT_SLOT_MACHINE_PREVIEW_PRIZE, paramName = SLOT_MACHINE_PREVIEW_DRAW_ID_PARAM_NAME)
	public BCiSlotMachinePrizeSelectionDataOTO getPrizeSelectionData(BCcDataId aSlotMachinePreviewDrawId) {

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePreviewDrawEO slotMachinePreviewDrawEO = slotMachineDAO.getSlotMachinePreviewDraw(
				aSlotMachinePreviewDrawId,
				LockMode.NONE);
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = slotMachinePreviewDrawEO.getLotteryPrizeCategory();
		BCcLotteryPrizeEO lotteryPrizeEO = slotMachinePreviewDrawEO.getLotteryPrize();

		List<BCiSlotMachinePrizeOTO> slotMachinePrizeList = lotteryPrizeCategoryEO.getLotteryPrizeCollection().stream()
				.map(e -> slotMachineTOHelper.fillSlotMachinePrizeOTO(
						new BCcgdSlotMachinePrizeOTO(),
						e,
						BCsObjectUtils.objectsEqual(e.getLotteryPrizeId(), lotteryPrizeEO != null ? lotteryPrizeEO.getLotteryPrizeId() : null),
						BCnPermissionLevel.ENABLED))
				.collect(Collectors.toList());

		BCiSlotMachinePrizeSelectionDataOTO slotMachinePrizeSelectionDataOTO = slotMachineTOHelper.fillSlotMachinePrizeSelectionDataOTO(
				new BCcgdSlotMachinePrizeSelectionDataOTO(),
				lotteryPrizeCategoryEO,
				slotMachinePrizeList);

		return slotMachinePrizeSelectionDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSlotMachinePrizeParameterDataOTO getPrizeParameterData(
			BCcDataId aLotteryPrizeId) {

		BCnPermissionLevel slotMachinePreviewPrizeSelectionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePreviewPrizeSelectionPermissionLevel(
				getSessionUser(),
				null,
				aLotteryPrizeId);

		if (!BCnPermissionLevel.ENABLED.equals(slotMachinePreviewPrizeSelectionPermissionLevel)) {
			throw new AccessDeniedException("User can not select prize!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aLotteryPrizeId, LockMode.NONE);

		List<BCiSlotMachinePrizeParameterOTO> slotMachinePrizeParameterList = lotteryPrizeEO.getLotteryPrizeParameterDefinitionCollection().stream().map(
				e -> slotMachineTOHelper.fillSlotMachinePrizeParameterOTO(
						new BCcgdSlotMachinePrizeParameterOTO(),
						e)).collect(Collectors.toList());

		BCiSlotMachinePrizeParameterDataOTO slotMachinePrizeParameterDataOTO = slotMachineTOHelper.fillSlotMachinePrizeParameterDataOTO(
				new BCcgdSlotMachinePrizeParameterDataOTO(),
				slotMachinePrizeParameterList);

		return slotMachinePrizeParameterDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.SELECT_SLOT_MACHINE_PREVIEW_PRIZE, paramName = "aSlotMachinePrizeSelectionITO.lotteryDrawId")
	public void selectSlotMachinePrize(BCiSlotMachinePrizeSelectionITO aSlotMachinePrizeSelectionITO) {

		BCnPermissionLevel slotMachinePreviewPrizeSelectionPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePreviewPrizeSelectionPermissionLevel(
				getSessionUser(),
				aSlotMachinePrizeSelectionITO.getLotteryDrawId(),
				aSlotMachinePrizeSelectionITO.getLotteryPrizeId());

		if (!BCnPermissionLevel.ENABLED.equals(slotMachinePreviewPrizeSelectionPermissionLevel)) {
			throw new AccessDeniedException("User can not select prize!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcSlotMachinePreviewDrawEO slotMachinePreviewDrawEO = slotMachineDAO.getSlotMachinePreviewDraw(
				aSlotMachinePrizeSelectionITO.getLotteryDrawId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aSlotMachinePrizeSelectionITO.getLotteryPrizeId(), LockMode.NONE);

		slotMachinePreviewDrawEO.setLotteryPrize(lotteryPrizeEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.VIEW_SLOT_MACHINE_PREVIEW, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public BCiSlotMachinePreviewDataOTO getSlotMachinePreviewData(BCcDataId aSlotMachinePeriodId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcSlotMachinePreviewEO slotMachinePreviewEO = slotMachineDAO.findSlotMachinePreview(aSlotMachinePeriodId, sessionUser.getUserId());

		BCnPermissionLevel slotMachinePreviewModificationPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachinePreviewModificationPermissionLevel(
				sessionUser,
				aSlotMachinePeriodId);

		BCiSlotMachinePreviewDataOTO slotMachinePreviewDataOTO = slotMachineConfigurationTOHelper.fillSlotMachinePreviewDataOTO(
				new BCcgdSlotMachinePreviewDataOTO(),
				slotMachinePeriodEO,
				slotMachinePreviewEO,
				slotMachinePreviewModificationPermissionLevel);

		return slotMachinePreviewDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PREVIEW, paramName = "aSlotMachinePreviewITO.slotMachinePeriodId")
	public void modifySlotMachinePreview(BCiSlotMachinePreviewITO aSlotMachinePreviewITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId slotMachinePeriodId = aSlotMachinePreviewITO.getSlotMachinePeriodId();

		BCcSlotMachinePreviewEO slotMachinePreviewEO = resolveSlotMachinePreview(sessionUser, slotMachinePeriodId);
		if (slotMachinePreviewEO == null) {
			BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(slotMachinePeriodId, LockMode.NONE);
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

			slotMachinePreviewEO = new BCcSlotMachinePreviewEO();
			slotMachinePreviewEO.setSlotMachinePeriod(slotMachinePeriodEO);
			slotMachinePreviewEO.setUser(userEO);
		}
		else {
			slotMachinePreviewEO = slotMachineDAO.getSlotMachinePreview(
					slotMachinePreviewEO.getSlotMachinePreviewId(),
					LockMode.PESSIMISTIC_WRITE);
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.setTime(aSlotMachinePreviewITO.getPreviewDate());

		BCcDataId slotMachineImageId = aSlotMachinePreviewITO.getSlotMachineImageId();

		BCcSlotMachineImageEO slotMachineImageEO = slotMachineImageId != null ? slotMachineDAO.getSlotMachineImage(
				slotMachineImageId,
				LockMode.NONE) : null;
		slotMachinePreviewEO.setNextSlotMachineImage(slotMachineImageEO);
		slotMachinePreviewEO.setCurrentDate(BCsDateTimeUtils.getEndOfDay(calendar));

		if (slotMachinePreviewEO.getSlotMachinePreviewId() == null) {
			slotMachineDAO.insertSlotMachinePreview(slotMachinePreviewEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SLOT_MACHINE_CONFIGURATION_SECURITY_ACTION.MODIFY_SLOT_MACHINE_PREVIEW, paramName = SLOT_MACHINE_PERIOD_ID_PARAM_NAME)
	public void deleteSlotMachinePreview(BCcDataId aSlotMachinePeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePreviewEO slotMachinePreviewEO = resolveSlotMachinePreview(sessionUser, aSlotMachinePeriodId);
		if (slotMachinePreviewEO != null) {
			slotMachinePreviewEO = slotMachineDAO.getSlotMachinePreview(
					slotMachinePreviewEO.getSlotMachinePreviewId(),
					LockMode.PESSIMISTIC_WRITE);
			slotMachineDAO.deleteSlotMachinePreview(slotMachinePreviewEO);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineImageList(BCcDataId aSlotMachinePeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);

		Collection<BCcSlotMachineImageEO> slotMachineImageList = Optional.of(slotMachinePeriodEO)
				.map(BCcSlotMachinePeriodEO::getSlotMachinePanel)
				.map(BCcSlotMachinePanelEO::getSlotMachineBox)
				.map(BCcSlotMachineBoxEO::getSlotMachineImageCollection)
				.orElse(Collections.emptyList());

		List<BCiKeyValueOTO<BCcDataId, String>> availableSlotMachineImageList = slotMachineImageList.stream()
				.map(e -> slotMachineConfigurationTOHelper.fillSlotMachineImageKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return availableSlotMachineImageList;
	}

	private BCcSlotMachinePreviewEO resolveSlotMachinePreview(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriod) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePreviewEO slotMachinePreviewEO = slotMachineDAO.findSlotMachinePreview(aSlotMachinePeriod, aSessionUser.getUserId());
		return slotMachinePreviewEO;
	}

	private Set<BCcLotteryPrizeCategoryEO> resolveWonPrizeCategorySet(BCcSlotMachinePreviewEO aSlotMachinePreviewEO) {
		Set<BCcLotteryPrizeCategoryEO> prizeCategorySet = aSlotMachinePreviewEO == null
				? Collections.emptySet()
				: aSlotMachinePreviewEO.getSlotMachinePreviewDrawCollection().stream()
						.filter(aBCcSlotMachinePreviewDrawEO -> !aBCcSlotMachinePreviewDrawEO.isNoPrize())
						.map(BCcSlotMachinePreviewDrawEO::getLotteryPrizeCategory)
						.collect(Collectors.toSet());

		return prizeCategorySet;
	}

	private BCiSalesmanLotteryStatus resolveLotteryStatus(BCcSlotMachinePreviewEO aSlotMachinePreviewEO) {
		if (aSlotMachinePreviewEO == null || aSlotMachinePreviewEO.getNextSlotMachineImage() == null) {
			return new BCcSalesmanLotteryStatusPreview(0, 0, 0, 0, 0, 0);
		}

		BCcSlotMachinePeriodEO slotMachinePeriod = aSlotMachinePreviewEO.getSlotMachinePeriod();
		return new BCcSalesmanLotteryStatusPreview(
				slotMachinePeriod.getCoinsPerAttempt(),
				slotMachinePeriod.getExtraCoinsPerExtraAttempt(),
				0,
				0,
				0,
				0);
	}

	private static final class BCcSalesmanLotteryStatusPreview implements BCiSalesmanLotteryStatus {

		private final Integer totalCoins;
		private final Integer totalExtraCoins;
		private final Integer usedCoins;
		private final Integer usedExtraCoins;
		private final Integer lotteryDrawAttempts;
		private final Integer lotteryDrawExtraAttempts;

		private BCcSalesmanLotteryStatusPreview(
				Integer aTotalCoins,
				Integer aTotalExtraCoins,
				Integer aUsedCoins,
				Integer aUsedExtraCoins,
				Integer aLotteryDrawAttempts, Integer aLotteryDrawExtraAttempts) {
			totalCoins = aTotalCoins;
			totalExtraCoins = aTotalExtraCoins;
			usedCoins = aUsedCoins;
			usedExtraCoins = aUsedExtraCoins;
			lotteryDrawAttempts = aLotteryDrawAttempts;
			lotteryDrawExtraAttempts = aLotteryDrawExtraAttempts;
		}

		@Override
		public Integer getTotalCoins() {
			return totalCoins;
		}

		@Override
		public Integer getTotalExtraCoins() {
			return totalExtraCoins;
		}

		@Override
		public Integer getUsedCoins() {
			return usedCoins;
		}

		@Override
		public Integer getUsedExtraCoins() {
			return usedExtraCoins;
		}

		@Override
		public Integer getLotteryDrawAttempts() {
			return lotteryDrawAttempts;
		}

		@Override
		public Integer getLotteryDrawExtraAttempts() {
			return lotteryDrawExtraAttempts;
		}

		@Override
		public Integer getTotalLotteryTickets() {
			throw new UnsupportedOperationException("getTotalLotteryTickets");
		}

		@Override
		public Integer getTotalExtraLotteryTickets() {
			throw new UnsupportedOperationException("getTotalExtraLotteryTickets");
		}

		@Override
		public Integer getUsedLotteryTickets() {
			throw new UnsupportedOperationException("getUsedLotteryTickets");
		}

		@Override
		public Integer getUsedExtraLotteryTickets() {
			throw new UnsupportedOperationException("getUsedExtraLotteryTickets");
		}
	}

}
