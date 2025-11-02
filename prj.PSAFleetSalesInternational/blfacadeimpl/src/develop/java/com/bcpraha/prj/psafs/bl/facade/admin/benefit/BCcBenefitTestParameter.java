package com.bcpraha.prj.psafs.bl.facade.admin.benefit;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcBenefitTestParameter}
 * </p>
 * <p>
 * Description: Benefit test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 28/05/2021 09:33
 */
public class BCcBenefitTestParameter extends BCcCommonTestParameter implements BCiBenefitTestParameter {
	private final BCcDataId benefitId;
	private final String benefitName;
	private final BCcDataId marketId;
	private final Integer expectedBenefitCount;
	private final BCiBenefitExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcBenefitTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aBenefitId Benefit id
	 * @param aBenefitName Benefit name
	 * @param aMarketId market id
	 * @param aExpectedBenefitCount expected Benefit count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcBenefitTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aBenefitId,
			String aBenefitName,
			BCcDataId aMarketId,
			int aExpectedBenefitCount,
			BCiBenefitExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		benefitId = aBenefitId;
		benefitName = aBenefitName;
		marketId = aMarketId;
		expectedBenefitCount = aExpectedBenefitCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getBenefitId() {
		return benefitId;
	}

	@Override
	public String getBenefitName() {
		return benefitName;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public int getExpectedBenefitCount() {
		return expectedBenefitCount;
	}

	@Override
	public BCiBenefitExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
