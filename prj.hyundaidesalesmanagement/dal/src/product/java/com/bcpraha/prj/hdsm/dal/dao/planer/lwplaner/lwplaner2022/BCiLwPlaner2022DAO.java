package com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2022;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVLwBestellung2021EO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVLwBestellung2022EO;

/**
 * <p>
 * Title: {@link BCiLwPlaner2022DAO}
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
 * @date 06.01.2022 9:18
 */
public interface BCiLwPlaner2022DAO extends BCiCommonDAO {

	/* NPTASK ladislav.nagy 23.06.2020 9:37  I think the two constants can be deleted after refactorin. */
	String ZULASSUNG_VERKAUFS_TYP_CODE_FOR_VALID_CAR = "A2";
	int ZULASSUNG_ERFASSUNG_DATUM_ADDITIONAL_DAYS = 90;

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

	/* NPTASK ladislav.nagy 23.06.2020 9:37  I think the method can be deleted after refactorin. */
	/**
	 * @return maximum allowed date to count cars with zulassung verkaufs typ code A2
	 */
	Date getMaxZulassungErfassungDatumForVerkaufsTypCodeA2();

	/**
	 * @param aIdHauptHaendler ID of main dealer that has to be evaluated
	 * @return list of Bestellungen of all ModellSets defined in DB relevant for the main dealer given by the parameter
	 * 		(Bestellungen for Haupt-ModellSets are in the list only once. A copying to Haupt-ModellSet is done by Core ("Gesamt inkl. frei wählbar").
	 */
	List<BCcVLwBestellung2022EO> getBestellungListForAllModellSets(Long aIdHauptHaendler);

}

