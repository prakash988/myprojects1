package com.bcpraha.prj.sdbp.bl.core.budget;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;

/**
 * <p>
 * Title: {@link BCcBudgetCoreService}
 * </p>
 * <p>
 * Description: Budget Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 30.10.2023 13:55
 */
@Service
public class BCcBudgetCoreService extends BCcCommonCoreService implements BCiBudgetCoreService {

	@Override
	public void generateBaselineBudgetContextsForCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerCategoryStructureEO customerCategoryStructureList = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);
		Integer minYear = BCsDateTimeUtils.createYearOfDate(
				customerCategoryStructureEO.getValidSince(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		Integer maxYear = BCsDateTimeUtils.createYearOfDate(
				customerCategoryStructureEO.getValidUntil(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		List<BCcPlanningYearEO> planningYearList = planningDAO.getPlanningYearList(null, minYear, maxYear);

		generateBaselineBudgets(customerCategoryStructureList, planningYearList);

	}

	@Override
	public void generateBaselineBudgetContextsForPlanningYear(BCcDataId aPlanningYearId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerCategoryStructureEO customerCategoryStructureItemList = customerDAO.getActiveCustomerCategoryStructure();
		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE);

		generateBaselineBudgets(customerCategoryStructureItemList, List.of(planningYearEO));
	}

	private void generateBaselineBudgets(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			List<BCcPlanningYearEO> aPlanningYearList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		List<BCcBaselineBudgetCustomerCategoryContextEO> baselineBudgetCustomerCategoryContextList = budgetDAO.getBaselineBudgetCustomerCategoryContextList(
				null,
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId());

		Set<BCcPlanningYearEO> existingPlanningYearSet = baselineBudgetCustomerCategoryContextList
				.stream()
				.map(BCcBaselineBudgetCustomerCategoryContextEO::getPlanningYear)
				.collect(Collectors.toSet());

		List<BCcDataId> customerCategoryIdList = customerDAO.getCustomerCategory2ndLevelIdList(
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				null);
		List<BCcCustomerCategoryEO> customerCategoryList = customerDAO.getCustomerCategoryList(customerCategoryIdList, null, null);
		BCcCustomerCategoryEO otherCustomerCategoryEO = customerDAO.findCustomerCategory(BCsCommonConsts.BASELINE_BUDGET_OTHER_CUSTOMER_CATEGORY_CODE);

		for (BCcPlanningYearEO planningYearEO : aPlanningYearList) {
			boolean contextExist = existingPlanningYearSet.contains(planningYearEO);
			if (contextExist) {
				getLog().warn("Baseline budget contexts for [" + aCustomerCategoryStructureEO.getCustomerCategoryStructureId() + "/"
						+ planningYearEO.getYear() + "] is already defined!");
				continue;
			}

			int sortOrder = 5;
			boolean otherCustomerCategoryGenerated = false;
			for (BCcCustomerCategoryEO customerCategoryEO : customerCategoryList) {
				boolean isDefault = false;
				if (BCsObjectUtils.objectsEqual(otherCustomerCategoryEO, customerCategoryEO)) {
					otherCustomerCategoryGenerated = true;
					isDefault = true;
				}

				insertBaselineBudgetCustomerCategoryContext(aCustomerCategoryStructureEO, customerCategoryEO, planningYearEO, isDefault, sortOrder);
				sortOrder += 5;
			}
			if (!otherCustomerCategoryGenerated && otherCustomerCategoryEO != null) {
				insertBaselineBudgetCustomerCategoryContext(aCustomerCategoryStructureEO, otherCustomerCategoryEO, planningYearEO, true, sortOrder);
			}
		}
	}

	private void insertBaselineBudgetCustomerCategoryContext(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcCustomerCategoryEO aCustomerCategoryEO,
			BCcPlanningYearEO aPlanningYearEO,
			boolean aIsDefault,
			int aSortOrder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBaselineBudgetCustomerCategoryContextEO budgetCustomerCategoryContextEO = new BCcBaselineBudgetCustomerCategoryContextEO();
		budgetCustomerCategoryContextEO.setCustomerCategoryStructure(aCustomerCategoryStructureEO);
		budgetCustomerCategoryContextEO.setCustomerCategory(aCustomerCategoryEO);
		budgetCustomerCategoryContextEO.setPlanningYear(aPlanningYearEO);
		budgetCustomerCategoryContextEO.setSortOrder(aSortOrder);
		budgetCustomerCategoryContextEO.setDefault(aIsDefault);

		budgetDAO.insertBaselineBudgetCustomerCategoryContext(budgetCustomerCategoryContextEO);

	}
}
