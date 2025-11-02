package com.bcpraha.prj.psafs.bl.common.protocol;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolRequestResponsibleUserCondition}
 * </p>
 * <p>
 * Description: Protocol request responsible user condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.11.2022 14:36
 */
public interface BCiProtocolRequestResponsibleUserCondition {

	/**
	 * @return user id
	 */
	BCcDataId getUserId();

	/**
	 * @return protocol request responsible user group market map
	 */
	Map<BCnProtocolRequestResponsibleUserGroup, List<BCcDataId>> getProtocolRequestResponsibleUserGroupMarketMap();

}
