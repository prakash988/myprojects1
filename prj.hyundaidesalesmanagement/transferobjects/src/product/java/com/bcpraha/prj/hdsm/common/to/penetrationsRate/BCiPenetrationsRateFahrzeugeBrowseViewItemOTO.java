package com.bcpraha.prj.hdsm.common.to.penetrationsRate;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.dal.eo.bluelinkaktivierungsrate.BCcBluelinkAktivierungsrateFahrzeugEO;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateFahrzeugeBrowseViewItemOTO}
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
public interface BCiPenetrationsRateFahrzeugeBrowseViewItemOTO extends BCiOutputDataObject {

	//TODO - Rename Bluelink....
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
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getBankname()}
	 */
	String getBankname();

	/**
	 * @return {@link BCcBluelinkAktivierungsrateFahrzeugEO#getModellName()}
	 */
	String getModellName();

	/**
	 * {@link BCcBluelinkAktivierungsrateFahrzeugEO#getEndkundeVerkaufstypCode()}
	 */
	String getEndkundeVerkaufstypCode();

	/**
	 * @return EndkundeVerkaufstypName
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getEndkundeVerkaufstypName()}
	 */
	String getEndkundeVerkaufstypName();

	/**
	 * @return EndkundeZulassungDatum
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getEndkundeZulassungDatum()}
	 */
	Date getEndkundeZulassungDatum();

	/**
	 * @return EndkundeZulassungErfassungDatum
	 *    {@link BCcBluelinkAktivierungsrateFahrzeugEO#getEndkundeZulassungErfassungDatum()}
	 */
	Date getEndkundeZulassungErfassungDatum();
}
