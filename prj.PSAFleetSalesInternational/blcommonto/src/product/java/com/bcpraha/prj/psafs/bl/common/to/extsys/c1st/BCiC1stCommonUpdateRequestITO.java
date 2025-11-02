package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiC1stCommonUpdateRequestITO}
 * </p>
 * <p>
 * Description: C1st Common Update Request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2022 11:08
 */
public interface BCiC1stCommonUpdateRequestITO extends BCiInputDataObject {

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets country code.
	 *
	 * @return the country code
	 */
	String getCountryCode();

	/**
	 * Gets user ident.
	 *
	 * @return the user ident
	 */
	String getUserIdent();
}
