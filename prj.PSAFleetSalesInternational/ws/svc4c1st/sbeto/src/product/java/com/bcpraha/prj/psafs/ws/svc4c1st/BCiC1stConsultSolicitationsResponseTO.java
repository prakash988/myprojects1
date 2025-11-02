package com.bcpraha.prj.psafs.ws.svc4c1st;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;

/**
 * <p>
 * Title: {@link BCiC1stConsultSolicitationsResponseTO}
 * </p>
 * <p>
 * Description: C1ST Consult Solicitations Response TO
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
public interface BCiC1stConsultSolicitationsResponseTO extends BCiC1stCommonResponseTO, BCiOutputDataObject {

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
	 * Gets profitability study list
	 *
	 * @return profitability study list
	 */
	List<BCiC1stProtocolRequestSolicitationTO> getProfitabilityStudyList();

	/**
	 * @return boolean
	 */
	boolean isPartialResponse();

}
