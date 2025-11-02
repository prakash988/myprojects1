package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import java.io.InputStream;

import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataITO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationParser}
 * </p>
 * <p>
 * Description: protocol authorization parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/21/2021 12:55 PM
 */
public interface BCiProtocolAuthorizationParser {

	/**
	 * @param aInputStream the input stream
	 * @return Promote Action Plan Data
	 */
	BCiProtocolAuthorizationDataITO parse(InputStream aInputStream);
}
