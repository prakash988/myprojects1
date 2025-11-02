package com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.vfwplaner2019;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.BCiAbstractVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcVVfwBestellung2019EO;

/**
 * <p>
 * Title: {@link BCiVfwPlaner2019DAO}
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
public interface BCiVfwPlaner2019DAO extends BCiAbstractVfwPlanerDAO {
//	/**
//	 * Get list of currently filtered Haendler for VFW planer.
//	 *
//	 * @param aDataFilter data filter
//	 * @return haendler data list
//	 */
//	List<BCiVfwPlanerBrowseViewItemOTO> getVfwPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter);

//	/**
//	 * Get total count of available Haendler.
//	 *
//	 * @param aDataFilter data filter
//	 * @return haendler data list
//	 */
//	Long getVfwPlanerTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter);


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
	 * 		(Bestellungen for Haupt-ModellSets are in the list only once. A copying to Haupt-ModellSet is done by Core ("Gesamt inkl. frei wählbar").
	 */
	List<BCcVVfwBestellung2019EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

}
