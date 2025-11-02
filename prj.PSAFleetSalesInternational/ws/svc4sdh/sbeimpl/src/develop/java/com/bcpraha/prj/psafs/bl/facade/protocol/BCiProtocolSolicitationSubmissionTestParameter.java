package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;
import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionErrorCode;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationSubmissionTestParameter}
 * </p>
 * <p>
 * Description: Protocol solicitation submission test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.12.2020 20:58
 */
public interface BCiProtocolSolicitationSubmissionTestParameter extends BCiCommonTestParameter {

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
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	String getPromoCode();

	/**
	 * Gets car model code list.
	 *
	 * @return the car model code list
	 */
	List<String> getCarModelCodeList();

	/**
	 * Gets error code set.
	 *
	 * @return the error code set
	 */
	Set<BCnSolicitationSubmissionErrorCode> getErrorCodeSet();

	/**
	 * @return exception
	 */
	Class<?> getExpectedException();

}
