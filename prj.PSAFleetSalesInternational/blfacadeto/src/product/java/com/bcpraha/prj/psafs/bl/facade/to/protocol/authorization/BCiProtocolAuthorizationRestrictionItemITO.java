package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionItemITO}
 * </p>
 * <p>
 * Description: protocol authorization discount template report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/21/2021 1:11 PM
 */
public interface BCiProtocolAuthorizationRestrictionItemITO extends BCiOutputDataObject {

	/**
	 * @return the promo code id
	 */
	@NotNull
	BCcDataId getPromoCodeId();

	/**
	 * @return the restriction value type
	 */
	@NotNull
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return restriction value
	 */
	BigDecimal getRestrictionValue();
}
