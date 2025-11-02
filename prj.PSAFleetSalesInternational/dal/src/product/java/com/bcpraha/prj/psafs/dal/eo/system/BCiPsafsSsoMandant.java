package com.bcpraha.prj.psafs.dal.eo.system;

import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoMandant;

/**
 * <p>
 * Title: {@link BCiPsafsSsoMandant}
 * </p>
 * <p>
 * Description: Psafs SSO mandant
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.11.2020 0:03
 */
public interface BCiPsafsSsoMandant extends BCiPsaSsoMandant {

	/**
	 * @return mandant
	 */
	BCcMandantEO getMandant();

}
