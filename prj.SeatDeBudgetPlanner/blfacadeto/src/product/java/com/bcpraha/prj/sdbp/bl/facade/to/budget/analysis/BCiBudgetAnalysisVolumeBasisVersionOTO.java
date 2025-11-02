package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisVolumeBasisVersionOTO}
 * </p>
 * <p>
 * Description: Available volume basis version OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/13/2021 5:13 AM
 */
@PlTO
public interface BCiBudgetAnalysisVolumeBasisVersionOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return total count
	 */
	String getCustomerCategoryStructureName();

	/**
	 * @return tooltip
	 */
	String getTooltip();

}
