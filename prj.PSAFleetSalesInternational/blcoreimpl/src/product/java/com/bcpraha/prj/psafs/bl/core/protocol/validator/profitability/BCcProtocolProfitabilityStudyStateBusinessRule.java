package com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability;

import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolBusinessRule;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcProtocolProfitabilityStudyStateBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Profitability Study State Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:21
 */
public class BCcProtocolProfitabilityStudyStateBusinessRule extends BCcAbstractProfitabilityStudyStateBusinessRule<BCcProtocolEO>
		implements BCiProtocolBusinessRule {

	@Override
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getCurrentProfitabilityStudy();
	}
}
