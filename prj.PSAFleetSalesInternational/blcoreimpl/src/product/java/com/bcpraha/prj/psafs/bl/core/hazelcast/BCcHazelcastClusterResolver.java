package com.bcpraha.prj.psafs.bl.core.hazelcast;

import java.util.UUID;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationSystemInfoProvider;

/**
 * <p>
 * Title: {@link BCcHazelcastClusterResolver}
 * </p>
 * <p>
 * Description: Hazelcast cluster resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2022 9:33
 */
public class BCcHazelcastClusterResolver {

	private final String environmentName;
	private final boolean isIsolated;

	private final BCiApplicationSystemInfoProvider applicationSystemInfoProvider;

	/**
	 * @param aApplicationSystemInfoProvider application system info provider
	 * @param aEnvironmentName environment name
	 * @param aIsIsolated is isolated
	 */
	public BCcHazelcastClusterResolver(
			BCiApplicationSystemInfoProvider aApplicationSystemInfoProvider,
			String aEnvironmentName,
			boolean aIsIsolated) {
		environmentName = aEnvironmentName;
		isIsolated = aIsIsolated;
		applicationSystemInfoProvider = aApplicationSystemInfoProvider;
	}

	/**
	 * Resolves cluster full name
	 *
	 * @param aClusterName cluster name
	 * @return cluster full name
	 */
	public String resolveHazelcastClusterFullName(String aClusterName) {

		if (StringUtils.isEmpty(aClusterName)) {
			throw new IllegalArgumentException("Cluser name can not be empty");
		}

		String clusterFullName = aClusterName;
		clusterFullName += this.environmentName == null ? "" : this.environmentName;
		if (isIsolated) {
			clusterFullName += "_isolation_mode_" + UUID.randomUUID();
		}
		else {
			clusterFullName += "_rev_" + applicationSystemInfoProvider.getRevisionNumber();
		}

		clusterFullName = StringUtils.deleteWhitespace(clusterFullName);
		return clusterFullName;
	}

}
