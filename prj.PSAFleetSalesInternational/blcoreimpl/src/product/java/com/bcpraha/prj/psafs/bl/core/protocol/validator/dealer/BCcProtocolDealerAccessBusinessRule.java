package com.bcpraha.prj.psafs.bl.core.protocol.validator.dealer;

import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolBusinessRule;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcProtocolDealerAccessBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Dealer Access Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:06
 */
public class BCcProtocolDealerAccessBusinessRule extends BCcAbstractProtocolDealerAccessBusinessRule<BCcProtocolEO> implements
		BCiProtocolBusinessRule {

	@Override
	protected BCcProtocolEO resolveProtocol(BCcProtocolEO aProtocolEO) {
		return aProtocolEO;
	}
}
