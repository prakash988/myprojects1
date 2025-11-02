package com.bcpraha.prj.psafs.pl.config;

import java.util.List;

import javax.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.context.support.ServletContextResource;

import com.bcpraha.common.spring.common.config.BCcPropertySourcesPlaceholderConfigurer;

/**
 * <p>
 * Title: {@link BCcPropertyPlaceHolderConfiguration}
 * </p>
 * <p>
 * Description: Property place holder configuartion
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.10.2020 19:37
 */
//@Configuration
public class BCcPropertyPlaceHolderConfiguration implements ServletContextAware {

	private static final String RESOURCE_PATH = "WEB-INF/config/";
	private static final List<String> PROPERTY_FILE_LIST = List.of(
			"jdbc.properties",
			"quartz.properties",
			"application.properties",
			"arcad.properties",
			"cronos.properties",
			"isis.properties",
			"version.properties",
			"job.properties",
			"email.properties",
			"ifdb.properties",
			"dialog.properties",
			"sdh.properties",
			"boDistri.properties",
			"profleets.properties",
			"reclid.properties",
			"geos.properties",
			"oidc.properties",
			"psaSso.properties",
			"psaIncidMgmt.properties"
	);

	private ServletContext servletContext;
	private final Logger log = LoggerFactory.getLogger(BCcPropertyPlaceHolderConfiguration.class);

	/**
	 * @return property source placeholder configurer
	 */
	@Primary
	@Bean()
	public BCcPropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
		BCcPropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer = new BCcPropertySourcesPlaceholderConfigurer();

		Resource[] resources = PROPERTY_FILE_LIST.stream().map(this::createResource).toArray(Resource[]::new);

		propertySourcesPlaceholderConfigurer.setLocations(resources);
		return propertySourcesPlaceholderConfigurer;
	}

	private Resource createResource(String aResourceName) {
		ServletContextResource resource = new ServletContextResource(servletContext, RESOURCE_PATH + aResourceName);

		if (resource.exists()) {
			return resource;
		}
		log.warn("Resource [" + aResourceName + "] not found in the container! Classpath will be used instead");

		ClassPathResource classPathResource = new ClassPathResource(aResourceName);
		if (!classPathResource.exists()) {
			throw new IllegalStateException("Resource [" + aResourceName + "] not found!");
		}

		return classPathResource;
	}

	@Override
	public void setServletContext(ServletContext aServletContext) {
		servletContext = aServletContext;
	}
}
