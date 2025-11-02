package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.psafs.bl.facade.admin.BCsCarModelTestUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractPeriodOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusITO;

/**
 * <p>
 * Title: {@link BCcCustomerContractModificationCommand}
 * </p>
 * <p>
 * Description: Customer contract modification workflow command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 22. 1. 2014 9:47:22
 */
public abstract class BCcCustomerContractModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	/**
	 * Constructs {@link BCcCustomerContractModificationCommand}
	 */
	public BCcCustomerContractModificationCommand() {
	}

	/**
	 * Allows to modify the ITO in case the default values are not enough
	 *
	 * @param aCustomerContractBonusITO the ITO to perform changes on
	 * @param aCurrentData current data
	 */
	public void modifyCustomerContractBonusITO(
			BCigdCustomerContractBonusITO aCustomerContractBonusITO,
			BCiCustomerContractBonusOTO aCurrentData) {
	}

	/**
	 * Allows to modify the ITO in case the default values are not enough
	 *
	 * @param aChangedCustomerContractITO the ITO to perform changes on
	 * @param aCurrentData current data
	 */
	public void modifyChangedCustomerContractITO(
			BCigdChangedCustomerContractITO aChangedCustomerContractITO,
			BCiCustomerContractDetailOTO aCurrentData) {
	}

	@Override
	public BCcDataId execute(BCcDataId aCustomerContractId) {

		BCiCustomerContractFacade customerContractFacade = BCsCustomerContractWorkflowHelper.getCustomerContractFacade();
		BCiCarModelFacade carModelFacade = BCsCustomerContractWorkflowHelper.getCarModelFacade();

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractFacade.getCustomerContractDetail(aCustomerContractId);

		/* Changed contract data */
		BCiCustomerContractBonusOTO contractBonusOTO = customerContractDetailOTO.getContractBonus();
		List<BCiCustomerContractCarModelBonusOTO> originalCarModelBonusList = contractBonusOTO.getCarModelBonusList();
		List<BCiCustomerContractSpecialBonusOTO> originalCustomerContractSpecialBonusList = contractBonusOTO.getCustomerContractSpecialBonusList();

		List<BCcDataId> customerContractSpecialBonusList = BCsCustomerContractWorkflowHelper.createCustomerContractSpecialBonusList(
				originalCustomerContractSpecialBonusList);

		List<BCiCustomerContractCarModelBonusITO> carModelBonusList = new ArrayList<>();

		boolean customerCarModelsExist = false;
		for (BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO : originalCarModelBonusList) {

			String carModelName = customerContractCarModelBonusOTO.getCarModelName();
			String carModelComment = customerContractCarModelBonusOTO.getCarModelComment();
			BigDecimal discount = customerContractCarModelBonusOTO.getDiscount();
			Integer carCount = customerContractCarModelBonusOTO.getCarCount();
			BigDecimal bonus = customerContractCarModelBonusOTO.getBonus();
			BigDecimal volumeBonus = customerContractCarModelBonusOTO.getVolumeBonus();
			BigDecimal actionBonus = customerContractCarModelBonusOTO.getActionBonus();
			String bonusComment = customerContractCarModelBonusOTO.getBonusComment();
			BigDecimal advertisingSubsidy = customerContractCarModelBonusOTO.getAdvertisingSubsidy();
			Map<String, BigDecimal> advertisingSubsidyMap = customerContractCarModelBonusOTO.getAdvertisingSubsidyMap();
			BCiCarModelITO carModelITO = null;

			if (carModelName.endsWith("for deletion")) {
				customerCarModelsExist = true;

				BCnPermissionLevel carModelRemovalPermissionLevel = customerContractCarModelBonusOTO.getCarModelRemovalPermissionLevel();
				if (BCnPermissionLevel.ENABLED.equals(carModelRemovalPermissionLevel)) {
					continue;
				}
			}

			if (carModelName.endsWith("for modification")) {
				customerCarModelsExist = true;

				BCnPermissionLevel carModelModificationPermissionLevel = customerContractCarModelBonusOTO.getCarModelModificationPermissionLevel();
				if (BCnPermissionLevel.ENABLED.equals(carModelModificationPermissionLevel)) {

					BCiCarModelDetailOTO carModelDetailOTO = customerContractFacade.getCustomerContractCarModelDetail(
							null,
							null,
							customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId());

					final BCigdChangedCarModelITO changedCarModelITO = BCsCarModelTestUtils.fillCarModelITO(
							new BCcgdChangedCarModelITO(),
							"updated " + carModelDetailOTO.getCarModelName(),
							carModelDetailOTO.getCarLine().getId(),
							carModelDetailOTO.getDescription(),
							carModelDetailOTO.isActive(),
							carModelDetailOTO.getYear(),
							Collections.emptyList(),
							carModelFacade);

					changedCarModelITO.setCarModelId(carModelDetailOTO.getCarModelId());
					changedCarModelITO.setChangeTimestamp(carModelDetailOTO.getChangeTimestamp());

					carModelITO = changedCarModelITO;
				}
			}

			BCnPermissionLevel bonusModificationPermissionLevel = customerContractCarModelBonusOTO.getBonusModificationPermissionLevel();
			if (BCnPermissionLevel.ENABLED.equals(bonusModificationPermissionLevel) && discount != null && bonus == null) {
				bonus = BigDecimal.valueOf(1);
			}

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCustomerContractConditionCarModelId(customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId());
			carModelBonusITO.setCustomCarModel(carModelITO);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(carModelComment);
			carModelBonusITO.setCarCount(carCount);
			carModelBonusITO.setDiscount(discount);
			carModelBonusITO.setBonus(bonus);
			carModelBonusITO.setVolumeBonus(volumeBonus);
			carModelBonusITO.setActionBonus(actionBonus);
			carModelBonusITO.setBonusComment(bonusComment);
			carModelBonusITO.setAdvertisingSubsidy(advertisingSubsidy);
			carModelBonusITO.setAdvertisingSubsidyMap(advertisingSubsidyMap);
			carModelBonusITO.setActionCode(customerContractCarModelBonusOTO.getActionCode());

			carModelBonusList.add(carModelBonusITO);
		}

		BCiCustomerContractPeriodOTO customerContractPeriodOTO = contractBonusOTO.getContractPeriod();
		BCnPermissionLevel carModelAddingPermissionLevel = customerContractPeriodOTO.getCarModelAddingPermissionLevel();

		if (BCnPermissionLevel.ENABLED.equals(carModelAddingPermissionLevel) && !customerCarModelsExist) {

			List<BCiKeyValueOTO<BCcDataId, String>> availableCarLineList = carModelFacade.getAvailableCarLineList(null);
			BCcDataId carLineId = availableCarLineList.get(availableCarLineList.size() - 1).getId();

			BCigdCarModelITO carModel1ITO = BCsCarModelTestUtils.fillCarModelITO(
					new BCcgdCarModelITO(),
					"Test car model #1 for deletion",
					carLineId,
					"test",
					true,
					2019,
					Collections.emptyList(),
					carModelFacade);

			Map<String, BigDecimal> advertisingSubsidyMap = Collections.emptyMap();

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCustomerContractConditionCarModelId(null);
			carModelBonusITO.setCustomCarModel(carModel1ITO);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(null);
			carModelBonusITO.setCarCount(1);
			carModelBonusITO.setDiscount(BigDecimal.valueOf(10));
			carModelBonusITO.setBonus(BigDecimal.valueOf(5));
			carModelBonusITO.setVolumeBonus(null);
			carModelBonusITO.setActionBonus(null);
			carModelBonusITO.setBonusComment(null);
			carModelBonusITO.setAdvertisingSubsidy(null);
			carModelBonusITO.setAdvertisingSubsidyMap(advertisingSubsidyMap);
			carModelBonusITO.setActionCode(null);

			carModelBonusList.add(carModelBonusITO);

			carLineId = availableCarLineList.get(availableCarLineList.size() - 2).getId();

			BCigdCarModelITO carModel2ITO = BCsCarModelTestUtils.fillCarModelITO(
					new BCcgdCarModelITO(),
					"Test car model #2 for modification",
					carLineId,
					"test",
					true,
					2019,
					Collections.emptyList(),
					carModelFacade);

			carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCustomerContractConditionCarModelId(null);
			carModelBonusITO.setCustomCarModel(carModel2ITO);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(null);
			carModelBonusITO.setCarCount(1);
			carModelBonusITO.setDiscount(BigDecimal.valueOf(11));
			carModelBonusITO.setBonus(BigDecimal.valueOf(6));
			carModelBonusITO.setVolumeBonus(null);
			carModelBonusITO.setActionBonus(null);
			carModelBonusITO.setBonusComment(null);
			carModelBonusITO.setAdvertisingSubsidy(null);
			carModelBonusITO.setAdvertisingSubsidyMap(advertisingSubsidyMap);
			carModelBonusITO.setActionCode(null);

			carModelBonusList.add(carModelBonusITO);
		}

		BCigdCustomerContractBonusITO customerContractBonusITO = new BCcgdCustomerContractBonusITO();
		customerContractBonusITO.setCustomerContractPeriodId(customerContractPeriodOTO.getId());
		customerContractBonusITO.setCustomerContractConditionId(contractBonusOTO.getCustomerContractConditionId());
		customerContractBonusITO.setCarModelBonusList(carModelBonusList);
		customerContractBonusITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);
		customerContractBonusITO.setNewContractPeriodStartDate(null);
		modifyCustomerContractBonusITO(customerContractBonusITO, contractBonusOTO);

		List<BCiCustomerContractBonusITO> contractBonusList = Collections.singletonList(customerContractBonusITO);

		BCnCustomerContractAdvertisingSubsidyType advertisingSubsidyType = customerContractDetailOTO.getAdvertisingSubsidyType();
		List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList = Collections.emptyList();
		if (!customerContractDetailOTO.isAdvertisingSubsidy()) {
			advertisingSubsidyList = null;
			advertisingSubsidyType = null;
		}

		final BCigdChangedCustomerContractITO changedCustomerContractITO = new BCcgdChangedCustomerContractITO();
		changedCustomerContractITO.setCustomerContractId(aCustomerContractId);
		changedCustomerContractITO.setValidSince(customerContractDetailOTO.getValidSince());
		changedCustomerContractITO.setValidUntil(customerContractDetailOTO.getValidUntil());
		changedCustomerContractITO.setContractTypeId(customerContractDetailOTO.getContractType().getId());
		changedCustomerContractITO.setContractState(customerContractDetailOTO.getContractState());
		changedCustomerContractITO.setContractExtensionType(customerContractDetailOTO.getContractExtensionType());
		changedCustomerContractITO.setResponsibleUserRole(customerContractDetailOTO.getResponsibleUserRole());
		changedCustomerContractITO.setComment(customerContractDetailOTO.getComment());
		changedCustomerContractITO.setInternalComment(customerContractDetailOTO.getInternalComment());
		changedCustomerContractITO.setCertificateSubsidiaries(false);
		changedCustomerContractITO.setCertificateEmployee(false);
		changedCustomerContractITO.setAppendixA(false);
		changedCustomerContractITO.setMaximalEmployeeCertificateCount(customerContractDetailOTO.getMaximalEmployeeCertificateCount());
		changedCustomerContractITO.setAdvertisingSubsidy(customerContractDetailOTO.isAdvertisingSubsidy());
		changedCustomerContractITO.setAdvertisingSubsidyType(advertisingSubsidyType);
		changedCustomerContractITO.setDealerNumberForCustomer(customerContractDetailOTO.getDealerNumberForCustomer());
		changedCustomerContractITO.setAdvertisingSubsidyAssignmentType(customerContractDetailOTO.getAdvertisingSubsidyAssignmentType());
		changedCustomerContractITO.setGlobalAdvertisingSubsidy(customerContractDetailOTO.getGlobalAdvertisingSubsidy());
		changedCustomerContractITO.setAdvertisingSubsidyList(advertisingSubsidyList);
		changedCustomerContractITO.setContractBonusList(contractBonusList);
		changedCustomerContractITO.setNewBusinessCustomerNumber(null);
		changedCustomerContractITO.setChangeTimestamp(customerContractDetailOTO.getChangeTimestamp());

		modifyChangedCustomerContractITO(changedCustomerContractITO, customerContractDetailOTO);

		customerContractFacade.modifyCustomerContract(changedCustomerContractITO);
		return aCustomerContractId;
	}

}
