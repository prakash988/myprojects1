package com.bcpraha.prj.hdsm.bl.core.extsys.common;

import java.util.function.Supplier;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.prj.hdsm.bl.core.common.BCiTransactionalExecutor;

/**
 * <p>
 * Title: {@link BCcTransactionalExecutor}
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
 * @date 22.02.2018 11:20
 */
@Component
public class BCcTransactionalExecutor implements BCiTransactionalExecutor {

	@Override
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public <T> T executeInNewTransaction(Supplier<T> aCommand) {
		T result = aCommand.get();
		return result;
	}
}
