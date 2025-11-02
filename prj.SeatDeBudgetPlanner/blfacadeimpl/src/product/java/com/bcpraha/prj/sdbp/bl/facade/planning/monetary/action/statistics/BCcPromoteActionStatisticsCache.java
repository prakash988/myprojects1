package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsCache}
 * </p>
 * <p>
 * Description: Statistics Data Cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 5/19/2020 9:10 AM
 */
public class BCcPromoteActionStatisticsCache implements BCiPromoteActionStatisticsCache {

	private final BCiDaoManager daoManager;
	private final BCcPromoteActionVersionEO promoteActionVersionEO;

	private BCcDataId carModelSetIdCached;
	private final Map<BCnCarBrand, List<BCcCarModelEO>> carModelBrandCachedMap = new HashMap<>();
	private List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructuredCachedList;

	private final BCiCarModelSetResolver carModelSetResolver;

	/**
	 * Constructs {@link BCcPromoteActionStatisticsCache}
	 *
	 * @param aDaoManager dao manager
	 * @param aPromoteActionVersionEO promote action version EO
	 * @param aCarModelSetResolver car model set resolver
	 */
	public BCcPromoteActionStatisticsCache(
			BCiDaoManager aDaoManager,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiCarModelSetResolver aCarModelSetResolver) {
		daoManager = aDaoManager;
		promoteActionVersionEO = aPromoteActionVersionEO;
		carModelSetResolver = aCarModelSetResolver;
	}

	private BCcDataId getCarModelSetId() {

		if (carModelSetIdCached == null) {
			BCcVolumePlanningSheetEO volumePlanningSheetEO = promoteActionVersionEO.getVolumePlanningSheet();
			BCnDataSourceType dataSourceType = promoteActionVersionEO.getPromoteAction().getDataSourceType();
			BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = volumePlanningSheetEO.getPlanningInstrumentVersion();
			BCcPlanningInstrumentInputEO planningInstrumentInputEO = planningInstrumentVersionEO.getPlanningInstrumentInput();
			BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
			BCnPlanningInstrumentType planningInstrumentType = planningInstrumentEO.getPlanningInstrumentType();
			BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();
			Integer planningSheetYear = planningYearEO.getYear();

			carModelSetIdCached = carModelSetResolver.resolveCarModelSetId(
					planningSheetYear,
					planningInstrumentType,
					dataSourceType);
		}
		return carModelSetIdCached;
	}

	@Override
	public List<BCcCarModelEO> getPromoteActionCarModelList(BCnCarBrand aCarBrand) {

		List<BCcCarModelEO> carModelEOList = carModelBrandCachedMap.get(aCarBrand);
		if (carModelEOList == null) {

			carModelEOList = promoteActionVersionEO.getPromoteActionCarModelCollection().stream()
					.map(BCcPromoteActionCarModelEO::getCarModel)
					.filter(aCarModel -> aCarBrand == null
							|| BCsObjectUtils.objectsEqual(
							aCarModel.getCarBrand(),
							aCarBrand))
					.sorted(Comparator.comparing(e -> {
						BCcCarModelContextEO carModelContextEO = e.getCarModelContextCollection().stream()
								.filter(cmc -> BCsObjectUtils.objectsEqual(getCarModelSetId(), cmc.getCarModelSet().getCarModelSetId()))
								.findAny()
								.orElseThrow();
						return carModelContextEO.getSortOrder();
					}))
					.collect(Collectors.toList());

			if (!carModelEOList.isEmpty()) {
				carModelBrandCachedMap.put(aCarBrand, Collections.unmodifiableList(carModelEOList));
			}
		}

		return carModelEOList;
	}

	@Override
	public List<BCcEffectiveCustomerCategoryStructureEO> getCustomerCategoryList() {

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		if (effectiveCustomerCategoryStructuredCachedList == null) {

			List<BCcDataId> customerCategoryIdList = promoteActionVersionEO.getPromoteActionCustomerCategoryCollection().stream()
					.map(BCcPromoteActionCustomerCategoryEO::getCustomerCategoryId)
					.collect(Collectors.toList());

			BCcVolumePlanningSheetEO volumePlanningSheetEO = promoteActionVersionEO.getVolumePlanningSheet();
			BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();

			List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
					customerCategoryStructureEO.getCustomerCategoryStructureId(),
					customerCategoryIdList,
					true);

			effectiveCustomerCategoryStructuredCachedList = effectiveCustomerCategoryStructureList.stream()
					.sorted(Comparator.comparing(BCcEffectiveCustomerCategoryStructureEO::getSortOrder))
					.collect(Collectors.toUnmodifiableList());
		}

		return effectiveCustomerCategoryStructuredCachedList;
	}
}
