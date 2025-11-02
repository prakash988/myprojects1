package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;

/**
 * <p>
 * Title: {@link BCiProtocolValidationResultOTO}
 * </p>
 * <p>
 * Description: Protocol validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 5. 10. 2020 22:20:20
 */
@PlTO
public interface BCiProtocolValidationResultOTO extends BCiOpportunityAwareOTO, BCiOutputDataObject {

	/**
	 * Indicates that the validation was successful
	 *
	 * @return <code>true</code> if the validation passed; <code>false</code> otherwise
	 */
	boolean isSuccess();

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * The message with the validation result if the validation was not successful
	 *
	 * @return message
	 */
	String getMessage();

	/**
	 * @return the protocol owner area (and responsible user)
	 */
	BCiAreaAssigmentOTO getProtocolOwnerArea();

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return default protocol state
	 */
	BCiProtocolStateOTO getProtocolState();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * @return tco code
	 */
	BCiKeyValueOTO<String, String> getTcoCode();

	/**
	 * @return ccb code
	 */
	BCiKeyValueOTO<String, String> getCashCcbCode();

	/**
	 * @return ccb code
	 */
	BCiKeyValueOTO<String, String> getLeaserCcbCode();

	/* Permissions */

	/**
	 * Indicates whether "is confidential" can be modified or not
	 *
	 * @return permission level for the "is confidential" modification
	 */
	BCnPermissionLevel getIsConfidentialFlagPermissionLevel();

	/**
	 * Indicates whether "tco code" can be modified or not
	 *
	 * @return permission level for the "tco code" modification
	 */
	BCnPermissionLevel getTcoCodePermissionLevel();

	/**
	 * Indicates whether "ccb code" can be modified or not
	 *
	 * @return permission level for the "ccb code" modification
	 */
	BCnPermissionLevel getCashCcbCodePermissionLevel();

	/**
	 * Indicates whether "ccb code" can be modified or not
	 *
	 * @return permission level for the "ccb code" modification
	 */
	BCnPermissionLevel getLeaserCcbCodePermissionLevel();

}
