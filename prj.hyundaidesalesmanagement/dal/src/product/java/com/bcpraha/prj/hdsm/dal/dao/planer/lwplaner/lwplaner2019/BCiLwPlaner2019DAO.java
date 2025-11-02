package com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2019;

import java.util.List;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVLwBestellung2019EO;

/**
 * <p>
 * Title: {@link BCiLwPlaner2019DAO}
 * </p>
 * <p>
 * Description: LW Planer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak, Stefan Felber
 * @date 2/8/19 3:49 PM
 */
public interface BCiLwPlaner2019DAO extends BCiCommonDAO {

	/**
	 * Get LW planer list of modell set for given year.
	 *
	 * @param aJahr jahr
	 * @return List of {@link BCcModellSetLwEO}
	 */
	List<BCcModellSetLwEO> getPlanerModellSetListForYear(Integer aJahr);

	/**
	 * Gets list of Haendler Bestellung for the defined year and for Lw planer.
	 *
	 * @param aJahr jahr
	 * @param aIdHaendler id of haendler
	 * @return List of Haendler Bestellung
	 */
	List<BCiPlanerBestellungOTO> getBestellungList(Integer aJahr, List<Long> aIdHaendler);

	/**
	 * @param aIdHauptHaendler ID of main dealer that has to be evaluated
	 * @return list of Bestellungen of all ModellSets defined in DB relevant for the main dealer given by the parameter
	 * 		(Bestellungen for Haupt-ModellSets are in the list only once. A copying to Haupt-ModellSet is done by Core ("Gesamt inkl. frei wählbar").
	 */
	List<BCcVLwBestellung2019EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

}
