package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelReferenceType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiSelectableItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelDiscountReferenceItemOTO}
 * </p>
 * <p>
 * Description: Protocol mass modification car model discount reference item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.09.2024 10:13
 */
@BlTO
@PlTO(idProperty = "referenceCarModelId")
public interface BCiProtocolMassModificationCarModelDiscountReferenceItemOTO extends BCiSelectableItemOTO {

	/**
	 * @return reference car model id
	 */
	BCcDataId getReferenceCarModelId();

	/**
	 * @return reference type
	 */
	BCnProtocolMassModificationCarModelReferenceType getReferenceType();

	/**
	 * @return discount
	 */
	BCiBigDecimalCellValueOTO getDiscount();

	/* HPTASK simon.kohout 23.09.2024 10:15 add fields */

	/* Permissions */

	/**
	 * @return selection modification permission level
	 */
	BCnPermissionLevel getSelectionModificationPermissionLevel();

}
