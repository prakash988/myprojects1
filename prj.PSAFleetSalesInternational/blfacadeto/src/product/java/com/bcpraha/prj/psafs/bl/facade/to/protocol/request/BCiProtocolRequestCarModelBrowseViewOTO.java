package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelSelectionType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol request car model browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 4:47 PM
 */
@PlTO
public interface BCiProtocolRequestCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolRequestCarModelItemOTO> {

	/**
	 * @return car model selection type
	 */
	BCnProtocolCarModelSelectionType getCarModelSelectionType();

	/**
	 * @return protocol request valid since data
	 */
	@Valid
	@NotNull
	BCiProtocolRequestValidSinceDataOTO getValidSinceData();

	/**
	 * @return car model definition type
	 */
	BCnCarModelDefinitionType getCarModelDefinitionType();

	/* Action securities */

	/**
	 * @return the permission level for the protocol request car model list exporting
	 */
	BCnPermissionLevel getProtocolRequestCarModelListExportPermissionLevel();

	/**
	 * @return the permission level for the protocol request car model bulk approval
	 */
	BCnPermissionLevel getProtocolRequestCarModelBulkApprovalPermissionLevel();

	/**
	 * @return the permission level for the protocol request car model bulk rejection
	 */
	BCnPermissionLevel getProtocolRequestCarModelBulkRejectionPermissionLevel();

	/**
	 * @return the permission level for the car model adding
	 */
	BCnPermissionLevel getCarModelAddingPermissionLevel();

	/**
	 * @return the permission level for the car model list adding
	 */
	BCnPermissionLevel getCarModelListAddingPermissionLevel();

	/**
	 * @return the permission level for the car model creation
	 */
	BCnPermissionLevel getCarModelCreationPermissionLevel();

}
