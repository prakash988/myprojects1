package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: protocol authorization promo code template report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/1/2021 10:39 AM
 */
public interface BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the promo code
	 */
	BCcDataId getPromoCodeId();

	/**
	 * @return the promo code
	 */
	String getPromoCode();

	/**
	 * @return the valid since
	 */
	String getValidSince();

	/**
	 * @return the valid until
	 */
	String getValidUntil();

	/**
	 * @return indicates if exists similar promo code with same promo code but different valid since/until
	 */
	boolean isSimilar();
}
