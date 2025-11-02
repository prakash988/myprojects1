package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiChangedBaselineBudgetITO}
 * </p>
 * <p>
 * Description: Changed baseline budget ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 17:19
 */
@PlTO
public interface BCiChangedBaselineBudgetITO extends BCiBaselineBudgetITO, BCiVersionable {

	/**
	 * @return the identifier of the baseline budget
	 */
	BCcDataId getBaselineBudgetId();
}
