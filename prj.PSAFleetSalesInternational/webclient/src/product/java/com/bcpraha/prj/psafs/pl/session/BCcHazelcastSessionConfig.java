package com.bcpraha.prj.psafs.pl.session;

import java.util.function.BiConsumer;

import org.springframework.session.MapSession;
import org.springframework.session.hazelcast.Hazelcast4IndexedSessionRepository;
import org.springframework.session.hazelcast.Hazelcast4PrincipalNameExtractor;
import org.springframework.session.hazelcast.HazelcastSessionSerializer;

import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.config.AttributeConfig;
import com.hazelcast.config.Config;
import com.hazelcast.config.IndexConfig;
import com.hazelcast.config.IndexType;
import com.hazelcast.config.SerializerConfig;

/**
 * <p>
 * Title: {@link BCcHazelcastSessionConfig}
 * </p>
 * <p>
 * Description: Hazel c
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.09.2022 15:40
 */
public class BCcHazelcastSessionConfig extends Config {

	/**
	 * Hazel cast session config
	 */
	public BCcHazelcastSessionConfig(BiConsumer<Config, ClientConfig> aConfigPreparer) {
		super();

		AttributeConfig attributeConfig = new AttributeConfig()
				.setName(Hazelcast4IndexedSessionRepository.PRINCIPAL_NAME_ATTRIBUTE)
				.setExtractorClassName(Hazelcast4PrincipalNameExtractor.class.getName());

		this.getMapConfig(Hazelcast4IndexedSessionRepository.DEFAULT_SESSION_MAP_NAME)
				.addAttributeConfig(attributeConfig).addIndexConfig(new IndexConfig(
						IndexType.HASH,
						Hazelcast4IndexedSessionRepository.PRINCIPAL_NAME_ATTRIBUTE));

		SerializerConfig sessionSerializerConfig = new SerializerConfig();
		sessionSerializerConfig.setImplementation(new HazelcastSessionSerializer()).setTypeClass(MapSession.class);

		this.getSerializationConfig().addSerializerConfig(sessionSerializerConfig);
		if (aConfigPreparer != null) {
			aConfigPreparer.accept(this, null);
		}
	}

}
