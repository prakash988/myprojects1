package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiPromoCodeFacadeTestParameter}
 * </p>
 * <p>
 * Description: promo code facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:18 AM
 */
public interface BCiPromoCodeFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return promo code group test parameter
	 */
	BCiPromoCodeGroupTestParameter getPromoCodeGroupTestParameter();

	/**
	 * @return promo code test parameter
	 */
	BCiPromoCodeTestParameter getPromoCodeTestParameter();
}
