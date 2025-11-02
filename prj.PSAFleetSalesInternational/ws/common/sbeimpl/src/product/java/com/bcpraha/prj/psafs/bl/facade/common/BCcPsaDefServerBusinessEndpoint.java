package com.bcpraha.prj.psafs.bl.facade.common;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.lib.customer.psa.ws.BCiPsaDefServerBusinessEndpoint;
import com.bcpraha.lib.ws.to.common.BCiWsClientRequestContextOnServerTO;
import com.bcpraha.lib.ws.to.common.BCiWsStatusTO;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;

/**
 * <p>
 * Title: {@link BCcPsaDefServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: Implements the webservice facade wrapper.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author linhart1
 * @date 05.12.20 15:39
 */
public abstract class BCcPsaDefServerBusinessEndpoint extends BCcWsCommonFacade implements BCiPsaDefServerBusinessEndpoint {

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiWsStatusTO getServiceStatus(BCiWsClientRequestContextOnServerTO aBCiWsClientRequestContextTO) {
		throw new UnsupportedOperationException("No IsAlive functionality in PSA web services.");
	}

}
