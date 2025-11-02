package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolRequestSolicitationScoringInfoOTO}
 * </p>
 * <p>
 * Description: Protocol request scoring item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.10.2023 16:09
 */
@PlTO
public interface BCiProtocolRequestSolicitationScoringInfoOTO extends BCiOutputDataObject {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return the protocol request code
	 */
	String getProtocolRequestCode();

	/**
	 * @return points
	 */
	List<BigDecimal> getPointList();

	/**
	 * @return total point count
	 */
	BigDecimal getTotalPointCount();

	/**
	 * @return scoring level
	 */
	Integer getScoringLevel();

	/* Permissions  */

	/**
	 * @return customer scoring reference protocol request viewing permission level
	 */
	BCnPermissionLevel getProtocolRequestViewingPermissionLevel();

}
