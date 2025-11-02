package com.bcpraha.prj.psafs.bl.core.hazelcast;

import java.util.ArrayList;
import java.util.Set;
import java.util.function.BiConsumer;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.client.config.ClientNetworkConfig;
import com.hazelcast.collection.QueueStore;
import com.hazelcast.config.Config;
import com.hazelcast.config.GlobalSerializerConfig;
import com.hazelcast.config.JoinConfig;
import com.hazelcast.config.NetworkConfig;
import com.hazelcast.config.QueueConfig;
import com.hazelcast.config.QueueStoreConfig;
import com.hazelcast.config.SerializationConfig;
import com.hazelcast.config.TcpIpConfig;
import com.hazelcast.nio.serialization.Serializer;

/**
 * <p>
 * Title: {@link BCcHazelcastConfigPreparer}
 * </p>
 * <p>
 * Description: Hazelcast config preparer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 11:34
 */
public class BCcHazelcastConfigPreparer implements BiConsumer<Config, ClientConfig> {

	private final Serializer globalSerializer;
	private final Set<String> trustedInterfaceSet;
	private final QueueStore hazelcastTaskQueueStore;
//	private final Integer multicastTimoutSeconds;

	/**
	 * @param aGlobalSerializer global serializer
	 * @param aTrustedInterfaces trusted interfaces
	 * @param aMulticastTimoutSeconds multicast timout seconds
	 */
	public BCcHazelcastConfigPreparer(
			Serializer aGlobalSerializer, String aTrustedInterfaces, Integer aMulticastTimoutSeconds,
			QueueStore aHazelcastTaskQueueStore) {
		globalSerializer = aGlobalSerializer;
		hazelcastTaskQueueStore = aHazelcastTaskQueueStore;
//		multicastTimoutSeconds = aMulticastTimoutSeconds;

		if (StringUtils.isNotEmpty(aTrustedInterfaces)) {
			trustedInterfaceSet = Set.of(StringUtils.split(aTrustedInterfaces, ","));
		}
		else {
			trustedInterfaceSet = null;
		}
	}

	@Override
	public void accept(Config aConfig, ClientConfig aClientConfig) {

		if (aConfig != null) {
			configureSerialization(aConfig.getSerializationConfig());

			NetworkConfig network = aConfig.getNetworkConfig();
			JoinConfig join = network.getJoin();
			TcpIpConfig tcpIpConfig = join.getTcpIpConfig();
			tcpIpConfig.setEnabled(true);
			if (trustedInterfaceSet != null) {
				tcpIpConfig.setMembers(new ArrayList<>(trustedInterfaceSet));
			}
//			MulticastConfig multicastConfig = join.getMulticastConfig();
//			multicastConfig.setEnabled(true);
//			if (trustedInterfaceSet != null) {
//				multicastConfig.setTrustedInterfaces(trustedInterfaceSet);
//			}
//			if (multicastTimoutSeconds != null) {
//				multicastConfig.setMulticastTimeoutSeconds(multicastTimoutSeconds);
//			}
			QueueConfig taskQueueConfig = aConfig.getQueueConfig("taskQueueConfig");
			configureTaskQueueConfig(taskQueueConfig);
			aConfig.addQueueConfig(taskQueueConfig);

			aConfig.setProperty("hazelcast.logging.type", "slf4j");
		}

		if (aClientConfig != null) {
			configureSerialization(aClientConfig.getSerializationConfig());
			if (trustedInterfaceSet != null) {
				ClientNetworkConfig networkConfig = aClientConfig.getNetworkConfig();
				trustedInterfaceSet.forEach(networkConfig::addAddress);
			}

			aClientConfig.setProperty("hazelcast.logging.type", "slf4j");
		}

	}

	private void configureSerialization(SerializationConfig aSerializationConfig) {
		if (globalSerializer != null) {
			GlobalSerializerConfig globalSerializerConfig = new GlobalSerializerConfig();
			globalSerializerConfig.setImplementation(globalSerializer).setOverrideJavaSerialization(true);

			aSerializationConfig.setGlobalSerializerConfig(globalSerializerConfig);
		}
	}

	private void configureTaskQueueConfig(QueueConfig aQueueConfig) {

		aQueueConfig.setName(BCsCommonConsts.HAZELCAST_TASK_QUEUE_NAME);
		aQueueConfig.setBackupCount(1);
		aQueueConfig.setMaxSize(100);

		aQueueConfig.setQueueStoreConfig(new QueueStoreConfig()
				.setEnabled(true)
				.setStoreImplementation(this.hazelcastTaskQueueStore)
				.setProperty("binary", "false"));

	}

}
