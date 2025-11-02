package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestStateItemOTO}
 * </p>
 * <p>
 * Description: Protocol request state item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2021 11:56
 */
@PlTO
public interface BCiProtocolRequestStateItemOTO extends BCiLocalizedEnumOTO {

	/**
	 * @return message
	 */
	String getMessage();

}
