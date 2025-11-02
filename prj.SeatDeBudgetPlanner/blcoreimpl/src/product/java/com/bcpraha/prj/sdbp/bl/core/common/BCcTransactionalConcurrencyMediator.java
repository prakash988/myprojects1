package com.bcpraha.prj.sdbp.bl.core.common;

import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.spring.orm.concurrency.BCcAbstractTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCcConcurrencyAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalExecutor;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.sdbp.bl.core.common.BCcTransactionalConcurrencyMediator}
 * </p>
 * <p>
 * Description: Transactional concurrency mediator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.01.2020 12:45
 */
@Component
public class BCcTransactionalConcurrencyMediator extends BCcAbstractTransactionalConcurrencyMediator {

	@Autowired
	private BCiConcurrencyAdvisor concurrencyAdvisor;

	@Autowired
	private BCiTransactionalExecutor transactionalExecutor;

	@Override
	protected BCiConcurrencyAdvisor getConcurrencyAdvisor() {
		return concurrencyAdvisor;
	}

	@Override
	protected BCiTransactionalExecutor getTransactionalExecutor() {
		return transactionalExecutor;
	}

	@Override
	protected <T> BCiConcurrencyAdvisedCommand<T> createConcurrencyAdvisedCommand(
			Supplier<T> aCommand, String aDescription) {
		return new BCcConcurrencyAdvisedCommand<>(aDescription, aCommand);
	}
}
