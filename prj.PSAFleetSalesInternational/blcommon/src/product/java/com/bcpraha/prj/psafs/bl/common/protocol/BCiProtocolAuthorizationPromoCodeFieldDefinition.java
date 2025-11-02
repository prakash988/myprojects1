package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationPromoCodeFieldDefinition}
 * </p>
 * <p>
 * Description: The protocol authorization promo code field definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 15.10.2021 8:01
 */
public interface BCiProtocolAuthorizationPromoCodeFieldDefinition {

	/**
	 * @return the field identification
	 */
	String getFieldIdent();

	/**
	 * @return the identifier of the promo code
	 */
	BCcDataId getPromoCodeId();

	/**
	 * @return the restriction value type
	 */
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

}
