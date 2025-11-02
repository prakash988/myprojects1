package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcPromoCodeFacadeTestParameter}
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
 * @date 8/26/2020 9:39 AM
 */
public class BCcPromoCodeFacadeTestParameter extends BCcCommonTestParameter implements BCiPromoCodeFacadeTestParameter {

	private final BCiPromoCodeGroupTestParameter promoCodeGroupTestParameter;
	private final BCiPromoCodeTestParameter promoCodeTestParameter;

	/**
	 * Constructs {@link BCcPromoCodeFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aPromoCodeGroupTestParameter promo code group test parameter
	 * @param aPromoCodeTestParameter promo code test parameter
	 */
	public BCcPromoCodeFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiPromoCodeGroupTestParameter aPromoCodeGroupTestParameter,
			BCiPromoCodeTestParameter aPromoCodeTestParameter) {
		super(aUserTestParameter);
		promoCodeGroupTestParameter = aPromoCodeGroupTestParameter;
		promoCodeTestParameter = aPromoCodeTestParameter;
	}

	@Override
	public BCiPromoCodeGroupTestParameter getPromoCodeGroupTestParameter() {
		return promoCodeGroupTestParameter;
	}

	@Override
	public BCiPromoCodeTestParameter getPromoCodeTestParameter() {
		return promoCodeTestParameter;
	}
}
