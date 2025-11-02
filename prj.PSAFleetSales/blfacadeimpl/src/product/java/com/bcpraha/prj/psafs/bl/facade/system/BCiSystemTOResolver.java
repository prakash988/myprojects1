package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiSystemTOResolver}
 * </p>
 * <p>
 * Description: System TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 25. 1. 2014 18:39:12
 * @version $Rev$
 */
public interface BCiSystemTOResolver {

	/**
	 * Finds the users according to the search pattern and the user roles
	 * 
	 * @param aMandantId The identifier of the mandant
	 * @param aDealerIds The array of the dealers which are connected with searched users
	 * @param aUserRoles Array of user roles
	 * @param aActive Activity flag filter
	 * @param aSalesAreaResponsibilityTypes the array of sales area responsibility types
	 * @param aSearchPattern Search pattern
	 * @return the list of users
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> findUsers(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			String aSearchPattern);

	/**
	 * Resolves the user role for the given mandant
	 * 
	 * @param aMandantId The identifier of the mandant
	 * @param aUserEO the user
	 * @return the user role or <code>null</code>
	 */
	BCnUserRole resolveUserRole(BCcDataId aMandantId, BCcUserEO aUserEO);

	/**
	 * Resolves whether the user role exists for given mandant
	 * 
	 * @param aMandantId The identifier of the mandant
	 * @param aUserEO the user
	 * @param aUserRoles the array of supported user roles
	 * @return <code>true</code> if the user role exists, <code>false</code> otherwise
	 */
	boolean resolveUserRoleExists(BCcDataId aMandantId, BCcUserEO aUserEO, BCnUserRole... aUserRoles);

	/**
	 * Generates the unique login name
	 * 
	 * @param aBaseLoginName the base login name
	 * @return the unique login name
	 */
	String generateUniqueLoginName(String aBaseLoginName);

	/**
	 * Changes the user password
	 * 
	 * @param aUserEO The user EO
	 * @param aPassword The password
	 */
	void changeUserPassword(BCcUserEO aUserEO, String aPassword);

	/**
	 * Resolves the list of financing types
	 * 
	 * @return the list of financing types
	 */
	List<BCiFinancingTypeOTO> resolveFinancingTypeList();

	/**
	 * Resolves system message
	 * 
	 * @param aSessionUser Session user
	 * @return system message or <code>null</code>
	 */
	BCiSystemMessageOTO resolveSystemMessage(BCiSessionUser aSessionUser);

	/**
	 * Resolve data for KAM sales area report
	 * 
	 * @param aSessionUser Session user
	 * @return report data
	 */
	BCiKamSalesAreaReportDataOTO resolveKamSalesAreaReportData(BCiSessionUser aSessionUser);

}
