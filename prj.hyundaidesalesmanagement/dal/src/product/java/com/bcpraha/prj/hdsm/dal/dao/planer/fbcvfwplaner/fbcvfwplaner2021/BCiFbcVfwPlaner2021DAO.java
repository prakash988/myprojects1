package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.fbcvfwplaner2021;

import java.util.List;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVFbcVfwBestellung2021EO;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlaner2021DAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 19.10.2021 0:21
 */
public interface BCiFbcVfwPlaner2021DAO extends BCiAbstractFbcVfwPlanerDAO {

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
	List<BCcVFbcVfwBestellung2021EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

}

