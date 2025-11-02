package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudyProtocolDataQueryErrorCode;

/**
 * <p>
 * Title: {@link BCcQueryProfitabilityStudyProtocolDataTestParameter}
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
 * @date 28.07.2021 10:47
 */
public class BCcQueryProfitabilityStudyProtocolDataTestParameter implements BCiQueryProfitabilityStudyProtocolDataTestParameter {

	private final BCnPsaBrand psaBrand;
	private final String customerCode;
	private final String protocolCode;
	private final Set<BCnProfitabilityStudyProtocolDataQueryErrorCode> errorCodeSet;

	/**
	 * @param aPsaBrand PSA brand
	 * @param aCustomerCode customer code
	 * @param aProtocolCode protocol code
	 * @param aErrorCodeSet expected exception
	 */
	public BCcQueryProfitabilityStudyProtocolDataTestParameter(
			BCnPsaBrand aPsaBrand,
			String aCustomerCode,
			String aProtocolCode,
			Set<BCnProfitabilityStudyProtocolDataQueryErrorCode> aErrorCodeSet) {
		psaBrand = aPsaBrand;
		customerCode = aCustomerCode;
		protocolCode = aProtocolCode;
		errorCodeSet = aErrorCodeSet;
	}

	@Override
	public BCnPsaBrand getBrand() {
		return psaBrand;
	}

	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	@Override
	public Set<BCnProfitabilityStudyProtocolDataQueryErrorCode> getErrorCodeSet() {
		return errorCodeSet;
	}

}
