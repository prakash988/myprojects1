package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyFacadeTestParameter}
 * </p>
 * <p>
 * Description: profitability study facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2021 10:39 AM
 */
public interface BCiProfitabilityStudyFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return profitability study test parameter
	 */
	BCiProfitabilityStudyTestParameter getProfitabilityStudyTestParameter();
}
