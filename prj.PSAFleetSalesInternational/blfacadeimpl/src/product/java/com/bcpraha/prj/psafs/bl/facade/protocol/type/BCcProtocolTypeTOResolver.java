package com.bcpraha.prj.psafs.bl.facade.protocol.type;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;

/**
 * <p>
 * Title: {@link BCcProtocolTypeTOResolver}
 * </p>
 * <p>
 * Description: protocol type TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 8:52 AM
 */
@Service
public class BCcProtocolTypeTOResolver extends BCcCommonTOResolver implements BCiProtocolTypeTOResolver {

	@Autowired
	private BCcProtocolTypeTOHelper protocolTypeTOHelper;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;
}
