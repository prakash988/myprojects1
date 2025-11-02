package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiPlanerItemBestellungOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 09.04.2020 17:11
 */
public interface BCiPlanerItemBestellungOTO extends BCiPlanerItemOTO {

	/**
	 * @return id bestellung
	 */
	Long getIdBestellung();

	/**
	 * @return modell name. It is necessary to be able to test min. count of different Modelle.
	 */
	String getModellName();

	/**
	 * @return modell bezeichnung defined in BESTELLUNG table
	 */
	String getModellBezeichnung();

	/**
	 * @return FGN/VIN
	 */
	String getFgn();

	/**
	 * @return bestellung nummer
	 */
	String getBestellungNummer();

	/**
	 * @return haendler nummer
	 */
	String getHaendlerNummer();

	/**
	 * @return the length of Karenzzeit that has to be used after the end of validity of the Bestellung
	 */
	Integer getKarenzzeitInTagen();


}
