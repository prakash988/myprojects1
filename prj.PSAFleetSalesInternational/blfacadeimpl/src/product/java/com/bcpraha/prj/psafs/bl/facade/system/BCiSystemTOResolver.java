package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnOwnerAssignmentFilterType;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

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
 * @version $Rev$
 * @date 25. 1. 2014 18:39:12
 */
public interface BCiSystemTOResolver {

	/**
	 * Gets available market list
	 *
	 * @param aMarketCondition the market condition
	 * @param aExcludeInternationalMarket available market
	 * @return available market list
	 */
	List<BCcMarketEO> getAvailableMarketList(
			BCiMarketCondition aMarketCondition,
			boolean aExcludeInternationalMarket);

	/**
	 * Gets available market (key/value) list
	 *
	 * @param aMarketCondition the market condition
	 * @param aExcludeInternationalMarket available market
	 * @return available market list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketKeyValueList(
			BCiMarketCondition aMarketCondition,
			boolean aExcludeInternationalMarket);

	/**
	 * Gets available market name key value list
	 *
	 * @param aMarketCondition the session user
	 * @param aExcludeInternationalMarket available market
	 * @return market name list (keyValueOTO - name-name)
	 */
	List<BCiKeyValueOTO<String, String>> getAvailableMarketNameList(BCiMarketCondition aMarketCondition, boolean aExcludeInternationalMarket);

	/**
	 * Available mandant list
	 *
	 * @param aMarketMandantCondition the session user
	 * @param aMarketId the market id
	 * @return available mandant list
	 */
	List<BCnMandant> getAvailableMandantList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId);

	/**
	 * Gets available mandant (key/value) list
	 *
	 * @param aMarketMandantCondition the session user
	 * @param aMarketId the market id
	 * @return available mandant list
	 */
	List<BCiMandantKeyValueOTO> getAvailableMandantKeyValueList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId);

	/**
	 * Gets available payment term lead time type list
	 *
	 * @param aMarketCondition market condition
	 * @return available payment term lead time type list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePaymentTermLeadTimeTypeList(BCiMarketCondition aMarketCondition);

	/**
	 * Gets available sales area name key value list
	 *
	 * @param aMarketMandantCondition the session user
	 * @param aSalesAreaTypeCollection the sales area type
	 * @return market name list (keyValueOTO - name-name)
	 */
	List<BCiKeyValueOTO<String, String>> getAvailableSalesAreaNameList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnSalesAreaType> aSalesAreaTypeCollection);

	/**
	 * Gets available kam district name key value list
	 *
	 * @param aMarketCondition the session user
	 * @return market name list (keyValueOTO - name-name)
	 */
	List<BCiKeyValueOTO<String, String>> getAvailableKamDistrictNameList(BCiMarketCondition aMarketCondition);

	/**
	 * Gets sales area assigment list
	 *
	 * @param <T> Target class type
	 * @param aMarketMandantId market mandant id
	 * @param aSalesAreaTypeCollection the sales area type filter
	 * @param aBusinessTypeCollection the business type filter
	 * @param aIncludeUserRole Indicates whether the user role is added to the user display name
	 * @param aSearchPattern search pattern
	 * @return sales area assigment list
	 */
	<T extends BCiAreaAssigmentOTO> List<T> getSalesAreaAssigmentList(
			BCcDataId aMarketMandantId,
			Collection<BCnSalesAreaType> aSalesAreaTypeCollection,
			Collection<BCnDealerBusinessType> aBusinessTypeCollection,
			boolean aIncludeUserRole,
			String aSearchPattern);

	/**
	 * Gets sales area assigment
	 *
	 * @param aSalesAreaEO the sales area
	 * @param aIncludeUserRole Indicates whether the user role is added to the user display name
	 * @return sales area assigment
	 */
	BCiSalesAreaAssigmentOTO getSalesAreaAssigment(BCcSalesAreaEO aSalesAreaEO, boolean aIncludeUserRole);

	/**
	 * Gets the sales area responsible user the most relevant user role
	 *
	 * @param aUserRoleCollection user role collection
	 * @param aMarketEO market EO
	 * @return relevant user role
	 */
	BCnUserRole getSalesAreaResponsibleUserRelevantUserRole(
			Collection<BCcUserRoleEO> aUserRoleCollection,
			BCcMarketEO aMarketEO);

	/**
	 * Gets kam district assigment list
	 *
	 * @param <T> The target type
	 * @param aMarketId market id
	 * @param aIncludeUserRole Indicates whether the user role is added to the user display name
	 * @param aSearchPattern Search Pattern
	 * @return kam district assigment list
	 */
	<T extends BCiAreaAssigmentOTO> List<T> getKamDistrictAssigmentList(
			BCcDataId aMarketId,
			boolean aIncludeUserRole,
			String aSearchPattern);

	/**
	 * Gets kam district assigment
	 *
	 * @param aKamDistrictEO kam district
	 * @param aIncludeUserRole Indicates whether the user role is added to the user display name
	 * @return the kam district assigment
	 */
	BCiKamDistrictAssigmentOTO getKamDistrictAssigment(BCcKamDistrictEO aKamDistrictEO, boolean aIncludeUserRole);

	/**
	 * Gets the KAM district responsible user the most relevant user role
	 *
	 * @param aUserRoleCollection user role collection
	 * @param aMarketEO market EO
	 * @return KAM relevant user role
	 */
	BCnUserRole getKamDistrictResponsibleUserRelevantUserRole(
			Collection<BCcUserRoleEO> aUserRoleCollection,
			BCcMarketEO aMarketEO);

	/**
	 * @param aSessionUser session user
	 * @param aOwnerAssignmentFilterITO @return filter
	 * @param aUseDefault use default
	 * @return filter
	 */
	BCiOwnerAssignmentFilterOTO getOwnerAssignmentFilter(
			BCiSessionUser aSessionUser,
			BCiOwnerAssignmentFilterITO aOwnerAssignmentFilterITO,
			boolean aUseDefault);

	/**
	 * @param aSessionUser session user
	 * @return filter list
	 */
	List<BCiOwnerAssignmentFilterOTO> getAvailableOwnerAssignmentFilterList(BCiSessionUser aSessionUser);

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aOwnerAssignmentFilterType filter type
	 * @param aSearchPattern search pattern
	 * @return available owner area list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableOwnerAreaList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			String aSearchPattern);

	/**
	 * @return owner area type list
	 */
	List<BCnOwnerAreaType> getAvailableOwnerAreaTypeList();

	/**
	 * @param aOwnerAssignmentFilterType filter type
	 * @param aOwnerAreaId owner area
	 * @return owner area data
	 */
	BCiOwnerAreaData resolveOwnerAreaData(BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType, BCcDataId aOwnerAreaId);

	/**
	 * Finds the users according to the search pattern and the user roles
	 *
	 * @param aMarketId the identifier of the market
	 * @param aMandantId The identifier of the mandant
	 * @param aDealerIds The array of the dealers which are connected with searched users
	 * @param aIsConfidentialDataAccessible is confidential data accessible
	 * @param aUserRoleCollection the user role collection
	 * @param aActive Activity flag filter
	 * @param aIsResponsibleKamUser is responsible kam user
	 * @param aIsResponsibleZoneManagerUser is responsible zone manager user
	 * @param aIsResponsibleF2mUser is responsible f2m user
	 * @param aSearchPattern Search pattern
	 * @return the list of users
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> findUsers(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Boolean aIsResponsibleKamUser,
			Boolean aIsResponsibleZoneManagerUser,
			Boolean aIsResponsibleF2mUser,
			String aSearchPattern);

	/**
	 * Resolves the user role for the given mandant
	 *
	 * @param aMarketId The identifier of the market
	 * @param aMandantId The identifier of the mandant
	 * @param aUserEO the user
	 * @return the user role or <code>null</code>
	 */
	BCnUserRole resolveUserRole(BCcDataId aMarketId, BCcDataId aMandantId, BCcUserEO aUserEO);

	/**
	 * Resolves whether the user role exists for given mandant
	 *
	 * @param aMarketId The identifier of the market
	 * @param aUserEO the user
	 * @param aUserRoleCollection the list of user role collection
	 * @return <code>true</code> if the user role exists, <code>false</code> otherwise
	 */
	boolean resolveUserRoleExists(
			BCcDataId aMarketId,
			BCcUserEO aUserEO,
			Collection<BCnUserRole> aUserRoleCollection);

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
	 * @param aMarketId market id
	 * @return report data
	 */
	BCiKamSalesAreaReportDataOTO resolveKamSalesAreaReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	interface BCiOwnerAreaData {

		/**
		 * @return sales area id
		 */
		BCcDataId getSalesAreaId();

		/**
		 * @return kam district id
		 */
		BCcDataId getKamDistrictId();

		/**
		 * @return sales area type
		 */
		BCnOwnerAreaType getOwnerAreaType();

		/**
		 * @return owner area
		 */
		BCiLibraryItemEO getOwnerArea();

		/**
		 * @return mandant
		 */
		BCnMandant getMandant();

	}

}
