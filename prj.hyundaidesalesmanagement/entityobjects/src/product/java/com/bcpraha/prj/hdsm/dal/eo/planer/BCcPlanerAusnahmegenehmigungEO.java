package com.bcpraha.prj.hdsm.dal.eo.planer;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerAusnahmegenehmigungEO}
 * </p>
 * <p>
 * Description: Ausnahmegenehmigung EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 05/03/2019 12:33
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ENTITY_NAME)
public class BCcPlanerAusnahmegenehmigungEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_AUSNAHMEGENEHMIGUNG__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_HAENDLER__NAME)
	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME)
	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE__NULLABLE)
	private BCcPlanerStichtagPeriodeEO planerStichtagPeriode;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_MODELL_SET__NAME)
	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_KULANZ__NAME)
	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_DATUM_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_DATUM_VON__NAME)
	private Date modellSetDatumVon;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_DATUM_BIS__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_DATUM_BIS__NAME)
	private Date modellSetDatumBis;

	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_ANZAHL_FAHRZEUGE__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_ANZAHL_FAHRZEUGE__NAME)
	private Integer modellSetAnzahlFahrzeuge;

	@Size(max = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.BEGRUENDUNG__LENGTH)
	@Nullable(BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.BEGRUENDUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.BEGRUENDUNG__NAME)
	private String begruendung;

	@Override
	protected Object getBusinessKey() {
		return id;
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
	 * @return the haendler
	 */
	public BCcHaendlerEO getHaendler() {
		return haendler;
	}

	/**
	 * @param aHaendler the haendler
	 */
	public void setHaendler(BCcHaendlerEO aHaendler) {
		haendler = aHaendler;
	}

	/**
	 * @return the planerStichtagPeriode
	 */
	public BCcPlanerStichtagPeriodeEO getPlanerStichtagPeriode() {
		return planerStichtagPeriode;
	}

	/**
	 * @param aPlanerStichtagPeriode the planerStichtagPeriode
	 */
	public void setPlanerStichtagPeriode(BCcPlanerStichtagPeriodeEO aPlanerStichtagPeriode) {
		planerStichtagPeriode = aPlanerStichtagPeriode;
	}

	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
	}

	/**
	 * @param aModellSet the modellSet
	 */
	public void setModellSet(BCcModellSetEO aModellSet) {
		modellSet = aModellSet;
	}

	/**
	 * @return the kulanz
	 */
	public BCcKulanzEO getKulanz() {
		return kulanz;
	}

	/**
	 * @param aKulanz the kulanz
	 */
	public void setKulanz(BCcKulanzEO aKulanz) {
		kulanz = aKulanz;
	}

	/**
	 * @return the modellSetDatumVon
	 */
	public Date getModellSetDatumVon() {
		return modellSetDatumVon;
	}

	/**
	 * @param aModellSetDatumVon the modellSetDatumVon
	 */
	public void setModellSetDatumVon(Date aModellSetDatumVon) {
		modellSetDatumVon = aModellSetDatumVon;
	}

	/**
	 * @return the modellSetDatumBis
	 */
	public Date getModellSetDatumBis() {
		return modellSetDatumBis;
	}

	/**
	 * @param aModellSetDatumBis the modellSetDatumBis
	 */
	public void setModellSetDatumBis(Date aModellSetDatumBis) {
		modellSetDatumBis = aModellSetDatumBis;
	}

	/**
	 * @return the modellSetAnzahlFahrzeuge
	 */
	public Integer getModellSetAnzahlFahrzeuge() {
		return modellSetAnzahlFahrzeuge;
	}

	/**
	 * @param aModellSetAnzahlFahrzeuge the modellSetAnzahlFahrzeuge
	 */
	public void setModellSetAnzahlFahrzeuge(Integer aModellSetAnzahlFahrzeuge) {
		modellSetAnzahlFahrzeuge = aModellSetAnzahlFahrzeuge;
	}

	/**
	 * @return the begruendung
	 */
	public String getBegruendung() {
		return begruendung;
	}

	/**
	 * @param aBegruendung the begruendung
	 */
	public void setBegruendung(String aBegruendung) {
		begruendung = aBegruendung;
	}
}
