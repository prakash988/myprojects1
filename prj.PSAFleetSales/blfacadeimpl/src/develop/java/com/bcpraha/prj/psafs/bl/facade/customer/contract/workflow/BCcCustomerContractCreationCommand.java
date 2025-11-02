package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdNewCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractPeriodOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdNewCustomerContractITO;

/**
 * <p>
 * Title: {@link BCcCustomerContractCreationCommand}
 * </p>
 * <p>
 * Description: Customer contract creation workflow command implementation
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
 * @date 22. 1. 2014 9:13:29
 */
public abstract class BCcCustomerContractCreationCommand extends BCcWorkflowStepCommand<Void, BCcDataId> {

	/**
	 * Constructs {@link BCcCustomerContractCreationCommand}
	 */
	public BCcCustomerContractCreationCommand() {
	}

	/**
	 * @return customer id to cope with
	 */
	public abstract BCcDataId provideCustomerId();

	/**
	 * @param aAvailableContractTypeList a list to select from
	 * @return selected contract type id
	 */
	public abstract BCcDataId selectContractTypeId(List<BCiCustomerContractTypeOTO> aAvailableContractTypeList);

	/**
	 * @param aAvailableCustomerContractStateList a list of available customer contract states
	 * @return selected customer contract state
	 */
	public abstract BCiCustomerContractStateOTO selectCustomerContractState(
			List<BCiCustomerContractStateOTO> aAvailableCustomerContractStateList);

	/**
	 * @param aAvailableResponsibleUserRoleList a list of available responsible user roles
	 * @return selected user role
	 */
	public abstract BCnUserRole selectResponsibleUserRole(List<BCnUserRole> aAvailableResponsibleUserRoleList);

	/**
	 * Allows to modify the ITO in case the default values are not enough
	 *
	 * @param aNewCustomerContractBonusITO the ITO to perform changes on
	 */
	public abstract void modifyNewCustomerContractBonusITO(BCigdCustomerContractBonusITO aNewCustomerContractBonusITO);

	/**
	 * Allows to modify the ITO in case the default values are not enough
	 *
	 * @param aNewCustomerContractITO the ITO to perform changes on
	 */
	public abstract void modifyNewCustomerContractITO(BCigdNewCustomerContractITO aNewCustomerContractITO);

	@Override
	public BCcDataId execute(Void aParam) {

		BCcDataId customerId = provideCustomerId();
		BCiCustomerContractFacade customerContractFacade = BCsCustomerContractWorkflowHelper.getCustomerContractFacade();
		BCiCustomerContractDetailOTO customerContractDetailForNewCustomerContractOTO = customerContractFacade.getCustomerContractDetailForNewCustomerContract(
				customerId);

		List<BCiCustomerContractTypeOTO> availableContractTypeList = customerContractFacade.getAvailableCustomerContractTypeList(
				null,
				customerId,
				null);

		Date validSince = new Date(System.currentTimeMillis() - 10000);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.setTime(validSince);
		calendar.set(Calendar.MONTH, Calendar.DECEMBER);

		Date validUntil = BCsDateTimeUtils.getEndOfMonth(calendar);

		BCcDataId contractTypeId = selectContractTypeId(availableContractTypeList);
		final boolean advertisingSubsidySupported = false;

		List<BCiCustomerContractStateOTO> availableCustomerContractStateList = customerContractFacade.getAvailableCustomerContractStateList(
				null,
				null,
				null,
				customerId,
				null,
				validUntil,
				validUntil,
				contractTypeId,
				advertisingSubsidySupported);

		BCiCustomerContractStateOTO customerContractStateOTO = selectCustomerContractState(availableCustomerContractStateList);

		List<BCnUserRole> availableResponsibleUserRoleList = customerContractStateOTO.getAvailableResponsibleUserRoleList();

		BCnUserRole responsibleUserRole = selectResponsibleUserRole(availableResponsibleUserRoleList);

		BCiCustomerContractBonusOTO contractBonusOTO = customerContractDetailForNewCustomerContractOTO.getContractBonus();
		List<BCiCustomerContractCarModelBonusOTO> originalCarModelBonusList = contractBonusOTO.getCarModelBonusList();
		List<BCiCustomerContractSpecialBonusOTO> originalCustomerContractSpecialBonusList = contractBonusOTO.getCustomerContractSpecialBonusList();

		/* New contract data */
		List<BCiCustomerContractCarModelBonusITO> carModelBonusList = BCsCustomerContractWorkflowHelper.createCarModelBonusList(
				originalCarModelBonusList,
				customerContractFacade,
				contractTypeId,
				validSince);

		List<BCcDataId> customerContractSpecialBonusList = BCsCustomerContractWorkflowHelper.createCustomerContractSpecialBonusList(
				originalCustomerContractSpecialBonusList);

		BCigdCustomerContractAdvertisingSubsidyDataITO customerContractAdvertisingSubsidyDataITO = new BCcgdCustomerContractAdvertisingSubsidyDataITO();
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidy(advertisingSubsidySupported);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyAssignmentType(null);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyType(null);
		customerContractAdvertisingSubsidyDataITO.setDealerNumberForCustomer(null);
		customerContractAdvertisingSubsidyDataITO.setGlobalAdvertisingSubsidy(null);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyList(null);

		BCiCustomerContractValidationResultOTO contractAttributes = customerContractFacade.validateCustomerContractAttributes(
				null,
				customerId,
				null,
				validSince,
				validUntil,
				contractTypeId,
				null,
				customerContractStateOTO.getContractState(),
				customerContractAdvertisingSubsidyDataITO);

		BCiCustomerContractBonusOTO customerContractBonusOTO = contractAttributes.getCustomerContractBonus();
		if (customerContractBonusOTO == null) {
			throw new IllegalStateException(contractAttributes.getMessage());
		}

		List<BCiCustomerContractCarModelBonusOTO> updatedCarModelBonusList = customerContractBonusOTO.getCarModelBonusList();
		if (!updatedCarModelBonusList.isEmpty()) {
			BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = updatedCarModelBonusList.get(
					0);
			BCcDataId customerContractConditionCarModelId = customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId();

			BigDecimal discount = new BigDecimal(10.0);
			BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateCustomerContractBonus(
					customerContractConditionCarModelId,
					discount);
			BigDecimal bonus = customerContractConditionBonusOTO.getBonus();

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCarCount(5);
			carModelBonusITO.setBonus(bonus);
			carModelBonusITO.setVolumeBonus(null);
			carModelBonusITO.setActionBonus(null);
			carModelBonusITO.setAdvertisingSubsidy(null);
			carModelBonusITO.setAdvertisingSubsidyMap(null);
			carModelBonusITO.setBonusComment(null);
			carModelBonusITO.setCustomCarModel(null);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(null);
			carModelBonusITO.setCustomerContractConditionCarModelId(customerContractConditionCarModelId);
			carModelBonusITO.setDiscount(discount);
			carModelBonusITO.setActionCode(customerContractCarModelBonusOTO.getActionCode());

			carModelBonusList.add(carModelBonusITO);
		}

		BCiCustomerContractPeriodOTO customerContractPeriodOTO = customerContractBonusOTO.getContractPeriod();
		BCnPermissionLevel carModelAssigningPermissionLevel = customerContractPeriodOTO.getCarModelAssigningPermissionLevel();
		if (BCnPermissionLevel.ENABLED.equals(carModelAssigningPermissionLevel)) {

			BCcDataId customerContractConditionId = customerContractBonusOTO.getCustomerContractConditionId();
			BCcDataId customerContractPeriodId = customerContractPeriodOTO.getId();

			List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelList = customerContractFacade.getAvailableCarModelList(
					customerContractConditionId,
					customerContractPeriodId,
					null,
					null,
					null,
					null);

			BCiKeyValueOTO<BCcDataId, String> carModelOTO = availableCarModelList.get(0);

			BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = customerContractFacade.getCustomerContractCarModelBonusForAssignedCarModel(
					null,
					customerContractPeriodId,
					customerContractConditionId,
					carModelOTO.getId(),
					customerContractAdvertisingSubsidyDataITO);

			BCcDataId customerContractConditionCarModelId = customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId();

			BigDecimal discount = new BigDecimal(15.0);
			BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateCustomerContractBonus(
					customerContractConditionCarModelId,
					discount);
			BigDecimal bonus = customerContractConditionBonusOTO.getBonus();

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCarCount(5);
			carModelBonusITO.setBonus(bonus);
			carModelBonusITO.setVolumeBonus(null);
			carModelBonusITO.setActionBonus(null);
			carModelBonusITO.setAdvertisingSubsidy(null);
			carModelBonusITO.setAdvertisingSubsidyMap(null);
			carModelBonusITO.setBonusComment(null);
			carModelBonusITO.setCustomCarModel(null);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(null);
			carModelBonusITO.setCustomerContractConditionCarModelId(customerContractConditionCarModelId);
			carModelBonusITO.setDiscount(discount);
			carModelBonusITO.setActionCode(customerContractCarModelBonusOTO.getActionCode());

			carModelBonusList.add(carModelBonusITO);
		}

		BCigdCustomerContractBonusITO customerContractBonusITO = new BCcgdCustomerContractBonusITO();
		customerContractBonusITO.setCustomerContractPeriodId(null);
		customerContractBonusITO.setCustomerContractConditionId(null);
		customerContractBonusITO.setCarModelBonusList(carModelBonusList);
		customerContractBonusITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);
		customerContractBonusITO.setNewContractPeriodStartDate(null);
		modifyNewCustomerContractBonusITO(customerContractBonusITO);

		List<BCiCustomerContractBonusITO> contractBonusList = Arrays.asList(new BCiCustomerContractBonusITO[] {
				customerContractBonusITO
		});

		final BCigdNewCustomerContractITO newCustomerContractITO = new BCcgdNewCustomerContractITO();
		newCustomerContractITO.setCustomerId(customerId);
		newCustomerContractITO.setValidSince(validSince);
		newCustomerContractITO.setValidUntil(validUntil);
		newCustomerContractITO.setContractTypeId(contractTypeId);
		newCustomerContractITO.setContractState(customerContractStateOTO.getContractState());
		newCustomerContractITO.setContractExtensionType(null);
		newCustomerContractITO.setResponsibleUserRole(responsibleUserRole);
		newCustomerContractITO.setComment(null);
		newCustomerContractITO.setInternalComment(null);
		newCustomerContractITO.setCertificateSubsidiaries(false);
		newCustomerContractITO.setCertificateEmployee(false);
		newCustomerContractITO.setAppendixA(false);
		newCustomerContractITO.setMaximalEmployeeCertificateCount(null);
		newCustomerContractITO.setAdvertisingSubsidy(advertisingSubsidySupported);
		newCustomerContractITO.setAdvertisingSubsidyType(null);
		newCustomerContractITO.setDealerNumberForCustomer(null);
		newCustomerContractITO.setAdvertisingSubsidyAssignmentType(null);
		newCustomerContractITO.setGlobalAdvertisingSubsidy(null);
		newCustomerContractITO.setAdvertisingSubsidyList(null);
		newCustomerContractITO.setContractBonusList(contractBonusList);
		newCustomerContractITO.setNewBusinessCustomerNumber(null);

		BCcDataId customerContractId = customerContractFacade.createCustomerContract(newCustomerContractITO);
		return customerContractId;
	}
}
