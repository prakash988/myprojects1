package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.dal.eo.bluelinkaktivierungsrate.BCcBluelinkAktivierungsrateFahrzeugEO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateFahrzeugeFilterITO}
 * </p>
 * <p>
 * Description: Set of information determining certain rows from the fahrzeuge browse.
 * identity info: (id_haendler, id_region, .. etc)
 * logical info: (status datum, show all fahrzeuge and the type of the column -> fe: (stuf1_aktivierung == 1) or (stuf1_aktivierung == 0), .. etc)
 * The information are grouped in the main grid and in the portlet as a sensitive link.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */

@PlTO
public interface BCiBluelinkAktivierungsrateFahrzeugeFilterITO extends BCiInputDataObject {
	// -----------------------------------------
	// Identity
	// -----------------------------------------

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getIdHauptHaendler()}
	 */
	Long getIdHaendler();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getIdRegion()}
	 */
	Long getIdRegion();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getIdDistrikt()}
	 */
	Long getIdDistrikt();

	// -----------------------------------------
	// Logical
	// -----------------------------------------

	/**
	 * @return show only delivered cars or all (enum)
	 * showOnlyDelivered => {@link BCcBluelinkAktivierungsrateFahrzeugEO#getLieferDatum()} != NULL
	 */
	BCnShowDelivered getShowOnlyDelivered();

	/**
	 * @return status datum
	 * {@link BCcBluelinkAktivierungsrateFahrzeugEO#getStatusDatum()}
	 */
	Date getStatusDatum();

	/**
	 * @return the type of the sensitive link - logical conditions of the fahrzeug grid are based on this value
	 */
	BCnBluelinkAktivierungsrateColumnTyp getColumnType();

}
