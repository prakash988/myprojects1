package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stCustomerRequestITO}
 * </p>
 * <p>
 * Description: External c1st customer request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2022 11:55
 */
public interface BCiC1stCustomerRequestITO extends BCiInputDataObject {

	/**
	 * Gets brand code.
	 *
	 * @return the brand code
	 */
	String getBrandCode();

	/**
	 * Gets country iso 2 code.
	 *
	 * @return the country iso 2 code
	 */
	String getCountryIso2Code();

	/**
	 * Gets external customer ident.
	 *
	 * @return the external customer ident
	 */
	String getExternalCustomerIdent();

	/**
	 * Gets user ident.
	 *
	 * @return the user ident
	 */
	String getUserIdent();

}
