package com.bcpraha.prj.psafs.bl.facade.to.session;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPortletType}
 * </p>
 * <p>
 * Description: Portlet type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 12.6.2013 18:26:47
 */
@PlEnum(generateConstants = true)
public enum BCnPortletType {

	NEWS,
	TASKS,
	CONTACTS,
	CUSTOMERS,
	CUSTOMER_CONTRACTS,
	CUSTOMER_CURRENT_CONTRACT,
	CUSTOMER_USERS,
	CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATES,
	CUSTOMER_PERFORMANCE,
	RETAIL_CARS,
	CAR_BONUS_APPLICATIONS,
	SYSTEM_CONTACT_PERSONS

}
