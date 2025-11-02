package com.bcpraha.prj.sdbp.bl.facade.planning;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;

/**
 * <p>
 * Title: {@link BCiPlanningTOResolver}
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
 * @date 20.04.2021 12:53
 */
public interface BCiPlanningTOResolver {

	/**
	 * @return available planning year list
	 */
	List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePlanningYearList();

	/**
	 * @return available planning year list
	 */
	List<Integer> getAvailableFilterPlanningYearList();

	/**
	 * Resolves volume basis version key value OTO
	 *
	 * @param aVolumeBasisVersionEO volume basis version
	 * @return key value OTO
	 */
	BCiKeyValueOTO<BCcDataId, String> getVolumeBasisVersion(BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO);

	/**
	 * Gets volume basis version OTO
	 *
	 * @param aVolumeBasisVersionEO volume basis version EO
	 * @param aVolumeBasisVersionOTO volume basis version OTO
	 * @param <T> class
	 * @return version OTO
	 */
	<T extends BCiKeyValueOTO<BCcDataId, String>> T getVolumeBasisVersion(
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			T aVolumeBasisVersionOTO);

}
