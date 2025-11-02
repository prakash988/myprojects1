package com.bcpraha.prj.psafs.bl.core.system;

import com.bcpraha.common.common.function.BCiProcedure;
import com.bcpraha.common.util.businesscode.BCiBusinessCodeGeneratorStrategy;

/**
 * <p>
 * Title: {@link BCcDummyBusinessCodeGeneratorStrategy}
 * </p>
 * <p>
 * Description: Dummy business code generator strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.08.2023 11:19
 */
public class BCcDummyBusinessCodeGeneratorStrategy implements BCiBusinessCodeGeneratorStrategy {
	@Override
	public void executeContextLoadingWrappedCommand(BCiProcedure aProcedure) {
		aProcedure.execute();
	}
}
