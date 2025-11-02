package com.bcpraha.prj.hdsm.dal.eo.meinefzg;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Digits;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgBestellungPhase;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgTagenInterval;
import com.bcpraha.prj.hdsm.dal.common.meinefzg.BCcMeineFzgBestellungPhaseEnumUserType;
import com.bcpraha.prj.hdsm.dal.common.meinefzg.BCcMeineFzgTagenIntervalEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdMeineFahrzeugeEO}
 * </p>
 * <p>
 * Description: EO for Meine fahrzeuge browse.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 10:11:59
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ENTITY_NAME)
public class BCcVBdMeineFahrzeugeEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ID_BESTELLUNG__NAME, unique = true)
	private Long idBestellung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ID_HAENDLER_ALS_AKTUELL__NAME)
	private Long idHaendlerAlsAktuell;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.REGION_NAME__NAME)
	private String regionName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.DISTRIKT_CODE__NAME)
	private String distriktCode;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAUPT_POOLING_HAENDLER_NUMMER__NAME)
	private String hauptPoolingHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAUPT_POOLING_HAENDLER_NAME__NAME)
	private String hauptPoolingHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.FGN__NAME)
	private String fgn;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.BESTELLUNG_NUMMER__NAME)
	private String bestellungNummer;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.MODELL_GRUPPE_NAME__NAME)
	private String modellGruppeName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.MODELL_NAME__NAME)
	private String modellName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.MODELL_BEZEICHNUNG__NAME)
	private String modellBezeichnung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.MODELL_CODE__NAME)
	private String modellCode;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.FSC_CODE__NAME)
	private String fscCode;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.MODELL_JAHR__NAME)
	private Integer modellJahr;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.AUSSTATTUNG_VARIANTE__NAME)
	private String ausstattungVariante;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.FARBE_NAME_AUSSEN__NAME)
	private String farbeNameAussen;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.FARBE_NAME_INNEN__NAME)
	private String farbeNameInnen;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.KRAFTSTOFFART__NAME)
	private String kraftstoffart;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.MOTORISIERUNG__NAME)
	private String motorisierung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.GETRIEBE__NAME)
	private String getriebe;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.AUSSTATTUNG__NAME)
	private String ausstattung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.AUFTRAGSART__NAME)
	private String auftragsart;

	@Type(type = BCcMeineFzgBestellungPhaseEnumUserType.PATH)
	@Nullable(true)
	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PHASE_BESTELLUNG__NAME)
	private BCnMeineFzgBestellungPhase phaseBestellung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.STATUS__NAME)
	private String status;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.STATUS_DATUM_VON__NAME)
	private Date statusDatumVon;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.BESTELLUNG_DATUM__NAME)
	private Date bestellungDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NUMMER_ALS_BESTELLUNG__NAME)
	private String haendlerNummerAlsBestellung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NAME_ALS_BESTELLUNG__NAME)
	private String haendlerNameAlsBestellung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ALLOKATION_DATUM__NAME)
	private Date allokationDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.IST_BESTELLUNG_STORNIERT__NAME)
	private Boolean istBestellungStorniert;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.BESTELLUNG_STORNO_DATUM__NAME)
	private Date bestellungStornoDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PRODUKTION_DATUM__NAME)
	private Date produktionDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ANKUNFT_IMPORTEUR_DATUM__NAME)
	private Date ankunftImporteurDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ANKUNFT_HAENDLER_DATUM__NAME)
	private Date ankunftHaendlerDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.FAKTURA_DATUM__NAME)
	private Date fakturaDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.STANDTAGE_SEIT_FAKTURA__NAME)
	private Integer standtageSeitFaktura;

	@Type(type = BCcMeineFzgTagenIntervalEnumUserType.PATH)
	@Nullable(true)
	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.STANDTAGE_KLASSE_SEIT_FAKTURA__NAME)
	private BCnMeineFzgTagenInterval standtageKlasseSeitFaktura;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NUMMER_ALS_FAKTURA__NAME)
	private String haendlerNummerAlsFaktura;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NAME_ALS_FAKTURA__NAME)
	private String haendlerNameAlsFaktura;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.RECHNUNG_NUMMER__NAME)
	private String rechnungNummer;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.UPE__NAME)
	@Digits(integer = BCcgDbMetadata.BESTELLUNG_ENTITY.UPE__LENGTH, fraction = 2)
	private BigDecimal upe;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HEP__NAME)
	@Digits(integer = BCcgDbMetadata.BESTELLUNG_ENTITY.HEP__LENGTH, fraction = 2)
	private BigDecimal hep;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.IST_FAKTURA_STORNIERT_ODER_RUECKNAHME__NAME)
	private Boolean istFakturaStorniertOderRuecknahme;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.FAKTURA_STORNO_DATUM__NAME)
	private Date fakturaStornoDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.KFZ_RUECKNAHME_DATUM__NAME)
	private Date kfzRuecknahmeDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.KUNDENVERTRAG_DATUM__NAME)
	private Date kundenvertragDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.KUNDENVERTRAG_ERFASSUNG_DATUM__NAME)
	private Date kundenvertragErfassungDatum;

  @Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ZULASSUNG_DATUM__NAME)
	private Date zulassungDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date zulassungErfassungDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NUMMER_ALS_ZULASSUNG__NAME)
	private String haendlerNummerAlsZulassung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.HAENDLER_NAME_ALS_ZULASSUNG__NAME)
	private String haendlerNameAlsZulassung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.VERKAUFSTYP_CODE__NAME)
	private String verkaufstypCode;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.VERKAUFSTYP_NAME__NAME)
	private String verkaufstypName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.KFZ_KENNZEICHEN__NAME)
	private String kfzKennzeichen;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ENDKUNDE_NAME__NAME)
	private String endkundeName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.GROSSKUNDE_NUMMER__NAME)
	private String grosskundeNummer;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NAME)
	private Date endkundeZulassungDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date endkundeZulassungErfassungDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ENDKUNDE_VERKAUFSTYP_CODE__NAME)
	private String endkundeVerkaufstypCode;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ENDKUNDE_VERKAUFSTYP_NAME__NAME)
	private String endkundeVerkaufstypName;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ALTER_SEIT_HAENDLER_ZULASSUNG__NAME)
	private Integer alterSeitHaendlerZulassung;

	@Type(type = BCcMeineFzgTagenIntervalEnumUserType.PATH)
	@Nullable(true)
	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG__NAME)
	private BCnMeineFzgTagenInterval alterKlasseSeitHaendlerZulassung;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.STANDTAGE_SEIT_HAENDLER_ANKUNFT__NAME)
	private Integer standtageSeitHaendlerAnkunft;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.WUNSCH_LIEFER_DATUM__NAME)
	private Date wunschLieferDatum;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.KUNDENVERTRAG_ART__NAME)
	private String kundenvertragArt;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.VERKAEUFER_ID__NAME)
	private Integer verkaeuferId;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.VERKAEUFER_NAME__NAME)
	private String verkaeuferName;


	//-- NEW COLS

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PLANNED_REG_DATE_VIN__NAME)
	private Date plannedRegDateVin;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PLANNED_REG_TYPE_VIN__NAME)
	private String plannedRegTypeVin;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PLANNED_REG_ASAP_FLAG_VIN__NAME)
	private String plannedRegAsapFlagVin;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PLANNED_REG_DATE_ORDER__NAME)
	private Date plannedRegDateOrder;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PLANNED_REG_TYPE_ORDER__NAME)
	private String plannedRegTypeOrder;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PLANNED_REG_ASAP_FLAG_ORDER__NAME)
	private String plannedRegAsapFlagOrder;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.REQUESTED_DELIVERY_DATE__NAME)
	private Date requestedDeliveryDate;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.VEHICLE_LOCATION_DESCRIPTION__NAME)
	private String vehicleLocationDescription;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PRIMARY_STATUS__NAME)
	private String	primaryStatus;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PRIMARY_STATUS_DESCRIPTION__NAME)
	private String primaryStatusDescription;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.SECONDARY_STATUS__NAME)
	private String secondaryStatus;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.SECONDARY_STATUS_DESCRIPTION__NAME)
	private String secondaryStatusDescription;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.ETA_DATE__NAME)
	private Date etaDate;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.PRODUCTION_STATUS__NAME)
	private String productionStatus;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.EXT_COLOR_CODE__NAME)
	private String extColorCode;

	@Column(name = BCcgDbMetadata.V_BD_MEINE_FAHRZEUGE_ENTITY.INT_COLOR_CODE__NAME)
	private String intColorCode;

	/**
	 * Constructs {@link BCcVBdMeineFahrzeugeEO}
	 */
	public BCcVBdMeineFahrzeugeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdBestellung();
	}

	/**
	 * @return the idBestellungName
	 */
	public Long getIdBestellung() {
		return idBestellung;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @return the distriktCode
	 */
	public String getDistriktCode() {
		return distriktCode;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @return the hauptHaendlerNummer
	 */
	public String getHauptHaendlerNummer() {
		return hauptHaendlerNummer;
	}

	/**
	 * @return the hauptHaendlerName
	 */
	public String getHauptHaendlerName() {
		return hauptHaendlerName;
	}

	/**
	 * @return the hauptPoolingHaendlerNummer
	 */
	public String getHauptPoolingHaendlerNummer() {
		return hauptPoolingHaendlerNummer;
	}

	/**
	 * @return the hauptPoolingHaendlerName
	 */
	public String getHauptPoolingHaendlerName() {
		return hauptPoolingHaendlerName;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

	/**
	 * @return the fgn
	 */
	public String getFgn() {
		return fgn;
	}

	/**
	 * @return the bestellungNummer
	 */
	public String getBestellungNummer() {
		return bestellungNummer;
	}

	/**
	 * @return the modellGruppeName
	 */
	public String getModellGruppeName() {
		return modellGruppeName;
	}

	/**
	 * @return the modellName
	 */
	public String getModellName() {
		return modellName;
	}

	/**
	 * @return the modellBezeichnung
	 */
	public String getModellBezeichnung() {
		return modellBezeichnung;
	}

	/**
	 * @return the modellCode
	 */
	public String getModellCode() {
		return modellCode;
	}

	/**
	 * @return the fscCode
	 */
	public String getFscCode() {
		return fscCode;
	}

	/**
	 * @return the modellJahr
	 */
	public Integer getModellJahr() {
		return modellJahr;
	}

	/**
	 * @return the ausstattungVariante
	 */
	public String getAusstattungVariante() {
		return ausstattungVariante;
	}

	/**
	 * @return the farbeNameAussen
	 */
	public String getFarbeNameAussen() {
		return farbeNameAussen;
	}

	/**
	 * @return the farbeNameInnen
	 */
	public String getFarbeNameInnen() {
		return farbeNameInnen;
	}

	/**
	 * @return the kraftstoffart
	 */
	public String getKraftstoffart() {
		return kraftstoffart;
	}

	/**
	 * @return the motorisierung
	 */
	public String getMotorisierung() {
		return motorisierung;
	}

	/**
	 * @return the getriebe
	 */
	public String getGetriebe() {
		return getriebe;
	}

	/**
	 * @return the ausstattung
	 */
	public String getAusstattung() {
		return ausstattung;
	}

	/**
	 * @return the auftragsart
	 */
	public String getAuftragsart() {
		return auftragsart;
	}

	/**
	 * @return the phaseBestellung
	 */
	public BCnMeineFzgBestellungPhase getPhaseBestellung() {
		return phaseBestellung;
	}

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @return the statusDatumVon
	 */
	public Date getStatusDatumVon() {
		return statusDatumVon;
	}

	/**
	 * @return the bestellungDatum
	 */
	public Date getBestellungDatum() {
		return bestellungDatum;
	}

	/**
	 * @return the haendlerNummerAlsBestellung
	 */
	public String getHaendlerNummerAlsBestellung() {
		return haendlerNummerAlsBestellung;
	}

	/**
	 * @return the allokationDatum
	 */
	public Date getAllokationDatum() {
		return allokationDatum;
	}

	/**
	 * @return the istBestellungStorniert
	 */
	public Boolean getIstBestellungStorniert() {
		return istBestellungStorniert;
	}

	/**
	 * @return the bestellungStornoDatum
	 */
	public Date getBestellungStornoDatum() {
		return bestellungStornoDatum;
	}

	/**
	 * @return the produktionDatum
	 */
	public Date getProduktionDatum() {
		return produktionDatum;
	}

	/**
	 * @return the ankunftImporteurDatum
	 */
	public Date getAnkunftImporteurDatum() {
		return ankunftImporteurDatum;
	}

	/**
	 * @return the ankunftHaendlerDatum
	 */
	public Date getAnkunftHaendlerDatum() {
		return ankunftHaendlerDatum;
	}

	/**
	 * @return the fakturaDatum
	 */
	public Date getFakturaDatum() {
		return fakturaDatum;
	}

	/**
	 * @return the standtageSeitFaktura
	 */
	public Integer getStandtageSeitFaktura() {
		return standtageSeitFaktura;
	}

	/**
	 * @return the standtageKlasseSeitFaktura
	 */
	public BCnMeineFzgTagenInterval getStandtageKlasseSeitFaktura() {
		return standtageKlasseSeitFaktura;
	}

	/**
	 * @return the haendlerNummerAlsFaktura
	 */
	public String getHaendlerNummerAlsFaktura() {
		return haendlerNummerAlsFaktura;
	}

	/**
	 * @return the rechnungNummer
	 */
	public String getRechnungNummer() {
		return rechnungNummer;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @return the hep
	 */
	public BigDecimal getHep() {
		return hep;
	}

	/**
	 * @return the istFakturaStorniertOderRuecknahme
	 */
	public Boolean getIstFakturaStorniertOderRuecknahme() {
		return istFakturaStorniertOderRuecknahme;
	}

	/**
	 * @return the fakturaStornoDatum
	 */
	public Date getFakturaStornoDatum() {
		return fakturaStornoDatum;
	}

	/**
	 * @return the kfzRuecknahmeDatum
	 */
	public Date getKfzRuecknahmeDatum() {
		return kfzRuecknahmeDatum;
	}

	/**
	 * @return the kundenvertragDatum
	 */
	public Date getKundenvertragDatum() {
		return kundenvertragDatum;
	}

	/**
	 * @return the kundenvertragErfassungDatum
	 */
	public Date getKundenvertragErfassungDatum() {
		return kundenvertragErfassungDatum;
	}

	/**
	 * @return the zulassungDatum
	 */
	public Date getZulassungDatum() {
		return zulassungDatum;
	}

	/**
	 * @return the zulassungErfassungDatum
	 */
	public Date getZulassungErfassungDatum() {
		return zulassungErfassungDatum;
	}

	/**
	 * @return the haendlerNummerAlsZulassung
	 */
	public String getHaendlerNummerAlsZulassung() {
		return haendlerNummerAlsZulassung;
	}

	/**
	 * @return the verkaufstypCode
	 */
	public String getVerkaufstypCode() {
		return verkaufstypCode;
	}

	/**
	 * @return the verkaufstypName
	 */
	public String getVerkaufstypName() {
		return verkaufstypName;
	}

	/**
	 * @return the kfzKennzeichen
	 */
	public String getKfzKennzeichen() {
		return kfzKennzeichen;
	}

	/**
	 * @return the kundeName
	 */
	public String getEndkundeName() {
		return endkundeName;
	}

	/**
	 * @return the grosskundeNummer
	 */
	public String getGrosskundeNummer() {
		return grosskundeNummer;
	}

	/**
	 * @return the endkundeZulassungDatum
	 */
	public Date getEndkundeZulassungDatum() {
		return endkundeZulassungDatum;
	}

	/**
	 * @return the endkundeZulassungErfassungDatum
	 */
	public Date getEndkundeZulassungErfassungDatum() {
		return endkundeZulassungErfassungDatum;
	}

	/**
	 * @return the endkundeVerkaufstypCode
	 */
	public String getEndkundeVerkaufstypCode() {
		return endkundeVerkaufstypCode;
	}

	/**
	 * @return the endkundeVerkaufstypName
	 */
	public String getEndkundeVerkaufstypName() {
		return endkundeVerkaufstypName;
	}

	/**
	 * @return the alterSeitHaendlerZulassung
	 */
	public Integer getAlterSeitHaendlerZulassung() {
		return alterSeitHaendlerZulassung;
	}

	/**
	 * @return the alterKlasseSeitHaendlerZulassung
	 */
	public BCnMeineFzgTagenInterval getAlterKlasseSeitHaendlerZulassung() {
		return alterKlasseSeitHaendlerZulassung;
	}

	/**
	 * @return the standtageSeitHaendlerAnkunft
	 */
	public Integer getStandtageSeitHaendlerAnkunft() {
		return standtageSeitHaendlerAnkunft;
	}

	/**
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
	}

	/**
	 * @return the haendlerNameAlsBestellung
	 */
	public String getHaendlerNameAlsBestellung() {
		return haendlerNameAlsBestellung;
	}

	/**
	 * @return the haendlerNameAlsFaktura
	 */
	public String getHaendlerNameAlsFaktura() {
		return haendlerNameAlsFaktura;
	}

	/**
	 * @return the haendlerNameAlsZulassung
	 */
	public String getHaendlerNameAlsZulassung() {
		return haendlerNameAlsZulassung;
	}

	/**
	 * @return the idHaendlerAlsAktuell
	 */
	public Long getIdHaendlerAlsAktuell() {
		return idHaendlerAlsAktuell;
	}

	/**
	 * @return the wunschLieferDatum
	 */
	public Date getWunschLieferDatum() {
		return wunschLieferDatum;
	}

	/**
	 * @return the kundenvertragArt
	 */
	public String getKundenvertragArt() {
		return kundenvertragArt;
	}

	/**
	 * @return the verkaeuferId
	 */
	public Integer getVerkaeuferId() {
		return verkaeuferId;
	}

	/**
	 * @return the verkaeuferName
	 */
	public String getVerkaeuferName() {
		return verkaeuferName;
	}

	/**
	 * @return the plannedRegDateVin
	 */
	public Date getPlannedRegDateVin() {
		return plannedRegDateVin;
	}

	/**
	 * @return the plannedRegTypeVin
	 */
	public String getPlannedRegTypeVin() {
		return plannedRegTypeVin;
	}

	/**
	 * @return the plannedRegAsapFlagVin
	 */
	public String getPlannedRegAsapFlagVin() {
		return plannedRegAsapFlagVin;
	}

	/**
	 * @return the plannedRegDateOrder
	 */
	public Date getPlannedRegDateOrder() {
		return plannedRegDateOrder;
	}

	/**
	 * @return the plannedRegTypeOrder
	 */
	public String getPlannedRegTypeOrder() {
		return plannedRegTypeOrder;
	}

	/**
	 * @return the plannedRegAsapFlagOrder
	 */
	public String getPlannedRegAsapFlagOrder() {
		return plannedRegAsapFlagOrder;
	}

	/**
	 * @return the requestedDeliveryDate
	 */
	public Date getRequestedDeliveryDate() {
		return requestedDeliveryDate;
	}

	/**
	 * @return the vehicleLocationDescription
	 */
	public String getVehicleLocationDescription() {
		return vehicleLocationDescription;
	}

	/**
	 * @return the primaryStatus
	 */
	public String getPrimaryStatus() {
		return primaryStatus;
	}

	/**
	 * @return the primaryStatusDescription
	 */
	public String getPrimaryStatusDescription() {
		return primaryStatusDescription;
	}

	/**
	 * @return the getSecondaryStatus
	 */
	public String getSecondaryStatus() {
		return secondaryStatus;
	}

	/**
	 * @return the secondaryStatusDescription
	 */
	public String getSecondaryStatusDescription() {
		return secondaryStatusDescription;
	}

	/**
	 * @return the getaDate
	 */
	public Date getEtaDate() {
		return etaDate;
	}

	/**
	 * @return the productionStatus
	 */
	public String getProductionStatus() {
		return productionStatus;
	}

	/**
	 * @return the extColorCode
	 */
	public String getExtColorCode() {
		return extColorCode;
	}

	/**
	 * @return the intColorCode
	 */
	public String getIntColorCode() {
		return intColorCode;
	}
}
