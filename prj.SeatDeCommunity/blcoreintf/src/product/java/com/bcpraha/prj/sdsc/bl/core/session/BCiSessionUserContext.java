package com.bcpraha.prj.sdsc.bl.core.session;

import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionUserContext}
 * </p>
 * <p>
 * Description: Core session user context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 671 $
 */

public interface BCiSessionUserContext {

	/**
	 * Gets the application module
	 *
	 * @return the application module
	 */
	BCnApplicationModule getApplicationModule();

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * Gets identifier of the department
	 *
	 * @return identifier of the department
	 */
	BCcDataId getDepartmentId();

	/**
	 * Gets department
	 *
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * Gets identifier of the mandant
	 *
	 * @return identifier of the mandant
	 */
	BCcDataId getMandantId();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets the application module
	 *
	 * @return the application module
	 */
	BCnApplicationModule getModule();

	/**
	 * Gets identifier of the dealer
	 *
	 * @return identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * Gets identifier of the salesman
	 *
	 * @return identifier of the salesman
	 */
	BCcDataId getSalesmanId();

	/**
	 * Gets identifier of the emulated salesman id
	 *
	 * @return identifier of the emulated salesman
	 */
	BCcDataId getEmulatedSalesmanId();

	/**
	 * Gets set of region identifiers which the user can manage
	 *
	 * @return set of region identifiers; <code>null</code> stands for all regions
	 */
	Set<BCcDataId> getManagedRegionIdSet();

	/**
	 * Gets set of district identifiers which the user can manage
	 *
	 * @return set of district identifiers; <code>null</code> stands for all districts
	 */
	Set<BCcDataId> getManagedDistrictIdSet();

	/**
	 * Indicates whether the last agreement has been accepted or not
	 *
	 * @return <code>true</code> if the last agreement was accepted
	 */
	boolean isLastAgreementAccepted();

	/**
	 * Gets locale for the user context
	 *
	 * @return locale for the user context
	 */
	Locale getLocale();

	/**
	 * Gets time zone for the user context
	 *
	 * @return time zone for the user context
	 */
	TimeZone getTimeZone();

	/**
	 * Gets security manager
	 *
	 * @return security manager
	 */
	BCiSecurityManager getSecurityManager();

}
