package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * <p>
 * Title: {@link BCiParallelStreamProvider}
 * </p>
 * <p>
 * Description: Paraller stream provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2022 16:05
 */
public interface BCiParallelStreamProvider {

	/**
	 * @param aCollection collection
	 * @param aExecutor executor
	 * @param aOperationDescriptionResolver operation description resolver
	 * @param <T> type
	 */
	<T> void executeParallelOperations(Collection<T> aCollection, Consumer<T> aExecutor, Function<T, String> aOperationDescriptionResolver);

}
