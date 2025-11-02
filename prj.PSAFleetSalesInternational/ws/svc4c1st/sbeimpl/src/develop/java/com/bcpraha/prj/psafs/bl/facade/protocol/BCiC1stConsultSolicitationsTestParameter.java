package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;

/**
 * <p>
 * Title: {@link BCiC1stConsultSolicitationsTestParameter}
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
public interface BCiC1stConsultSolicitationsTestParameter extends BCiCommonTestParameter {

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
	 * Gets external c1st customer ident
	 *
	 * @return external c1st customer ident
	 */
	String getExternalC1stCustomerIdent();

	/**
	 * Gets country iso 2 code.
	 *
	 * @return the country iso 2 code
	 */
	String getCountryIso2Code();

	/**
	 * Gets stellantis brand
	 *
	 * @return stellantis brand
	 */
	BCnStellantisBrand getStellantisBrand();

	/**
	 * Gets protocol request state
	 *
	 * @return protocol request state
	 */
	BCnProtocolRequestState getProtocolRequestState();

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
