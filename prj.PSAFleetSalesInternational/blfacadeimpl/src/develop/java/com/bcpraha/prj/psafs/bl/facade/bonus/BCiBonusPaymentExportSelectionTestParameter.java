package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiBonusPaymentExportSelectionTestParameter}
 * </p>
 * <p>
 * Description: bonus payment selection test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/6/2022 5:49 PM
 */
public interface BCiBonusPaymentExportSelectionTestParameter
		extends BCiExpectedExceptionsProvider<BCiBonusPaymentExportSelectionExpectedExceptions> {

	/**
	 * @return customer identifier
	 */
	BCcDataId getCustomerId();

	/**
	 * @return protocol identifier
	 */
	BCcDataId getProtocolId();

	/**
	 * @return bonus identifier
	 */
	BCcDataId getBonusId();

	/**
	 * @return data filter
	 */
	BCiDataFilterITO<?> getDataFilter();

	/**
	 * @return count
	 */
	Integer getExpectedBonusPaymentExportSelectionCount();

}
