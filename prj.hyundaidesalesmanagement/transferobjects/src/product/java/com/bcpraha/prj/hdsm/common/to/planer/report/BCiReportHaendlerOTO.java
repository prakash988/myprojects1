package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiReportHaendlerOTO}
 * </p>
 * <p>
 * Description: Report Haendler for {@link BCiLwPlanerReportOTO}
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/22/2019 8:22 AM
 */
public interface BCiReportHaendlerOTO extends BCiOutputDataObject {

	/**
	 * @return hhaendler nummer
	 */
	String getHaendlerNummer();

	/**
	 * @return distrikt
	 */
	String getDistrikt();

	/**
	 * @return region
	 */
	String getRegion();

	/**
	 * @return haendler name
	 */
	String getHaendlerName();

	/**
	 * @return haendler gruppe
	 */
	Boolean getHaendlerGruppe();

	/**
	 * @return Haupt haendler nummer
	 */
	String getHauptHaendlerNummer();

	/**
	 * @return Haupt haendler name
	 */
	String getHauptHaendlerName();
	
	/**
	 * @return ort
	 */
	String getOrt();

	/**
	 * @return jvz
	 */
	Integer getJvz();

	/**
	 * @return jvz einstufung
	 */
	Integer getJvzEinstufung();

	/**
	 * @return mindestbestand
	 */
	Integer getMindestbestand();

	/**
	 * @return Lagerwagen per Stichtag
	 */
	List<BCiHaendlerReportStateOTO> getLagerwagenPerStichtagList();

	/**
	 * @return Lagerwagen aktuell
	 */
	List<BCiHaendlerReportStateOTO> getLagerwagenAktuelle();

	/**
	 * @return Anzahl monat erfuellt
	 */
	int getAnzahlMonatErfuellt();

	/**
	 * @return Anzahl monat nicht erfuellt
	 */
	int getAnzahlMonatNichtErfuellt();

	/**
	 * @return Anzahl fehlender Fahrzeuge
	 */
	int getAnzahlFehlenderFahrzeugeInGesamt();

	/**
	 * @return Zusätzlich zu ersetzen (Karenzzeit läuft)
	 */
	int getZusaetzlichZuErsetzenInGesamt();

	/**
	 * @return Aktuell gewertete LW
	 */
	int getAktuellGewerteteLw();

	/**
	 * @return Aktuell Rot
	 */
	int getAktuellRot();

	/**
	 * @return Aktuell grau
	 */
	int getAktuellGrau();

	/**
	 * @return Ausnahmegenehmigungen insgesamt
	 */
	int getAusnahmegenehmigungenInsgesamt();

	/**
	 * @return LW Richtlinie erfüllt
	 */
	Boolean getLwRichtlinieErfuellt();

	/**
	 * @return exist business center vetrag for haendler and calculatin date of report
	 */
	Boolean getExistVertragOfTypeBusinessCenter();

}
