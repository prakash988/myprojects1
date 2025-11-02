package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyFacadeTestParameter}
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
 * @date 7/1/2021 10:34 AM
 */
public class BCcProfitabilityStudyFacadeTestParameter extends BCcCommonTestParameter implements BCiProfitabilityStudyFacadeTestParameter {

	private final BCiProfitabilityStudyTestParameter profitabilityStudyTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aProfitabilityStudyTestParameter profitability study test parameter
	 */
	public BCcProfitabilityStudyFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProfitabilityStudyTestParameter aProfitabilityStudyTestParameter) {
		super(aUserTestParameter);
		profitabilityStudyTestParameter = aProfitabilityStudyTestParameter;
	}

	@Override
	public BCiProfitabilityStudyTestParameter getProfitabilityStudyTestParameter() {
		return profitabilityStudyTestParameter;
	}
}
