package com.bcpraha.prj.psafs.bl.core.protocol.validator.dealer;

import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiProtocolRequestBusinessRule;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestDealerAccessBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Request Dealer Access Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 9:07
 */
public class BCcProtocolRequestDealerAccessBusinessRule extends BCcAbstractProtocolDealerAccessBusinessRule<BCcProtocolRequestEO>
		implements BCiProtocolRequestBusinessRule {

	@Override
	protected BCcProtocolEO resolveProtocol(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getProtocol();
	}
}
