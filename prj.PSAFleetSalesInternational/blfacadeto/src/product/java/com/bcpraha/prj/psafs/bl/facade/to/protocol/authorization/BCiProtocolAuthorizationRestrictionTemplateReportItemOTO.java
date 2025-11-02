package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: protocol authorization restriction template report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/20/2021 1:36 PM
 */
public interface BCiProtocolAuthorizationRestrictionTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the restriction value type
	 */
	@NotNull
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return value
	 */
	BigDecimal getRestrictionValue();

	/**
	 * @return promo code id
	 */
	BCcDataId getPromoCodeId();
}
