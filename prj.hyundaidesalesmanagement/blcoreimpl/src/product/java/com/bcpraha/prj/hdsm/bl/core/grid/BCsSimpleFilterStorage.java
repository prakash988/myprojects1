package com.bcpraha.prj.hdsm.bl.core.grid;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.BCiGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnGridLocation;

/**
 * <p>
 * Title: {@link BCsSimpleFilterStorage}
 * </p>
 * <p>
 * Description: Simple static filter storage
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 550 $
 * @date 7.2.2013 9:47:01
 */
public class BCsSimpleFilterStorage {

	private static final Map<String, Map<String, BCiFilterFactory>> STORAGE = new HashMap<>();

	private static void addFilters(
			Map<String, BCiFilterFactory> aExtraConfigMap,
			BCiFilterFactory aDefaultFilter,
			BCcConfigHolder... aConfigHolders) {

		for (BCcConfigHolder configHolder : aConfigHolders) {

			Map<String, BCiFilterFactory> configMap = new HashMap<>();

			Class<? extends BCiGridViewType> gridViewClass = configHolder.getGridViewClass();
			for (BCiGridViewType gridViewType : gridViewClass.getEnumConstants()) {
				String programCode = gridViewType.getProgramCode();
				BCiFilterFactory filter = aExtraConfigMap.get(programCode);
				configMap.put(programCode, filter == null ? aDefaultFilter : filter);
			}

			STORAGE.put(configHolder.getGridLocation().getProgramCode(), configMap);
		}
	}

	static {

		// Register non-default filters here (xxxGridViewType.programCode -> filterFactory)
		Map<String, BCiFilterFactory> extraConfigMap = Collections.emptyMap();

	}

	/**
	 * @return filter storage
	 */
	public static Map<String, Map<String, BCiFilterFactory>> getStorage() {
		return STORAGE;
	}

	/**
	 * @return default empty filter configuration
	 */
	private static BCiFilterFactory createDefaultFilter() {
		return () -> {
			BCcFilterLogicalNode logicalNode = BCsFilterUtils.createAnd();
			return logicalNode;
		};
	}

	/**
	 * Helper interface
	 */
	@FunctionalInterface
	protected interface BCiFilterFactory {

		/**
		 * @return new filter instance
		 */
		BCiAbstractFilterNode createFilter();
	}

	private static class BCcConfigHolder {

		private BCnGridLocation gridLocation;
		private Class<? extends BCiGridViewType> gridViewClass;

		/**
		 * Constructs {@link BCcConfigHolder}
		 */
		public <T extends Enum<T> & BCiGridViewType> BCcConfigHolder(BCnGridLocation aGridlocation, Class<T> aGridViewClass) {
			gridLocation = aGridlocation;
			gridViewClass = aGridViewClass;
		}

		/**
		 * @return the gridLocationCode
		 */
		public BCnGridLocation getGridLocation() {
			return gridLocation;
		}

		/**
		 * @return the gridViewTypes
		 */
		public Class<? extends BCiGridViewType> getGridViewClass() {
			return gridViewClass;
		}
	}
}
