package com.bcpraha.prj.hdsm.dal.eo.planer;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Digits;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcBestellungEO}
 * </p>
 * <p>
 * Description: Bestellung EO
 * </p
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 3/13/2019 8:15 AM
 */
@Entity
@Table(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ENTITY_NAME)
public class BCcBestellungEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ID_BESTELLUNG__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_BESTELLUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_BESTELLUNG__NAME)
	private Long idHaendlerAlsBestellung;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_FAKTURA__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_FAKTURA__NAME)
	private Long idHaendlerAlsFaktura;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_ZULASSUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_ZULASSUNG__NAME)
	private Long idHaendlerAlsZulassung;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_AKTUELL__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ID_HAENDLER_ALS_AKTUELL__NAME)
	private Long idHaendlerAlsAktuell;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.BESTELLUNG_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.BESTELLUNG_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.BESTELLUNG_NUMMER__NAME)
	private String bestellungNummer;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.BESTELLUNG_ENTITY.BESTELLUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.BESTELLUNG_DATUM__NAME)
	private Date bestellungDatum;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.IST_STORNIERT__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.IST_STORNIERT__NAME)
	private boolean storniert;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.FSC_CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.FSC_CODE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.FSC_CODE__NAME)
	private String fscCode;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_NAME__NAME)
	private String modellName;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_BEZEICHNUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_BEZEICHNUNG__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_BEZEICHNUNG__NAME)
	private String modellBezeichnung;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.BESTELLUNG_ENTITY.PRODUKTION_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PRODUKTION_DATUM__NAME)
	private Date produktionDatum;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.FGN__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.FGN__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.FGN__NAME)
	private String fgn;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.FAKTURA_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.FAKTURA_DATUM__NAME)
	private Date fakturaDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.BESTELLUNG_STORNO_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.BESTELLUNG_STORNO_DATUM__NAME)
	private Date bestellungStornoDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.FAKTURA_STORNO_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.FAKTURA_STORNO_DATUM__NAME)
	private Date fakturaStornoDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.KFZ_RUECKNAHME_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.KFZ_RUECKNAHME_DATUM__NAME)
	private Date kfzRuecknahmeDatum;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_CODE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_CODE__NAME)
	private String zulassungVerkaufsTypCode;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_DATUM__NAME)
	private Date zulassungDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_ERFASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date zulassungErfassungDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NAME)
	private Date endkundeZulassungDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date endkundeZulassungErfassungDatum;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_CODE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_CODE__NAME)
	private String endkundeZulassungVerkaufstypCode;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_GRUPPE_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_GRUPPE_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_GRUPPE_NAME__NAME)
	private String modellGruppeName;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_CODE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_CODE__NAME)
	private String modellCode;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.MODELL_JAHR__NAME)
	private Integer modellJahr;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.AUSSTATTUNG_VARIANTE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.AUSSTATTUNG_VARIANTE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.AUSSTATTUNG_VARIANTE__NAME)
	private String ausstattungVariante;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.FARBE_NAME_AUSSEN__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.FARBE_NAME_AUSSEN__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.FARBE_NAME_AUSSEN__NAME)
	private String farbeNameAussen;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.FARBE_NAME_INNEN__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.FARBE_NAME_INNEN__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.FARBE_NAME_INNEN__NAME)
	private String farbeNameInnen;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.KRAFTSTOFFART__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.KRAFTSTOFFART__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.KRAFTSTOFFART__NAME)
	private String kraftstoffart;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.MOTORISIERUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.MOTORISIERUNG__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.MOTORISIERUNG__NAME)
	private String motorisierung;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.GETRIEBE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.GETRIEBE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.GETRIEBE__NAME)
	private String getriebe;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.AUSSTATTUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.AUSSTATTUNG__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.AUSSTATTUNG__NAME)
	private String ausstattung;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.AUFTRAGSART__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.AUFTRAGSART__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.AUFTRAGSART__NAME)
	private String auftragsart;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.STATUS__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.STATUS__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.STATUS__NAME)
	private String status;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.STATUS_DATUM_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.STATUS_DATUM_VON__NAME)
	private Date statusDatumVon;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ALLOKATION_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ALLOKATION_DATUM__NAME)
	private Date allokationDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.WUNSCH_LIEFER_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.WUNSCH_LIEFER_DATUM__NAME)
	private Date wunschLieferDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ANKUNFT_IMPORTEUR_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ANKUNFT_IMPORTEUR_DATUM__NAME)
	private Date ankunftImporteurDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ANKUNFT_HAENDLER_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ANKUNFT_HAENDLER_DATUM__NAME)
	private Date ankunftHaendlerDatum;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.RECHNUNG_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.RECHNUNG_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.RECHNUNG_NUMMER__NAME)
	private String rechnungNummer;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.UPE__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.UPE__NAME)
	@Digits(integer = BCcgDbMetadata.BESTELLUNG_ENTITY.UPE__LENGTH, fraction = 4)
	private Double upe;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.HEP__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.HEP__NAME)
	@Digits(integer = BCcgDbMetadata.BESTELLUNG_ENTITY.HEP__LENGTH, fraction = 4)
	private BigDecimal hep;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.KUNDENVERTRAG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.KUNDENVERTRAG_DATUM__NAME)
	private Date kundenvertragDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.KUNDENVERTRAG_ERFASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.KUNDENVERTRAG_ERFASSUNG_DATUM__NAME)
	private Date kundenvertragErfassungDatum;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.KUNDENVERTRAG_ART__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.KUNDENVERTRAG_ART__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.KUNDENVERTRAG_ART__NAME)
	private String kundenvertragArt;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_NAME__NAME)
	private String zulassungVerkaufstypName;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.KFZ_KENNZEICHEN__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.KFZ_KENNZEICHEN__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.KFZ_KENNZEICHEN__NAME)
	private String kfzKennzeichen;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.VERKAEUFER_ID__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.VERKAEUFER_ID__NAME)
	private Integer verkaeuferId;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.VERKAEUFER_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.VERKAEUFER_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.VERKAEUFER_NAME__NAME)
	private String verkaeuferName;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_NAME__NAME)
	private String endkundeName;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.GROSSKUNDE_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.GROSSKUNDE_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.GROSSKUNDE_NUMMER__NAME)
	private String grosskundeNummer;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_NAME__NAME)
	private String endkundeZulassungVerkaufstypName;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.DWH_DATE_CHG__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.DWH_DATE_CHG__NAME)
	private Date dwhDateChg;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.DWH_MAX_FAHRZEUGHISTORIE_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.DWH_MAX_FAHRZEUGHISTORIE_DATUM__NAME)
	private Date dwhMaxFahrzeugHistorieDatum;


	//-- NEW COLS

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_DATE_VIN__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_DATE_VIN__NAME)
	private Date plannedRegDateVin;


	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_TYPE_VIN__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_TYPE_VIN__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_TYPE_VIN__NAME)
	private String plannedRegTypeVin;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_VIN__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_VIN__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_VIN__NAME)
	private String plannedRegAsapFlagVin;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_DATE_ORDER__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_DATE_ORDER__NAME)
	private Date plannedRegDateOrder;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_TYPE_ORDER__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_TYPE_ORDER__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_TYPE_ORDER__NAME)
	private String plannedRegTypeOrder;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_ORDER__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_ORDER__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_ORDER__NAME)
	private String plannedRegAsapFlagOrder;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.REQUESTED_DELIVERY_DATE__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.REQUESTED_DELIVERY_DATE__NAME)
	private Date requestedDeliveryDate;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.VEHICLE_LOCATION_DESCRIPTION__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.VEHICLE_LOCATION_DESCRIPTION__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.VEHICLE_LOCATION_DESCRIPTION__NAME)
	private String vehicleLocationDescription;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PRIMARY_STATUS__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.PRIMARY_STATUS__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PRIMARY_STATUS__NAME)
	private String	primaryStatus;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PRIMARY_STATUS_DESCRIPTION__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.PRIMARY_STATUS_DESCRIPTION__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PRIMARY_STATUS_DESCRIPTION__NAME)
	private String primaryStatusDescription;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.SECONDARY_STATUS__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.SECONDARY_STATUS__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.SECONDARY_STATUS__NAME)
	private String secondaryStatus;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.SECONDARY_STATUS_DESCRIPTION__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.SECONDARY_STATUS_DESCRIPTION__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.SECONDARY_STATUS_DESCRIPTION__NAME)
	private String secondaryStatusDescription;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.ETA_DATE__NULLABLE)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.ETA_DATE__NAME)
	private Date etaDate;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.PRODUCTION_STATUS__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.PRODUCTION_STATUS__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.PRODUCTION_STATUS__NAME)
	private String productionStatus;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.EXT_COLOR_CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.EXT_COLOR_CODE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.EXT_COLOR_CODE__NAME)
	private String extColorCode;

	@Nullable(BCcgDbMetadata.BESTELLUNG_ENTITY.INT_COLOR_CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.BESTELLUNG_ENTITY.INT_COLOR_CODE__LENGTH)
	@Column(name = BCcgDbMetadata.BESTELLUNG_ENTITY.INT_COLOR_CODE__NAME)
	private String intColorCode;

	@Override
	protected Object getBusinessKey() {
		return id;
	}

	/**
	 * Constructor
	 */
	public BCcBestellungEO() {
		super();
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param aId the id
	 */
	public void setId(Long aId) {
		id = aId;
	}

	/**
	 * @return the idHaendlerAlsBestellung
	 */
	public Long getIdHaendlerAlsBestellung() {
		return idHaendlerAlsBestellung;
	}

	/**
	 * @param aIdHaendlerAlsBestellung the idHaendlerAlsBestellung
	 */
	public void setIdHaendlerAlsBestellung(Long aIdHaendlerAlsBestellung) {
		idHaendlerAlsBestellung = aIdHaendlerAlsBestellung;
	}

	/**
	 * @return the idHaendlerAlsFaktura
	 */
	public Long getIdHaendlerAlsFaktura() {
		return idHaendlerAlsFaktura;
	}

	/**
	 * @param aIdHaendlerAlsFaktura the idHaendlerAlsFaktura
	 */
	public void setIdHaendlerAlsFaktura(Long aIdHaendlerAlsFaktura) {
		idHaendlerAlsFaktura = aIdHaendlerAlsFaktura;
	}

	/**
	 * @return the idHaendlerAlsZulassung
	 */
	public Long getIdHaendlerAlsZulassung() {
		return idHaendlerAlsZulassung;
	}

	/**
	 * @param aIdHaendlerAlsZulassung the idHaendlerAlsZulassung
	 */
	public void setIdHaendlerAlsZulassung(Long aIdHaendlerAlsZulassung) {
		idHaendlerAlsZulassung = aIdHaendlerAlsZulassung;
	}

	/**
	 * @return the bestellungNummer
	 */
	public String getBestellungNummer() {
		return bestellungNummer;
	}

	/**
	 * @param aBestellungNummer the bestellungNummer
	 */
	public void setBestellungNummer(String aBestellungNummer) {
		bestellungNummer = aBestellungNummer;
	}

	/**
	 * @return the bestellungDatum
	 */
	public Date getBestellungDatum() {
		return bestellungDatum;
	}

	/**
	 * @param aBestellungDatum the bestellungDatum
	 */
	public void setBestellungDatum(Date aBestellungDatum) {
		bestellungDatum = aBestellungDatum;
	}

	/**
	 * @return the storniert
	 */
	public boolean isStorniert() {
		return storniert;
	}

	/**
	 * @param aStorniert the storniert
	 */
	public void setStorniert(boolean aStorniert) {
		storniert = aStorniert;
	}

	/**
	 * @return the fscCode
	 */
	public String getFscCode() {
		return fscCode;
	}

	/**
	 * @param aFscCode the fscCode
	 */
	public void setFscCode(String aFscCode) {
		fscCode = aFscCode;
	}

	/**
	 * @return the modellName
	 */
	public String getModellName() {
		return modellName;
	}

	/**
	 * @param aModellName the modellName
	 */
	public void setModellName(String aModellName) {
		modellName = aModellName;
	}

	/**
	 * @return the modellBezeichnung
	 */
	public String getModellBezeichnung() {
		return modellBezeichnung;
	}

	/**
	 * @param aModellBezeichnung the modellBezeichnung
	 */
	public void setModellBezeichnung(String aModellBezeichnung) {
		modellBezeichnung = aModellBezeichnung;
	}

	/**
	 * @return the produktionDatum
	 */
	public Date getProduktionDatum() {
		return produktionDatum;
	}

	/**
	 * @param aProduktionDatum the produktionDatum
	 */
	public void setProduktionDatum(Date aProduktionDatum) {
		produktionDatum = aProduktionDatum;
	}

	/**
	 * @return the fgn
	 */
	public String getFgn() {
		return fgn;
	}

	/**
	 * @param aFgn the fgn
	 */
	public void setFgn(String aFgn) {
		fgn = aFgn;
	}

	/**
	 * @return the fakturaDatum
	 */
	public Date getFakturaDatum() {
		return fakturaDatum;
	}

	/**
	 * @param aFakturaDatum the fakturaDatum
	 */
	public void setFakturaDatum(Date aFakturaDatum) {
		fakturaDatum = aFakturaDatum;
	}

	/**
	 * @return the bestellungStornoDatum
	 */
	public Date getBestellungStornoDatum() {
		return bestellungStornoDatum;
	}

	/**
	 * @param aBestellungStornoDatum the bestellungStornoDatum
	 */
	public void setBestellungStornoDatum(Date aBestellungStornoDatum) {
		bestellungStornoDatum = aBestellungStornoDatum;
	}

	/**
	 * @return the fakturaStornoDatum
	 */
	public Date getFakturaStornoDatum() {
		return fakturaStornoDatum;
	}

	/**
	 * @param aFakturaStornoDatum the fakturaStornoDatum
	 */
	public void setFakturaStornoDatum(Date aFakturaStornoDatum) {
		fakturaStornoDatum = aFakturaStornoDatum;
	}

	/**
	 * @return the kfzRuecknahmeDatum
	 */
	public Date getKfzRuecknahmeDatum() {
		return kfzRuecknahmeDatum;
	}

	/**
	 * @param aKfzRuecknahmeDatum the kfzRuecknahmeDatum
	 */
	public void setKfzRuecknahmeDatum(Date aKfzRuecknahmeDatum) {
		kfzRuecknahmeDatum = aKfzRuecknahmeDatum;
	}

	/**
	 * @return the zulassungVerkaufsTypCode
	 */
	public String getZulassungVerkaufsTypCode() {
		return zulassungVerkaufsTypCode;
	}

	/**
	 * @param aZulassungVerkaufsTypCode the zulassungVerkaufsTypCode
	 */
	public void setZulassungVerkaufsTypCode(String aZulassungVerkaufsTypCode) {
		zulassungVerkaufsTypCode = aZulassungVerkaufsTypCode;
	}

	/**
	 * @return the zulassungDatum
	 */
	public Date getZulassungDatum() {
		return zulassungDatum;
	}

	/**
	 * @param aZulassungDatum the zulassungDatum
	 */
	public void setZulassungDatum(Date aZulassungDatum) {
		zulassungDatum = aZulassungDatum;
	}

	/**
	 * @return the zulassungErfassungDatum
	 */
	public Date getZulassungErfassungDatum() {
		return zulassungErfassungDatum;
	}

	/**
	 * @param aZulassungErfassungDatum the zulassungErfassungDatum
	 */
	public void setZulassungErfassungDatum(Date aZulassungErfassungDatum) {
		zulassungErfassungDatum = aZulassungErfassungDatum;
	}

	/**
	 * @return the endkundeZulassungDatum
	 */
	public Date getEndkundeZulassungDatum() {
		return endkundeZulassungDatum;
	}

	/**
	 * @param aEndkundeZulassungDatum the endkundeZulassungDatum
	 */
	public void setEndkundeZulassungDatum(Date aEndkundeZulassungDatum) {
		endkundeZulassungDatum = aEndkundeZulassungDatum;
	}

	/**
	 * @return the endkundeZulassungErfassungDatum
	 */
	public Date getEndkundeZulassungErfassungDatum() {
		return endkundeZulassungErfassungDatum;
	}

	/**
	 * @param aEndkundeZulassungErfassungDatum the endkundeZulassungErfassungDatum
	 */
	public void setEndkundeZulassungErfassungDatum(Date aEndkundeZulassungErfassungDatum) {
		endkundeZulassungErfassungDatum = aEndkundeZulassungErfassungDatum;
	}

	/**
	 * @return the endkundeZulassungVerkaufstypCode
	 */
	public String getEndkundeZulassungVerkaufstypCode() {
		return endkundeZulassungVerkaufstypCode;
	}

	/**
	 * @param aEndkundeZulassungVerkaufstypCode the endkundeZulassungVerkaufstypCode
	 */
	public void setEndkundeZulassungVerkaufstypCode(String aEndkundeZulassungVerkaufstypCode) {
		endkundeZulassungVerkaufstypCode = aEndkundeZulassungVerkaufstypCode;
	}

	/**
	 * @return the dwhDateChg
	 */
	public Date getDwhDateChg() {
		return dwhDateChg;
	}

	/**
	 * @param aDwhDateChg the dwhDateChg
	 */
	public void setDwhDateChg(Date aDwhDateChg) {
		dwhDateChg = aDwhDateChg;
	}

	/**
	 * @return the dwhMaxFahrzeugHistorieDatum
	 */
	public Date getDwhMaxFahrzeugHistorieDatum() {
		return dwhMaxFahrzeugHistorieDatum;
	}

	/**
	 * @param aDwhMaxFahrzeugHistorieDatum the dwhMaxFahrzeugHistorieDatum
	 */
	public void setDwhMaxFahrzeugHistorieDatum(Date aDwhMaxFahrzeugHistorieDatum) {
		dwhMaxFahrzeugHistorieDatum = aDwhMaxFahrzeugHistorieDatum;
	}

	/**
	 * @return the modellGruppeName
	 */
	public String getModellGruppeName() {
		return modellGruppeName;
	}

	/**
	 * @param aModellGruppeName the modellGruppeName
	 */
	public void setModellGruppeName(String aModellGruppeName) {
		modellGruppeName = aModellGruppeName;
	}

	/**
	 * @return the modellCode
	 */
	public String getModellCode() {
		return modellCode;
	}

	/**
	 * @param aModellCode the modellCode
	 */
	public void setModellCode(String aModellCode) {
		modellCode = aModellCode;
	}

	/**
	 * @return the modellJahr
	 */
	public Integer getModellJahr() {
		return modellJahr;
	}

	/**
	 * @param aModellJahr the modellJahr
	 */
	public void setModellJahr(Integer aModellJahr) {
		modellJahr = aModellJahr;
	}

	/**
	 * @return the ausstattungVariante
	 */
	public String getAusstattungVariante() {
		return ausstattungVariante;
	}

	/**
	 * @param aAusstattungVariante the ausstattungVariante
	 */
	public void setAusstattungVariante(String aAusstattungVariante) {
		ausstattungVariante = aAusstattungVariante;
	}

	/**
	 * @return the farbeNameAussen
	 */
	public String getFarbeNameAussen() {
		return farbeNameAussen;
	}

	/**
	 * @param aFarbeNameAussen the farbeNameAussen
	 */
	public void setFarbeNameAussen(String aFarbeNameAussen) {
		farbeNameAussen = aFarbeNameAussen;
	}

	/**
	 * @return the farbeNameInnen
	 */
	public String getFarbeNameInnen() {
		return farbeNameInnen;
	}

	/**
	 * @param aFarbeNameInnen the farbeNameInnen
	 */
	public void setFarbeNameInnen(String aFarbeNameInnen) {
		farbeNameInnen = aFarbeNameInnen;
	}

	/**
	 * @return the kraftstoffart
	 */
	public String getKraftstoffart() {
		return kraftstoffart;
	}

	/**
	 * @param aKraftstoffart the kraftstoffart
	 */
	public void setKraftstoffart(String aKraftstoffart) {
		kraftstoffart = aKraftstoffart;
	}

	/**
	 * @return the motorisierung
	 */
	public String getMotorisierung() {
		return motorisierung;
	}

	/**
	 * @param aMotorisierung the motorisierung
	 */
	public void setMotorisierung(String aMotorisierung) {
		motorisierung = aMotorisierung;
	}

	/**
	 * @return the getriebe
	 */
	public String getGetriebe() {
		return getriebe;
	}

	/**
	 * @param aGetriebe the getriebe
	 */
	public void setGetriebe(String aGetriebe) {
		getriebe = aGetriebe;
	}

	/**
	 * @return the ausstatung
	 */
	public String getAusstattung() {
		return ausstattung;
	}

	/**
	 * @param aAusstatung the ausstatung
	 */
	public void setAusstattung(String aAusstatung) {
		ausstattung = aAusstatung;
	}

	/**
	 * @return the auftragsart
	 */
	public String getAuftragsart() {
		return auftragsart;
	}

	/**
	 * @param aAuftragsart the auftragsart
	 */
	public void setAuftragsart(String aAuftragsart) {
		auftragsart = aAuftragsart;
	}

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param aStatus the status
	 */
	public void setStatus(String aStatus) {
		status = aStatus;
	}

	/**
	 * @return the statusDatumVon
	 */
	public Date getStatusDatumVon() {
		return statusDatumVon;
	}

	/**
	 * @param aStatusDatumVon the statusDatumVon
	 */
	public void setStatusDatumVon(Date aStatusDatumVon) {
		statusDatumVon = aStatusDatumVon;
	}

	/**
	 * @return the allokationDatum
	 */
	public Date getAllokationDatum() {
		return allokationDatum;
	}

	/**
	 * @param aAllokationDatum the allokationDatum
	 */
	public void setAllokationDatum(Date aAllokationDatum) {
		allokationDatum = aAllokationDatum;
	}

	/**
	 * @return the ankunftImporteurDatum
	 */
	public Date getAnkunftImporteurDatum() {
		return ankunftImporteurDatum;
	}

	/**
	 * @param aAnkunftImporteurDatum the ankunftImporteurDatum
	 */
	public void setAnkunftImporteurDatum(Date aAnkunftImporteurDatum) {
		ankunftImporteurDatum = aAnkunftImporteurDatum;
	}

	/**
	 * @return the idHaendlerAlsAktuell
	 */
	public Long getIdHaendlerAlsAktuell() {
		return idHaendlerAlsAktuell;
	}

	/**
	 * @param aIdHaendlerAlsAktuell the idHaendlerAlsAktuell
	 */
	public void setIdHaendlerAlsAktuell(Long aIdHaendlerAlsAktuell) {
		idHaendlerAlsAktuell = aIdHaendlerAlsAktuell;
	}

	/**
	 * @return the ankunftHaendlerDatum
	 */
	public Date getAnkunftHaendlerDatum() {
		return ankunftHaendlerDatum;
	}

	/**
	 * @param aAnkunftHaendlerDatum the ankunftHaendlerDatum
	 */
	public void setAnkunftHaendlerDatum(Date aAnkunftHaendlerDatum) {
		ankunftHaendlerDatum = aAnkunftHaendlerDatum;
	}

	/**
	 * @return the rechnungNummer
	 */
	public String getRechnungNummer() {
		return rechnungNummer;
	}

	/**
	 * @param aRechnungNummer the rechnungNummer
	 */
	public void setRechnungNummer(String aRechnungNummer) {
		rechnungNummer = aRechnungNummer;
	}

	/**
	 * @return the upe
	 */
	public Double getUpe() {
		return upe;
	}

	/**
	 * @param aUpe the upe
	 */
	public void setUpe(Double aUpe) {
		upe = aUpe;
	}

	/**
	 * @return the hep
	 */
	public BigDecimal getHep() {
		return hep;
	}

	/**
	 * @param aHep the hep
	 */
	public void setHep(BigDecimal aHep) {
		hep = aHep;
	}

	/**
	 * @return the kundenvertragDatum
	 */
	public Date getKundenvertragDatum() {
		return kundenvertragDatum;
	}

	/**
	 * @param aKundenvertragDatum the kundenvertragDatum
	 */
	public void setKundenvertragDatum(Date aKundenvertragDatum) {
		kundenvertragDatum = aKundenvertragDatum;
	}

	/**
	 * @return the kundenvertragErfassungDatum
	 */
	public Date getKundenvertragErfassungDatum() {
		return kundenvertragErfassungDatum;
	}

	/**
	 * @param aKundenvertragErfassungDatum the kundenvertragErfassungDatum
	 */
	public void setKundenvertragErfassungDatum(Date aKundenvertragErfassungDatum) {
		kundenvertragErfassungDatum = aKundenvertragErfassungDatum;
	}

	/**
	 * @return the zulassungVerkaufstypName
	 */
	public String getZulassungVerkaufstypName() {
		return zulassungVerkaufstypName;
	}

	/**
	 * @param aZulassungVerkaufstypName the zulassungVerkaufstypName
	 */
	public void setZulassungVerkaufstypName(String aZulassungVerkaufstypName) {
		zulassungVerkaufstypName = aZulassungVerkaufstypName;
	}

	/**
	 * @return the kfzKennzeichen
	 */
	public String getKfzKennzeichen() {
		return kfzKennzeichen;
	}

	/**
	 * @param aKfzKennzeichen the kfzKennzeichen
	 */
	public void setKfzKennzeichen(String aKfzKennzeichen) {
		kfzKennzeichen = aKfzKennzeichen;
	}

	/**
	 * @return the kundeName
	 */
	public String getEndkundeName() {
		return endkundeName;
	}

	/**
	 * @param aKundeName the kundeName
	 */
	public void setEndkundeName(String aKundeName) {
		endkundeName = aKundeName;
	}

	/**
	 * @return the grosskundeNummer
	 */
	public String getGrosskundeNummer() {
		return grosskundeNummer;
	}

	/**
	 * @param aGrosskundeNummer the grosskundeNummer
	 */
	public void setGrosskundeNummer(String aGrosskundeNummer) {
		grosskundeNummer = aGrosskundeNummer;
	}

	/**
	 * @return the endkundeZulassungVerkaufstypName
	 */
	public String getEndkundeZulassungVerkaufstypName() {
		return endkundeZulassungVerkaufstypName;
	}

	/**
	 * @param aEndkundeZulassungVerkaufstypName the endkundeZulassungVerkaufstypName
	 */
	public void setEndkundeZulassungVerkaufstypName(String aEndkundeZulassungVerkaufstypName) {
		endkundeZulassungVerkaufstypName = aEndkundeZulassungVerkaufstypName;
	}

	/**
	 * @return the wunschLieferDatum
	 */
	public Date getWunschLieferDatum() {
		return wunschLieferDatum;
	}

	/**
	 * @param aWunschLieferDatum the wunschLieferDatum
	 */
	public void setWunschLieferDatum(Date aWunschLieferDatum) {
		wunschLieferDatum = aWunschLieferDatum;
	}

	/**
	 * @return the kundenvertragArt
	 */
	public String getKundenvertragArt() {
		return kundenvertragArt;
	}

	/**
	 * @param aKundenvertragArt the kundenvertragArt
	 */
	public void setKundenvertragArt(String aKundenvertragArt) {
		kundenvertragArt = aKundenvertragArt;
	}

	/**
	 * @return the verkaeuferId
	 */
	public Integer getVerkaeuferId() {
		return verkaeuferId;
	}

	/**
	 * @param aVerkaeuferId the verkaeuferId
	 */
	public void setVerkaeuferId(Integer aVerkaeuferId) {
		verkaeuferId = aVerkaeuferId;
	}

	/**
	 * @return the verkaeuferName
	 */
	public String getVerkaeuferName() {
		return verkaeuferName;
	}

	/**
	 * @param aVerkaeuferName the verkaeuferName
	 */
	public void setVerkaeuferName(String aVerkaeuferName) {
		verkaeuferName = aVerkaeuferName;
	}


	/**
	 * @return the plannedRegDateVin
	 */
	public Date getPlannedRegDateVin() {
		return plannedRegDateVin;
	}

	/**
	 * @param aPlannedRegDateVin the plannedRegDateVin
	 */
	public void setPlannedRegDateVin(Date aPlannedRegDateVin) {
		plannedRegDateVin = aPlannedRegDateVin;
	}

	/**
	 * @return the plannedRegTypeVin
	 */
	public String getPlannedRegTypeVin() {
		return plannedRegTypeVin;
	}

	/**
	 * @param aPlannedRegTypeVin the plannedRegTypeVin
	 */
	public void setPlannedRegTypeVin(String aPlannedRegTypeVin) {
		plannedRegTypeVin = aPlannedRegTypeVin;
	}

	/**
	 * @return the plannedRegAsapFlagVin
	 */
	public String getPlannedRegAsapFlagVin() {
		return plannedRegAsapFlagVin;
	}

	/**
	 * @param aPlannedRegAsapFlagVin the plannedRegAsapFlagVin
	 */
	public void setPlannedRegAsapFlagVin(String aPlannedRegAsapFlagVin) {
		plannedRegAsapFlagVin = aPlannedRegAsapFlagVin;
	}

	/**
	 * @return the plannedRegDateOrder
	 */
	public Date getPlannedRegDateOrder() {
		return plannedRegDateOrder;
	}

	/**
	 * @param aPlannedRegDateOrder the plannedRegDateOrder
	 */
	public void setPlannedRegDateOrder(Date aPlannedRegDateOrder) {
		plannedRegDateOrder = aPlannedRegDateOrder;
	}

	/**
	 * @return the plannedRegTypeOrder
	 */
	public String getPlannedRegTypeOrder() {
		return plannedRegTypeOrder;
	}

	/**
	 * @param aPlannedRegTypeOrder the plannedRegTypeOrder
	 */
	public void setPlannedRegTypeOrder(String aPlannedRegTypeOrder) {
		plannedRegTypeOrder = aPlannedRegTypeOrder;
	}

	/**
	 * @return the plannedRegAsapFlagOrder
	 */
	public String getPlannedRegAsapFlagOrder() {
		return plannedRegAsapFlagOrder;
	}

	/**
	 * @param aPlannedRegAsapFlagOrder the plannedRegAsapFlagOrder
	 */
	public void setPlannedRegAsapFlagOrder(String aPlannedRegAsapFlagOrder) {
		plannedRegAsapFlagOrder = aPlannedRegAsapFlagOrder;
	}

	/**
	 * @return the requestedDeliveryDate
	 */
	public Date getRequestedDeliveryDate() {
		return requestedDeliveryDate;
	}

	/**
	 * @param aRequestedDeliveryDate the requestedDeliveryDate
	 */
	public void setRequestedDeliveryDate(Date aRequestedDeliveryDate) {
		requestedDeliveryDate = aRequestedDeliveryDate;
	}

	/**
	 * @return the vehicleLocationDescription
	 */
	public String getVehicleLocationDescription() {
		return vehicleLocationDescription;
	}

	/**
	 * @param aVehicleLocationDescription the vehicleLocationDescription
	 */
	public void setVehicleLocationDescription(String aVehicleLocationDescription) {
		vehicleLocationDescription = aVehicleLocationDescription;
	}

	/**
	 * @return the primaryStatus
	 */
	public String getPrimaryStatus() {
		return primaryStatus;
	}

	/**
	 * @param aPrimaryStatus the primaryStatus
	 */
	public void setPrimaryStatus(String aPrimaryStatus) {
		primaryStatus = aPrimaryStatus;
	}

	/**
	 * @return the primaryStatusDescription
	 */
	public String getPrimaryStatusDescription() {
		return primaryStatusDescription;
	}

	/**
	 * @param aPrimaryStatusDescription the primaryStatusDescription
	 */
	public void setPrimaryStatusDescription(String aPrimaryStatusDescription) {
		primaryStatusDescription = aPrimaryStatusDescription;
	}

	/**
	 * @return the secondaryStatus
	 */
	public String getSecondaryStatus() {
		return secondaryStatus;
	}

	/**
	 * @param aSecondaryStatus the secondaryStatus
	 */
	public void setSecondaryStatus(String aSecondaryStatus) {
		secondaryStatus = aSecondaryStatus;
	}

	/**
	 * @return the secondaryStatusDescription
	 */
	public String getSecondaryStatusDescription() {
		return secondaryStatusDescription;
	}

	/**
	 * @param aSecondaryStatusDescription the secondaryStatusDescription
	 */
	public void setSecondaryStatusDescription(String aSecondaryStatusDescription) {
		secondaryStatusDescription = aSecondaryStatusDescription;
	}

	/**
	 * @return the etaDate
	 */
	public Date getEtaDate() {
		return etaDate;
	}

	/**
	 * @param aEtaDate the etaDate
	 */
	public void setEtaDate(Date aEtaDate) {
		etaDate = aEtaDate;
	}

	/**
	 * @return the productionStatus
	 */
	public String getProductionStatus() {
		return productionStatus;
	}

	/**
	 * @param aProductionStatus the productionStatus
	 */
	public void setProductionStatus(String aProductionStatus) {
		productionStatus = aProductionStatus;
	}

	/**
	 * @return the extColorCode
	 */
	public String getExtColorCode() {
		return extColorCode;
	}

	/**
	 * @param aExtColorCode the extColorCode
	 */
	public void setExtColorCode(String aExtColorCode) {
		extColorCode = aExtColorCode;
	}

	/**
	 * @return the intColorCode
	 */
	public String getIntColorCode() {
		return intColorCode;
	}

	/**
	 * @param aIntColorCode the intColorCode
	 */
	public void setIntColorCode(String aIntColorCode) {
		intColorCode = aIntColorCode;
	}
}
