package com.bcpraha.prj.sdbp.bl.core.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;

/**
 * <p>
 * Title: {@link BCiCarModelSetCache}
 * </p>
 * <p>
 * Description: Car model set cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2019 13:51
 */
public interface BCiCarModelSetCache {

	/**
	 * Gets car model set
	 *
	 * @param aYear year
	 * @param aPlanningInstrumentType planning instrument type
	 * @param aDataSourceType data source type
	 * @return found planning parameter
	 */
	BCcDataId getCarModelSetId(
			Integer aYear,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			BCnDataSourceType aDataSourceType);

	interface BCiCarModelSetCacheKey {

		/**
		 * @return the planning area
		 */
		Integer getYear();

		/**
		 * @return the identifier of the planning channel
		 */
		BCnPlanningInstrumentType getPlanningInstrumentType();

		/**
		 * @return the identifier of the car model
		 */
		BCnDataSourceType getDataSourceType();
	}

	interface BCiCarModelSetCacheValue {

		/**
		 * @return the car model set id list
		 */
		BCcDataId getCarModelSetId();
	}
}
