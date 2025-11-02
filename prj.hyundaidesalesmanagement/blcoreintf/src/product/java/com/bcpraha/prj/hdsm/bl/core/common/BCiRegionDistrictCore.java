package com.bcpraha.prj.hdsm.bl.core.common;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;

/**
 * <p>
 * Title: {@link BCiRegionDistrictCore}
 * </p>
 * <p>
 * Description: Core for region and district
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 18.12.2019 15:51:02
 */
public interface BCiRegionDistrictCore {

	/**
	 * @return get all regions
	 */
	List<BCcRegionEO> getAvailableRegionList();

	/**
	 * @return get all distrikt
	 */
	List<BCcDistriktEO> getAvailableDistriktList();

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
}
