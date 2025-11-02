package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiOmniProtocolConditionBusinessEndpointTestParameter}
 * </p>
 * <p>
 * Description: Omi Protocol Condition Business Endpoint Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 26.01.2023 8:25
 */
public interface BCiOmniProtocolConditionBusinessEndpointTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets country iso 2 code
	 *
	 * @return country iso 2 code
	 */
	String getCountryIso2Code();

	/**
	 * Gets stellantis brand
	 *
	 * @return stellantis brand
	 */
	BCnStellantisBrand getStellantisBrand();

	/**
	 * Gets external c 1 st customer ident
	 *
	 * @return external c 1 st customer ident
	 */
	String getExternalC1stCustomerIdent();

	/**
	 * Gets customer national ident
	 *
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets external dealer code
	 *
	 * @return external dealer code
	 */
	String getExternalDealerCode();

	/**
	 * @return boolean
	 */
	boolean isOnlyCarLinesRequired();

	/**
	 * Gets error set
	 *
	 * @return error set
	 */
	Set<String> getErrorSet();

	/**
	 * Gets expected exception
	 *
	 * @return expected exception
	 */
	Class<?> getExpectedException();
}
