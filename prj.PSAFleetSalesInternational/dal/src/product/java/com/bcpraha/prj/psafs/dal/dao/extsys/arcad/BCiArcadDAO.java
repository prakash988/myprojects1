package com.bcpraha.prj.psafs.dal.dao.extsys.arcad;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCiExternalArcadWebDacCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCiExternalArcadWebDacDealerItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorZoneEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadRegionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadWebDacReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadZoneEO;

/**
 * <p>
 * Title: {@link BCiArcadDAO}
 * </p>
 * <p>
 * Description: External Arcad DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2020 17:54
 */
public interface BCiArcadDAO extends BCiCommonDAO {

	/**
	 * Finds external arcad actor
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aRrdiNumber code actor
	 * @return external arcad actor
	 */
	BCcArcadActorEO findArcadActor(BCcDataId aMarketMandantId, String aRrdiNumber);

	/**
	 * Gets arcad actor
	 *
	 * @param aArcadActorId arcad actor id
	 * @param aLockMode lock mode
	 * @return arcad actor
	 */
	BCcArcadActorEO getArcadActor(BCcDataId aArcadActorId, LockMode aLockMode);

	/**
	 * External arcad actor
	 *
	 * @param aArcadActorEO external arcad actor
	 * @return external arcad actor
	 */
	BCcArcadActorEO insertArcadActor(BCcArcadActorEO aArcadActorEO);

	/**
	 * Gets a map of arcad actors and whether they have an existing relation with a customer
	 *
	 * @param aMarketMandantId Identifier of market mandant eo
	 * @param aActorTypeList allowed actor type list
	 * @param aTerminationDateFrom termination date from
	 * @param aTerminationDateTo termination date to
	 * @param aSearchPattern search pattern for fields: rrdi, name, shortcut, city, postal code, fiscal code
	 * @param aRecordCount max result count
	 * @return the result map
	 */
	Map<BCcArcadActorEO, Boolean> getArcadActorCustomerRelationActivityMap(
			BCcDataId aMarketMandantId,
			List<String> aActorTypeList,
			Date aTerminationDateFrom,
			Date aTerminationDateTo,
			String aSearchPattern,
			Integer aRecordCount);

	/**
	 * Gets a map of arcad actors and whether they have an existing relation with a central account
	 *
	 * @param aMarketMandantId Identifier of market mandant eo
	 * @param aActorTypeCollection allowed actor type list
	 * @param aSearchPattern search pattern for fields: rrdi, name, shortcut, city, postal code, fiscal code
	 * @param aRecordCount max result count
	 * @return the result map
	 */
	Map<BCcArcadActorEO, Boolean> getArcadActorCentralAccountRelationActivityMap(
			BCcDataId aMarketMandantId,
			Collection<String> aActorTypeCollection,
			String aSearchPattern,
			Integer aRecordCount);

	/**
	 * Gets arcad actor id list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aRefActorTypeCollection type collection
	 * @param aOnlyNewOrUpdatedDealers only new/updated actors
	 * @param aLastArcadActorId last arac actor id
	 * @param aRecordCount record count
	 * @return arcad actor id list
	 */
	List<BCcDataId> getArcadActorIdList(
			BCcDataId aMarketMandantId,
			Collection<String> aRefActorTypeCollection,
			boolean aOnlyNewOrUpdatedDealers,
			BCcDataId aLastArcadActorId,
			int aRecordCount);

	/**
	 * Finds arcad zone
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aZoneCode the zone code
	 * @param aRegionCode the region code
	 * @param aBusinessType business type
	 * @param aCreatedAt crated at
	 * @return arcad zone
	 */
	BCcArcadZoneEO findArcadZone(
			BCcDataId aMarketMandantId,
			String aZoneCode,
			String aRegionCode,
			String aBusinessType,
			Date aCreatedAt);

	/**
	 * Gets arcad zone
	 *
	 * @param aArcadZoneId arcad zone id
	 * @param aLockMode lock mode
	 * @return arcad zone
	 */
	BCcArcadZoneEO getArcadZone(BCcDataId aArcadZoneId, LockMode aLockMode);

	/**
	 * External arcad zone
	 *
	 * @param aArcadZoneEO external arcad zone
	 * @return external arcad zone
	 */
	BCcArcadZoneEO insertArcadZone(BCcArcadZoneEO aArcadZoneEO);

	/**
	 * Gets arcad region id list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aBusinessTypeCollection business type collection
	 * @param aOnlyNewOrUpdatedSalesAreas only new or updated zones
	 * @param aLastArcadZoneId last arcad region id
	 * @param aRecordCount record count
	 * @return arcad region id list
	 */
	List<BCcDataId> getArcadZoneIdList(
			BCcDataId aMarketMandantId,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Collection<String> aBusinessTypeCollection,
			boolean aOnlyNewOrUpdatedSalesAreas,
			BCcDataId aLastArcadZoneId,
			int aRecordCount);

	/**
	 * Finds arcad zone
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aRrdiNumber the rrdi number
	 * @return arcad zone
	 */
	BCcArcadWebDacReferenceEO findArcadWebDacReference(BCcDataId aMarketMandantId, String aRrdiNumber);

	/**
	 * External arcad webdac reference
	 *
	 * @param aArcadWebDacReferenceEO external arcad webdac reference
	 * @return external arcad webdac reference
	 */
	BCcArcadWebDacReferenceEO insertArcadWebDacReference(BCcArcadWebDacReferenceEO aArcadWebDacReferenceEO);

	/**
	 * Gets arcad actor id list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aIsWebDacDataConsistent is dealer/webdac data consistent (webDacNumber and OIC)
	 * @param aDealerExist dealer exists
	 * @param aLastWebDacReferenceId last webdac id
	 * @param aRecordCount record count
	 * @return arcad actor id list
	 */
	List<BCiExternalArcadWebDacDealerItemOTO> getExternalArcadWebDacDealerItemList(
			BCcDataId aMarketMandantId, Boolean aIsWebDacDataConsistent,
			Boolean aDealerExist,
			BCcDataId aLastWebDacReferenceId,
			int aRecordCount);

	/**
	 * Gets arcad actor id list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aIsWebDacDataConsistent is dealer/webdac data consistent (webDacNumber and OIC)
	 * @param aCentralAccountExists central account exists
	 * @param aLastWebDacReferenceId last webdac id
	 * @param aRecordCount record count
	 * @return arcad actor id list
	 */
	List<BCiExternalArcadWebDacCentralAccountItemOTO> getExternalArcadWebDacCentralAccountItemList(
			BCcDataId aMarketMandantId, Boolean aIsWebDacDataConsistent,
			Boolean aCentralAccountExists,
			BCcDataId aLastWebDacReferenceId,
			int aRecordCount);

	/**
	 * Finds arcad region
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aRegionCode region code
	 * @param aBusinessType business type
	 * @param aCreatedAt crated at
	 * @return arcad region
	 */
	BCcArcadRegionEO findArcadRegion(BCcDataId aMarketMandantId, String aRegionCode, String aBusinessType, Date aCreatedAt);

	/**
	 * Gets arcad region
	 *
	 * @param aArcadRegionId arcad region id
	 * @param aLockMode lock mode
	 * @return arcad region
	 */
	BCcArcadRegionEO getArcadRegion(BCcDataId aArcadRegionId, LockMode aLockMode);

	/**
	 * External arcad region
	 *
	 * @param aArcadRegionEO external arcad region
	 * @return external arcad region
	 */
	BCcArcadRegionEO insertArcadRegion(BCcArcadRegionEO aArcadRegionEO);

	/**
	 * Gets arcad region id list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aBusinessTypeCollection business type collection
	 * @param aOnlyNewOrUpdatedRegions only new or updated regions
	 * @param aLastArcadRegionId last arcad region id
	 * @param aRecordCount record count
	 * @return arcad region id list
	 */
	List<BCcDataId> getArcadRegionIdList(
			BCcDataId aMarketMandantId,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Collection<String> aBusinessTypeCollection,
			boolean aOnlyNewOrUpdatedRegions,
			BCcDataId aLastArcadRegionId,
			int aRecordCount);

	/**
	 * Finds arcad actor zone
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aRrdiNumber rrdi number
	 * @param aZoneCode the zone code
	 * @param aRegionCode the region code
	 * @param aNatureCode business type
	 * @param aCreatedAt crated at
	 * @return arcad actor zone
	 */
	BCcArcadActorZoneEO findArcadActorZone(
			BCcDataId aMarketMandantId,
			String aRrdiNumber,
			String aZoneCode,
			String aRegionCode,
			String aNatureCode,
			Date aCreatedAt);

	/**
	 * Gets arcad actorZone
	 *
	 * @param aArcadActorZoneId arcad actorZone id
	 * @param aLockMode lock mode
	 * @return arcad actorZone
	 */
	BCcArcadActorZoneEO getArcadActorZone(BCcDataId aArcadActorZoneId, LockMode aLockMode);

	/**
	 * External arcad actorZone
	 *
	 * @param aArcadActorZoneEO external arcad actorZone
	 * @return external arcad actorZone
	 */
	BCcArcadActorZoneEO insertArcadActorZone(BCcArcadActorZoneEO aArcadActorZoneEO);

	/**
	 * Gets arcad actor zones
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCodeNatureCollection code nature collection
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aOnlyUpdatedDealerAssignments only updated records
	 * @param aLastArcadActorZoneId last id
	 * @param aRecordCount record count
	 * @return arcad actor zones
	 */
	List<BCcDataId> getArcadActorZoneIdList(
			BCcDataId aMarketMandantId,
			Collection<String> aCodeNatureCollection,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			boolean aOnlyUpdatedDealerAssignments,
			BCcDataId aLastArcadActorZoneId,
			int aRecordCount);

	/**
	 * Gets arcad actor zone count
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aRrdiNumber rrdi number
	 * @param aCodeNature code nature
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @return arcad actor zone count
	 */
	Long getArcadActorZoneCount(
			BCcDataId aMarketMandantId,
			String aRrdiNumber,
			String aCodeNature,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate);

	/**
	 * Gets list of actor types
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aExcludedActorTypeCollection the collection of excluded actor types
	 * @return list of actor types
	 */
	List<String> getActorTypeList(BCcDataId aMarketMandantId, Collection<String> aExcludedActorTypeCollection);

}
