package com.bcpraha.prj.sdsc.pl.controller.slotmachine;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.BCiSlotMachineFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;

/**
 * <p> Title: {@link BCcSlotMachineJsonController} </p> <p> Description: Slot machine controller </p> <p> Copyright: Copyright (c) 2017
 * Baader Computer </p> <p> Company: Baader Computer </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 2. 8. 2017 12:27:46
 */
@Controller
@RequestMapping(value = "/slotMachine")
public class BCcSlotMachineJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSlotMachineFacade slotMachineFacade;

	/**
	 * Reads the slot machine url
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachineUrl" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineUrl(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		String applicationUrl = slotMachineFacade.getSlotMachineUrl(aCompetitionId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "url", applicationUrl);
	}

	/**
	 * Reads the slot machine view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 * @param aSalesmanId salesman id
	 */
	@RequestMapping(value = "/readSlotMachineView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinetView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanId", required = false) BCcDataId aSalesmanId) {

		BCiSlotMachineViewOTO slotMachineViewOTO = slotMachineFacade.getSlotMachineView(aCompetitionId, aSalesmanId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineViewOTO);
	}

	/**
	 * Reads the slot machine view
	 *
	 * @param aModelMap model map
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aUseExtraCoins free game result
	 */
	@RequestMapping(value = "/readSlotMachineGameResult" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineGameResult(
			ModelMap aModelMap,
			@RequestParam(value = "lotterySaleEvaluationGroupId") BCcDataId aLotterySaleEvaluationGroupId,
			@RequestParam(value = "lotteryPeriodId") BCcDataId aLotteryPeriodId,
			@RequestParam(value = "useExtraCoins", required = false) Boolean aUseExtraCoins) {

		BCiSlotMachineGameResultOTO slotMachineGameResultOTO = slotMachineFacade.playSlotMachine(
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId,
				aUseExtraCoins);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineGameResultOTO);
	}

	/**
	 * Reads the slot machine view
	 *
	 * @param aModelMap model map
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 */
	@RequestMapping(value = "/readSlotMachinePrizeData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeData(
			ModelMap aModelMap,
			@RequestParam(value = "lotterySaleEvaluationGroupId") BCcDataId aLotterySaleEvaluationGroupId,
			@RequestParam(value = "lotteryPeriodId") BCcDataId aLotteryPeriodId) {

		BCiSlotMachinePrizeDataOTO slotMachinePrizeDataOTO = slotMachineFacade.getSlotMachinePrizeData(
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeDataOTO);
	}

	/**
	 * Reads the slot machine prize selection data
	 *
	 * @param aModelMap model map
	 * @param aLotteryDrawId lottery draw id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeSelectionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeSelectionData(
			ModelMap aModelMap,
			@RequestParam(value = "lotteryDrawId") BCcDataId aLotteryDrawId) {

		BCiSlotMachinePrizeSelectionDataOTO slotMachinePrizeSelectionDataOTO = slotMachineFacade.getPrizeSelectionData(aLotteryDrawId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeSelectionDataOTO);
	}

	/**
	 * Reads the slot machine prize parameter data
	 *
	 * @param aModelMap model map
	 * @param aLotteryDrawId draw id
	 * @param aLotteryPrizeId lottery prize id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeParameterData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeParameterData(
			ModelMap aModelMap,
			@RequestParam(value = "lotteryDrawId") BCcDataId aLotteryDrawId,
			@RequestParam(value = "lotteryPrizeId") BCcDataId aLotteryPrizeId) {

		BCiSlotMachinePrizeParameterDataOTO slotMachinePrizeParameterDataOTO = slotMachineFacade.getPrizeParameterData(
				aLotteryDrawId,
				aLotteryPrizeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeParameterDataOTO);
	}

	/**
	 * Selects slot machine prize
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePrizeSelectionITO slot machine prize selection data
	 * @param aBindingResult binding result
	 */
	@RequestMapping(value = "/selectSlotMachinePrize" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void selectSlotMachinePrize(
			ModelMap aModelMap,
			@Valid BCcgdSlotMachinePrizeSelectionITO aSlotMachinePrizeSelectionITO,
			BindingResult aBindingResult) {

		slotMachineFacade.selectSlotMachinePrize(
				aSlotMachinePrizeSelectionITO);
	}
}
