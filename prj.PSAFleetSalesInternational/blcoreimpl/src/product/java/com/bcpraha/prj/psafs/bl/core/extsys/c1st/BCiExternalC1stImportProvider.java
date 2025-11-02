package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCiExternalC1stImportProvider}
 * </p>
 * <p>
 * Description: C1st import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2022 14:22
 */
public interface BCiExternalC1stImportProvider {

	/**
	 * Imports new customer
	 *
	 * @param aSessionUser session user
	 * @param aMarketEO market
	 * @param aCustomerDataOTO customer data OTO
	 * @return customer
	 */
	BCcCustomerEO importNewCustomer(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			BCiExternalC1stCustomerDataOTO aCustomerDataOTO);

	/**
	 * @param aSessionUser session user
	 * @param aCustomerEO customer EO
	 * @param aCustomerDataOTO customer data OTO
	 * @return customer
	 */
	BCcCustomerEO importCustomerData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiExternalC1stCustomerDataOTO aCustomerDataOTO);

	/**
	 * Normalizes the customer national identification
 	 * @param aMarketEO the market
	 * @param aCustomerNationalIdent the original customer national identification
	 * @return Normalized the customer national identification
	 */
	String normalizeCustomerNationalIdent(BCcMarketEO aMarketEO, String aCustomerNationalIdent);

}
