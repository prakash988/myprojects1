package com.bcpraha.prj.hdsm.dal.dao.haendler;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungHistorieEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzVorschlagEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcVExtImpHaendlerMvzEO;

/**
 * <p>
 * Title: {@link BCiHaendlerJvzDAO}
 * </p>
 * <p>
 * Description: JVZ/MVZ for Haendler DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 18.05 00:41:08
 */
public interface BCiHaendlerJvzDAO extends BCiCommonDAO {

	/**
	 * Gets JVZ for specific haendler
	 *
	 * @param aIdHaendler id of haendler
	 * @param aJahr jahr
	 * @return BCcHaendlerJvzEinstufungEO
	 */
	BCcHaendlerJvzEO getJvz(Long aIdHaendler, Integer aJahr);

	/**
	 * Gets JVZ einstufung for specific haendler
	 *
	 * @param aIdHaendler id of haendler
	 * @param aJahr jahr
	 * @return BCcHaendlerJvzEinstufungEO
	 */
	BCcHaendlerJvzEinstufungEO getJvzEinstufung(Long aIdHaendler, Integer aJahr);

	/**
	 * Inserts JVZ einstufung
	 *
	 * @param aHaendlerJVZEinstufungEO haendler JVZ einstufung EO object
	 * @return JVZ einstufung EO with generated ID
	 */
	BCcHaendlerJvzEinstufungEO insertJvzEinstufung(BCcHaendlerJvzEinstufungEO aHaendlerJVZEinstufungEO);

	/**
	 * Gets JVZ einstufung History count of records for current haendler
	 *
	 * @param aIdHaendler id haendler
	 * @return count of JVZ history records for current haendler
	 */
	Long getJvzEinstufungHistoryCount(Long aIdHaendler);

	/**
	 * Gets JVZ einstufung history for specific haendler
	 *
	 * @param aIdHaendler id of haendler
	 * @param aJahr Jahre
	 * @return List of BCcHaendlerJvzEinstufungHistorieEO
	 */
	List<BCcHaendlerJvzEinstufungHistorieEO> getJvzEinstufungHistory(Long aIdHaendler, int aJahr);

	/**
	 * Inserts JVZ einstufung history
	 *
	 * @param aHaendlerJVZEinstufungEO haendler JVZ einstufung EO object
	 * @return JVZ einstufung EO with generated ID
	 */
	BCcHaendlerJvzEinstufungHistorieEO insertJvzEinstufungHistory(BCcHaendlerJvzEinstufungHistorieEO aHaendlerJVZEinstufungEO);

	/**
	 * Get Haendler MVZ List. Filter by id haendler and jahr
	 *
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @return List of MVZ for haendler and for specific jahr
	 */
	List<BCcHaendlerMvzEO> getHaendlerMvzList(Long aIdHaendler, Integer aJahr);

	/**
	 * Insert haendler JVZ EO
	 *
	 * @param aHaendlerJvzEO haendler JVZ EO
	 * @return inserted EO
	 */
	BCcHaendlerJvzEO insertHaendlerJvz(BCcHaendlerJvzEO aHaendlerJvzEO);


	/**
	 * Update haendler JVZ EO
	 *
	 * @param aHaendlerJvzEO haendler JVZ EO
	 */
	void updateHaendlerJvz(BCcHaendlerJvzEO aHaendlerJvzEO);

	/**
	 * Gets haendler JVZ by haendler ID
	 *
	 * @param aIdHaendler id haendler
	 * @return haendler jvz EO
	 */
	BCcHaendlerJvzEO getHaendlerJvzByIdHaendler(Long aIdHaendler);

	/**
	 * Gets haendler JVZ Vorschlag by haendler ID
	 *
	 * @param aIdHaendler id haendler
	 * @return BCcHaendlerJvzVorschlagEO
	 */
	BCcHaendlerJvzVorschlagEO getHaendlerJvzVorschlagByIdHaendler(Long aIdHaendler);

	/**
	 * Insert haendler MVZ EO
	 *
	 * @param aHaendlerMvzEO haendler MVZ EO
	 * @return inserted EO
	 */
	BCcHaendlerMvzEO insertHaendlerMvz(BCcHaendlerMvzEO aHaendlerMvzEO);

	/**
	 * Update haendler MVZ EO
	 *
	 * @param aHaendlerMvzEO haendler MVZ EO
	 */
	void updateHaendlerMvz(BCcHaendlerMvzEO aHaendlerMvzEO);

	/**
	 * Gets haendler MVZ by haendler ID
	 *
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @param aMonat monat
	 * @return haendler mvz EO
	 */
	BCcHaendlerMvzEO getHaendlerMvz(Long aIdHaendler, Integer aJahr, Integer aMonat);

	/**
	 * Get haendler mvz composite key list to be imported from V_EXT_IMP_HAENDLER_MVZ
	 *
	 * @param aJahr jahr
	 * @param aHaendlerNummer haendler nummer
	 * @return haendler mvz composite key list to be imported
	 */
	List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport(Integer aJahr, String aHaendlerNummer);

	/**
	 * Get haendler mvz composite key list to be imported from V_EXT_IMP_HAENDLER_MVZ
	 *
	 * @return haendler mvz composite key list to be imported
	 */
	List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport();

	/**
	 * Get haendler mvz composite key list to be imported from V_EXT_IMP_HAENDLER_MVZ
	 *
	 * @param aNummer haendler nummer
	 * @return haendler mvz composite key list to be imported
	 */
	List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport(String aNummer);

	/**
	 * Get haendler mvz composite key list to be imported from V_EXT_IMP_HAENDLER_MVZ
	 *
	 * @param aJahr jahr
	 * @return haendler mvz composite key list to be imported
	 */
	List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport(int aJahr);

	/**
	 * Gets list of haendler jahre for importing of MVZ/JVZ
	 * @return list of jahre
	 */
	List<Integer> getHaendlerMvzToImportJahre();

	/**
	 * Gets haendler mvz data to import
	 *
	 * @param aHaendlerNummer haendler nummer
	 * @param aJahr jahr
	 * @param aMonat monat
	 * @return EXT imp haendler mvz EO
	 */
	BCcVExtImpHaendlerMvzEO getHaendlerMvzToImport(String aHaendlerNummer, Integer aJahr, Integer aMonat);

	/**
	 * Gets haendler mvz data to import
	 *
	 * @param aHaendlerNummer haendler nummer
	 * @param aJahr jahr
	 * @return EXT imp haendler mvz EO
	 */
	BCcVExtImpHaendlerMvzEO getHaendlerMvzToImport(String aHaendlerNummer, Integer aJahr);
}
