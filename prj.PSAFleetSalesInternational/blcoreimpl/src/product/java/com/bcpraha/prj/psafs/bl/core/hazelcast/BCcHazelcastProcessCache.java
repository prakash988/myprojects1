package com.bcpraha.prj.psafs.bl.core.hazelcast;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.cache.process.BCcProcessCache;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.flakeidgen.FlakeIdGenerator;

/**
 * <p>
 * Title: {@link BCcHazelcastProcessCache}
 * </p>
 * <p>
 * Description: Hazelcast process cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2022 18:32
 */
public class BCcHazelcastProcessCache<T extends BCcProcessTask<?>> extends BCcProcessCache<T> {

	private static final long serialVersionUID = 2720329346198328878L;

	private final FlakeIdGenerator idGenerator;

	/**
	 * @param aHazelcastInstance hazelcast instance
	 */
	public BCcHazelcastProcessCache(HazelcastInstance aHazelcastInstance) {
		super(aHazelcastInstance.getMap("processCacheMap"));
		idGenerator = aHazelcastInstance.getFlakeIdGenerator("processCacheIdGenerator");
	}

	@Override
	protected void afterProcessAddition(String aProcessId, T aData) {
		aData.registerEventListener(() -> this.updateProcess(aProcessId, aData));
	}

	@Override
	protected String generateRandomAlphanumeric() {
		long id = idGenerator.newId();
		return String.valueOf(id);
	}

}
