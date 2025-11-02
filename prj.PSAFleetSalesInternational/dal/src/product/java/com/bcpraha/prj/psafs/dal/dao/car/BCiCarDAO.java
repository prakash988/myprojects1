package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentDescriptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBrandEO;

/**
 * <p>
 * Title: {@link BCiCarDAO}
 * </p>
 * <p>
 * Description: Car DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 378 $
 * @date 10.2.2013 14:43:21
 */
public interface BCiCarDAO extends BCiCommonDAO {

	/* Car brand */

	/**
	 * Gets car brand
	 *
	 * @param aCarBrandId car brand id
	 * @param aLockMode lock mode
	 * @return the car brand
	 */
	BCcCarBrandEO getCarBrand(BCcDataId aCarBrandId, LockMode aLockMode);

	/**
	 * Finds car brand
	 *
	 * @param aCarBrandCode car brand code
	 * @return car brand
	 */
	BCcCarBrandEO findCarBrand(String aCarBrandCode);

	/**
	 * Inserts car brand EO
	 *
	 * @param aCarBrandEO the EO
	 * @return reloaded data
	 */
	BCcCarBrandEO insertCarBrand(BCcCarBrandEO aCarBrandEO);

	/**
	 * Deletes car brand EO
	 *
	 * @param aCarBrandEO the EO
	 */
	void deleteCarBrand(BCcCarBrandEO aCarBrandEO);

	/**
	 * Resolves whether the car brand is referenced or not
	 *
	 * @param aCarBrandId Identifier of the car brand
	 * @return <code>true</code> if the car brand is referenced
	 */
	boolean resolveIsCarBrandReferenced(BCcDataId aCarBrandId);

	/**
	 * Gets list of car brands that don't have / have a configuration for the given year
	 *
	 * @param aName name
	 * @param aCode code
	 * @param aMarketId market id
	 * @param aYear year
	 * @param aCarBrandConfigurationExist if the configuration for the given year has to exist or not
	 * @return car brand list
	 */
	List<BCcCarBrandEO> getCarBrandList(
			String aName,
			String aCode,
			BCcDataId aMarketId,
			Integer aYear,
			Boolean aCarBrandConfigurationExist);

	/**
	 * Gets car brand list sorted by configuration sort order in the given year
	 *
	 * @param aMarketId market id
	 * @param aYear year (mandatory)
	 * @return the car brand list
	 */
	List<BCcCarBrandEO> getSortedCarBrandList(BCcDataId aMarketId, Integer aYear);

	/**
	 * Finds car brand configuration
	 *
	 * @param aCarBrandId car brand id
	 * @param aMarketId market id
	 * @param aYear year
	 * @return car brand configuration
	 */
	BCcCarBrandConfigurationEO findCarBrandConfiguration(BCcDataId aCarBrandId, BCcDataId aMarketId, Integer aYear);

	/**
	 * Gets car brand configuration
	 *
	 * @param aCarBrandConfigurationId car brand configuration ID
	 * @param aLockMode lock mode
	 * @return car brand configuration
	 */
	BCcCarBrandConfigurationEO getCarBrandConfiguration(BCcDataId aCarBrandConfigurationId, LockMode aLockMode);

	/**
	 * Inserts car brand configuration
	 *
	 * @param aCarBrandConfigurationEO car brand configuration eo
	 * @return reloaded car brand configuration
	 */
	BCcCarBrandConfigurationEO insertCarBrandConfiguration(BCcCarBrandConfigurationEO aCarBrandConfigurationEO);

	/**
	 * Deletes car brand configuration
	 *
	 * @param aCarBrandConfigurationEO car brand configuration
	 */
	void deleteCarBrandConfiguration(BCcCarBrandConfigurationEO aCarBrandConfigurationEO);

	/**
	 * Gets list of car brand configurations
	 *
	 * @param aCarBrandId car brand ID
	 * @param aMarketId market ID
	 * @param aYear year
	 * @return list of car brand configurations
	 */
	List<BCcCarBrandConfigurationEO> getCarBrandConfigurationList(BCcDataId aCarBrandId, BCcDataId aMarketId, Integer aYear);

	/**
	 * Gets list of car brand configuration years
	 *
	 * @param aMarketId market ID (to filter by)
	 * @return year list
	 */
	List<Integer> getCarBrandConfigurationYearList(BCcDataId aMarketId);

	/**
	 * Resolves whether the car brand configuration is referenced or not.
	 *
	 * @param aCarBrandConfigurationId Identifier of the car brand configuration
	 * @return <code>true</code> if the car brand configuration is referenced
	 */
	boolean resolveIsCarBrandConfigurationReferenced(BCcDataId aCarBrandConfigurationId);

	/**
	 * Finds external external car brand for given ident
	 *
	 * @param aExternalSystemId ID of the external system this customer person belongs under
	 * @param aMarketId market id
	 * @param aExternalDataIdent ident to search for
	 * @return found EO or null
	 */
	BCcExternalCarBrandEO findExternalCarBrand(BCcDataId aExternalSystemId, BCcDataId aMarketId, String aExternalDataIdent);

	/**
	 * Finds external external car brand for given ident
	 *
	 * @param aExternalSystemId ID of the external system this customer person belongs under
	 * @param aMarketId market id
	 * @param aCarBrandId CarBrandId
	 * @return found EO or null
	 */
	BCcExternalCarBrandEO findExternalCarBrand(BCcDataId aExternalSystemId, BCcDataId aMarketId, BCcDataId aCarBrandId);

	/**
	 * @param aExternalCarBrandEO ExternalCarBrand Entity
	 * @return external car brand
	 */
	BCcExternalCarBrandEO insertExternalCarBrand(BCcExternalCarBrandEO aExternalCarBrandEO);

	/**
	 * @param aExternalSystemId ID of the external system this customer person belongs under
	 * @param aMarketId market id
	 * @param aCarBrandIdCollection Collection of CarBrandId
	 * @return found EO or null
	 */
	List<BCcExternalCarBrandEO> getExternalCarBrandList(
			BCcDataId aExternalSystemId,
			BCcDataId aMarketId,
			Collection<BCcDataId> aCarBrandIdCollection);

	/* Car segment */

	/**
	 * Gets car segment
	 *
	 * @param aCarSegmentId car segment id
	 * @param aLockMode lock mode
	 * @return the car segment
	 */
	BCcCarSegmentEO getCarSegment(BCcDataId aCarSegmentId, LockMode aLockMode);

	/**
	 * Finds car segment
	 *
	 * @param aCarUtilizationType car utilization type
	 * @return the car segment
	 */
	BCcCarSegmentEO findEstimatedCarSegment(BCnCarUtilizationType aCarUtilizationType);

	/**
	 * Inserts car segment EO
	 *
	 * @param aCarSegmentEO the EO
	 * @return reloaded data
	 */
	BCcCarSegmentEO insertCarSegment(BCcCarSegmentEO aCarSegmentEO);

	/**
	 * Deletes car segment EO
	 *
	 * @param aCarSegmentEO the EO
	 */
	void deleteCarSegment(BCcCarSegmentEO aCarSegmentEO);

	/**
	 * Resolves whether the car segment is referenced or not
	 *
	 * @param aCarSegmentId Identifier of the car segment
	 * @return <code>true</code> if the car segment is referenced
	 */
	boolean resolveIsCarSegmentReferenced(BCcDataId aCarSegmentId);

	/**
	 * Gets list of car segments that don't have / have a configuration for the given year
	 *
	 * @param aName name
	 * @param aCode code
	 * @param aYear year
	 * @param aCarSegmentConfigurationExist if the configuration for the given year has to exist or not
	 * @return the car segment list
	 */
	List<BCcCarSegmentEO> getCarSegmentList(String aName, String aCode, Integer aYear, Boolean aCarSegmentConfigurationExist);

	/**
	 * Gets car segment list sorted by configuration sort order in given year
	 *
	 * @param aYear year (mandatory)
	 * @param aIsCarUtilizationEstimatedTotal is car utilization estimated total
	 * @param aIsEstimatedTotal is estimated total
	 * @return the car segment list
	 */
	List<BCcCarSegmentEO> getSortedCarSegmentList(Integer aYear, Boolean aIsCarUtilizationEstimatedTotal, Boolean aIsEstimatedTotal);

	/**
	 * Finds car segment configuration
	 *
	 * @param aCarSegmentId car segment ID
	 * @param aYear year
	 * @return car segment configuration
	 */
	BCcCarSegmentConfigurationEO findCarSegmentConfiguration(BCcDataId aCarSegmentId, Integer aYear);

	/**
	 * Finds estimated car segment configuration
	 *
	 * @param aYear year
	 * @param aCarUtilizationType car utilization
	 * @return estimated car segment configuration
	 */
	BCcCarSegmentConfigurationEO findEstimatedCarSegmentConfiguration(
			Integer aYear,
			BCnCarUtilizationType aCarUtilizationType);

	/**
	 * Gets car segment configuration
	 *
	 * @param aCarSegmentConfigurationId car segment configuration ID
	 * @param aLockMode lock mode
	 * @return car segment configuration
	 */
	BCcCarSegmentConfigurationEO getCarSegmentConfiguration(BCcDataId aCarSegmentConfigurationId, LockMode aLockMode);

	/**
	 * Inserts car segment configuration
	 *
	 * @param aCarSegmentConfigurationEO car segment configuration EO
	 * @return reloaded car segment configuration
	 */
	BCcCarSegmentConfigurationEO insertCarSegmentConfiguration(BCcCarSegmentConfigurationEO aCarSegmentConfigurationEO);

	/**
	 * Deletes car segment configuration
	 *
	 * @param aCarSegmentConfigurationEO car segment configuration
	 */
	void deleteCarSegmentConfiguration(BCcCarSegmentConfigurationEO aCarSegmentConfigurationEO);

	/**
	 * Gets list of car segment configurations
	 *
	 * @param aCarSegmentId car segment ID
	 * @param aYear year
	 * @param aIsEstimatedTotal is car segment estimated total
	 * @return list of car segment configurations
	 */
	List<BCcCarSegmentConfigurationEO> getCarSegmentConfigurationList(
			BCcDataId aCarSegmentId,
			Integer aYear,
			Boolean aIsEstimatedTotal);

	/**
	 * Gets list of car segment configuration years
	 *
	 * @return year list
	 */
	List<Integer> getCarSegmentConfigurationYearList();

	/**
	 * Resolves whether the car segment configuration is referenced or not.
	 *
	 * @param aCarSegmentConfigurationId Identifier of the car segment configuration
	 * @return <code>true</code> if the car segment configuration is referenced
	 */
	boolean resolveIsCarSegmentConfigurationReferenced(BCcDataId aCarSegmentConfigurationId);

	/**
	 * Inserts car segment description
	 *
	 * @param aCarSegmentDescriptionEO Car Segment Description to insert
	 * @return reloaded EO
	 */
	BCcCarSegmentDescriptionEO insertCarSegmentDescription(BCcCarSegmentDescriptionEO aCarSegmentDescriptionEO);
}
