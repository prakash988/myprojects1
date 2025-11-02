package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCsCustomerContractWorkflowHelper}
 * </p>
 * <p>
 * Description: Customer contract workflow helper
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
 * @date 22. 1. 2014 9:51:15
 */
@Component
public final class BCsCustomerContractWorkflowHelper {

	private static BCiCustomerContractFacade customerContractFacade;
	private static BCiCustomerFacade customerFacade;
	private static BCiCarModelFacade carModelFacade;
	private static BCiSessionFacade sessionFacade;
	private static BCiDaoManager daoManager;

	private BCsCustomerContractWorkflowHelper() {
	}

	/**
	 * @param aSessionFacade ...
	 */
	@Autowired
	public void setSessionFacade(BCiSessionFacade aSessionFacade) {
		sessionFacade = aSessionFacade;
	}

	/**
	 * @param aCustomerContractFacade ...
	 */
	@Autowired
	public void setCustomerContractFacade(BCiCustomerContractFacade aCustomerContractFacade) {
		customerContractFacade = aCustomerContractFacade;
	}

	/**
	 * @param aCustomerFacade ...
	 */
	@Autowired
	public void setCustomerFacade(BCiCustomerFacade aCustomerFacade) {
		customerFacade = aCustomerFacade;
	}

	/**
	 * @param aCarModelFacade ...
	 */
	@Autowired
	public void setCarModelFacade(BCiCarModelFacade aCarModelFacade) {
		carModelFacade = aCarModelFacade;
	}

	/**
	 * @param aDaoManager ...
	 */
	@Autowired
	public void setDaoManager(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}

	/**
	 * @return ...
	 */
	public static BCiCustomerContractFacade getCustomerContractFacade() {
		return customerContractFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiSessionFacade getSessionFacade() {
		return sessionFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiCustomerFacade getCustomerFacade() {
		return customerFacade;
	}

	/**
	 * @return the carModelFacade
	 */
	public static BCiCarModelFacade getCarModelFacade() {
		return carModelFacade;
	}

	/**
	 * @return ...
	 */
	public static BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @param aOriginalCarModelBonusList ...
	 * @param aCustomerContractFacade ...
	 * @param aContractTypeId ...
	 * @param aValidSince ...
	 * @return ...
	 */
	public static List<BCiCustomerContractCarModelBonusITO> createCarModelBonusList(
			List<BCiCustomerContractCarModelBonusOTO> aOriginalCarModelBonusList,
			BCiCustomerContractFacade aCustomerContractFacade,
			BCcDataId aContractTypeId,
			Date aValidSince) {

		List<BCiCustomerContractCarModelBonusITO> carModelBonusList = new ArrayList<>();
		int i = 1;
		for (BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO : aOriginalCarModelBonusList) {

			String carModelComment = customerContractCarModelBonusOTO.getCarModelComment();
			Integer carCount = customerContractCarModelBonusOTO.getCarCount();
			BigDecimal discount = customerContractCarModelBonusOTO.getDiscount();
			BigDecimal bonus = customerContractCarModelBonusOTO.getBonus();
			BigDecimal volumeBonus = customerContractCarModelBonusOTO.getVolumeBonus();
			BigDecimal actionBonus = customerContractCarModelBonusOTO.getActionBonus();
			String bonusComment = customerContractCarModelBonusOTO.getBonusComment();
			BigDecimal advertisingSubsidy = customerContractCarModelBonusOTO.getAdvertisingSubsidy();
			Map<String, BigDecimal> advertisingSubsidyMap = customerContractCarModelBonusOTO.getAdvertisingSubsidyMap();

			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getCarModelCommentModificationPermissionLevel())) {
				carModelComment = "car model comment (" + i + ")";
			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getCarCountModificationPermissionLevel())) {
				carCount = i + 5;
			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getDiscountModificationPermissionLevel())) {
				discount = BigDecimal.valueOf(i + 4);

				BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = aCustomerContractFacade.calculateCustomerContractBonus(
						customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId(),
						discount);

				if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getBonusModificationPermissionLevel())) {
					bonus = BigDecimal.valueOf(i + 4);
				}
				else {
					bonus = customerContractConditionBonusOTO.getBonus();
				}

				if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getActionBonusModificationPermissionLevel())) {
					actionBonus = BigDecimal.valueOf(i + 4);
				}
				else {
					actionBonus = customerContractConditionBonusOTO.getActionBonus();
				}

			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getBonusCommentModificationPermissionLevel())) {
				bonusComment = "bonus comment (" + i + ")";
			}

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCustomerContractConditionCarModelId(customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId());
			carModelBonusITO.setCustomCarModel(null);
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
			i++;
		}

		return carModelBonusList;
	}

	/**
	 * Creates customer contract special bonus list
	 *
	 * @param aCustomerContractSpecialBonusList The list of original customer contract special bonuses
	 * @return the customer contract special bonus list
	 */
	public static List<BCcDataId> createCustomerContractSpecialBonusList(List<BCiCustomerContractSpecialBonusOTO> aCustomerContractSpecialBonusList) {

		if (aCustomerContractSpecialBonusList.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCcDataId> customerContractSpecialBonusList = new ArrayList<>();
		for (BCiCustomerContractSpecialBonusOTO customerContractSpecialBonusOTO : aCustomerContractSpecialBonusList) {
			if (customerContractSpecialBonusOTO.isUsed()) {
				customerContractSpecialBonusList.add(customerContractSpecialBonusOTO.getId());
			}
		}

		return customerContractSpecialBonusList;
	}
}
