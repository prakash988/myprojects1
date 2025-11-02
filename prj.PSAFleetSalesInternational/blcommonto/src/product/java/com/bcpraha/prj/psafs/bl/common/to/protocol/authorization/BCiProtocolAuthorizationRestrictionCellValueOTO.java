package com.bcpraha.prj.psafs.bl.common.to.protocol.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionCellValueOTO}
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
@PlTO
public interface BCiProtocolAuthorizationRestrictionCellValueOTO extends BCiBigDecimalCellValueOTO {

	/**
	 * @return the identifier of the protocol authorization restriction (value)
	 */
	BCcDataId getProtocolAuthorizationRestrictionId();

	/**
	 * @return the restriction value type
	 */
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return true if the conflict is indicated
	 */
	boolean isConflict();

	/**
	 * @return true if the last imported ended with an error for this cell
	 */
	boolean isImportError();

	/**
	 * @return viewing permission
	 */
	BCnPermissionLevel getViewProtocolAuthorizationRestriction();

}
