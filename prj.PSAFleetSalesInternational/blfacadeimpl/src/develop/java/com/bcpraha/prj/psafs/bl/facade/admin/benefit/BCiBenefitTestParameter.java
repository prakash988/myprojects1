package com.bcpraha.prj.psafs.bl.facade.admin.benefit;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiBenefitTestParameter}
 * </p>
 * <p>
 * Description: Benefit test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 28/05/2021 09:33
 */
public interface BCiBenefitTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiBenefitExpectedExceptions> {

	/**
	 * @return Benefit id
	 */
	BCcDataId getBenefitId();

	/**
	 * @return Benefit name
	 */
	String getBenefitName();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return expected number of found Benefit
	 */
	int getExpectedBenefitCount();

}
