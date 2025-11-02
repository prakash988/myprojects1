package com.bcpraha.prj.psafs.bl.core.hazelcast;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContextException;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationSystemInfoProvider;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

/**
 * <p>
 * Title: {@link BCcHazelCastClusterVersionValidator}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14/06/2021 08:41
 */
@Component
public class BCcHazelCastClusterVersionValidator implements ApplicationListener<ContextRefreshedEvent> {

	private static final String CLUSTER_VERSION_CACHE_NAME = "clusterVersion";
	private static final String CLUSTER_VERSION_CACHE_KEY_NAME = "clusteVersionIdent";

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	private IMap<String, String> clusterVersionCache;

	@Autowired
	private BCiApplicationSystemInfoProvider applicationSystemInfoProvider;

	@Override
	public void onApplicationEvent(ContextRefreshedEvent aEvent) {

		String applicationVersion = applicationSystemInfoProvider.getApplicationVersion();
		String currentApplicationVersion;
		clusterVersionCache.lock(CLUSTER_VERSION_CACHE_KEY_NAME);
		try {
			currentApplicationVersion = clusterVersionCache.get(CLUSTER_VERSION_CACHE_KEY_NAME);
			if (StringUtils.isEmpty(currentApplicationVersion)) {
				currentApplicationVersion = applicationVersion;
				clusterVersionCache.put(CLUSTER_VERSION_CACHE_KEY_NAME, currentApplicationVersion);
			}
		}
		finally {
			clusterVersionCache.unlock(CLUSTER_VERSION_CACHE_KEY_NAME);
		}

		if (!StringUtils.equalsIgnoreCase(currentApplicationVersion, applicationVersion)) {
			throw new ApplicationContextException(
					"The expected application version is [" + applicationVersion + "]. However the current application version is ["
							+ currentApplicationVersion
							+ "]. Please make sure you are running the same application version on all cluster nodes!");
		}
		else {
			log.info("The current application version is [" + currentApplicationVersion + "]!");
		}
	}

	/**
	 * hazelcast instance
	 *
	 * @param aHazelcastInstance instance
	 */
	@Autowired
	public void setHazelcastInstance(HazelcastInstance aHazelcastInstance) {
		this.clusterVersionCache = aHazelcastInstance.getMap(CLUSTER_VERSION_CACHE_NAME);
	}

}
