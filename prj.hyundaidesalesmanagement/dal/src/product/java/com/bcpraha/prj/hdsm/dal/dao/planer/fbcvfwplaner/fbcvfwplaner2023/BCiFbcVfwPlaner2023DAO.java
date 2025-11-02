package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.fbcvfwplaner2023;

import java.util.List;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVBdFbcVfwPlanerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVFbcVfwBestellung2022EO;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVFbcVfwBestellung2023EO;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlaner2023DAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 06.01.2022 9:13
 */
public interface BCiFbcVfwPlaner2023DAO extends BCiAbstractFbcVfwPlanerDAO {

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
	List<BCcVFbcVfwBestellung2023EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

	BCcVBdFbcVfwPlanerEO getVBdFbcVfwPlanerEO(Long aIdHaendler);

}