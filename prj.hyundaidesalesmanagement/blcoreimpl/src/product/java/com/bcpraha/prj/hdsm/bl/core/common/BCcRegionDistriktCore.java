package com.bcpraha.prj.hdsm.bl.core.common;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.dal.dao.system.BCiRegionDistrictDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;

/**
 * <p>
 * Title: {@link BCcRegionDistriktCore}
 * </p>
 * <p>
 * Description: Core implementation of region and distrikt
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 18.12.2019 15:53:27
 */
@Service
public class BCcRegionDistriktCore implements BCiRegionDistrictCore {


	@Autowired
	private BCiRegionDistrictDAO regionDistrictDAO;

	@Override
	public List<BCcRegionEO> getAvailableRegionList() {
		return regionDistrictDAO.getAvailableRegionList();
	}

	@Override
	public List<BCcDistriktEO> getAvailableDistriktList() {
		return regionDistrictDAO.getAvailableDistriktList();
	}

	@Override
	public List<BCcBenutzerVerantwortlichFuerDistriktEO> findAllBenutzerDistrikt(Long aIdBenutzer) {
		return regionDistrictDAO.findAllBenutzerDistrikt(aIdBenutzer);
	}

	@Override
	public List<BCcBenutzerVerantwortlichFuerRegionEO> findAllBenutzerRegion(Long aIdBenutzer) {
		return regionDistrictDAO.findAllBenutzerRegion(aIdBenutzer);
	}

}
