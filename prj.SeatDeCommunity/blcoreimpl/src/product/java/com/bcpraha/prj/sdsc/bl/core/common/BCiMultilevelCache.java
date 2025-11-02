package com.bcpraha.prj.sdsc.bl.core.common;

/**
 * <p>
 * Title: {@link BCiMultilevelCache}
 * </p>
 * <p>
 * Description: Multilevel cache.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Oct 22, 2014 9:34:00 AM
 * @version $Rev$
 */
public interface BCiMultilevelCache<K, V> {

	/**
	 * @return next level cache or <code>null</code> if there is none
	 */
	BCiMultilevelCache<K, V> getNextLevelCache();

	/**
	 * @param aNextLevelCache sets next level cache
	 */
	void setNextLevelCache(BCiMultilevelCache<K, V> aNextLevelCache);

	/**
	 * @return a command used for data fetching if the data are not cached yet
	 */
	BCiDataFetchCommand<K, V> getDataFetchCommand();

	/**
	 * @param aCommand a command used for data fetching if the data are not cached yet
	 */
	void setDataFetchCommand(BCiDataFetchCommand<K, V> aCommand);

	/**
	 * First tries to find the data in this cache. If no data is found, the fetch data command is
	 * invoked. If some data returns, it is cached into this cache and returned. If there is no data
	 * still, next level cache is polled.
	 * 
	 * @param aKey a key to get the data for
	 * @return found data
	 */
	V get(K aKey);

	/**
	 * Puts an entry to this cache
	 * 
	 * @param aKey key
	 * @param aValue value
	 */
	void put(K aKey, V aValue);

	interface BCiDataFetchCommand<K, V> {

		/**
		 * Fetches data for the given key
		 * 
		 * @param aKey key
		 * @return fetched data
		 */
		V fetchData(K aKey);
	}
}
