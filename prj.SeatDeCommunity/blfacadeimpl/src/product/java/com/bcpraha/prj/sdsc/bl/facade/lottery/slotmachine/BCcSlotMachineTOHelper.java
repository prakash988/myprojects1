package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdButtonSkinOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineLeverOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiButtonSkinOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiComponentSkinOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineInfoPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineLayoutOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineLeverOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineOTO;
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
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdButtonSkinOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineGameResultDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineInfoPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineLayoutOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineLeverOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeImageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeParameterOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineButtonEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePanelEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePrizeOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePuzzleEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;

/**
 * <p>
 * Title: {@link BCcSlotMachineTOHelper}
 * </p>
 * <p>
 * Description: Slot machine TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 14:46
 */
@Service
public class BCcSlotMachineTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiButtonSkinOTO}
	 *
	 * @param aButtonSkinOTO TO to fill
	 * @param aSlotMachineButtonEO slot machine button EO
	 * @return Filled TO
	 */
	public BCigdButtonSkinOTO fillButtonSkinOTO(BCigdButtonSkinOTO aButtonSkinOTO, BCcSlotMachineButtonEO aSlotMachineButtonEO) {

		BCcImageEO enabledButtonImageEO = aSlotMachineButtonEO.getEnabledButtonImage();
		BCcImageEO disabledButtonImageEO = aSlotMachineButtonEO.getDisabledButtonImage();
		BCcImageEO pressedButtonImageEO = aSlotMachineButtonEO.getPressedButtonImage();

		aButtonSkinOTO.setX(aSlotMachineButtonEO.getX());
		aButtonSkinOTO.setY(aSlotMachineButtonEO.getY());
		aButtonSkinOTO.setBackgroundImageId(enabledButtonImageEO.getImageId());
		aButtonSkinOTO.setDisabledBackgroundImageId(disabledButtonImageEO.getImageId());
		aButtonSkinOTO.setPressedBackgroundImageId(pressedButtonImageEO.getImageId());
		aButtonSkinOTO.setBackgroundColor(null);

		return aButtonSkinOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineLeverOTO}
	 *
	 * @param aSlotMachineLeverOTO OTO to fill
	 * @param aSlotMachineBoxEO source data
	 * @return Filled OTO
	 */
	public BCigdSlotMachineLeverOTO fillSlotMachineLeverOTO(
			BCigdSlotMachineLeverOTO aSlotMachineLeverOTO,
			BCcSlotMachineBoxEO aSlotMachineBoxEO) {

		BCcDataId leverImageId = aSlotMachineBoxEO.getLeverImage() != null ? aSlotMachineBoxEO.getLeverImage().getImageId() : null;
		BCcImageEO leverAnimationImageEO = aSlotMachineBoxEO.getLeverAnimation();

		aSlotMachineLeverOTO.setBackgroundImageId(leverImageId);
		aSlotMachineLeverOTO.setAnimatedBackgroundImageId(leverAnimationImageEO != null ? leverAnimationImageEO.getImageId() : leverImageId);
		aSlotMachineLeverOTO.setBackgroundColor(null);
		aSlotMachineLeverOTO.setX(aSlotMachineBoxEO.getLeverX());
		aSlotMachineLeverOTO.setY(aSlotMachineBoxEO.getLeverY());

		return aSlotMachineLeverOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineOTO}
	 *
	 * @param aSlotMachineOTO OTO to fill
	 * @param aSlotMachineBoxEO source data
	 * @return Filled OTO
	 */
	public BCigdSlotMachineOTO fillSlotMachineOTO(BCigdSlotMachineOTO aSlotMachineOTO, BCcSlotMachineBoxEO aSlotMachineBoxEO) {

		List<BCcDataId> imageIdList = aSlotMachineBoxEO.getSlotMachineImageCollection()
				.stream()
				.sorted(Comparator.comparing(BCcSlotMachineImageEO::getSortOrder))
				.map(BCcSlotMachineImageEO::getImage)
				.map(BCcImageEO::getImageId)
				.collect(Collectors.toList());
		BCcImageEO backgroundImageEO = aSlotMachineBoxEO.getBackgroundImage();

		aSlotMachineOTO.setBackgroundImageId(backgroundImageEO != null ? backgroundImageEO.getImageId() : null);
		aSlotMachineOTO.setBackgroundColor(null);
		aSlotMachineOTO.setX(aSlotMachineBoxEO.getX());
		aSlotMachineOTO.setY(aSlotMachineBoxEO.getY());
		aSlotMachineOTO.setImageIdList(imageIdList);
		aSlotMachineOTO.setSlotMachineStartDelay(aSlotMachineBoxEO.getStartDelay());

		return aSlotMachineOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePanelOTO}
	 *
	 * @param aSlotMachinePanelOTO OTO to fill
	 * @param aSlotMachinePanelEO the slot machine panel EO
	 * @return Filled OTO
	 */
	public BCigdSlotMachinePanelOTO fillSlotMachinePanelOTO(
			BCigdSlotMachinePanelOTO aSlotMachinePanelOTO,
			BCcSlotMachinePanelEO aSlotMachinePanelEO) {

		BCcImageEO backgroundImageEO = aSlotMachinePanelEO.getBackgroundImage();
		BCcSlotMachineBoxEO slotMachineBoxEO = aSlotMachinePanelEO.getSlotMachineBox();

		BCiSlotMachineLeverOTO slotMachineLeverOTO = fillSlotMachineLeverOTO(new BCcgdSlotMachineLeverOTO(), slotMachineBoxEO);
		BCigdSlotMachineOTO slotMachineOTO = fillSlotMachineOTO(new BCcgdSlotMachineOTO(), slotMachineBoxEO);

		aSlotMachinePanelOTO.setSlotMachineBackgroundImageId(backgroundImageEO != null ? backgroundImageEO.getImageId() : null);
		aSlotMachinePanelOTO.setSlotMachine(slotMachineOTO);
		aSlotMachinePanelOTO.setLever(slotMachineLeverOTO);

		return aSlotMachinePanelOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineInfoPanelOTO}
	 *
	 * @param aSlotMachineInfoPanelOTO slot machine info panel OTO
	 * @param aSlotMachineInfoEO slot machine info EO
	 * @return Filled TO
	 */
	public BCigdSlotMachineInfoPanelOTO fillSlotMachineInfoPanelOTO(
			BCigdSlotMachineInfoPanelOTO aSlotMachineInfoPanelOTO,
			BCcSlotMachineInfoEO aSlotMachineInfoEO) {

		BCcSlotMachineButtonEO startButtonEO = aSlotMachineInfoEO.getStartButton();
		BCcSlotMachineButtonEO extraStartButtonEO = aSlotMachineInfoEO.getExtraStartButton();
		BCcSlotMachineButtonEO stopButtonEO = aSlotMachineInfoEO.getStopButton();

		BCiButtonSkinOTO startButtonOTO = startButtonEO != null ? fillButtonSkinOTO(new BCcgdButtonSkinOTO(), startButtonEO) : null;
		BCiButtonSkinOTO extraStartButtonOTO =
				extraStartButtonEO != null ? fillButtonSkinOTO(new BCcgdButtonSkinOTO(), extraStartButtonEO) : null;
		BCiButtonSkinOTO stopButtonOTO = stopButtonEO != null ? fillButtonSkinOTO(new BCcgdButtonSkinOTO(), stopButtonEO) : null;

		aSlotMachineInfoPanelOTO.setTopLine(aSlotMachineInfoEO.getTopLine());
		aSlotMachineInfoPanelOTO.setTitle(aSlotMachineInfoEO.getTitle());
		aSlotMachineInfoPanelOTO.setDescription(aSlotMachineInfoEO.getDescription());
		aSlotMachineInfoPanelOTO.setCurrentPrizeLabel(aSlotMachineInfoEO.getCurrentPrizeLabel());
		aSlotMachineInfoPanelOTO.setWinningImageLabel(aSlotMachineInfoEO.getWinningSlotMachineImageLabel());
		aSlotMachineInfoPanelOTO.setCoinsPerAttemptLabel(aSlotMachineInfoEO.getCoinsPerAttemptLabel());
		aSlotMachineInfoPanelOTO.setAvailableCoinCountLabel(aSlotMachineInfoEO.getAvailableCoinsLabel());
		aSlotMachineInfoPanelOTO.setAvailableExtraCoinsLabel(aSlotMachineInfoEO.getAvailableExtraCoinsLabel());
		aSlotMachineInfoPanelOTO.setBackgroundColor(aSlotMachineInfoEO.getBackgroundColorCode());
		aSlotMachineInfoPanelOTO.setStartButton(startButtonOTO);
		aSlotMachineInfoPanelOTO.setExtraStartButton(extraStartButtonOTO);
		aSlotMachineInfoPanelOTO.setStopButton(stopButtonOTO);

		return aSlotMachineInfoPanelOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineOverviewPanelOTO}
	 *
	 * @param aSlotMachineOverviewPanelOTO OTO to fill
	 * @param aSlotMachineOverviewEO the source data
	 * @param aCurrentDate current date
	 * @return Filled OTO
	 */
	public BCigdSlotMachineOverviewPanelOTO fillSlotMachineOverviewPanelOTO(
			BCigdSlotMachineOverviewPanelOTO aSlotMachineOverviewPanelOTO,
			BCcSlotMachineOverviewEO aSlotMachineOverviewEO,
			Date aCurrentDate) {

		BCcImageEO backgroundImageEO = aSlotMachineOverviewEO.getBackgroundImage();

		Map<Integer, BCcSlotMachinePuzzleEO> slotMachinePuzzleMap = aSlotMachineOverviewEO.isPuzzleActive()
				? aSlotMachineOverviewEO.getSlotMachinePuzzleCollection().stream()
				.collect(Collectors.toMap(BCcSlotMachinePuzzleEO::getPuzzlePosition, e -> e))
				: Collections.emptyMap();

		aSlotMachineOverviewPanelOTO.setTitle(aSlotMachineOverviewEO.getTitle());
		aSlotMachineOverviewPanelOTO.setBackgroundImageId(backgroundImageEO != null ? backgroundImageEO.getImageId() : null);
		aSlotMachineOverviewPanelOTO.setOverviewPuzzleImageId1(resolveSlotMachinePuzzleImage(slotMachinePuzzleMap.get(1), aCurrentDate));
		aSlotMachineOverviewPanelOTO.setOverviewPuzzleImageId2(resolveSlotMachinePuzzleImage(slotMachinePuzzleMap.get(2), aCurrentDate));
		aSlotMachineOverviewPanelOTO.setOverviewPuzzleImageId3(resolveSlotMachinePuzzleImage(slotMachinePuzzleMap.get(3), aCurrentDate));
		aSlotMachineOverviewPanelOTO.setOverviewPuzzleImageId4(resolveSlotMachinePuzzleImage(slotMachinePuzzleMap.get(4), aCurrentDate));
		aSlotMachineOverviewPanelOTO.setOverviewPuzzleImageId5(resolveSlotMachinePuzzleImage(slotMachinePuzzleMap.get(5), aCurrentDate));
		aSlotMachineOverviewPanelOTO.setOverviewPuzzleImageId6(resolveSlotMachinePuzzleImage(slotMachinePuzzleMap.get(6), aCurrentDate));

		return aSlotMachineOverviewPanelOTO;
	}

	/**
	 * Resolves the slot machine puzzle image
	 *
	 * @param aSlotMachinePuzzleEO slot machine puzzle
	 * @param aCurrentDate current date
	 */
	private BCcDataId resolveSlotMachinePuzzleImage(
			BCcSlotMachinePuzzleEO aSlotMachinePuzzleEO,
			Date aCurrentDate) {

		if (aSlotMachinePuzzleEO == null) {
			return null;
		}
		Date activeSince = aSlotMachinePuzzleEO.getActiveSince();
		BCcImageEO activeImageEO = aSlotMachinePuzzleEO.getActiveImage();
		BCcImageEO defaultImage = aSlotMachinePuzzleEO.getDefaultImage();

		if (activeSince == null || !activeSince.after(aCurrentDate)) {
			return activeImageEO.getImageId();
		}
		else {
			return defaultImage != null ? defaultImage.getImageId() : null;
		}
	}

	/**
	 * Fills {@link BCiSlotMachineOverviewPanelOTO}
	 *
	 * @param aSlotMachinePrizeOverviewOTO OTO to fill
	 * @param aSlotMachinePrizeOverviewEO the source data
	 * @param aSlotMachinePeriodEO slot machine period
	 * @param aPrizeList the list of prize items
	 * @return Filled OTO
	 */
	public BCigdSlotMachinePrizeOverviewOTO fillSlotMachinePrizeOverviewOTO(
			BCigdSlotMachinePrizeOverviewOTO aSlotMachinePrizeOverviewOTO,
			BCcSlotMachinePrizeOverviewEO aSlotMachinePrizeOverviewEO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			List<BCiSlotMachinePrizeImageOTO> aPrizeList) {

		BCnSlotMachineMode slotMachineMode = aSlotMachinePeriodEO.getSlotMachineMode();

		aSlotMachinePrizeOverviewOTO.setTitle(getValueOrNull(aSlotMachinePrizeOverviewEO, BCcSlotMachinePrizeOverviewEO::getTitle));
		aSlotMachinePrizeOverviewOTO.setSubtitle(getValueOrNull(aSlotMachinePrizeOverviewEO, BCcSlotMachinePrizeOverviewEO::getSubTitle));
		aSlotMachinePrizeOverviewOTO.setDescription(getValueOrNull(aSlotMachinePrizeOverviewEO, BCcSlotMachinePrizeOverviewEO::getDescription));

		BCcDataId backgroundImageId;
		if (BCnSlotMachineMode.SIMPLE.equals(slotMachineMode)) {
			if (aPrizeList.size() != 1) {
				throw new IllegalArgumentException("Simple slot machine mode have to have exactly one prize!");
			}

			aSlotMachinePrizeOverviewOTO.setPrizeList(null);
			BCiComponentSkinOTO componentSkinOTO = aPrizeList.get(0);
			backgroundImageId = componentSkinOTO.getBackgroundImageId();
		}
		else {
			aSlotMachinePrizeOverviewOTO.setPrizeList(aPrizeList);

			BCcImageEO imageEO = aSlotMachinePrizeOverviewEO.getBackgroundImage();
			backgroundImageId = imageEO != null ? imageEO.getImageId() : null;
		}
		aSlotMachinePrizeOverviewOTO.setBackroundImageId(backgroundImageId);

		return aSlotMachinePrizeOverviewOTO;
	}

	/**
	 * Fills {@link BCiComponentSkinOTO}
	 *
	 * @param aSlotMachinePrizeImageOTO OTO to fill
	 * @param aPrizeCategoryEO the prize category EO
	 * @param aWon the flag
	 * @return Filled OTO
	 */
	public BCigdSlotMachinePrizeImageOTO fillSlotMachinePrizeComponentSkinOTO(
			BCigdSlotMachinePrizeImageOTO aSlotMachinePrizeImageOTO,
			BCcLotteryPrizeCategoryEO aPrizeCategoryEO,
			boolean aWon) {

		BCcImageEO imageEO = aWon ? aPrizeCategoryEO.getWonPrizeCategoryImage() : aPrizeCategoryEO.getPrizeCategoryImage();
		BCcResponsiveImageEO responsiveImageEO =
				imageEO != null ? imageEO.getResponsiveImageCollection().stream().findFirst().orElse(null) : null;

		aSlotMachinePrizeImageOTO.setBackgroundImageId(imageEO != null ? imageEO.getImageId() : null);
		aSlotMachinePrizeImageOTO.setBackgroundColor(null);
		aSlotMachinePrizeImageOTO.setHeight(responsiveImageEO != null ? responsiveImageEO.getHeight() : null);
		aSlotMachinePrizeImageOTO.setWidth(responsiveImageEO != null ? responsiveImageEO.getWidth() : null);

		aSlotMachinePrizeImageOTO.setX(aPrizeCategoryEO.getPrizeCategoryImageX());
		aSlotMachinePrizeImageOTO.setY(aPrizeCategoryEO.getPrizeCategoryImageY());

		return aSlotMachinePrizeImageOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeOverviewPanelOTO}
	 *
	 * @param aSlotMachinePrizeOverviewPanelOTO OTO to fill
	 * @param aSlotMachinePrizeOverviewList the list of overview panels
	 * @return Filled OTO
	 */
	public BCigdSlotMachinePrizeOverviewPanelOTO fillSlotMachinePrizeOverviewPanelOTO(
			BCigdSlotMachinePrizeOverviewPanelOTO aSlotMachinePrizeOverviewPanelOTO,
			List<BCiSlotMachinePrizeOverviewOTO> aSlotMachinePrizeOverviewList) {

		aSlotMachinePrizeOverviewPanelOTO.setSlotMachinePrizeOverviewList(aSlotMachinePrizeOverviewList);
		return aSlotMachinePrizeOverviewPanelOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineLayoutOTO}
	 *
	 * @param aSlotMachineLayoutOTO OTO to fill
	 * @param aSlotMachinePeriodEO slot machine period
	 * @param aSlotMachineInfoPanel the slot machine info panel
	 * @param aSlotMachinePanel the slot machine panel
	 * @param aSlotMachineOverviewPanel the slot machine overview panel
	 * @param aSlotMachinePrizeOverviewPanel the slot machine prize overview panel
	 * @return Filled OTO
	 */
	public BCigdSlotMachineLayoutOTO fillSlotMachineLayoutOTO(
			BCigdSlotMachineLayoutOTO aSlotMachineLayoutOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCiSlotMachineInfoPanelOTO aSlotMachineInfoPanel,
			BCiSlotMachinePanelOTO aSlotMachinePanel,
			BCiSlotMachineOverviewPanelOTO aSlotMachineOverviewPanel,
			BCiSlotMachinePrizeOverviewPanelOTO aSlotMachinePrizeOverviewPanel) {

		aSlotMachineLayoutOTO.setSlotMachineTheme(aSlotMachinePeriodEO.getSlotMachineTheme());
		aSlotMachineLayoutOTO.setSlotMachineInfoPanel(aSlotMachineInfoPanel);
		aSlotMachineLayoutOTO.setSlotMachinePanelOTO(aSlotMachinePanel);
		aSlotMachineLayoutOTO.setSlotMachineOverviewPanel(aSlotMachineOverviewPanel);
		aSlotMachineLayoutOTO.setSlotMachinePrizeOverviewPanel(aSlotMachinePrizeOverviewPanel);

		return aSlotMachineLayoutOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineDataOTO}
	 *
	 * @param aSlotMachineDataOTO OTO to fill
	 * @param aSlotMachinePeriodEO the slot machine period EO
	 * @param aSalesmanLotteryStatus salesman lottery status
	 * @param aSlotMachinePlayPermissionLevel the permission level
	 * @param aSlotMachineExtraPlayPermissionLevel the permission level   @return Filled OTO
	 * @return Filled TO
	 */
	public BCigdSlotMachineDataOTO fillSlotMachineDataOTO(
			BCigdSlotMachineDataOTO aSlotMachineDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus,
			BCnPermissionLevel aSlotMachinePlayPermissionLevel,
			BCnPermissionLevel aSlotMachineExtraPlayPermissionLevel) {

		BCcSlotMachineInfoEO slotMachineInfoEO = aSlotMachinePeriodEO.getSlotMachineInfo();
		BCcImageEO winningImageEO = slotMachineInfoEO.getWinningSlotMachineImage();

		Integer availableCoins = 0;
		Integer availableExtraCoins = 0;
		if (aSalesmanLotteryStatus != null) {
			availableCoins = BCsCommonUtils.subtractIntegers(
					aSalesmanLotteryStatus.getTotalCoins(),
					aSalesmanLotteryStatus.getUsedCoins());
			availableExtraCoins = BCsCommonUtils.subtractIntegers(
					aSalesmanLotteryStatus.getTotalExtraCoins(),
					aSalesmanLotteryStatus.getUsedExtraCoins());
		}

		aSlotMachineDataOTO.setCurrentPrize(slotMachineInfoEO.getCurrentPrizeText());
		aSlotMachineDataOTO.setWinningImageId(winningImageEO != null ? winningImageEO.getImageId() : null);
		aSlotMachineDataOTO.setCoinsPerAttempt(aSlotMachinePeriodEO.getCoinsPerAttempt());
		aSlotMachineDataOTO.setAvailableCoinCount(availableCoins);
		aSlotMachineDataOTO.setAvailableExtraCoinsCount(availableExtraCoins);

		aSlotMachineDataOTO.setSlotMachinePlayPermissionLevel(aSlotMachinePlayPermissionLevel);
		aSlotMachineDataOTO.setSlotMachineExtraPlayPermissionLevel(aSlotMachineExtraPlayPermissionLevel);

		return aSlotMachineDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineViewOTO}
	 *
	 * @param aSlotMachineViewOTO OTO to fill
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aSlotMachineLayoutOTO the slot machine layout
	 * @param aSlotMachineDataOTO the slot machine data
	 * @return Filled OTO
	 */
	public BCigdSlotMachineViewOTO fillSlotMachineViewOTO(
			BCigdSlotMachineViewOTO aSlotMachineViewOTO,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			BCiSlotMachineLayoutOTO aSlotMachineLayoutOTO,
			BCiSlotMachineDataOTO aSlotMachineDataOTO) {

		aSlotMachineViewOTO.setLotterySaleEvaluationGroupId(aLotterySaleEvaluationGroupId);
		aSlotMachineViewOTO.setLotteryPeriodId(aLotteryPeriodId);
		aSlotMachineViewOTO.setSlotMachineLayout(aSlotMachineLayoutOTO);
		aSlotMachineViewOTO.setSlotMachineData(aSlotMachineDataOTO);

		return aSlotMachineViewOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineGameResultDataOTO}
	 *
	 * @param aSlotMachineGameResultDataOTO TO to fill
	 * @param aWon won flag
	 * @param aLotteryDrawId lottery draw EO
	 * @param aFirstDrumResult first drum result
	 * @param aSecondDrumResult second drum result
	 * @param aThirdDrumResult third drum result
	 * @return filled TO
	 */
	public BCigdSlotMachineGameResultDataOTO fillSlotMachineGameResultDataOTO(
			BCigdSlotMachineGameResultDataOTO aSlotMachineGameResultDataOTO,
			boolean aWon,
			BCcDataId aLotteryDrawId,
			Integer aFirstDrumResult,
			Integer aSecondDrumResult,
			Integer aThirdDrumResult) {

		aSlotMachineGameResultDataOTO.setWon(aWon);
		aSlotMachineGameResultDataOTO.setLotteryDrawId(aLotteryDrawId);
		aSlotMachineGameResultDataOTO.setFirstDrumResult(aFirstDrumResult);
		aSlotMachineGameResultDataOTO.setSecondDrumResult(aSecondDrumResult);
		aSlotMachineGameResultDataOTO.setThirdDrumResult(aThirdDrumResult);

		return aSlotMachineGameResultDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineGameResultOTO}
	 *
	 * @param aSlotMachineGameResultOTO TO to fill
	 * @param aSlotMachineGameResultDataOTO slot machine game result data OTO
	 * @param aSlotMachineDataOTO slot machine data OTO
	 * @return Filled OTO
	 */
	public BCigdSlotMachineGameResultOTO fillSlotMachineGameResultOTO(
			BCigdSlotMachineGameResultOTO aSlotMachineGameResultOTO,
			BCiSlotMachineGameResultDataOTO aSlotMachineGameResultDataOTO,
			BCiSlotMachineDataOTO aSlotMachineDataOTO) {

		aSlotMachineGameResultOTO.setGameResultData(aSlotMachineGameResultDataOTO);
		aSlotMachineGameResultOTO.setSlotMachineData(aSlotMachineDataOTO);

		return aSlotMachineGameResultOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeOTO}
	 *
	 * @param aSlotMachinePrizeOTO TO to fill
	 * @param aLotteryPrizeEO prize EO
	 * @param aIsSelected is selected flag
	 * @param aPrizeSelectionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSlotMachinePrizeOTO fillSlotMachinePrizeOTO(
			BCigdSlotMachinePrizeOTO aSlotMachinePrizeOTO,
			BCcLotteryPrizeEO aLotteryPrizeEO,
			boolean aIsSelected,
			BCnPermissionLevel aPrizeSelectionPermissionLevel) {

		BCcImageEO imageEO = aLotteryPrizeEO.getPrizeImage();

		aSlotMachinePrizeOTO.setSelected(aIsSelected);
		aSlotMachinePrizeOTO.setLotteryPrizeId(aLotteryPrizeEO.getLotteryPrizeId());
		aSlotMachinePrizeOTO.setPrizeName(aLotteryPrizeEO.getPrizeName());
		aSlotMachinePrizeOTO.setPrizeDescription(aLotteryPrizeEO.getPrizeDescription());
		aSlotMachinePrizeOTO.setPrizeImageId(imageEO != null ? imageEO.getImageId() : null);
		aSlotMachinePrizeOTO.setParametersRequired(!aLotteryPrizeEO.getLotteryPrizeParameterDefinitionCollection().isEmpty());
		aSlotMachinePrizeOTO.setPrizeSelectionPermissionLevel(aPrizeSelectionPermissionLevel);

		return aSlotMachinePrizeOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeParameterOTO}
	 *
	 * @param aSlotMachinePrizeParameterOTO prize parameter OTO
	 * @param aLotteryPrizeParameterDefinitionEO prize parameter definition EO
	 * @return filled TO
	 */
	public BCigdSlotMachinePrizeParameterOTO fillSlotMachinePrizeParameterOTO(
			BCigdSlotMachinePrizeParameterOTO aSlotMachinePrizeParameterOTO,
			BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinitionEO) {

		aSlotMachinePrizeParameterOTO.setSlotMachinePrizeParameterId(aLotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionId());
		aSlotMachinePrizeParameterOTO.setLabel(aLotteryPrizeParameterDefinitionEO.getParameterName());
		aSlotMachinePrizeParameterOTO.setParameterType(aLotteryPrizeParameterDefinitionEO.getParameterType());
		aSlotMachinePrizeParameterOTO.setMandatory(aLotteryPrizeParameterDefinitionEO.isMandatory());
		aSlotMachinePrizeParameterOTO.setValue(null);

		List<BCiKeyValueOTO<BCcDataId, String>> availableValueList = aLotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionOptionCollection().stream()
				.map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getLotteryPrizeParameterDefinitionOptionId(), e.getValue()))
				.collect(Collectors.toList());

		aSlotMachinePrizeParameterOTO.setAvailableValueList(availableValueList);

		return aSlotMachinePrizeParameterOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeParameterDataOTO}
	 *
	 * @param aSlotMachinePrizeParameterDataOTO parameter data
	 * @param aParameterList parameter list
	 * @return filled TO
	 */
	public BCigdSlotMachinePrizeParameterDataOTO fillSlotMachinePrizeParameterDataOTO(
			BCigdSlotMachinePrizeParameterDataOTO aSlotMachinePrizeParameterDataOTO,
			List<BCiSlotMachinePrizeParameterOTO> aParameterList) {

		aSlotMachinePrizeParameterDataOTO.setPrizeParameterList(aParameterList);

		return aSlotMachinePrizeParameterDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeSelectionDataOTO}
	 *
	 * @param aSlotMachinePrizeSelectionDataOTO TO to fill
	 * @param aLotteryPrizeCategoryEO prize category EO
	 * @param aPrizeList prize list
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeSelectionDataOTO fillSlotMachinePrizeSelectionDataOTO(
			BCigdSlotMachinePrizeSelectionDataOTO aSlotMachinePrizeSelectionDataOTO,
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			List<BCiSlotMachinePrizeOTO> aPrizeList) {

		aSlotMachinePrizeSelectionDataOTO.setPrizeCategoryWinnerTitle(aLotteryPrizeCategoryEO.getPrizeWinnerTitle());
		aSlotMachinePrizeSelectionDataOTO.setPrizeCategoryWinnerDescription(aLotteryPrizeCategoryEO.getPrizeWinnerDescription());
		aSlotMachinePrizeSelectionDataOTO.setPrizeList(aPrizeList);

		return aSlotMachinePrizeSelectionDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeDataOTO}
	 *
	 * @param aSlotMachinePrizeDataOTO To to fill
	 * @param aSlotMachineDataOTO slot machine data OTO
	 * @param aSlotMachinePrizeOverviewPanelOTO slot machine prize overview panel
	 * @return filled TO
	 */
	public BCigdSlotMachinePrizeDataOTO fillSlotMachinePrizeDataOTO(
			BCigdSlotMachinePrizeDataOTO aSlotMachinePrizeDataOTO,
			BCiSlotMachineDataOTO aSlotMachineDataOTO,
			BCiSlotMachinePrizeOverviewPanelOTO aSlotMachinePrizeOverviewPanelOTO) {

		aSlotMachinePrizeDataOTO.setSlotMachineData(aSlotMachineDataOTO);
		aSlotMachinePrizeDataOTO.setSlotMachinePrizeOverviewPanel(aSlotMachinePrizeOverviewPanelOTO);

		return aSlotMachinePrizeDataOTO;
	}

}
