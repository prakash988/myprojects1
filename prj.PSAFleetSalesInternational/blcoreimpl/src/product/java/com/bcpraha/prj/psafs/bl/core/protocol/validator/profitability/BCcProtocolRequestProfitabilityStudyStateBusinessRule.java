package com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability;

import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolRequestBusinessRule;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestProfitabilityStudyStateBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Request Profitability Study State Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:22
 */
public class BCcProtocolRequestProfitabilityStudyStateBusinessRule
		extends BCcAbstractProfitabilityStudyStateBusinessRule<BCcProtocolRequestEO> implements BCiProtocolRequestBusinessRule {

	@Override
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getCurrentProfitabilityStudy();
	}
}
