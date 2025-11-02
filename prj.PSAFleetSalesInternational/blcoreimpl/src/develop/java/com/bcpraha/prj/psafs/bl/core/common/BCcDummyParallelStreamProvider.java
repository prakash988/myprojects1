package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * <p>
 * Title: {@link BCcDummyParallelStreamProvider}
 * </p>
 * <p>
 * Description: Dummy parallel stream
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2022 16:17
 */
public class BCcDummyParallelStreamProvider implements BCiParallelStreamProvider {

	@Override
	public <T> void executeParallelOperations(
			Collection<T> aCollection,
			Consumer<T> aExecutor,
			Function<T, String> aOperationDescriptionResolver) {
		aCollection.forEach(aExecutor);
	}
}
