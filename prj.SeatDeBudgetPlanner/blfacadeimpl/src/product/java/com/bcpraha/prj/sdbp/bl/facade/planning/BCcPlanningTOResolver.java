package com.bcpraha.prj.sdbp.bl.facade.planning;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;

/**
 * <p>
 * Title: {@link BCcPlanningTOResolver}
 * </p>
 * <p>
 * Description: Planning TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2021 12:56
 */
@Service
public class BCcPlanningTOResolver extends BCcCommonTOResolver implements BCiPlanningTOResolver {

	@Autowired
	private BCcPlanningTOHelper planningTOHelper;

	@Override
	public List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePlanningYearList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcPlanningYearEO> planningYearList = planningDAO.getPlanningYearList(null, BCsCommonConsts.MIN_PLANNING_YEAR, null);

		List<BCiKeyValueOTO<BCcDataId, Integer>> result = planningYearList.stream()
				.sorted(Comparator.comparing(BCcPlanningYearEO::getYear).reversed())
				.map(e -> planningTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getPlanningYearId(),
						e.getYear()))
				.collect(Collectors.toList());
		return result;
	}

	@Override
	public List<Integer> getAvailableFilterPlanningYearList() {
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcPlanningYearEO> planningYearList = planningDAO.getPlanningYearList(null, BCsCommonConsts.MIN_PLANNING_YEAR, null);

		List<Integer> result = planningYearList.stream()
				.sorted(Comparator.comparing(BCcPlanningYearEO::getYear).reversed())
				.map(BCcPlanningYearEO::getYear)
				.collect(Collectors.toList());

		return result;
	}

	@Override
	public BCiKeyValueOTO<BCcDataId, String> getVolumeBasisVersion(BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO) {

		BCcPlanningInstrumentInputEO planningInstrumentInputEO = aVolumeBasisVersionEO.getPlanningInstrumentInput();
		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = resolveForecastPlanningInstrumentInput(
				planningInstrumentInputEO,
				false);

		BCiKeyValueOTO<BCcDataId, String> volumeBasisVersionOTO = planningTOHelper.fillVolumeBasisVersionKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aVolumeBasisVersionEO,
				forecastPlanningInstrumentInputEO);

		return volumeBasisVersionOTO;
	}

	@Override
	public <T extends BCiKeyValueOTO<BCcDataId, String>> T getVolumeBasisVersion(
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			T aVolumeBasisVersionOTO) {

		BCcPlanningInstrumentInputEO planningInstrumentInputEO = aVolumeBasisVersionEO.getPlanningInstrumentInput();
		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = resolveForecastPlanningInstrumentInput(
				planningInstrumentInputEO,
				false);

		@SuppressWarnings("unchecked")
		BCigdKeyValueOTO<BCcDataId, String> keyValueOTO = ((BCigdKeyValueOTO<BCcDataId, String>) aVolumeBasisVersionOTO);
		planningTOHelper.fillVolumeBasisVersionKeyValueOTO(
				keyValueOTO,
				aVolumeBasisVersionEO,
				forecastPlanningInstrumentInputEO);

		return aVolumeBasisVersionOTO;
	}

	private BCcForecastPlanningInstrumentInputEO resolveForecastPlanningInstrumentInput(
			BCcPlanningInstrumentInputEO aPlanningInstrumentInputEO,
			boolean aThrowException) {

		BCcPlanningInstrumentEO planningInstrumentEO = aPlanningInstrumentInputEO.getPlanningInstrument();
		BCnPlanningInstrumentType planningInstrumentType = planningInstrumentEO.getPlanningInstrumentType();
		if (BCnPlanningInstrumentType.VOLUME_FORECAST.equals(planningInstrumentType)) {
			BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
			BCcForecastPlanningInstrumentInputEO planningInstrumentInputEO = planningDAO.getPlanningInstrumentInput(
					BCcForecastPlanningInstrumentInputEO.class,
					aPlanningInstrumentInputEO.getPlanningInstrumentInputId(),
					LockMode.NONE);

			return planningInstrumentInputEO;
		}
		else if (aThrowException) {
			throw new IllegalArgumentException("Invalid instrument type [" + planningInstrumentType + "]!");
		}

		return null;
	}

}
