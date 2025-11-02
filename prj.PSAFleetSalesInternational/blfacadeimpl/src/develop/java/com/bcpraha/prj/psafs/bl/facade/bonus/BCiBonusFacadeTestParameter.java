package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiBonusFacadeTestParameter}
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
 * @date 4/6/2022 1:46 PM
 */
public interface BCiBonusFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return bonus test parameter
	 */
	BCiBonusTestParameter getBonusTestParameter();

	/**
	 * @return bonus payment test parameter
	 */
	BCiBonusPaymentTestParameter getBonusPaymentTestParameter();

	/**
	 * @return bonus payment export selection test parameter
	 */
	BCiBonusPaymentExportSelectionTestParameter getBonusPaymentExportSelectionTestParameter();
}
