package com.bcpraha.prj.sdbp.bl.facade.planning.common;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;

/**
 * <p>Title: {@link BCcCommonPlanningSheetTOResolver}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:$
 */

public abstract class BCcCommonPlanningSheetTOResolver<PlanningSheetEO extends BCcPlanningSheetEO, PlanningSheetValueEO extends BCcPlanningSheetCommonValueEO<PlanningSheetEO>, PlanningSheetDataContext extends BCiCommonPlanningSheetDataContext<PlanningSheetEO, PlanningSheetValueEO>>
		extends
		BCcCommonTOResolver implements
		BCiCommonPlanningSheetTOResolver<PlanningSheetEO, PlanningSheetValueEO, PlanningSheetDataContext> {

	/**
	 * Constructs {@link BCcCommonPlanningSheetTOResolver}
	 */
	public BCcCommonPlanningSheetTOResolver() {
	}

	@Override
	public Map<BCnValueContextType, Map<BCcDataId, PlanningSheetValueEO[]>> getPlanningSheetValueMap(
			PlanningSheetEO aPlanningSheetEO,
			List<PlanningSheetValueEO> aPlanningSheetValueList) {

		if ((aPlanningSheetValueList == null) || (aPlanningSheetValueList.isEmpty())) {
			return Collections.emptyMap();
		}

		Map<BCnValueContextType, PlanningSheetDataContext> planningSheetDataContextMap = new HashMap<>();

		Map<BCnValueContextType, Map<BCcDataId, PlanningSheetValueEO[]>> planningSheetValueMap = new HashMap<>();

		for (PlanningSheetValueEO planningSheetValueEO : aPlanningSheetValueList) {
			BCcDataId planningSheetId = planningSheetValueEO.getPlanningSheetId();
			if (!BCsObjectUtils.objectsEqual(aPlanningSheetEO.getPlanningSheetId(), planningSheetId, false)) {
				throw new IllegalStateException(
						"Invalid planning sheet value data. The associated planning sheet [" + planningSheetId
								+ "] does not match with the planning sheet [" + aPlanningSheetEO.getPlanningSheetId() + "]!");
			}

			BCcValueContextEO valueContextEO = planningSheetValueEO.getValueContext();
			BCnValueContextType valueContextType = valueContextEO.getValueContextType();

			PlanningSheetDataContext planningSheetDataContext = planningSheetDataContextMap.get(valueContextType);
			if (planningSheetDataContext == null) {
				planningSheetDataContext = createPlanningSheetDataContext(aPlanningSheetEO, valueContextType);
				planningSheetDataContextMap.put(valueContextType, planningSheetDataContext);
			}

			Map<BCcDataId, PlanningSheetValueEO[]> planningSheetValueContextMap = planningSheetValueMap.computeIfAbsent(
					valueContextType,
					k -> new HashMap<>());

			BCcDataId valueLevelId = valueContextEO.getValueLevelId();
			PlanningSheetValueEO[] planningSheetValueEOs = planningSheetValueContextMap.get(valueLevelId);
			if (planningSheetValueEOs == null) {
				planningSheetValueEOs = planningSheetDataContext.createPlanningSheetValueArray(false, null);
				planningSheetValueContextMap.put(valueLevelId, planningSheetValueEOs);
			}

			int valueArrayIndex = planningSheetDataContext.getValueArrayIndex(planningSheetValueEO);
			planningSheetValueEOs[valueArrayIndex] = planningSheetValueEO;
		}

		return planningSheetValueMap;
	}

	@Override
	public BCnForecastPeriodType getPlanningSheetForecastPeriod(PlanningSheetEO aPlanningSheetEO) {

		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = aPlanningSheetEO.getPlanningInstrumentVersion();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO = planningInstrumentVersionEO.getPlanningInstrumentInput();
		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = typeCastPlanningInstrumentInputEO(
				planningInstrumentInputEO,
				BCcForecastPlanningInstrumentInputEO.class);
		BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = forecastPlanningInstrumentInputEO.getForecastPlanningInstrument();

		BCnForecastPeriodType forecastPeriodType = forecastPlanningInstrumentEO.getForecastPeriodType();

		return forecastPeriodType;
	}

	@Override
	public Integer getPlanningSheetYear(PlanningSheetEO aPlanningSheetEO) {
		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = aPlanningSheetEO.getPlanningInstrumentVersion();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO = planningInstrumentVersionEO.getPlanningInstrumentInput();
		BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();

		return planningYearEO.getYear();
	}

	@Override
	public final Set<BCcDataId> getPlanningCustomerCategorySet(PlanningSheetEO aPlanningSheetEO) {
		Collection<BCcPlanningSheetCustomerCategoryContextEO> customerCategoryContextCollection = aPlanningSheetEO.getCustomerCategoryContextCollection();
		if (customerCategoryContextCollection.isEmpty()) {
			return Collections.emptySet();
		}

		Set<BCcDataId> customerCategorySet = customerCategoryContextCollection.stream().filter(e -> e.isActive()
				&& e.isPlanningCustomerCategory()).map(e -> e.getCustomerCategory().getCustomerCategoryId()).collect(
				Collectors.toSet());

		return customerCategorySet;
	}

	/**
	 * Type casts planning instrument input EO
	 *
	 * @param <T> Planning instrument input EO type
	 * @param aPlanningInstrumentInputEO Planning instrument input EO
	 * @param aTargetClass Target class
	 * @return Type casted planning instrument input
	 */
	protected <T extends BCcPlanningInstrumentInputEO> T typeCastPlanningInstrumentInputEO(
			BCcPlanningInstrumentInputEO aPlanningInstrumentInputEO,
			Class<T> aTargetClass) {
		if (aPlanningInstrumentInputEO.getClass().isAssignableFrom(aTargetClass)) {
			@SuppressWarnings("unchecked")
			T planningInstrumentEO = (T) aPlanningInstrumentInputEO;
			return planningInstrumentEO;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		T planningInstrumentInputEO = planningDAO.getPlanningInstrumentInput(
				aTargetClass,
				aPlanningInstrumentInputEO.getPlanningInstrumentInputId(),
				LockMode.NONE);
		return planningInstrumentInputEO;
	}

}
