package com.bcpraha.prj.psafs.bl.core.protocol.solicitation.analaysis;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisKey}
 * </p>
 * <p>
 * Description: Protocol soliciation analysis key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.11.2023 13:35
 */
public interface BCiProtocolSolicitationAnalysisKey {

	/**
	 * @return protocol base condition car model id
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return dealer sales area id
	 */
	BCcDataId getDealerSalesAreaId();

	/**
	 * @return zone manager sales area id
	 */
	BCcDataId getZoneManagerSalesAreaId();

	/**
	 * @return dealer id
	 */
	BCcDataId getDealerId();

	/**
	 * @return dealer person id
	 */
	BCcDataId getDealerPersonId();

}
