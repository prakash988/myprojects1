package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelModificationResultOTO}
 * </p>
 * <p>
 * Description: The protocol request car model modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/24/2020 4:53 PM
 */
@PlTO
public interface BCiProtocolRequestCarModelModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return the protocol request data
	 */
	@Valid
	@NotNull
	BCiProtocolRequestDataOTO getProtocolRequestData();

	/**
	 * @return protocol request valid since data
	 */
	@Valid
	@NotNull
	BCiProtocolRequestValidSinceDataOTO getValidSinceData();

	/**
	 * @return the "current" for the protocol request car model browse view  If the current item was not changed, the method returns <code>null</code>
	 */
	@Valid
	BCiProtocolRequestCarModelItemOTO getCurrentProtocolRequestCarModelItem();

	/**
	 * @return message
	 */
	@Valid
	BCiMessageOTO getMessage();

	/**
	 * @return the permission level for the protocol request car model bulk approval
	 */
	BCnPermissionLevel getProtocolRequestCarModelBulkApprovalPermissionLevel();

	/**
	 * @return the permission level for the protocol request car model bulk rejection
	 */
	BCnPermissionLevel getProtocolRequestCarModelBulkRejectionPermissionLevel();

}
