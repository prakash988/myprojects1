package com.bcpraha.prj.hdsm.dal.dao.planer;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeHaendlerStandEO;

/**
 * <p>
 * Title: {@link BCiPlanerStichtagDAO}
 * </p>
 * <p>
 * Description: Planer Stichtag DAO interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/29/2019 8:50 AM
 */
public interface BCiPlanerStichtagDAO extends BCiCommonDAO {

	/**
	 * Insert Planer Stichtag Periode Haendler Stand EO
	 *
	 * @param aPeriodeHaendlerStandEO {@link BCcPlanerStichtagPeriodeHaendlerStandEO}
	 * @return BCcPlanerStichtagPeriodeHaendlerStandEO with ID
	 */
	BCcPlanerStichtagPeriodeHaendlerStandEO insertHaendlerStandEO(BCcPlanerStichtagPeriodeHaendlerStandEO aPeriodeHaendlerStandEO);

	/**
	 * Insert Planer Stichtag Periode Ergebnis Modell Set EO
	 *
	 * @param aPeriodeErgebnisModellSetEO {@link BCcPlanerStichtagPeriodeErgebnisModellSetEO}
	 * @return BCcPlanerStichtagPeriodeErgebnisModellSetEO with ID
	 */
	BCcPlanerStichtagPeriodeErgebnisModellSetEO insertModellSetEO(BCcPlanerStichtagPeriodeErgebnisModellSetEO aPeriodeErgebnisModellSetEO);

	/**
	 * Gets List of Planer Stichtag Period Ergebnis Modell Set for specific Id Planer Stichtag Periode Ergebnis
	 *
	 * @param aIdPlanerStichtagPeriodeErgebnis Id Planer Stichtag Periode Ergebnis
	 * @return BCcPlanerStichtagPeriodeErgebnisModellSetEO
	 */
	List<BCcPlanerStichtagPeriodeErgebnisModellSetEO> getListOfPlanerStichtagPeriodeErgebnisModellSetEO(Long aIdPlanerStichtagPeriodeErgebnis);

	/**
	 * Insert Planer Stichtag Periode Ergebnis Bestellung EO
	 *
	 * @param aPeriodeErgebnisBestellungEO {@link BCcPlanerStichtagPeriodeErgebnisBestellungEO}
	 * @return BCcPlanerStichtagPeriodeErgebnisBestellungEO with ID
	 */
	BCcPlanerStichtagPeriodeErgebnisBestellungEO insertBestellungEO(BCcPlanerStichtagPeriodeErgebnisBestellungEO aPeriodeErgebnisBestellungEO);

	/**
	 * Insert Planer Stichtag Periode Ergebnis Ausnahmegenehmigung EO
	 *
	 * @param aPeriodeErgebnisAusnahmegenehmigungEO {@link BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO}
	 * @return BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO with ID
	 */
	BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO insertErgebnisAusnahmegenehmigungEO(BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO aPeriodeErgebnisAusnahmegenehmigungEO);

}
