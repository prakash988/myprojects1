package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiBonusPaymentTestParameter}
 * </p>
 * <p>
 * Description: bonus payment test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/12/2022 2:14 PM
 */
public interface BCiBonusPaymentTestParameter extends BCiExpectedExceptionsProvider<BCiBonusPaymentExpectedExceptions> {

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
	Integer getExpectedBonusPaymentCount();
}
