package com.bcpraha.prj.sdsc.bl.core.session;

import java.io.Serializable;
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
 * Title: {@link BCcSessionUserContext}
 * </p>
 * <p>
 * Description: Session user context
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
 * @date 30.8.2013 10:17:39
 */
public class BCcSessionUserContext implements BCiSessionUserContext, Serializable {

	private final BCnApplicationModule applicationModule;
	private final BCnUserRole userRole;
	private final BCcDataId departmentId;
	private final BCnDepartment department;
	private final BCcDataId mandantId;
	private final BCnMandant mandant;
	private final BCnApplicationModule module;
	private final BCcDataId dealerId;
	private final BCcDataId salesmanId;
	private final BCcDataId emulatedSalesmanId;
	private final Set<BCcDataId> managedRegionIdSet;
	private final Set<BCcDataId> managedDistrictIdSet;
	private final boolean lastAgreementAccepted;
	private final Locale locale;
	private final TimeZone timeZone;
	private final BCiSecurityManager securityManager;

	/**
	 * Constructs {@link BCcSessionUserContext}
	 *
	 * @param aApplicationModule the application module
	 * @param aUserRole User role
	 * @param aDepartmentId Identifier of the department
	 * @param aDepartment department
	 * @param aMandantId Identifier of the mandant
	 * @param aMandant Mandant
	 * @param aModule Module
	 * @param aDealerId Identifier of the dealer
	 * @param aSalesmanId Identifier of the salesman
	 * @param aEmulatedSalesmanId Identifier of the emulated salesman
	 * @param aManagedRegionIdSet set of the managed region ids
	 * @param aManagedDistrictIdSet set of the managed district ids
	 * @param aIsLastAgreementAccepted Indicates whether the last agreement was accepted
	 * @param aLocale Locale for given context
	 * @param aTimeZone Time zone for given context
	 * @param aSecurityManager Security manager
	 */
	public BCcSessionUserContext(
			BCnApplicationModule aApplicationModule,
			BCnUserRole aUserRole,
			BCcDataId aDepartmentId,
			BCnDepartment aDepartment,
			BCcDataId aMandantId,
			BCnMandant aMandant,
			BCnApplicationModule aModule,
			BCcDataId aDealerId,
			BCcDataId aSalesmanId,
			BCcDataId aEmulatedSalesmanId,
			Set<BCcDataId> aManagedRegionIdSet,
			Set<BCcDataId> aManagedDistrictIdSet,
			boolean aIsLastAgreementAccepted,
			Locale aLocale,
			TimeZone aTimeZone,
			BCiSecurityManager aSecurityManager) {

		super();
		applicationModule = aApplicationModule;
		userRole = aUserRole;
		departmentId = aDepartmentId;
		department = aDepartment;
		mandantId = aMandantId;
		mandant = aMandant;
		module = aModule;
		dealerId = aDealerId;
		salesmanId = aSalesmanId;
		emulatedSalesmanId = aEmulatedSalesmanId;
		managedRegionIdSet = aManagedRegionIdSet;
		managedDistrictIdSet = aManagedDistrictIdSet;
		lastAgreementAccepted = aIsLastAgreementAccepted;
		locale = aLocale;
		timeZone = aTimeZone;
		securityManager = aSecurityManager;
	}

	@Override
	public BCnApplicationModule getApplicationModule() {
		return applicationModule;
	}

	@Override
	public final BCnUserRole getUserRole() {
		return userRole;
	}

	@Override
	public BCcDataId getDepartmentId() {
		return departmentId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCnDepartment getDepartment() {
		return department;
	}

	@Override
	public final BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public final BCnMandant getMandant() {
		return mandant;
	}

	@Override
	public BCnApplicationModule getModule() {
		return module;
	}

	@Override
	public BCcDataId getDealerId() {
		return dealerId;
	}

	@Override
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	@Override
	public BCcDataId getEmulatedSalesmanId() {
		return emulatedSalesmanId;
	}

	@Override
	public Set<BCcDataId> getManagedRegionIdSet() {
		return managedRegionIdSet;
	}

	@Override
	public Set<BCcDataId> getManagedDistrictIdSet() {
		return managedDistrictIdSet;
	}

	@Override
	public boolean isLastAgreementAccepted() {
		return lastAgreementAccepted;
	}

	@Override
	public final Locale getLocale() {
		return locale;
	}

	@Override
	public final TimeZone getTimeZone() {
		return timeZone;
	}

	@Override
	public final BCiSecurityManager getSecurityManager() {
		return securityManager;
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
