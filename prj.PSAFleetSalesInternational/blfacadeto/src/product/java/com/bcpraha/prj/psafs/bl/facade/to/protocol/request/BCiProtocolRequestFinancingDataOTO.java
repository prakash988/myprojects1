package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestFinancingDataOTO}
 * </p>
 * <p>
 * Description: Protocol request financing info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.11.2021 13:06
 */
@PlTO
public interface BCiProtocolRequestFinancingDataOTO extends BCiOutputDataObject {

	/**
	 * @return financing mode name
	 */
	String getFinancingModeName();

	/**
	 * @return protocon financing type
	 */
	BCnProtocolFinancingType getProtocolFinancingType();

	/**
	 * @return the "protocol financing type" warning flag
	 */
	boolean isProtocolFinancingTypeWarning();

	/**
	 * Indicates whether "protocol request financing type" can be modified or not
	 *
	 * @return permission level for the "protocol request financing type" modification
	 */
	BCnPermissionLevel getProtocolRequestFinancingTypeModificationPermissionLevel();

}
