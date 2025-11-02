package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;

/**
 * <p>
 * Title: {@link BCiPlanerModelGrpResourceOTO}
 * </p>
 * <p>
 * Description: Special type of {@link BCiResourceOTO}  which is used for LW planer model group sub tab.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.02 16:04:43
 */
@PlTO
/* LPTASK ladislav.nagy 09.04.2020 17:07  Rename to BCiPlanerBestellungResourceOTO, but change also in PL. */
public interface BCiPlanerModelGrpResourceOTO extends BCiPlanerResourceOTO {

	/**
	 * @return identification of car Bestellung
	 */
	Long getIdBestellung();

	/**
	 * @return Bestellung Nummer
	 */
	String getBestellungNummer();

	/**
	 * @return Haendler nummer
	 */
	String getHaendlerNummer();

	/**
	 * @return FGN = like a VIN number (unique identifier of car)
	 */
	String getFgn();

	/**
	 * @return model bezeichnung
	 */
	String getModellBezeichnung();

}
