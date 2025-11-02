package com.bcpraha.prj.psafs.bl.facade.common;

import java.util.function.Function;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;

/**
 * <p>
 * Title: {@link BCcTransactionalModificationExecutor}
 * </p>
 * <p>
 * Description: Transactional modification executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.07.2021 9:37
 */
@Component
public class BCcTransactionalModificationExecutor implements BCiTransactionalModificationExecutor {

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@SuppressWarnings("unchecked")
	@Override
	public <T> T executeModification(Supplier<T> aExecutedMethod, Function<T, Boolean> aRollbackResolver) {

		T modificationResultOTO;
		try {
			modificationResultOTO = transactionalConcurrencyMediator.execute(
					() -> {
						T result = aExecutedMethod.get();
						Boolean rollbackNeeded = aRollbackResolver.apply(result);
						if (Boolean.TRUE.equals(rollbackNeeded)) {
							throw new BCxModificationException(result);
						}
						return result;
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Modification");
		}
		catch (BCxModificationException aException) {
			modificationResultOTO = (T) aException.getResult();
		}
		return modificationResultOTO;
	}

	private static final class BCxModificationException extends RuntimeException {

		private final Object result;

		/**
		 * @param aResult the result
		 */
		private BCxModificationException(Object aResult) {
			result = aResult;
		}

		/**
		 * @return the result
		 */
		Object getResult() {
			return result;
		}

	}
}
