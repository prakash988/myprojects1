package com.bcpraha.prj.psafs.ws.svc4c1st;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;

/**
 * <p>
 * Title: {@link BCiC1stConsultSolicitationsRequestTO}
 * </p>
 * <p>
 * Description: C1ST Consult Solicitations Request TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.02.2023 13:08
 */
public interface BCiC1stConsultSolicitationsRequestTO extends BCiInputDataObject {

	/**
	 * Gets external dealer code
	 *
	 * @return external dealer code
	 */
	String getExternalDealerCode();

	/**
	 * Gets country iso 2 code
	 *
	 * @return country iso 2 code
	 */
	String getCountryIso2Code();

	/**
	 * Gets brand
	 *
	 * @return brand
	 */
	BCnStellantisBrand getBrand();

	/**
	 * Gets customer national ident
	 *
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets external c 1 st customer ident
	 *
	 * @return external c 1 st customer ident
	 */
	String getExternalC1stCustomerIdent();

	/**
	 * Gets created at start date
	 *
	 * @return created at start date
	 */
	Date getCreatedAtStartDate();

	/**
	 * Gets protocol request state
	 *
	 * @return protocol request state
	 */
	BCnProtocolRequestState getProtocolRequestState();

}
