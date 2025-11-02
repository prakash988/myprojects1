package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolRequestSolicitationScoringDataOTO}
 * </p>
 * <p>
 * Description: Protocol request socoring info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.10.2023 16:01
 */
@PlTO
public interface BCiProtocolRequestSolicitationScoringDataOTO extends BCiOutputDataObject {

	/**
	 * @return customer scoring reference data
	 */
	@ValidTO
	BCiProtocolRequestSolicitationScoringInfoOTO getCustomerReferenceProtocolRequestSolicitationScoringInfo();

	/**
	 * @return actual scoring data
	 */
	@ValidTO
	BCiProtocolRequestSolicitationScoringInfoOTO getProtocolRequestSolicitationScoringInfo();

	/**
	 * @return protocol request scoring adaption permission level
	 */
	BCnPermissionLevel getProtocolRequestSolicitationScoringAdoptionPermissionLevel();

}
