package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisMonetaryBasisTypeOTO}
 * </p>
 * <p>
 * Description: Budget analysis compared data configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.04.2021 13:41
 */
@PlTO
public interface BCiBudgetAnalysisMonetaryBasisTypeOTO extends BCiLocalizedEnumOTO {

	/**
	 * @return baseline budget field permission level
	 */
	BCnPermissionLevel getBaselineBudgetFieldPermissionLevel();

	/**
	 * @return penetration percentage field permission level
	 */
	BCnPermissionLevel getPenetrationPercentageFieldPermissionLevel();

	/**
	 * @return volume basis version field permission level
	 */
	BCnPermissionLevel getVolumeBasisVersionFieldPermissionLevel();
}
