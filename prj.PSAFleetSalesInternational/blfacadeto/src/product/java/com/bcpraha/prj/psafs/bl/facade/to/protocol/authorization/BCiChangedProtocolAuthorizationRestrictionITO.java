package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedProtocolAuthorizationRestrictionITO}
 * </p>
 * <p>
 * Description: The changed protocol authorization discount ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.10.2021 17:33
 */
@PlTO
public interface BCiChangedProtocolAuthorizationRestrictionITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the protocol authorization restriction
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE)
	BCcDataId getProtocolAuthorizationRestrictionId();

	/**
	 * @return the restriction value
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_NULLABLE)
	BigDecimal getRestrictionValue();

}
