package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;

/**
 * <p>
 * Title: {@link BCcProtocolRequestResponsibleUserCondition}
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
 * @date 28.11.2022 9:21
 */
public class BCcProtocolRequestResponsibleUserCondition implements BCiProtocolRequestResponsibleUserCondition {

	private final BCcDataId userId;
	private final Map<BCnProtocolRequestResponsibleUserGroup, List<BCcDataId>> protocolRequestResponsibleUserGroupMarketMap;

	/**
	 * @param aUserId user id
	 * @param aProtocolRequestResponsibleUserGroupMarketMap map
	 */
	public BCcProtocolRequestResponsibleUserCondition(
			BCcDataId aUserId,
			Map<BCnProtocolRequestResponsibleUserGroup, List<BCcDataId>> aProtocolRequestResponsibleUserGroupMarketMap) {
		userId = aUserId;
		protocolRequestResponsibleUserGroupMarketMap = aProtocolRequestResponsibleUserGroupMarketMap;
	}

	@Override
	public BCcDataId getUserId() {
		return userId;
	}

	@Override
	public Map<BCnProtocolRequestResponsibleUserGroup, List<BCcDataId>> getProtocolRequestResponsibleUserGroupMarketMap() {
		return protocolRequestResponsibleUserGroupMarketMap;
	}
}
