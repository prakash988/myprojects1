package com.bcpraha.prj.hdsm.common.to.planer.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnStichtagPeriodeErgebnisQuelle;

/**
 * <p>
 * Title: {@link BCiHaendlerReportStateOTO}
 * </p>
 * <p>
 * Description: Haendler Report state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/22/2019 8:29 AM
 */
public interface BCiHaendlerReportStateOTO extends BCiOutputDataObject {

	/**
	 * @return Stichtag Periode Ergebnis Quelle so we can render data in report in different ways
	 */
	BCnStichtagPeriodeErgebnisQuelle getErgebnisQuelle();

	/**
	 * @return check if stichtag periode ergebnis data is empty or not
	 */
	Boolean getStichtagPeriodeErgebnisDataEmpty();

	/**
	 * @return Anzahl fehlender Fahrzeuge
	 */
	int getAnzahlFehlenderFahrzeuge();

	/**
	 * @return Zusätzlich zu ersetzen (Karenzzeit läuft)
	 */
	int getZusaetzlichZuErsetzen();

	/**
	 * @return flag if an Ausnahmegenehmigung is used for the given dealer or dealer group and the given Stichtag period.
	 */
	boolean isAusnahmegenehmigungUsed();
}
