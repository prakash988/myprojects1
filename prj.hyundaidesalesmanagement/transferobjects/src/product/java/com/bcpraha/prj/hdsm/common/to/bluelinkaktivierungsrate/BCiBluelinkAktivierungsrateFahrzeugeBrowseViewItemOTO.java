package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.dal.eo.bluelinkaktivierungsrate.BCcBluelinkAktivierungsrateFahrzeugEO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: OTO for BluelinkAktivierungsrate fahrzeuge grid browse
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
@BlTO
public interface BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO extends BCiOutputDataObject {

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getDistriktCode()}
	 */
	String getDistrictCode();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getHauptHaendlerName()}
	 */
	String getHauptHaendlerNummer();

	/**
	 * @return Haendler number (Hdl-Nr.Standort)
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getHaendlerNummer()}
	 */
	String getHaendlerNummer();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getHaendlerName()}
	 */
	String getHaendlerName();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getFgn()}
	 */
	String getFgn();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getBluelinkStatus()}
	 */
	String getBluelinkStatus();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getModellName()}
	 */
	String getModellName();

	/**
	 * @return Zulassungstyp-Code (renamed from Zulassungart)
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getVerkaufstypCode()}
	 */
	String getVerkaufstypCode();

	/**
	 * @return Zulassungstyp
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getVerkaufstypName()}
	 */
	String getVerkaufstypName();

	/**
	 * @return Zulassungserfassdatum
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getZulassungErfassungDatum()}
	 */
	Date getZulassungErfassungDatum();

	/**
	 * @return Endkunden Verkaufstyp-Code
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getEndkundeVerkaufstypCode()}
	 */
	String getEndkundeVerkaufstypCode();

	/**
	 * @return Endkunden Endkunden Verkaufstyp
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getEndkundeVerkaufstypName()}
	 */
	String getEndkundeVerkaufstypName();

	/**
	 * @return Endkundenverkaufserfassdatum
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getEndkundenVerkaufserfassDatum()}
	 */
	Date getEndkundenVerkaufserfassDatum();

}
