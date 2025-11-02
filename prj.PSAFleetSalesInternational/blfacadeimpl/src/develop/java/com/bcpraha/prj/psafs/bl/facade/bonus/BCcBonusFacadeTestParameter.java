package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcBonusFacadeTestParameter}
 * </p>
 * <p>
 * Description: bonus facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/6/2022 1:48 PM
 */
public class BCcBonusFacadeTestParameter extends BCcCommonTestParameter implements BCiBonusFacadeTestParameter{

	private final BCiBonusTestParameter bonusTestParameter;
	private final BCiBonusPaymentTestParameter bonusPaymentTestParameter;
	private final BCiBonusPaymentExportSelectionTestParameter bonusPaymentExportSelectionTestParameter;

	/**
	 * Constructs {@link BCcBonusFacadeTestParameter}
	 *
	 * @param aUser user test parameter
	 * @param aBonusTestParameter bonus test parameter
	 * @param aBonusPaymentTestParameter bonus payment test parameter
	 * @param aBonusPaymentExportSelectionTestParameter bonus payment export selection test parameter
	 */
	public BCcBonusFacadeTestParameter(
			BCiUserTestParameter aUser,
			BCiBonusTestParameter aBonusTestParameter,
			BCiBonusPaymentTestParameter aBonusPaymentTestParameter,
			BCiBonusPaymentExportSelectionTestParameter aBonusPaymentExportSelectionTestParameter) {

		super(aUser);
		this.bonusTestParameter = aBonusTestParameter;
		this.bonusPaymentTestParameter = aBonusPaymentTestParameter;
		this.bonusPaymentExportSelectionTestParameter = aBonusPaymentExportSelectionTestParameter;
	}

	@Override
	public BCiBonusTestParameter getBonusTestParameter() {
		return this.bonusTestParameter;
	}

	@Override
	public BCiBonusPaymentTestParameter getBonusPaymentTestParameter() {
		return this.bonusPaymentTestParameter;
	}

	@Override
	public BCiBonusPaymentExportSelectionTestParameter getBonusPaymentExportSelectionTestParameter() {
		return this.bonusPaymentExportSelectionTestParameter;
	}
}
