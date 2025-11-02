package com.bcpraha.prj.psafs.bl.core.system;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.function.BCiProcedure;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalExecutor;
import com.bcpraha.common.util.businesscode.BCiBusinessCodeGeneratorStrategy;

/**
 * <p>
 * Title: {@link BCcBusinessCodeGeneratorStrategy}
 * </p>
 * <p>
 * Description: Business code generator strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.08.2023 10:24
 */
public class BCcBusinessCodeGeneratorStrategy implements BCiBusinessCodeGeneratorStrategy {

	@Autowired
	private BCiTransactionalExecutor transactionalExecutor;

	@Autowired
	private BCiConcurrencyAdvisor concurrencyAdvisor;

	@Override
	public void executeContextLoadingWrappedCommand(BCiProcedure aProcedure) {

		concurrencyAdvisor.executeAdvisedWrapped(new BCiCommonAdvisedCommand<Void>() {

			@Override
			public String getDescription() {
				return "Business code generator";
			}

			@Override
			public Void execute() {
				return transactionalExecutor.executeInNewTransaction(() -> {
					aProcedure.execute();
					return null;
				});
			}
		});
	}
}
