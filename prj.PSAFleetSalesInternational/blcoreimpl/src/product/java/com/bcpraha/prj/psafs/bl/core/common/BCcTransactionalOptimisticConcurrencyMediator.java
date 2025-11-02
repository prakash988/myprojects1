package com.bcpraha.prj.psafs.bl.core.common;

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
 * Title: {@link BCcTransactionalOptimisticConcurrencyMediator}
 * </p>
 * <p>
 * Description: Transactional optimistic concurrency mediator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.09.2019 11:18
 */
@Component
public class BCcTransactionalOptimisticConcurrencyMediator extends BCcAbstractTransactionalConcurrencyMediator
		implements BCiTransactionalOptimisticConcurrencyMediator {

	@Autowired
	private BCcOptimisticConcurrencyAdvisor concurrencyAdvisor;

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
