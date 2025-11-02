package com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.vfwplaner2020;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.BCiAbstractVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVLwBestellung2020EO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcVVfwBestellung2020EO;

/**
 * <p>
 * Title: {@link BCiVfwPlaner2020DAO}
 * </p>
 * <p>
 * Description: VFW Planer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 3/6/2019 2:08 PM
 */
public interface BCiVfwPlaner2020DAO extends BCiAbstractVfwPlanerDAO {

	/**
	 * Gets list of Haendler Bestellung for the defined year and for Vfw planer.
	 *
	 * @param aJahr jahr
	 * @param aIdHaendler id of haendler
	 * @return List of Haendler Bestellung
	 */
	List<BCiPlanerBestellungOTO> getBestellungList(Integer aJahr, List<Long> aIdHaendler);

	/**
	 * @param aIdHauptHaendler ID of main dealer that has to be evaluated
	 * @return list of Bestellungen of all ModellSets defined in DB relevant for the main dealer given by the parameter
	 */
	List<BCcVVfwBestellung2020EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

}
