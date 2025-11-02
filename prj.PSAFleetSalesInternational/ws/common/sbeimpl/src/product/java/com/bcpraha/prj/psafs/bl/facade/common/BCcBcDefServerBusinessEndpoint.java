package com.bcpraha.prj.psafs.bl.facade.common;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.lib.customer.psa.ws.BCiBcDefServerBusinessEndpoint;
import com.bcpraha.lib.ws.soap.BCsWsSoapServerUtils;
import com.bcpraha.lib.ws.soap.BCxWsSoapServerBcGeneralBusinessException;
import com.bcpraha.lib.ws.to.common.BCcgdWsStatusTO;
import com.bcpraha.lib.ws.to.common.BCiWsClientRequestContextOnServerTO;
import com.bcpraha.lib.ws.to.common.BCiWsStatusTO;
import com.bcpraha.lib.ws.to.common.BCnWsOpGeneralFaultErrorCode;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;

/**
 * <p>
 * Title: {@link BCcBcDefServerBusinessEndpoint}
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
public abstract class BCcBcDefServerBusinessEndpoint extends BCcWsCommonFacade implements BCiBcDefServerBusinessEndpoint {

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiWsStatusTO getServiceStatus(BCiWsClientRequestContextOnServerTO aRequestingContext)
			throws BCxWsSoapServerBcGeneralBusinessException {
		if (aRequestingContext == null)
			throw new BCxWsSoapServerBcGeneralBusinessException("No request context sent to IsAlive status request",
					BCsWsSoapServerUtils.getClientOrSenderFaultCategory(),
					BCnWsOpGeneralFaultErrorCode.E_0002_UNRECOGNIZED_CLIENT_CONTEXT_DATA);
		BCcgdWsStatusTO locResult = new BCcgdWsStatusTO();
		locResult.setStatusInfo("Service is UP");
		locResult.setOnline(true);
		return locResult;
	}

}
