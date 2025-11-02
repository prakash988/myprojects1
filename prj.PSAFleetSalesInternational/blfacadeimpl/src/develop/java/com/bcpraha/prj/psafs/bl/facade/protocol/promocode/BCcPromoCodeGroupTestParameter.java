package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcPromoCodeGroupTestParameter}
 * </p>
 * <p>
 * Description: promo code group test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:31 AM
 */
public class BCcPromoCodeGroupTestParameter implements BCiPromoCodeGroupTestParameter {

	private final BCcDataId promoCodeGroupId;
	private final BCcFilterBinaryCondition<?> promoCodeGroupFilterCondition;
	private final Integer expectedPromoCodeGroupCount;

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcPromoCodeGroupTestParameter}
	 *
	 * @param aPromoCodeGroupId promo code group
	 * @param aPromoCodeGroupFilterCondition the promo code group filter condition
	 * @param aExpectedPromoCodeGroupCount the expected promo code group count
	 * @param aExpectedExceptions the expected exception
	 */
	public BCcPromoCodeGroupTestParameter(
			BCcDataId aPromoCodeGroupId,
			BCcFilterBinaryCondition<?> aPromoCodeGroupFilterCondition,
			Integer aExpectedPromoCodeGroupCount,
			BCiExpectedExceptions aExpectedExceptions) {
		promoCodeGroupId = aPromoCodeGroupId;
		promoCodeGroupFilterCondition = aPromoCodeGroupFilterCondition;
		expectedPromoCodeGroupCount = aExpectedPromoCodeGroupCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getPromoCodeGroupId() {
		return promoCodeGroupId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getPromoCodeGroupFilterCondition() {
		return promoCodeGroupFilterCondition;
	}

	@Override
	public Integer getExpectedPromoCodeGroupCount() {
		return expectedPromoCodeGroupCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
