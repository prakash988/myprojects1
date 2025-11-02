package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.fbcvfwplaner2022;

import java.util.List;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVFbcVfwBestellung2021EO;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVFbcVfwBestellung2022EO;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlaner2022DAO}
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
public interface BCiFbcVfwPlaner2022DAO  extends BCiAbstractFbcVfwPlanerDAO {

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
	List<BCcVFbcVfwBestellung2022EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

}