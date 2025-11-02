package com.bcpraha.prj.hdsm.dal.eo.vbmonitor;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdMonitorVolumenbonusEO}
 * </p>
 * <p>
 * Description: EO which is mapping V_BD_MONITOR_VOLUMENBONUS view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 11:18 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.ENTITY_NAME)
public class BCcVBdMonitorVolumenbonusEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.ID_HAENDLER__NAME)
	private Long idHandler;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.AKTIV__NAME)
	private boolean aktiv;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.IST_NEUWAGEN_HAENDLER_ART__NAME)
	private boolean istNeuwagenHaendlerArt;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.SALES_EROEFFNUNG_DATUM__NAME)
	private Date salesEroeffnungDatum;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.SALES_KUENDIGUNG_DATUM__NAME)
	private Date salesKuendigungDatum;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.REGION_NAME__NAME)
	private String regionName;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.DISTRIKT_CODE__NAME)
	private String distriktCode;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.DISTRIKT_LEITER_NAME__NAME)
	private String distriktLeiterName;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.IST_VB_MESSUNG__NAME)
	private boolean istVbMessung;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.HAENDLER_ART_BEZEICHNUNG__NAME)
	private String haendlerArtBezeichnung;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.HAENDLER_ORT__NAME)
	private String haendlerOrt;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.JVZ__NAME)
	private Integer jvz;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.JVZ_VORJAHR__NAME)
	private Integer jvzVorjahr;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.JVZ_EINSTUFUNG_VB__NAME)
	private Integer jvzEinstufungVb;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.ANZAHL_ZULASSUNGEN_IM_AKT_JAHR__NAME)
	private Integer anzahlZulassungenImAktJahr;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.IST_80_PROZENT_ZIELERREICHUNG__NAME)
	private boolean ist80ProzentZielerreich;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.IST_LW_HALTUNG__NAME)
	private boolean istLwHaltung;

	@Column(name = BCcgDbMetadata.V_BD_MONITOR_VOLUMENBONUS_ENTITY.IST_HGSI_VORJAHR__NAME)
	private boolean istHgsiVorjahr;

	@Override
	protected Object getBusinessKey() {
		return idHandler;
	}

	/**
	 * @return the idHandler
	 */
	public Long getIdHandler() {
		return idHandler;
	}

	/**
	 * @param aIdHandler the idHandler
	 */
	public void setIdHandler(Long aIdHandler) {
		idHandler = aIdHandler;
	}

	/**
	 * @return the aktiv
	 */
	public boolean isAktiv() {
		return aktiv;
	}

	/**
	 * @param aAktiv the aktiv
	 */
	public void setAktiv(boolean aAktiv) {
		aktiv = aAktiv;
	}

	/**
	 * @return the istNeuwagenHaendlerArt
	 */
	public boolean getIstNeuwagenHaendlerArt() {
		return istNeuwagenHaendlerArt;
	}

	/**
	 * @param aIstNeuwagenHaendlerArt the istNeuwagenHaendlerArt
	 */
	public void setIstNeuwagenHaendlerArt(boolean aIstNeuwagenHaendlerArt) {
		istNeuwagenHaendlerArt = aIstNeuwagenHaendlerArt;
	}

	/**
	 * @return the salesEroeffnungDatum
	 */
	public Date getSalesEroeffnungDatum() {
		return salesEroeffnungDatum;
	}

	/**
	 * @param aSalesEroeffnungDatum the salesEroeffnungDatum
	 */
	public void setSalesEroeffnungDatum(Date aSalesEroeffnungDatum) {
		salesEroeffnungDatum = aSalesEroeffnungDatum;
	}

	/**
	 * @return the salesKuendigungDatum
	 */
	public Date getSalesKuendigungDatum() {
		return salesKuendigungDatum;
	}

	/**
	 * @param aSalesKuendigungDatum the salesKuendigungDatum
	 */
	public void setSalesKuendigungDatum(Date aSalesKuendigungDatum) {
		salesKuendigungDatum = aSalesKuendigungDatum;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @param aRegionName the regionName
	 */
	public void setRegionName(String aRegionName) {
		regionName = aRegionName;
	}

	/**
	 * @return the distriktCode
	 */
	public String getDistriktCode() {
		return distriktCode;
	}

	/**
	 * @param aDistriktCode the distriktCode
	 */
	public void setDistriktCode(String aDistriktCode) {
		distriktCode = aDistriktCode;
	}

	/**
	 * @return the distriktLeiterName
	 */
	public String getDistriktLeiterName() {
		return distriktLeiterName;
	}

	/**
	 * @param aDistriktLeiterName the distriktLeiterName
	 */
	public void setDistriktLeiterName(String aDistriktLeiterName) {
		distriktLeiterName = aDistriktLeiterName;
	}

	/**
	 * @return the istVbMessung
	 */
	public boolean getIstVbMessung() {
		return istVbMessung;
	}

	/**
	 * @param aIstVbMessung the istVbMessung
	 */
	public void setIstVbMessung(boolean aIstVbMessung) {
		istVbMessung = aIstVbMessung;
	}

	/**
	 * @return the haendlerArtBezeichnung
	 */
	public String getHaendlerArtBezeichnung() {
		return haendlerArtBezeichnung;
	}

	/**
	 * @param aHaendlerArtBezeichnung the haendlerArtBezeichnung
	 */
	public void setHaendlerArtBezeichnung(String aHaendlerArtBezeichnung) {
		haendlerArtBezeichnung = aHaendlerArtBezeichnung;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

	/**
	 * @param aHaendlerNummer the haendlerNummer
	 */
	public void setHaendlerNummer(String aHaendlerNummer) {
		haendlerNummer = aHaendlerNummer;
	}

	/**
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
	}

	/**
	 * @param aHaendlerName the haendlerName
	 */
	public void setHaendlerName(String aHaendlerName) {
		haendlerName = aHaendlerName;
	}

	/**
	 * @return the haendlerOrt
	 */
	public String getHaendlerOrt() {
		return haendlerOrt;
	}

	/**
	 * @param aHaendlerOrt the haendlerOrt
	 */
	public void setHaendlerOrt(String aHaendlerOrt) {
		haendlerOrt = aHaendlerOrt;
	}

	/**
	 * @return the hauptHaendlerNummer
	 */
	public String getHauptHaendlerNummer() {
		return hauptHaendlerNummer;
	}

	/**
	 * @param aHauptHaendlerNummer the hauptHaendlerNummer
	 */
	public void setHauptHaendlerNummer(String aHauptHaendlerNummer) {
		hauptHaendlerNummer = aHauptHaendlerNummer;
	}

	/**
	 * @return the hauptHaendlerName
	 */
	public String getHauptHaendlerName() {
		return hauptHaendlerName;
	}

	/**
	 * @param aHauptHaendlerName the hauptHaendlerName
	 */
	public void setHauptHaendlerName(String aHauptHaendlerName) {
		hauptHaendlerName = aHauptHaendlerName;
	}

	/**
	 * @return the jvz
	 */
	public Integer getJvz() {
		return jvz;
	}

	/**
	 * @param aJvz the jvz
	 */
	public void setJvz(Integer aJvz) {
		jvz = aJvz;
	}

	/**
	 * @return the jvzVorjahr
	 */
	public Integer getJvzVorjahr() {
		return jvzVorjahr;
	}

	/**
	 * @param aJvzVorjahr the jvzVorjahr
	 */
	public void setJvzVorjahr(Integer aJvzVorjahr) {
		jvzVorjahr = aJvzVorjahr;
	}

	/**
	 * @return the jvzEinstufungVb
	 */
	public Integer getJvzEinstufungVb() {
		return jvzEinstufungVb;
	}

	/**
	 * @param aJvzEinstufungVb the jvzEinstufungVb
	 */
	public void setJvzEinstufungVb(Integer aJvzEinstufungVb) {
		jvzEinstufungVb = aJvzEinstufungVb;
	}

	/**
	 * @return the anzahlZulassungenImAktJahr
	 */
	public Integer getAnzahlZulassungenImAktJahr() {
		return anzahlZulassungenImAktJahr;
	}

	/**
	 * @param aAnzahlZulassungenImAktJahr the anzahlZulassungenImAktJahr
	 */
	public void setAnzahlZulassungenImAktJahr(Integer aAnzahlZulassungenImAktJahr) {
		anzahlZulassungenImAktJahr = aAnzahlZulassungenImAktJahr;
	}

	/**
	 * @return the ist80ProzentZielerreich
	 */
	public boolean getIst80ProzentZielerreich() {
		return ist80ProzentZielerreich;
	}

	/**
	 * @param aIst80ProzentZielerreich the ist80ProzentZielerreich
	 */
	public void setIst80ProzentZielerreich(boolean aIst80ProzentZielerreich) {
		ist80ProzentZielerreich = aIst80ProzentZielerreich;
	}

	/**
	 * @return the istLwHaltung
	 */
	public boolean getIstLwHaltung() {
		return istLwHaltung;
	}

	/**
	 * @param aIstLwHaltung the istLwHaltung
	 */
	public void setIstLwHaltung(boolean aIstLwHaltung) {
		istLwHaltung = aIstLwHaltung;
	}

	/**
	 * @return the istHgsiVorjahr
	 */
	public boolean getIstHgsiVorjahr() {
		return istHgsiVorjahr;
	}

	/**
	 * @param aIstHgsiVorjahr the istHgsiVorjahr
	 */
	public void setIstHgsiVorjahr(boolean aIstHgsiVorjahr) {
		istHgsiVorjahr = aIstHgsiVorjahr;
	}

}
