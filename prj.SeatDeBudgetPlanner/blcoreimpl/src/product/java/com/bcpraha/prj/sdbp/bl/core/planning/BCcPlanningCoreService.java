package com.bcpraha.prj.sdbp.bl.core.planning;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryAliasEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;

/**
 * <p>
 * Title: {@link BCcPlanningCoreService}
 * </p>
 * <p>
 * Description: Planning core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.10.2023 12:22
 */
@Service
public class BCcPlanningCoreService extends BCcCommonCoreService implements BCiPlanningCoreService {

	@Override
	public void generateValueLevelsForCustomerCategories(List<BCcDataId> aCustomerCategoryIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(null, aCustomerCategoryIdList, true, false);
		List<BCcDataId> carModelIdList = carDAO.getCarModelIdList();

		carModelIdList.add(null);

		generateValueLevels(
				carModelIdList,
				aCustomerCategoryIdList,
				valueLevelList);
	}

	@Override
	public void generateValueLevelsForCarModels(List<BCcDataId> aCarModelIdList) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(aCarModelIdList, null, false, true);
		List<BCcDataId> customerCategoryIdList = customerDAO.getCustomerCategoryIdList();
		customerCategoryIdList.add(null);

		generateValueLevels(
				aCarModelIdList,
				customerCategoryIdList,
				valueLevelList);
	}

	private void generateValueContexts(BCcValueLevelEO aValueLevelEO) {

		BCcCustomerCategoryEO customerCategoryEO = aValueLevelEO.getCustomerCategory();
		BCcCarModelEO carModelEO = aValueLevelEO.getCarModel();

		Collection<BCcValueContextEO> valueContextEOList = aValueLevelEO.getValueContextCollection();

		Set<BCnValueContextType> existingValueContextTypes = valueContextEOList.stream()
				.map(BCcValueContextEO::getValueContextType)
				.collect(Collectors.toSet());

		BCcCustomerCategoryAliasEO customerCategoryAliasEO;
		if (customerCategoryEO != null) {
			customerCategoryAliasEO = customerCategoryEO.getCustomerCategoryAlias();
		}
		else {
			customerCategoryAliasEO = null;
		}

		Collection<BCnValueContextType> contextTypesToGenerate = new ArrayList<>();
		if (carModelEO != null && customerCategoryAliasEO != null) {
			if (!existingValueContextTypes.contains(BCnValueContextType.PLANNED_DATA)) {
				contextTypesToGenerate.add(BCnValueContextType.PLANNED_DATA);
			}
			if (!existingValueContextTypes.contains(BCnValueContextType.TOTAL_YEAR_PLANNED_DATA)) {
				contextTypesToGenerate.add(BCnValueContextType.TOTAL_YEAR_PLANNED_DATA);
			}
		}

		if (carModelEO != null && customerCategoryEO == null) {
			if (!existingValueContextTypes.contains(BCnValueContextType.DEFAULT_DATA)) {
				contextTypesToGenerate.add(BCnValueContextType.DEFAULT_DATA);
			}
			if (!existingValueContextTypes.contains(BCnValueContextType.TOTAL_YEAR_DEFAULT_DATA)) {
				contextTypesToGenerate.add(BCnValueContextType.TOTAL_YEAR_DEFAULT_DATA);
			}
		}

		if (customerCategoryEO != null) {
			if (!existingValueContextTypes.contains(BCnValueContextType.SALES_SUPPORT_SEAT_PLANNED_DATA)) {
				contextTypesToGenerate.add(BCnValueContextType.SALES_SUPPORT_SEAT_PLANNED_DATA);
			}
			if (!existingValueContextTypes.contains(BCnValueContextType.SALES_SUPPORT_SEAT_BANK_PLANNED_DATA)) {
				contextTypesToGenerate.add(BCnValueContextType.SALES_SUPPORT_SEAT_BANK_PLANNED_DATA);
			}
		}

		generateValueContext(aValueLevelEO, contextTypesToGenerate);

	}

	private void generateValueLevels(
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList,
			List<BCcValueLevelEO> aExistingValueLevelList) {

		Map<BCcDataId, Set<BCcDataId>> customerCategoryIdCarModelMap = new HashMap<>();

		for (BCcValueLevelEO valueLevel : aExistingValueLevelList) {
			BCcDataId customerCategoryId =
					valueLevel.getCustomerCategory() == null ? null : valueLevel.getCustomerCategory().getCustomerCategoryId();
			BCcDataId carModelId = valueLevel.getCarModel() == null ? null : valueLevel.getCarModel().getCarModelId();

			if (customerCategoryIdCarModelMap.containsKey(customerCategoryId)) {
				customerCategoryIdCarModelMap.get(customerCategoryId).add(carModelId);
			}
			else {
				Set<BCcDataId> newSet = new HashSet<>();
				newSet.add(carModelId);
				customerCategoryIdCarModelMap.put(customerCategoryId, newSet);
			}
		}

		for (BCcDataId customerCategoryId : aCustomerCategoryIdList) {
			Set<BCcDataId> carModelSet = customerCategoryIdCarModelMap.get(customerCategoryId);
			for (BCcDataId carModelId : aCarModelIdList) {
				if (carModelSet == null || !carModelSet.contains(carModelId)) {
					BCcValueLevelEO valueLevelEO = generateValueLevel(customerCategoryId, carModelId);
					generateValueContexts(valueLevelEO);
					aExistingValueLevelList.add(valueLevelEO);
				}
			}
		}
	}

	private BCcValueLevelEO generateValueLevel(BCcDataId aCustomerCategoryId, BCcDataId aCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCarModelEO carModelEO = aCarModelId == null ? null : carDAO.getCarModel(aCarModelId, LockMode.NONE);
		BCcCustomerCategoryEO customerCategoryEO =
				aCustomerCategoryId == null ? null : customerDAO.getCustomerCategory(aCustomerCategoryId, LockMode.NONE);

		BCcValueLevelEO valueLevelEO = new BCcValueLevelEO();
		valueLevelEO.setCarModel(carModelEO);
		valueLevelEO.setCustomerCategory(customerCategoryEO);

		return planningDAO.insertValueLevel(valueLevelEO);
	}

	private void generateValueContext(BCcValueLevelEO aValueLevelEO, Collection<BCnValueContextType> aContextTypes) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		for (BCnValueContextType contextType : aContextTypes) {
			BCcValueContextEO valueContextEO = new BCcValueContextEO();
			valueContextEO.setValueLevel(aValueLevelEO);
			valueContextEO.setValueContextType(contextType);
			planningDAO.insertValueContext(valueContextEO);
		}

	}
}
