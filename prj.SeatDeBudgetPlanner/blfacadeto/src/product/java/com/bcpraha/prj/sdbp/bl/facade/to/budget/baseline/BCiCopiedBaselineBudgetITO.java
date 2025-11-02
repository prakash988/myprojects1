package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCopiedBaselineBudgetITO}
 * </p>
 * <p>
 * Description: Copied baseline budget ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.03.2021 10:01
 */
@PlTO
public interface BCiCopiedBaselineBudgetITO extends BCiBaselineBudgetITO {

	/**
	 * @return source baseline budget id
	 */
	BCcDataId getSourceBaselineBudgetId();
}
