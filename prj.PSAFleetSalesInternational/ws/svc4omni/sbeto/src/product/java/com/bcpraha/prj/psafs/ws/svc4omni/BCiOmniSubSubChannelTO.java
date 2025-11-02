package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniSubSubChannelTO}
 * </p>
 * <p>
 * Description: The Omni sub sub channel TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.05.2023 11:25
 */
public interface BCiOmniSubSubChannelTO extends BCiOutputDataObject {

	/**
	 * @return the sub sub channel name
	 */
	String getSubSubChannelName();

	/**
	 * @return the OPE
	 */
	String getOpe();

	/**
	 * @return the EOTP
	 */
	String getEotp();

}
