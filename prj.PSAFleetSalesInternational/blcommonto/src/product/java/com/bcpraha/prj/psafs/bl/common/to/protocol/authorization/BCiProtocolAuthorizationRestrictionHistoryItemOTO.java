package com.bcpraha.prj.psafs.bl.common.to.protocol.authorization;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionHistoryItemOTO}
 * </p>
 * <p>
 * Description: the protocol authorization restriction history item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 16:51:00
 */
@BlTO
@PlTO(idProperty = "protocolAuthorizationRestrictionHistoryId")
public interface BCiProtocolAuthorizationRestrictionHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the protocol authorization restriction history
	 */
	BCcDataId getProtocolAuthorizationRestrictionHistoryId();

	/**
	 * @return restriction value
	 */
	BigDecimal getRestrictionValue();

	/**
	 * @return restriction type
	 */
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

}
