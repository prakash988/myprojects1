package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiProtocolKeyValueOTO}
 * </p>
 * <p>
 * Description: Protocol key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.07.2021 21:53
 */
@PlTO
public interface BCiProtocolKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * @return protocol type name
	 */
	String getProtocolTypeName();

}
