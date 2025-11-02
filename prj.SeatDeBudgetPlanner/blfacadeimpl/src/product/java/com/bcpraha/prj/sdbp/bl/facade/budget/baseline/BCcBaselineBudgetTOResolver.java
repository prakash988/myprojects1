package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.parser.BCiBaselineBudgetPlanParser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCustomerCategoryItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetTOResolver}
 * </p>
 * <p>
 * Description: Baseline Budget TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.03.2021 15:30
 */
@Service
public class BCcBaselineBudgetTOResolver extends BCcCommonTOResolver implements BCiBaselineBudgetTOResolver {

	@Autowired
	private BCcBaselineBudgetTOHelper baselineBudgetTOHelper;

	@Autowired
	private BCiBaselineBudgetPlanParser baselineBudgetPlanParser;

	@Override
	public BCiBaselineBudgetPlanDataOTO resolveBaselineBudgetPlanData(
			BCcPlanningYearEO aPlanningYearEO,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			BCcBaselineBudgetEO aBaselineBudgetEO) {

		List<BCiBaselineBudgetCustomerCategoryItemOTO> customerCategoryItemList = resolveCustomerCategoryItemList(
				aPlanningYearEO,
				aCustomerCategoryStructureEO,
				aCarModelSetEO,
				aCarBrand,
				aBaselineBudgetEO,
				false);

		BCiBaselineBudgetPlanDataOTO planDataOTO = baselineBudgetTOHelper.fillBaselineBudgetPlanDataOTO(
				new BCcgdBaselineBudgetPlanDataOTO(),
				customerCategoryItemList);

		return planDataOTO;
	}

	@Override
	public BCiBaselineBudgetPlanTemplateReportDataOTO resolveBaselineBudgetPlanTemplateReportData(BCcDataId aBaselineBudgetId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBaselineBudgetEO baselineBudgetEO = budgetDAO.getBaselineBudget(aBaselineBudgetId, LockMode.NONE);

		List<BCiBaselineBudgetCustomerCategoryItemOTO> customerCategoryItemList = resolveCustomerCategoryItemList(
				baselineBudgetEO.getPlanningYear(),
				baselineBudgetEO.getCustomerCategoryStructure(),
				baselineBudgetEO.getCarModelSet(),
				baselineBudgetEO.getCarBrand(),
				baselineBudgetEO,
				true);

		BCiBaselineBudgetPlanTemplateReportDataOTO dataOTO = baselineBudgetTOHelper.fillBaselineBudgetPlanTemplateReportDataOTO(
				new BCcgdBaselineBudgetPlanTemplateReportDataOTO(),
				baselineBudgetEO,
				customerCategoryItemList);

		return dataOTO;
	}

	private List<BCiBaselineBudgetCustomerCategoryItemOTO> resolveCustomerCategoryItemList(
			BCcPlanningYearEO aPlanningYearEO,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand, BCcBaselineBudgetEO aBaselineBudgetEO,
			boolean aDefaultCustomerCategoryFirst) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcBaselineBudgetCustomerCategoryContextEO> customerCategoryContextList = budgetDAO.getBaselineBudgetCustomerCategoryContextList(
				aPlanningYearEO.getPlanningYearId(),
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId());

		Set<BCcDataId> customerCategoryIdSet = customerCategoryContextList.stream()
				.map(BCcBaselineBudgetCustomerCategoryContextEO::getCustomerCategory)
				.map(BCcCustomerCategoryEO::getCustomerCategoryId)
				.collect(Collectors.toSet());

		Map<BCcDataId, Pair<String, String>> customerCategoryNameCodeMap = resolveCustomerCategoryNameCodeMap(
				customerCategoryIdSet,
				aCustomerCategoryStructureEO);

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(aCarBrand, List.of(aCarModelSetEO.getCarModelSetId()), true);
		carModelList = BCsCommonDaoUtils.sortCarModelList(aCarModelSetEO.getCarModelSetId(), carModelList);

		Map<BCcCustomerCategoryEO, Map<BCcCarModelEO, BCcBaselineBudgetItemEO>> baselineBudgetItemMap;
		if (aBaselineBudgetEO != null) {
			baselineBudgetItemMap = aBaselineBudgetEO.getBaselineBudgetItemCollection().stream()
					.collect(Collectors.groupingBy(
							e -> e.getValueLevel().getCustomerCategory(),
							Collectors.toMap(e -> e.getValueLevel().getCarModel(), e -> e)));
		}
		else {
			baselineBudgetItemMap = Collections.emptyMap();
		}

		if (aDefaultCustomerCategoryFirst) {
			customerCategoryContextList.sort(Comparator.comparing(BCcBaselineBudgetCustomerCategoryContextEO::isDefault).reversed()
					.thenComparing(BCcBaselineBudgetCustomerCategoryContextEO::getSortOrder));
		}

		List<BCiBaselineBudgetCustomerCategoryItemOTO> customerCategoryItemList = new ArrayList<>(customerCategoryContextList.size());
		for (BCcBaselineBudgetCustomerCategoryContextEO contextEO : customerCategoryContextList) {

			BCcCustomerCategoryEO customerCategoryEO = contextEO.getCustomerCategory();
			Pair<String, String> customerCategoryNameCodePair = customerCategoryNameCodeMap.getOrDefault(
					customerCategoryEO.getCustomerCategoryId(),
					Pair.of(customerCategoryEO.getCustomerCategoryName(), customerCategoryEO.getCustomerCategoryCode()));

			Map<BCcCarModelEO, BCcBaselineBudgetItemEO> carModelMap = baselineBudgetItemMap.getOrDefault(
					customerCategoryEO,
					Collections.emptyMap());

			List<BCiBaselineBudgetCarModelItemOTO> carModelItemList = new ArrayList<>(carModelList.size());
			for (BCcCarModelEO carModelEO : carModelList) {
				BCcBaselineBudgetItemEO baselineBudgetItemEO = carModelMap.get(carModelEO);

				BCiBaselineBudgetCarModelItemOTO carModelItemOTO = baselineBudgetTOHelper.fillBaselineBudgetCarModelItemOTO(
						new BCcgdBaselineBudgetCarModelItemOTO(),
						carModelEO,
						baselineBudgetItemEO);
				carModelItemList.add(carModelItemOTO);
			}

			BCiBaselineBudgetCustomerCategoryItemOTO customerCategoryItemOTO = baselineBudgetTOHelper.fillBaselineBudgetCustomerCategoryItemOTO(
					new BCcgdBaselineBudgetCustomerCategoryItemOTO(),
					customerCategoryNameCodePair.getLeft(),
					customerCategoryNameCodePair.getRight(),
					carModelItemList);
			customerCategoryItemList.add(customerCategoryItemOTO);
		}

		return customerCategoryItemList;
	}

	@Override
	public void updateBaselineBudgetPlanData(BCcBaselineBudgetEO aBaselineBudgetEO) {

		if (aBaselineBudgetEO.getDocument() == null) {
			deleteBaselineBudgetItems(aBaselineBudgetEO.getBaselineBudgetItemCollection());
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningYearEO planningYearEO = aBaselineBudgetEO.getPlanningYear();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = aBaselineBudgetEO.getCustomerCategoryStructure();
		BCcCarModelSetEO carModelSetEO = aBaselineBudgetEO.getCarModelSet();
		BCnCarBrand carBrand = aBaselineBudgetEO.getCarBrand();

		List<BCcBaselineBudgetCustomerCategoryContextEO> customerCategoryContextList = budgetDAO.getBaselineBudgetCustomerCategoryContextList(
				planningYearEO.getPlanningYearId(),
				customerCategoryStructureEO.getCustomerCategoryStructureId());

		Set<BCcDataId> customerCategoryIdSet = customerCategoryContextList.stream()
				.map(BCcBaselineBudgetCustomerCategoryContextEO::getCustomerCategory)
				.map(BCcCustomerCategoryEO::getCustomerCategoryId)
				.collect(Collectors.toSet());

		Map<BCcDataId, Pair<String, String>> customerCategoryNameCodeMap = resolveCustomerCategoryNameCodeMap(
				customerCategoryIdSet,
				customerCategoryStructureEO);

		Set<String> customerCategoryCodeSet = customerCategoryContextList.stream()
				.map(ccc -> {
					Pair<String, String> nameCodePair = customerCategoryNameCodeMap.get(ccc.getCustomerCategory().getCustomerCategoryId());
					if (nameCodePair == null) {
						return ccc.getCustomerCategory().getCustomerCategoryCode();
					}
					else {
						return nameCodePair.getRight();
					}
				})
				.collect(Collectors.toSet());

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(carBrand, List.of(carModelSetEO.getCarModelSetId()), true);

		Map<String, BCcCarModelEO> carModelCodeMap = carModelList.stream()
				.collect(Collectors.toMap(
						BCcCarModelEO::getCarModelCode,
						Function.identity()));

		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(
				carModelList.stream().map(BCcCarModelEO::getCarModelId).collect(Collectors.toList()),
				customerCategoryIdSet,
				false,
				false);

		Map<BCcValueLevelKey, BCcValueLevelEO> valueLevelMap = new HashMap<>();
		for (BCcValueLevelEO valueLevelEO : valueLevelList) {
			Pair<String, String> nameCodePair = customerCategoryNameCodeMap.get(valueLevelEO.getCustomerCategory().getCustomerCategoryId());
			String customerCategoryCode;
			if (nameCodePair == null) {
				customerCategoryCode = valueLevelEO.getCustomerCategory().getCustomerCategoryCode();
			}
			else {
				customerCategoryCode = nameCodePair.getRight();
			}
			BCcValueLevelKey valueLevelKey = new BCcValueLevelKey(
					valueLevelEO.getCarModel().getCarModelCode(),
					customerCategoryCode);
			valueLevelMap.put(valueLevelKey, valueLevelEO);
		}

		Map<BCcValueLevelEO, BCcBaselineBudgetItemEO> baselineBudgetItemMap = aBaselineBudgetEO.getBaselineBudgetItemCollection().stream()
				.collect(Collectors.toMap(
						BCcBaselineBudgetItemEO::getValueLevel,
						Function.identity()
				));

		Set<BCcBaselineBudgetItemEO> importedBaselineBudgetItemSet = new HashSet<>();

		BCcDocumentEO documentEO = aBaselineBudgetEO.getDocument();

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);
		BCiBaselineBudgetPlanDataITO baselineBudgetPlanDataITO = baselineBudgetPlanParser.parse(is);

		for (BCiBaselineBudgetCustomerCategoryItemITO customerCategoryItemITO : baselineBudgetPlanDataITO.getCustomerCategoryItemList()) {

			String customerCategoryCode = customerCategoryItemITO.getCustomerCategoryCode();
			if (!customerCategoryCodeSet.remove(customerCategoryCode)) {
				throw new IllegalStateException("The document contains an extra customer category with a code: " + customerCategoryCode);
			}

			Set<BCcCarModelEO> carModelSet = new HashSet<>(carModelList);
			for (BCiBaselineBudgetCarModelItemITO carModelItemITO : customerCategoryItemITO.getCarModelItemList()) {

				String carModelCode = carModelItemITO.getCarModelCode();
				BCcCarModelEO carModelEO = carModelCodeMap.get(carModelCode);
				if (carModelEO == null) {
					throw new IllegalStateException("The document contains an extra car model with a code: " + carModelCode);
				}
				carModelSet.remove(carModelEO);

				BCcValueLevelEO valueLevelEO = valueLevelMap.get(new BCcValueLevelKey(carModelCode, customerCategoryCode));
				if (valueLevelEO == null) {
					throw new IllegalStateException(
							"Value level for customer category with code: " + customerCategoryCode + " and car model with code: " + carModelCode
									+ " does not exist");
				}

				BCcBaselineBudgetItemEO baselineBudgetItemEO = baselineBudgetItemMap.get(valueLevelEO);
				if (baselineBudgetItemEO == null) {
					baselineBudgetItemEO = new BCcBaselineBudgetItemEO();
				}
				baselineBudgetItemEO.setBaselineBudget(aBaselineBudgetEO);
				baselineBudgetItemEO.setValueLevel(valueLevelEO);
				baselineBudgetItemEO.setUpe(carModelItemITO.getUpe());
				baselineBudgetItemEO.setBudget(carModelItemITO.getBudget());
				baselineBudgetItemEO.setLeasingRate(carModelItemITO.getLeasingRate());
				baselineBudgetItemEO.setFinancingRate(carModelItemITO.getFinancingRate());
				baselineBudgetItemEO.setMaintenanceRate(carModelItemITO.getMaintenanceRate());
				baselineBudgetItemEO.setServiceRate(carModelItemITO.getServiceRate());

				if (baselineBudgetItemEO.getBaselineBudgetItemId() == null) {
					budgetDAO.insertBaselineBudgetItem(baselineBudgetItemEO);
				}
				importedBaselineBudgetItemSet.add(baselineBudgetItemEO);

			}
			if (!carModelSet.isEmpty()) {
				throw new IllegalStateException("Some car models missing in the import document");
			}

		}
		if (!customerCategoryCodeSet.isEmpty()) {
			throw new IllegalStateException("Some customer categories missing in the import document");
		}

		HashSet<BCcBaselineBudgetItemEO> baselineBudgetItemSetToBeDeleted = new HashSet<>(aBaselineBudgetEO.getBaselineBudgetItemCollection());
		baselineBudgetItemSetToBeDeleted.removeAll(importedBaselineBudgetItemSet);
		deleteBaselineBudgetItems(baselineBudgetItemSetToBeDeleted);
	}

	private void deleteBaselineBudgetItems(Collection<BCcBaselineBudgetItemEO> aItemCollection) {
		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		List<BCcBaselineBudgetItemEO> baselineBudgetItemList = new ArrayList<>(aItemCollection);
		for (BCcBaselineBudgetItemEO itemEO : baselineBudgetItemList) {
			budgetDAO.deleteBaselineBudgetItem(itemEO);
		}
	}

	private static final class BCcValueLevelKey {

		private final String carModelCode;
		private final String customerCategoryCode;

		private BCcValueLevelKey(String aCarModelCode, String aCustomerCategoryCode) {
			carModelCode = aCarModelCode;
			customerCategoryCode = aCustomerCategoryCode;
		}

		/**
		 * @return the carModelCode
		 */
		public String getCarModelCode() {
			return carModelCode;
		}

		/**
		 * @return the customerCategoryCode
		 */
		public String getCustomerCategoryCode() {
			return customerCategoryCode;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcValueLevelKey that = (BCcValueLevelKey) aO;
			return Objects.equals(carModelCode, that.getCarModelCode())
					&& Objects.equals(customerCategoryCode, that.getCustomerCategoryCode());
		}

		@Override
		public int hashCode() {
			return Objects.hash(carModelCode, customerCategoryCode);
		}
	}

	private Map<BCcDataId, Pair<String, String>> resolveCustomerCategoryNameCodeMap(
			Set<BCcDataId> aCustomerCategoryIdSet,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Map<BCcDataId, Pair<String, String>> customerCategoryNameCodeMap;
		if (aCustomerCategoryIdSet.isEmpty()) {
			customerCategoryNameCodeMap = Collections.emptyMap();
		}
		else {
			List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
					aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
					aCustomerCategoryIdSet,
					null);
			customerCategoryNameCodeMap = effectiveCustomerCategoryStructureList.stream().collect(Collectors.toMap(
					BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId,
					e -> Pair.of(e.getCustomerCategoryName(), e.getCustomerCategoryCode())));
		}
		return customerCategoryNameCodeMap;
	}
}
