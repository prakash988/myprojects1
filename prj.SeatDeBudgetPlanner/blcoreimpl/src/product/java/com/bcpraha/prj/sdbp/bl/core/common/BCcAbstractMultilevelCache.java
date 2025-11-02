package com.bcpraha.prj.sdbp.bl.core.common;

/**
 * <p>
 * Title: {@link BCcAbstractMultilevelCache}
 * </p>
 * <p>
 * Description: Abstract multilevel cache implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Oct 22, 2014 9:44:55 AM
 * @version $Rev$
 */
public abstract class BCcAbstractMultilevelCache<K, V> implements BCiMultilevelCache<K, V> {

	private BCiDataFetchCommand<K, V> dataFetchCommand;
	private BCiMultilevelCache<K, V> nextLevelCache = null;

	/**
	 * Constructs {@link BCcAbstractMultilevelCache}
	 * 
	 * @param aDataFetchCommand data fetch command to use
	 */
	public BCcAbstractMultilevelCache(BCiDataFetchCommand<K, V> aDataFetchCommand) {
		dataFetchCommand = aDataFetchCommand;
	}

	@Override
	public final BCiDataFetchCommand<K, V> getDataFetchCommand() {
		return dataFetchCommand;
	}

	@Override
	public final void setDataFetchCommand(BCiDataFetchCommand<K, V> aCommand) {
		dataFetchCommand = aCommand;
	}

	@Override
	public final BCiMultilevelCache<K, V> getNextLevelCache() {
		return nextLevelCache;
	}

	@Override
	public final void setNextLevelCache(BCiMultilevelCache<K, V> aNextLevelCache) {
		nextLevelCache = aNextLevelCache;
	}

	@Override
	public final synchronized V get(K aKey) {

		V data = doGet(aKey);

		if (data != null) {
			boolean skipCacheLevel = skipCurrentCacheLevel(data);
			if (!skipCacheLevel) {
				return data;
			}
		}
		else {
			data = dataFetchCommand.fetchData(aKey);
			if (data != null) {
				put(aKey, data);

				boolean skipCacheLevel = skipCurrentCacheLevel(data);
				if (!skipCacheLevel) {
					return data;
				}
			}
		}

		return nextLevelCache == null ? null : nextLevelCache.get(aKey);
	}

	protected abstract V doGet(K aKey);

	protected boolean skipCurrentCacheLevel(V aData) {
		return false;
	}
}
