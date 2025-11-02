package com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.vfwplaner2021;

import java.util.List;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.BCiAbstractVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcVVfwBestellung2021EO;

/**
 * <p>
 * Title: {@link BCiVfwPlaner2021DAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 17.12.2020 12:40
 */
public interface BCiVfwPlaner2021DAO extends BCiAbstractVfwPlanerDAO {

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
	List<BCcVVfwBestellung2021EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

}
