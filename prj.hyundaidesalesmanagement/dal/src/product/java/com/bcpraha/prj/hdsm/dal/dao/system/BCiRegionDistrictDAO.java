package com.bcpraha.prj.hdsm.dal.dao.system;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;

/**
 * <p>
 * Title: {@link BCiRegionDistrictDAO}
 * </p>
 * <p>
 * Description: Data Access Object interface for Benutzer Region and Distrikt.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 15.05 14:47:07
 */
public interface BCiRegionDistrictDAO extends BCiCommonDAO {

	/**
	 * Inserts user distrikt
	 *
	 * @param aBenutzerDistrikt user distrikt EO
	 * @return inserted EO
	 */
	BCcBenutzerVerantwortlichFuerDistriktEO insertBenutzerDistrikt(BCcBenutzerVerantwortlichFuerDistriktEO aBenutzerDistrikt);

	/**
	 * Inserts user region
	 *
	 * @param aBenutzerRegion user distrikt eo
	 * @return inserted EO
	 */
	BCcBenutzerVerantwortlichFuerRegionEO insertBenutzerRegion(BCcBenutzerVerantwortlichFuerRegionEO aBenutzerRegion);


	/**
	 * Deletes user region EO
	 *
	 * @param aBenutzerDistrikt user district EO
	 */
	void deleteBenutzerDistrikt(BCcBenutzerVerantwortlichFuerDistriktEO aBenutzerDistrikt);

	/**
	 * Deletes user region EO
	 *
	 * @param aBenutzerRegion user region EO
	 */
	void deleteBenutzerRegion(BCcBenutzerVerantwortlichFuerRegionEO aBenutzerRegion);


	/**
	 * Get user districts
	 *
	 * @param aIdBenutzer user id
	 * @return List of {@link BCcBenutzerVerantwortlichFuerDistriktEO}
	 */
	List<BCcBenutzerVerantwortlichFuerDistriktEO> findAllBenutzerDistrikt(Long aIdBenutzer);

	/**
	 * Find all user regions
	 *
	 * @param aIdBenutzer user id
	 * @return List of {@link BCcBenutzerVerantwortlichFuerRegionEO}
	 */
	List<BCcBenutzerVerantwortlichFuerRegionEO> findAllBenutzerRegion(Long aIdBenutzer);

	/**
	 * Gets list of all regions
	 *
	 * @param aExcludedRegionAreaIds areas ids which should be excluded
	 * @return list of all regions
	 */
	List<BCcRegionEO> getAvailableRegionList(Long... aExcludedRegionAreaIds);

	/**
	 * Gets list of regions for benutzer
	 *
	 * @param aIdBenutzer id benutzer
	 * @return list of all regions
	 */
	List<BCcRegionEO> getAvailableRegionListByBenutzer(Long aIdBenutzer);

	/**
	 * Gets list of all districts
	 *
	 * @param aExcludedDistriktAreaIds areas ids which should be excluded
	 * @return list of all districts
	 */
	List<BCcDistriktEO> getAvailableDistriktList(Long... aExcludedDistriktAreaIds);

	/**
	 * Gets list of distrikt EO
	 *
	 * @param aIdBenutzer id benutzer
	 * @return list of all regions
	 */
	List<BCcDistriktEO> getAvailableDistriktListByBenutzer(Long aIdBenutzer);

	/**
	 * Gets list of distrikt EO
	 *
	 * @param aIdDistrikt distrikt
	 * @return distrikt
	 */
	BCcDistriktEO getDistrikt(Long aIdDistrikt);

}
