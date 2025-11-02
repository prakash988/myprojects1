package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiPlanerBestellungOTO}
 * </p>
 * <p>
 * Description: Object to transfer data of Haendler Bestellung and modell set details queried from DAO layer.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/19/2019 11:21 AM
 */
@BlTO
public interface BCiPlanerBestellungOTO extends BCiOutputDataObject {

	/* Bestellung data*/

	/**
	 * @return id bestellung
	 */
	Long getIdBestellung();

	/**
	 * @return id haendler als faktura
	 */
	Long getIdHaendlerAlsFaktura();

	/**
	 * @return id haendler als bestellung
	 */
	Long getIdHaendlerAlsBestellung();

	/**
	 * @return modell name defiend in MODELL_MATRIX
	 */
	String getModellName();

	/**
	 * @return modell bezeichnung defined in BESTELLUNG table
	 */
	String getModellBezeichnung();

	/**
	 * @return zulassung datum
	 */
	Date getZulassungDatum();

	/**
	 * @return zulassung erfassung datum
	 */
	Date getZulassungErfassungDatum();

	/**
	 * @return zulassung verkaufs typ code
	 */
	String getZulassungVerkaufsTypCode();

	/**
	 * @return Bestellung datum
	 */
	Date getBestellungDatum();

	/**
	 * @return produktion datum
	 */
	Date getProduktionDatum();

	/**
	 * @return faktura datum
	 */
	Date getFakturaDatum();

	/**
	 * @return bestellung storno datum
	 */
	Date getBestellungStornoDatum();

	/**
	 * @return faktura storno datum
	 */
	Date getFakturaStornoDatum();

	/**
	 * @return ruecknahme storno datum
	 */
	Date getKfzRuecknahmeDatum();

	/**
	 * @return FSC code
	 */
	String getFscCode();

	/**
	 * @return FGN/WIN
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

	/* Modell set data */

	/**
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return modell set datum von
	 */
	Date getModellSetDatumVon();

	/**
	 * @return modell set datum bis
	 */
	Date getModellSetDatumBis();

	/**
	 * @return max alter in tagen defined by modell set
	 */
	Integer getModellSetMaxAlterInTagen();

	/**
	 * @return in case of VFW return max haltedauer in Tagen
	 */
	Integer getVfwMaxHaltedauerInTagen();

	/**
	 * @return in case of VFW return Endkunde Zulassung Erfassung Datum
	 */
	Date getEndkundeZulassungErfassungDatum();

	/**
	 * @return karenzzeit in tagen
	 */
	int getKarenzzeitInTagen();

	/**
	 * @return kundenvertrag datum
	 */
	Date getKundenvertragDatum();

}
