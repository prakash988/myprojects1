package com.bcpraha.prj.sdbp.pl.resource;

import java.util.Properties;
import java.util.function.Supplier;

import com.bcpraha.lib.ws.spring.icap.BCcWsSpringIcapClientCommunicatorHelper;

/**
 * <p>
 * Title: {@link BCcIcapClientCommunicatorHelper}
 * </p>
 * <p>
 * Description: Icap client communicator helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2022 16:53
 */
public class BCcIcapClientCommunicatorHelper extends BCcWsSpringIcapClientCommunicatorHelper {

	private Properties properties;

	@Override
	public Supplier<Properties> getConfigurationPropertyLoader() {
		return () -> this.properties;
	}

	public void setProperties(Properties aProperties) {
		properties = aProperties;
	}
}
