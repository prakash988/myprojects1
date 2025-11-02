package com.bcpraha.prj.hdsm.bl.core.common;

import java.util.function.Supplier;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * Title: {@link BCiTransactionalExecutor}
 * </p>
 * <p>
 * Description: Transactional executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.02.2018 11:03
 */
public interface BCiTransactionalExecutor {

	/**
	 * Executes command in new transaction
	 *
	 * @param aCommand command to executed
	 * @param <T> command return param
	 * @return command result
	 */
	@Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Throwable.class)
	<T> T executeInNewTransaction(Supplier<T> aCommand);

}
