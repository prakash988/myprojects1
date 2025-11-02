package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationState;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationQueryTestParameter}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.12.2020 14:55
 */
public interface BCiProtocolSolicitationQueryTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets frr brs number.
	 *
	 * @return the frr brs number
	 */
	String getFrrBrsNumber();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets country iso 2 code.
	 *
	 * @return the country iso 2 code
	 */
	String getCountryIso2Code();

	/**
	 * Gets psa brand.
	 *
	 * @return the psa brand
	 */
	BCnPsaBrand getPsaBrand();

	/**
	 * Gets solicitation state.
	 *
	 * @return the solicitation state
	 */
	BCnSolicitationState getSolicitationState();

	/**
	 * Is success expected boolean.
	 *
	 * @return the boolean
	 */
	boolean isSuccessExpected();

	/**
	 * Gets protocol request solicitation count.
	 *
	 * @return the protocol request solicitation count
	 */
	int getExpectedProtocolRequestSolicitationCount();

	/**
	 * Gets expected exception.
	 *
	 * @return exception expected exception
	 */
	Class<?> getExpectedException();

}
