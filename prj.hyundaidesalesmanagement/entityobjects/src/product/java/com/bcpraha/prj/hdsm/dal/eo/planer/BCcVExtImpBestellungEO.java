package com.bcpraha.prj.hdsm.dal.eo.planer;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpBestellungEO}
 * </p>
 * <p>
 * Description: Entity object responsible for mapping of view V_EXT_IMP_BESTELLUNG which hold actual values from external system.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/4/2019 4:40 PM, 16.12.2019
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ENTITY_NAME)
@NamedQuery(name = BCsNamedQueries.NQ_GET_BESTELLUNG_NUMMER_LIST_TO_IMPORT,
		query = "select bi.bestellungNummer "
				+ " from BCcVExtImpBestellungEO bi "
				+ " left join BCcBestellungEO b on b.bestellungNummer = bi.bestellungNummer "
				+ " where b.dwhDateChg is null "
				+ " or b.dwhDateChg < bi.dateChg"
				+ " or (bi.storniert <> b.storniert)")
public class BCcVExtImpBestellungEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.BESTELLUNG_NUMMER__NAME, unique = true)
	private String bestellungNummer;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.HAENDLER_NUMMER_ALS_BESTELLUNG__NAME)
	private Integer haendlerNummerAlsBestellung;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.HAENDLER_NUMMER_ALS_FAKTURA__NAME)
	private Integer haendlerNummerAlsFaktura;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.HAENDLER_NUMMER_ALS_ZULASSUNG__NAME)
	private String haendlerNummerAlsZulassung;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.HAENDLER_NUMMER_ALS_AKTUELL__NAME)
	private Long haendlerNummerAlsAktuell;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.BESTELLUNG_DATUM__NAME)
	private Date bestellungDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.FSC_CODE__NAME)
	private String fscCode;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.MODELL_NAME__NAME)
	private String modellName;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.MODELL_BEZEICHNUNG__NAME)
	private String modellBezeichnung;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PRODUKTION_DATUM__NAME)
	private Date produktionDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.FGN__NAME)
	private String fgn;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.FAKTURA_DATUM__NAME)
	private Date fakturaDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.BESTELLUNG_STORNO_DATUM__NAME)
	private Date bestellungStornoDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.FAKTURA_STORNO_DATUM__NAME)
	private Date fakturaStornoDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.KFZ_RUECKNAHME_DATUM__NAME)
	private Date kfzRuecknahmeDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_CODE__NAME)
	private String zulassungVerkaufstypCode;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ZULASSUNG_DATUM__NAME)
	private Date zulassungDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date zulassungErfassungDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_CODE__NAME)
	private String endkundeZulassungVerkaufstypCode;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NAME)
	private Date endkundeZulassungDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date endkundeZulassungErfassungDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.MODELL_GRUPPE_NAME__NAME)
	private String modellGruppeName;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.MODELL_CODE__NAME)
	private String modellCode;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.MODELL_JAHR__NAME)
	private Integer modellJahr;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.AUSSTATTUNG_VARIANTE__NAME)
	private String ausstattungVariante;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.FARBE_NAME_AUSSEN__NAME)
	private String farbeNameAussen;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.FARBE_NAME_INNEN__NAME)
	private String farbeNameInnen;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.KRAFTSTOFFART__NAME)
	private String kraftstoffart;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.MOTORISIERUNG__NAME)
	private String motorisierung;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.GETRIEBE__NAME)
	private String getriebe;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.AUSSTATTUNG__NAME)
	private String ausstattung;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.AUFTRAGSART__NAME)
	private String auftragsart;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.STATUS__NAME)
	private String status;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.STATUS_DATUM_VON__NAME)
	private Date statusDatumVon;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ALLOKATION_DATUM__NAME)
	private Date allokationDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ANKUNFT_IMPORTEUR_DATUM__NAME)
	private Date ankunftImporteurDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ANKUNFT_HAENDLER_DATUM__NAME)
	private Date ankunftHaendlerDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.RECHNUNG_NUMMER__NAME)
	private Long rechnungNummer;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.UPE__NAME)
	private Double upe;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.HEP__NAME)
	private BigDecimal hep;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.KUNDENVERTRAG_DATUM__NAME)
	private Date kundenvertragDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.KUNDENVERTRAG_ERFASSUNG_DATUM__NAME)
	private Date kundenvertragErfassungDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ZULASSUNG_VERKAUFSTYP_NAME__NAME)
	private String zulassungVerkaufstypName;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.KFZ_KENNZEICHEN__NAME)
	private String kfzKennzeichen;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ENDKUNDE_NAME__NAME)
	private String endkundeName;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.GROSSKUNDE_NUMMER__NAME)
	private String grosskundeNummer;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_NAME__NAME)
	private String endkundeZulassungVerkaufstypName;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.IST_STORNIERT__NAME)
	private boolean storniert;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.DATE_CHG__NAME)
	private Date dateChg;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.DWH_MAX_FAHRZEUGHISTORIE_DATUM__NAME)
	private Date dwhMaxFahrzeugHistorieDatum;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.DATE_INS__NAME)
	private Date dateIns;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.DATE_UPD__NAME)
	private Date dateUpd;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.DATE_DEL__NAME)
	private Date dateDel;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.WUNSCH_LIEFER_DATUM__NAME)
	private Date wunschLieferDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.KUNDENVERTRAG_ART__NAME)
	private String kundenvertragArt;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.VERKAEUFER_ID__NAME)
	private Integer verkaeuferId;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.VERKAEUFER_NAME__NAME)
	private String verkaeuferName;

	//-- NEW COLS

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PLANNED_REG_DATE_VIN__NAME)
	private Date plannedRegDateVin;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PLANNED_REG_TYPE_VIN__NAME)
	private String plannedRegTypeVin;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_VIN__NAME)
	private String plannedRegAsapFlagVin;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PLANNED_REG_DATE_ORDER__NAME)
	private Date plannedRegDateOrder;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PLANNED_REG_TYPE_ORDER__NAME)
	private String plannedRegTypeOrder;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PLANNED_REG_ASAP_FLAG_ORDER__NAME)
	private String plannedRegAsapFlagOrder;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.REQUESTED_DELIVERY_DATE__NAME)
	private Date requestedDeliveryDate;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.VEHICLE_LOCATION_DESCRIPTION__NAME)
	private String vehicleLocationDescription;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PRIMARY_STATUS__NAME)
	private String	primaryStatus;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PRIMARY_STATUS_DESCRIPTION__NAME)
	private String primaryStatusDescription;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.SECONDARY_STATUS__NAME)
	private String secondaryStatus;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.SECONDARY_STATUS_DESCRIPTION__NAME)
	private String secondaryStatusDescription;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ETA_DATE__NAME)
	private Date etaDate;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.PRODUCTION_STATUS__NAME)
	private String productionStatus;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.EXT_COLOR_CODE__NAME)
	private String extColorCode;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.INT_COLOR_CODE__NAME)
	private String intColorCode;
	
	/**
	 * Default constructor
	 */
	public BCcVExtImpBestellungEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return bestellungNummer;
	}

	/**
	 * @return the haendlerNummerAlsBestellung
	 */
	public Integer getHaendlerNummerAlsBestellung() {
		return haendlerNummerAlsBestellung;
	}

	/**
	 * @return the haendlerNummerAlsFaktura
	 */
	public Integer getHaendlerNummerAlsFaktura() {
		return haendlerNummerAlsFaktura;
	}

	/**
	 * @return the haendlerNummerAlsZulassung
	 */
	public String getHaendlerNummerAlsZulassung() {
		return haendlerNummerAlsZulassung;
	}

	/**
	 * @return the bestellungNummer
	 */
	public String getBestellungNummer() {
		return bestellungNummer;
	}

	/**
	 * @return the bestellungDatum
	 */
	public Date getBestellungDatum() {
		return bestellungDatum;
	}

	/**
	 * @return the fscCode
	 */
	public String getFscCode() {
		return fscCode;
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
	 * @return the produktionDatum
	 */
	public Date getProduktionDatum() {
		return produktionDatum;
	}

	/**
	 * @return the fgn
	 */
	public String getFgn() {
		return fgn;
	}

	/**
	 * @return the fakturaDatum
	 */
	public Date getFakturaDatum() {
		return fakturaDatum;
	}

	/**
	 * @return the bestellungStornoDatum
	 */
	public Date getBestellungStornoDatum() {
		return bestellungStornoDatum;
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
	 * @return the zulassungTypCode
	 */
	public String getZulassungVerkaufstypCode() {
		return zulassungVerkaufstypCode;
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
	 * @return the vfwEndkundeZulassungTypCode
	 */
	public String getEndkundeZulassungVerkaufstypCode() {
		return endkundeZulassungVerkaufstypCode;
	}

	/**
	 * @return the vfwEndkundeZulassungDatum
	 */
	public Date getEndkundeZulassungDatum() {
		return endkundeZulassungDatum;
	}

	/**
	 * @return the vfwEndkundeZulassungErfassungDatum
	 */
	public Date getEndkundeZulassungErfassungDatum() {
		return endkundeZulassungErfassungDatum;
	}

	/**
	 * @return the storniert
	 */
	public boolean isStorniert() {
		return storniert;
	}

	/**
	 * @return the dateChg
	 */
	public Date getDateChg() {
		return dateChg;
	}

	/**
	 * @return the dwhMaxFahrzeugHistorieDatum
	 */
	public Date getDwhMaxFahrzeugHistorieDatum() {
		return dwhMaxFahrzeugHistorieDatum;
	}

	/**
	 * @return the dateIns
	 */
	public Date getDateIns() {
		return dateIns;
	}

	/**
	 * @return the dateUpd
	 */
	public Date getDateUpd() {
		return dateUpd;
	}

	/**
	 * @return the dateDel
	 */
	public Date getDateDel() {
		return dateDel;
	}

	/**
	 * @return the haendlerNummerAlsAktuell
	 */
	public Long getHaendlerNummerAlsAktuell() {
		return haendlerNummerAlsAktuell;
	}

	/**
	 * @return the modellGruppeName
	 */
	public String getModellGruppeName() {
		return modellGruppeName;
	}

	/**
	 * @return the modellCode
	 */
	public String getModellCode() {
		return modellCode;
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
	 * @return the allokationDatum
	 */
	public Date getAllokationDatum() {
		return allokationDatum;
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
	 * @return the rechnungNummer
	 */
	public Long getRechnungNummer() {
		return rechnungNummer;
	}

	/**
	 * @return the upe
	 */
	public Double getUpe() {
		return upe;
	}

	/**
	 * @return the hep
	 */
	public BigDecimal getHep() {
		return hep;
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
	 * @return the zulassungVerkaufstypName
	 */
	public String getZulassungVerkaufstypName() {
		return zulassungVerkaufstypName;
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
	 * @return the endkundeZulassungVerkaufstypName
	 */
	public String getEndkundeZulassungVerkaufstypName() {
		return endkundeZulassungVerkaufstypName;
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
