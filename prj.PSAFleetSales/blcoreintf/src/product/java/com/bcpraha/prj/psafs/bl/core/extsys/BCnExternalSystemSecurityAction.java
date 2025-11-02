package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnExternalSystemSecurityAction}
 * </p>
 * <p>
 * Description: External System Security Action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2019 9:41
 */
public enum BCnExternalSystemSecurityAction implements BCiSecurityAction {

	IMPORT_EXTERNAL_ARCAD_DATA,
	IMPORT_EXTERNAL_DIALOG_DATA,
	IMPORT_EXTERNAL_ESSOR_DATA,
	IMPORT_EXTERNAL_PSA_SSO_DATA,
	IMPORT_EXTERNAL_PSA_BANK_DATA,
	IMPORT_EXTERNAL_PROFLEETS_DATA,
	IMPORT_EXTERNAL_AO_DATA,
	CHECK_EXTERNAL_IMPORT_DATA_RECEPTION,
	IMPORT_EXTERNAL_PV_DATA

}
