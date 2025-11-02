package com.bcpraha.prj.psafs.bl.facade.common;

import java.util.function.Function;
import java.util.function.Supplier;

/**
 * <p>
 * Title: {@link BCiTransactionalModificationExecutor}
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
 * @date 22.07.2021 9:52
 */
public interface BCiTransactionalModificationExecutor {

	/**
	 * Execute modification.
	 *
	 * @param <T> the type parameter
	 * @param aExecutedMethod the executed method
	 * @param aRollbackResolver the rollback resolver
	 * @return the t
	 */
	<T> T executeModification(Supplier<T> aExecutedMethod, Function<T, Boolean> aRollbackResolver);

}
