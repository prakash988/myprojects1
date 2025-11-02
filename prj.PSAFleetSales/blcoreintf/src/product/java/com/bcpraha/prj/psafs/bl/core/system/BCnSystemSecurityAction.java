package com.bcpraha.prj.psafs.bl.core.system;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnSystemSecurityAction}
 * </p>
 * <p>
 * Description: System security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 939 $
 * @date 15.4.2014 19:12:18
 */
public enum BCnSystemSecurityAction implements BCiSecurityAction {

	CLEAN_DATABASE,
	CHANGE_USER_PASSWORD,
	VIEW_SYSTEM_CONTACT_PERSON_LIST,
	GENERATE_KAM_SALES_AREA_REPORT,
	GIVE_CONSENT_TO_PERSONAL_DATA_PROCESSING,
	WITHDRAW_CONSENT_TO_PERSONAL_DATA_PROCESSING,
	VIEW_EXTERNAL_BANK_PRODUCT_LIST,
	EXPORT_EXTERNAL_BANK_PRODUCT_LIST

}
