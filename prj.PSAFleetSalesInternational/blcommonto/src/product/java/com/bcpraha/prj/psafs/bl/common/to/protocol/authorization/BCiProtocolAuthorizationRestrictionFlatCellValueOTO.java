package com.bcpraha.prj.psafs.bl.common.to.protocol.authorization;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionFlatCellValueOTO}
 * </p>
 * <p>
 * Description: The protocol authorization restriction cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 12.10.2021 12:36
 */
@BlTO
public interface BCiProtocolAuthorizationRestrictionFlatCellValueOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the protocol authorization restriction (value)
	 */
	BCcDataId getProtocolAuthorizationRestrictionId();

	/**
	 * @return the identifier of the protocol authorization car model
	 */
	BCcDataId getProtocolAuthorizationCarModelId();

	/**
	 * @return the identifier of the promo code
	 */
	BCcDataId getPromoCodeId();

	/**
	 * @return the restriction value type
	 */
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return the restriction value
	 */
	BigDecimal getRestrictionValue();

	/**
	 * @return true if the conflict is indicated
	 */
	boolean isConflict();

	/**
	 * @return true if the last imported ended with an error for this cell
	 */
	boolean isImportError();

	/**
	 * @return the change date
	 */
	Date getChangeDate();

}
