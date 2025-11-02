package com.bcpraha.prj.sdbp.bl.core.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;

/**
 * <p>
 * Title: {@link BCiCarModelSetResolver}
 * </p>
 * <p>
 * Description: car model set resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2019 16:29
 */
public interface BCiCarModelSetResolver {

	/**
	 * Resolves car model set id
	 *
	 * @param aYear year
	 * @param aPlanningInstrumentType planning instrument type
	 * @param aDataSourceType data resource type
	 * @return car model set id
	 */
	BCcDataId resolveCarModelSetId(
			Integer aYear,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			BCnDataSourceType aDataSourceType);
}
