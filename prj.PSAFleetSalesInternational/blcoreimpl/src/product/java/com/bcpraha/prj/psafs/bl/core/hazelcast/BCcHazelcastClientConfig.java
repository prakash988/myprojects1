package com.bcpraha.prj.psafs.bl.core.hazelcast;

import java.util.function.BiConsumer;

import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.config.Config;

/**
 * <p>
 * Title: {@link BCcHazelcastClientConfig}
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
public class BCcHazelcastClientConfig extends ClientConfig {

	/**
	 * Hazel cast session config
	 *
	 * @param aConfigPreparer config preparer
	 */
	public BCcHazelcastClientConfig(BiConsumer<Config, ClientConfig> aConfigPreparer) {
		super();

		if (aConfigPreparer != null) {
			aConfigPreparer.accept(null, this);
		}
	}

}
