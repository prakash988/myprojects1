package com.bcpraha.prj.hdsm.common.to.meinefzg;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgBestellungPhase;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgTagenInterval;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiMeineFzgBrowseItemOTO}
 * </p>
 * <p>
 * Description: Meine fahrzeuge browse item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 04.12.2019 09:45:06
 */
@PlTO(idProperty = "idBestellung")
@BlTO
public interface BCiMeineFzgBrowseItemOTO extends BCiOutputDataObject {

	/**
	 * @return bestellung ID
	 */
	Long getIdBestellung();

	/**
	 * @return region
	 */
	String getRegion();

	/**
	 * @return distrikt
	 */
	String getDistrikt();

	/**
	 * @return haupt Haendler nummer
	 */
	String getHauptHaendlerNummer();

	/**
	 * @return  haupt Haendler name
	 */
	String getHauptHaendlerName();

	/**
	 * @return the hauptPoolingHaendlerNummer
	 */
	String getHauptPoolingHaendlerNummer();

	/**
	 * @return the hauptPoolingHaendlerName
	 */
	String getHauptPoolingHaendlerName();

	/**
	 * @return Haendler nummer
	 */
	String getHaendlerNummer();

	/**
	 * @return Haendler name
	 */
	String getHaendlerName();

	/**
	 * @return FGN - Fahrgestellnummer (VIN)
	 */
	String getFgn();

	/**
	 * @return bestellung nummer
	 */
	String getBestellungNummer();

	/**
	 * @return modell gruppe name
	 */
	String getModellGruppeName();

	/**
	 * @return modell name
	 */
	String getModellName();

	/**
	 * @return modell bezeichnung
	 */
	String getModellBezeichnung();

	/**
	 * @return modell code
	 */
	String getModellCode();

	/**
	 * @return FSC code
	 */
	String getFscCode();

	/**
	 * @return modell jahr
	 */
	Integer getModellJahr();

	/**
	 * @return ausstattung variante
	 */
	String getAusstattungVariante();

	/**
	 * @return farbe aussen
	 */
	String getFarbeAussen();

	/**
	 * @return farbe innen
	 */
	String getFarbeInnen();

	/**
	 * @return kraftstoffart
	 */
	String getKraftstoffart();

	/**
	 * @return motorisierung
	 */
	String getMotorisierung();

	/**
	 * @return getriebe
	 */
	String getGetriebe();

	/**
	 * @return ausstattung
	 */
	String getAusstattung();

	/**
	 * @return auftragsart
	 */
	String getAuftragsart();

	/**
	 * @return bestellung phase
	 */
	BCnMeineFzgBestellungPhase getPhaseBestellung();

	/**
	 * @return bestellung status
	 */
	String getStatusBestellung();

	/**
	 * @return status datum von
	 */
	Date getStatusDatumVon();

	/**
	 * @return bestellung datum
	 */
	Date getBestellungDatum();

	/**
	 * @return bestellung Haendler nummer
	 */
	String getHaendlerNummerAlsBestellung();

	/**
	 * @return bestellung Haendler name
	 */
	String getHaendlerNameAlsBestellung();

	/**
	 * @return allokation datum
	 */
	Date getAllokationDatum();

	/**
	 * @return flag if Bestellung was storniert
	 */
	Boolean getBestellungStorniert();

	/**
	 * @return bestellung storno datum
	 */
	Date getBestellungStornoDatum();

	/**
	 * @return production datum
	 */
	Date getProductionDatum();

	/**
	 * @return ankunft importeur datum
	 */
	Date getAnkunftImporteurDatum();

	/**
	 * @return ankunft Haendler datum
	 */
	Date getAnkunftHaendlerDatum();

	/**
	 * @return faktura datum
	 */
	Date getFakturaDatum();

	/**
	 * @return standtage seit faktura
	 */
	Integer getStandtageSeitFaktura();

	/**
	 * @return standtage klasse seit faktura
	 */
	BCnMeineFzgTagenInterval getStandtageKlasseSeitFaktura();

	/**
	 * @return haendler nummer als faktura
	 */
	String getHaendlerNummerAlsFaktura();

	/**
	 * @return haendler name als faktura
	 */
	String getHaendlerNameAlsFaktura();

	/**
	 * @return rechnung nummer
	 */
	String getRechnungNummer();

	/**
	 * @return UPE
	 */
	BigDecimal getUpe();

	/**
	 * @return HEP
	 */
	BigDecimal getHep();

	/**
	 * @return flag if faktura is storniert or ruecknahme
	 */
	Boolean getFakturaStorniertOderRuecknahme();

	/**
	 * @return faktura storno datum
	 */
	Date getFakturaStornoDatum();

	/**
	 * @return KFZ ruecknahme datum
	 */
	Date getKfzRuecknahmeDatum();

	/**
	 * @return kundenvertrag datum
	 */
	Date getKundenvertragDatum();

	/**
	 * @return kundenvertrag erfassung datum
	 */
	Date getKundenvertragErfassungDatum();

	/**
	 * @return zulassung datum
	 */
	Date getZulassungDatum();

	/**
	 * @return zulassung erfassung datum
	 */
	Date getZulassungErfassungDatum();

	/**
	 * @return zulassung Haendler nummer
	 */
	String getHaendlerNummerAlsZulassung();

	/**
	 * @return zulassung Haendler name
	 */
	String getHaendlerNameAlsZulassung();

	/**
	 * @return verkaufstyp code
	 */
	String getVerkaufstypCode();

	/**
	 * @return verkaufstyp name
	 */
	String getVerkaufstypName();

	/**
	 * @return KFZ kennzeichen
	 */
	String getKfzKennzeichen();

	/**
	 * @return kunde name
	 */
	String getEndkundeName();

	/**
	 * @return grosskunde nummer
	 */
	String getGrosskundeNummer();

	/**
	 * @return endkunde zulassung datum
	 */
	Date getEndkundeZulassungDatum();

	/**
	 * @return endkunde zulassung erfassung datum
	 */
	Date getEndkundeZulassungErfassungDatum();

	/**
	 * @return endkunde verkaufstyp code
	 */
	String getEndkundeVerkaufstypCode();

	/**
	 * @return endkunde verkaufstyp name
	 */
	String getEndkundeVerkaufstypName();

	/**
	 * @return alter seit Haendler zulassung
	 */
	Integer getAlterSeitHaendlerZulassung();

	/**
	 * @return alter klasse seit Haendler zulassung
	 */
	BCnMeineFzgTagenInterval getAlterKlasseSeitHaendlerZulassung();

	/**
	 * @return standtage seit Haendler ankunft
	 */
	Integer getStandtageSeitHaendlerAnkunft();


	/**
	 * @return WunschLieferDatum(
	 */
	Date getWunschLieferDatum();

	/**
	 * @return KundenvertragArt
	 */
	String getKundenvertragArt();

	/**
	 * @return VerkaeuferId
	 */
	Integer getVerkaeuferId();

	/**
	 * @return VerkaeuferName
	 */
	String getVerkaeuferName();

	//-- NEW COLS
	Date getPlannedRegDateVin();

	String getPlannedRegTypeVin();

	String getPlannedRegAsapFlagVin();

	Date getPlannedRegDateOrder();

	String getPlannedRegTypeOrder();

	String getPlannedRegAsapFlagOrder();

	Date getRequestedDeliveryDate();

	String getVehicleLocationDescription();

	String	getPrimaryStatus();

	String getPrimaryStatusDescription();

	String getSecondaryStatus();

	String getSecondaryStatusDescription();

	Date getEtaDate();

	String getProductionStatus();

	String getExtColorCode();

	String getIntColorCode();

}
