package com.bcpraha.prj.psafs.pl.common.web;

import java.util.EnumSet;
import java.util.EventListener;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.servlet.DispatcherType;
import javax.servlet.Filter;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.filter.DelegatingFilterProxy;
import org.springframework.web.filter.RequestContextFilter;

import com.bcpraha.common.spring.web.config.BCcAbstractXmlApplicationInitializer;
import com.bcpraha.prj.psafs.pl.common.servlet.BCcPsafsServletContextListener;
import com.bcpraha.prj.psafs.pl.common.servlet.BCcPsafsSessionListener;
import com.bcpraha.prj.psafs.pl.filter.BCcStaticServingFilter;

/**
 * <p>
 * Title: {@link BCcPsafsApplicationInitializer}
 * </p>
 * <p>
 * Description: Psafs application initializer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2020 19:19
 */
public class BCcPsafsApplicationInitializer extends BCcAbstractXmlApplicationInitializer implements WebApplicationInitializer {

	@Override
	protected String[] getServletMappings() {
		return new String[] { "/pages/*" };
	}

	@Override
	protected EventListener[] getContextListeners() {
		return new EventListener[] { new BCcPsafsServletContextListener(), new BCcPsafsSessionListener() };
	}

	@Override
	protected List<BCcFilterConfiguration> getFilterConfigurationList() {

		List<BCcFilterConfiguration> filterConfigurationList = Stream.of(
						resolveRequestLoggingFilter(),
						resolveSpringSessionFilter(),
						resolveCharacterEncodingFilter(),
						resolveRequestContextFilter(),
						resolveSpringSecurityFilter(),
						resolveStaticServingFilter())
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		return filterConfigurationList;
	}

	private BCcFilterConfiguration resolveSpringSessionFilter() {
		DelegatingFilterProxy springSessionFilter = new DelegatingFilterProxy("springSessionRepositoryFilter");
		return new BCcFilterConfiguration(
				springSessionFilter,
				EnumSet.of(DispatcherType.REQUEST, DispatcherType.FORWARD, DispatcherType.ERROR),
				new String[] { "/*" });
	}

	private BCcFilterConfiguration resolveRequestContextFilter() {
		RequestContextFilter filter = new RequestContextFilter();
		return new BCcFilterConfiguration(
				filter,
				EnumSet.of(DispatcherType.REQUEST, DispatcherType.FORWARD, DispatcherType.ERROR, DispatcherType.ASYNC),
				new String[] { "/*" });
	}

	private BCcFilterConfiguration resolveRequestLoggingFilter() {
//		BCcRequestLoggingFilter loggingFilter = new BCcRequestLoggingFilter();
//
//		return new BCcFilterConfiguration(
//				loggingFilter,
//				EnumSet.of(DispatcherType.REQUEST, DispatcherType.FORWARD, DispatcherType.ERROR, DispatcherType.ASYNC, DispatcherType.INCLUDE),
//				new String[] { "/*" });
		return null;
	}

	private BCcFilterConfiguration resolveCharacterEncodingFilter() {
		CharacterEncodingFilter characterEncodingFilter = new CharacterEncodingFilter();
		characterEncodingFilter.setForceEncoding(true);
		characterEncodingFilter.setEncoding("UTF-8");

		return new BCcFilterConfiguration(characterEncodingFilter, null, new String[] { "*.upmedia", "*.downmedia", "*.json", "*.view" });
	}

	private BCcFilterConfiguration resolveSpringSecurityFilter() {
		DelegatingFilterProxy springSecurityFilterChain = new DelegatingFilterProxy("springSecurityFilterChain");
		return new BCcFilterConfiguration(
				springSecurityFilterChain,
				EnumSet.of(DispatcherType.REQUEST, DispatcherType.ERROR, DispatcherType.ASYNC),
				new String[] { "/*" });
	}

	private BCcFilterConfiguration resolveStaticServingFilter() {
		Filter staticServingFilter = new BCcStaticServingFilter();
		return new BCcFilterConfiguration(staticServingFilter, null, new String[] { "/*" });
	}

}
