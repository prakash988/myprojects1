package com.bcpraha.prj.sdbp.pl.common;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bcpraha.common.spring.common.config.BCcPropertySourcesPlaceholderConfigurer;
import com.bcpraha.common.util.resmng.BCcResourceLocation;
import com.bcpraha.common.util.resmng.BCsResourceUtils;

/**
 * <p>
 * Title: {@link BCcSeatdebpPropertySourcesPlaceholderConfigurer}
 * </p>
 * <p>
 * Description: Property sources placeholder configurer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.05.2022 12:42
 */
public class BCcSeatdebpPropertySourcesPlaceholderConfigurer extends BCcPropertySourcesPlaceholderConfigurer {

	private static final Logger log = LoggerFactory.getLogger(BCcSeatdebpPropertySourcesPlaceholderConfigurer.class);

	/**
	 * @param aOverridePropertyFile override property file
	 */
	public void setOverridePropertyFilePath(String aOverridePropertyFile) {
		if (aOverridePropertyFile != null) {
			BCcResourceLocation resourceLocation = new BCcResourceLocation(aOverridePropertyFile);
			List<URL> urls = BCsResourceUtils.resolveUrls(resourceLocation);

			List<Properties> propertyList = new ArrayList<>();
			for (URL url : urls) {
				Properties properties = new Properties();
				try {
					properties.load(url.openStream());
					propertyList.add(properties);
				}
				catch (IOException exception) {
					log.error("Properties loading failed", exception);
				}
			}
			this.localProperties = propertyList.toArray(new Properties[0]);
			this.localOverride = true;
		}

	}

	@Override
	public void setProperties(Properties aProperties) {
		throw new UnsupportedOperationException();
	}

	@Override
	public void setPropertiesArray(Properties... aPropertiesArray) {
		throw new UnsupportedOperationException();
	}

}
