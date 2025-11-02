package com.bcpraha.prj.hdsm.dal.dao.planer;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerModellBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO;

/**
 * <p>
 * Title: {@link BCiPlannerDAO}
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
 * @date 18.03.2022 11:09
 */
public interface BCiPlannerDAO extends BCiCommonDAO {

	/**
	 * Gets list of Haendler Bestellung for the defined year and for planer.
	 *
	 * @param aJahr jahr
	 * @param aIdHaendler id of haendler
	 * @return List of Haendler Bestellung
	 */
	List<BCiPlanerBestellungOTO> getBestellungList(Integer aJahr, List<Long> aIdHaendler, BCnModellSetGruppe nutzungType);

	/**
	 * @param aIdHauptHaendler ID of main dealer that has to be evaluated
	 * @return list of Bestellungen of all ModellSets defined in DB relevant for the main dealer given by the parameter
	 */
	List<BCiPlanerModellBestellungOTO> getBestellungListForAllModellSets(Integer aJahr, Long aIdHauptHaendler, BCnModellSetGruppe nutzungType) ;

	List<BCcModellSetLwEO> getPlanerModellSetListForYearLw(Integer aJahr);

	List<BCcModellSetVfwEO> getPlanerModellSetListForYear(Integer aJahr, BCnModellSetGruppe nutzungType);

}
