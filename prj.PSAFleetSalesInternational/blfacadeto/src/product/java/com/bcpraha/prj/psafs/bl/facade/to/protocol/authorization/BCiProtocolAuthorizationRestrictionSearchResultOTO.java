package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionSearchResultOTO}
 * </p>
 * <p>
 * Description: Protocol authorization restriction search result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.11.2021 12:12
 */
@PlTO
public interface BCiProtocolAuthorizationRestrictionSearchResultOTO extends BCiOutputDataObject {

	/**
	 * @return protocol authorization restriction id
	 */
	@NotNull
	BCcDataId getProtocolAuthorizationRestrictionId();

	/**
	 * @return the field identification
	 */
	String getFieldIdent();

	/**
	 * @return the restriction value type
	 */
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return record position in result set
	 */
	@Valid
	BCiRecordPositionInResultSetOTO getRecordPositionInResultSet();

}
