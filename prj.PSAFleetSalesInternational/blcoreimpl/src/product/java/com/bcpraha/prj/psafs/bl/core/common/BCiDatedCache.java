package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.datatype.BCcDateRange;

/**
 * <p>
 * Title: {@link BCiDatedCache}
 * </p>
 * <p>
 * Description: Dated cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2022 0:25
 */
public interface BCiDatedCache<Key, Value> {

	/**
	 * Gets value
	 *
	 * @param aKey key
	 * @param aRelevantDate relevant date
	 * @return value
	 */
	Value get(Key aKey, Date aRelevantDate);

	interface BCiDataFetchCommand<Key, Value> {

		/**
		 * Fetches data for the given key
		 *
		 * @param aKey key
		 * @param aDate the date
		 * @return fetched data
		 */
		Value fetchData(Key aKey, Date aDate);
	}

	interface BCiDataBatchFetchCommand<Key, Value> {

		/**
		 * Fetches data for the given key
		 *
		 * @param aKey key
		 * @return fetched data
		 */
		List<Value> fetchData(Key aKey);
	}

	interface BCiDataDateRangeResolver<Value> {
		/**
		 * @param aValue value
		 * @return extract date range
		 */
		BCcDateRange resolveDateRange(Value aValue);
	}

}
