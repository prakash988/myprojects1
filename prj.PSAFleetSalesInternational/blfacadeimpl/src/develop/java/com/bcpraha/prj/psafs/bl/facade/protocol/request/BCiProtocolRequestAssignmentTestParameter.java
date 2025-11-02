package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolRequestAssignmentTestParameter}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2021 12:58
 */
public interface BCiProtocolRequestAssignmentTestParameter {

	/**
	 * Gets protocol request id.
	 *
	 * @return the protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * Gets protocol type id.
	 *
	 * @return the protocol type id
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * Gets promo code id list.
	 *
	 * @return the promo code id list
	 */
	List<BCcDataId> getPromoCodeIdList();

	/**
	 * @return is modification success expected
	 */
	boolean isModificationSuccessExpected();

	/**
	 * Gets expected exceptions.
	 *
	 * @return the expected exceptions
	 */
	BCiProtocolRequestAssignmentExpectedExceptions getExpectedExceptions();
}
