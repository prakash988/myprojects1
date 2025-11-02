package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudyProtocolDataQueryErrorCode;

/**
 * <p>
 * Title: {@link BCiQueryProfitabilityStudyProtocolDataTestParameter}
 * </p>
 * <p>
 * Description: Query Profitability Study Protocol Data Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author hynek.noll
 * @date 28.07.2021 10:45
 */
public interface BCiQueryProfitabilityStudyProtocolDataTestParameter {

	/**
	 * @return PSA brand
	 */
	BCnPsaBrand getBrand();

	/**
	 * @return customer code string
	 */
	String getCustomerCode();

	/**
	 * @return protocol code string
	 */
	String getProtocolCode();

	/**
	 * Gets error code set.
	 *
	 * @return the error code set
	 */
	Set<BCnProfitabilityStudyProtocolDataQueryErrorCode> getErrorCodeSet();
}
