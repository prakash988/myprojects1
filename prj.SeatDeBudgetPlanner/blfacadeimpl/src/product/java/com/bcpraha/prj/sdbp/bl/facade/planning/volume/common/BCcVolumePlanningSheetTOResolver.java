package com.bcpraha.prj.sdbp.bl.facade.planning.volume.common;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.facade.planning.common.BCcCommonPlanningSheetTOResolver;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>Title: {@link BCcVolumePlanningSheetTOResolver}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.4$
 */

@Service
public class BCcVolumePlanningSheetTOResolver
		extends BCcCommonPlanningSheetTOResolver<BCcVolumePlanningSheetEO, BCcPlanningSheetVolumeValueEO, BCiVolumePlanningSheetDataContext>
		implements
		BCiVolumePlanningSheetTOResolver {

	private static final String TRADE_CUSTOMER_CATEGORY_CODE = "CC0100";

	/**
	 * Constructs {@link BCcVolumePlanningSheetTOResolver}
	 */
	public BCcVolumePlanningSheetTOResolver() {
	}

	@Override
	public BCiVolumePlanningSheetDataContext createPlanningSheetDataContext(
			BCcVolumePlanningSheetEO aPlanningSheetEO,
			BCnValueContextType aValueContextType) {

		BCcPlanningInstrumentEO planningInstrumentEO = aPlanningSheetEO.getPlanningInstrumentVersion().getPlanningInstrumentInput().getPlanningInstrument();
		BCnPlanningInstrumentType planningInstrumentType = planningInstrumentEO.getPlanningInstrumentType();

		if (BCnPlanningInstrumentType.VOLUME_PLANNING_ROUND.equals(planningInstrumentType)) {
			int startYear = planningInstrumentEO.getPlanningYear().getYear();

			BCcVolumePlanningRoundPlanningSheetDataContext context = new BCcVolumePlanningRoundPlanningSheetDataContext(
					aValueContextType,
					startYear);
			return context;
		}
		else if (BCnPlanningInstrumentType.VOLUME_BUDGET.equals(planningInstrumentType)) {
			int startYear;
			if (BCnValueContextType.TOTAL_YEAR_PLANNED_DATA.equals(aValueContextType) || BCnValueContextType.TOTAL_YEAR_DEFAULT_DATA.equals(
					aValueContextType)) {
				startYear = planningInstrumentEO.getPlanningYear().getYear();
			}
			else {
				startYear = 0;
			}

			BCcVolumeBudgetPlanningSheetDataContext context = new BCcVolumeBudgetPlanningSheetDataContext(
					aValueContextType,
					startYear);
			return context;
		}
		else if (BCnPlanningInstrumentType.VOLUME_FORECAST.equals(planningInstrumentType)) {

			BCnForecastPeriodType forecastPeriodType = getPlanningSheetForecastPeriod(aPlanningSheetEO);
			int variablePeriod = forecastPeriodType.getPlannedPeriod();

			BCcVolumeForecastPlanningSheetDataContext context = new BCcVolumeForecastPlanningSheetDataContext(
					aValueContextType,
					variablePeriod);

			return context;
		}
		else {
			throw new IllegalArgumentException("Invalid planning sheet. Unknown planning instrument type [" + planningInstrumentType + "]!");
		}
	}

	@Override
	public Map<BCcDataId, Integer> getVolumeValueMap(
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCnValueContextType aValueContextType,
			List<Integer> aMonthIndexList) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		List<BCcPlanningSheetVolumeValueEO> planningSheetVolumeValueList = planningDAO.getPlanningSheetVolumeValueList(aVolumePlanningSheetEO.getPlanningSheetId());

		BCiVolumePlanningSheetDataContext planningSheetDataContext = createPlanningSheetDataContext(
				aVolumePlanningSheetEO,
				aValueContextType);
		List<Integer> valueArrayIndexList = resolveValueArrayIndexList(aMonthIndexList, planningSheetDataContext);

		Map<BCnValueContextType, Map<BCcDataId, BCcPlanningSheetVolumeValueEO[]>> planningSheetValueMap = getPlanningSheetValueMap(
				aVolumePlanningSheetEO,
				planningSheetVolumeValueList);
		Map<BCcDataId, BCcPlanningSheetVolumeValueEO[]> plannedVolumeValueMap = planningSheetValueMap.getOrDefault(
				aValueContextType,
				Collections.emptyMap());
		Map<BCcDataId, Integer> volumeValueMap = plannedVolumeValueMap.entrySet().stream()
				.collect(Collectors.toMap(
						Map.Entry::getKey,
						e -> {
							BCcPlanningSheetVolumeValueEO[] volumeValues = e.getValue();
							Integer value = valueArrayIndexList.stream()
									.map(i -> volumeValues[i])
									.filter(Objects::nonNull)
									.map(BCcPlanningSheetVolumeValueEO::getValue)
									.filter(Objects::nonNull)
									.reduce(0, Integer::sum);
							return value;
						}));

		return volumeValueMap;
	}

	private List<Integer> resolveValueArrayIndexList(
			List<Integer> aMonthIndexes,
			BCiVolumePlanningSheetDataContext aPlanningSheetDataContext) {

		return aMonthIndexes.stream()
				.map(i -> aPlanningSheetDataContext.getValueArrayIndex(BCnPlanningMonth.findMonth(i), null))
				.collect(Collectors.toList());
	}

	@Override
	public Integer getVolumeValueTotalCount(BCcVolumePlanningSheetEO aVolumePlanningSheetEO) {

		Integer totalCount = getVolumeValueCount(aVolumePlanningSheetEO, null);
		return totalCount;
	}

	@Override
	public Integer getVolumeValueTradeCount(BCcVolumePlanningSheetEO aVolumePlanningSheetEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO = customerDAO.findEffectiveCustomerCategoryStructure(
				aVolumePlanningSheetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId(),
				TRADE_CUSTOMER_CATEGORY_CODE);

		Integer tradeCount = getVolumeValueCount(aVolumePlanningSheetEO, effectiveCustomerCategoryStructureEO == null ? null : effectiveCustomerCategoryStructureEO.getCustomerCategoryId());
		return tradeCount;
	}

	private Integer getVolumeValueCount(BCcVolumePlanningSheetEO aVolumePlanningSheetEO, BCcDataId aCustomerCategoryId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		List<BCcCarModelEO> carModelList = planningDAO.getVolumePlanningSheetCarModelList(aVolumePlanningSheetEO.getPlanningSheetId());
		List<BCcDataId> carModelIdList = carModelList.stream().map(BCcCarModelEO::getCarModelId).collect(Collectors.toList());

		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(
				carModelIdList,
				aCustomerCategoryId == null ? Collections.emptyList() : List.of(aCustomerCategoryId),
				false,
				aCustomerCategoryId == null);
		List<BCcDataId> valueLevelIdList = valueLevelList.stream().map(BCcValueLevelEO::getValueLevelId).collect(Collectors.toList());

		List<BCcPlanningSheetVolumeValueEO> planningSheetVolumeValueList = planningDAO.getPlanningSheetVolumeValueList(
				aVolumePlanningSheetEO.getPlanningSheetId(),
				BCnValueContextType.PLANNED_DATA,
				valueLevelIdList,
				null,
				null);

		Integer value = planningSheetVolumeValueList.stream()
				.map(BCcPlanningSheetVolumeValueEO::getValue)
				.filter(Objects::nonNull)
				.reduce(0, Integer::sum);

		return value;
	}

}
