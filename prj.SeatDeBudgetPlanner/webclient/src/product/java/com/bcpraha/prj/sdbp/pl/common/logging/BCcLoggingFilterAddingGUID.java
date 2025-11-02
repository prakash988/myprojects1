package com.bcpraha.prj.sdbp.pl.common.logging;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;

import java.util.UUID;

import org.slf4j.MDC;

/**
 * <p>
 * Title: {@link BCcLoggingFilterAddingGUID}
 * </p>
 * <p>
 * Description: This is a logging filter. The LoggingFilters can be used to decide whether a message has really to be logged or no.
 * But this filter confirms all logging events and only adds "log_uuid" variable into MDC.
 * This "log_uuid" is then added into the messages thanks to "%X{log_uuid}" used int the logging pattern. (see logback*.xml)
 * Log4j supports uuid, but logback+slf4j doesn't and the only way is to solve it via MDC.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 01.04.2022 14:25
 */

public class BCcLoggingFilterAddingGUID extends Filter<ILoggingEvent> {

	@Override
	public FilterReply decide(ILoggingEvent aEvent) {
		MDC.put("log_uuid", UUID.randomUUID().toString());
		return FilterReply.ACCEPT;
	}
}