package com.bcpraha.prj.hdsm.dal.eo.planer.stichtag;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeHaendlerStandEO}
 * </p>
 * <p>
 * Description: Planer Stichtag Periode Haendler Stand EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/28/2019 15:19 AM
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ENTITY_NAME)
public class BCcPlanerStichtagPeriodeHaendlerStandEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_PLANER_STICHTAG_PERIODE_HAENDLER_STAND__NAME, unique = true)
	private Long id;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_PLANER_STICHTAG_PERIODE_MESSUNG__NAME, insertable = true, updatable = false)
	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_PLANER_STICHTAG_PERIODE_MESSUNG__NULLABLE)
	private BCcPlanerStichtagPeriodeMessungEO planerStichtagPeriodeMessung;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NAME)
	private Long idHaendlerAlsHauptStatistik;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_HAENDLER_ART__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.ID_HAENDLER_ART__NAME)
	private Long idHaendlerArt;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.WIRD_AUSGEWERTET__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.WIRD_AUSGEWERTET__NAME)
	private boolean wirdAusgewertet;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.JVZ__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.JVZ__NAME)
	private Integer jvz;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.JVZ_EINSTUFUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.JVZ_EINSTUFUNG__NAME)
	private Integer jvzEinstufung;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.SALES_EROEFFNUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.SALES_EROEFFNUNG_DATUM__NAME)
	private Date salesEroeffnungDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.SALES_KUENDIGUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.SALES_KUENDIGUNG_DATUM__NAME)
	private Date salesKuendigungDatum;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.IST_AKTIV__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.IST_AKTIV__NAME)
	private boolean istAktiv;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.DWH_DATE_CHG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_ENTITY.DWH_DATE_CHG__NAME)
	private Date dwhDateChg;

	/**
	 * Default constructor
	 */
	public BCcPlanerStichtagPeriodeHaendlerStandEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getId();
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
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @param aIdHaendler the idHaendler
	 */
	public void setIdHaendler(Long aIdHaendler) {
		idHaendler = aIdHaendler;
	}

	/**
	 * @return the idHaendlerAlsHauptStatistik
	 */
	public Long getIdHaendlerAlsHauptStatistik() {
		return idHaendlerAlsHauptStatistik;
	}

	/**
	 * @param aIdHaendlerAlsHauptStatistik the idHaendlerAlsHauptStatistik
	 */
	public void setIdHaendlerAlsHauptStatistik(Long aIdHaendlerAlsHauptStatistik) {
		idHaendlerAlsHauptStatistik = aIdHaendlerAlsHauptStatistik;
	}

	/**
	 * @return the idHaendlerArt
	 */
	public Long getIdHaendlerArt() {
		return idHaendlerArt;
	}

	/**
	 * @param aIdHaendlerArt the idHaendlerArt
	 */
	public void setIdHaendlerArt(Long aIdHaendlerArt) {
		idHaendlerArt = aIdHaendlerArt;
	}

	/**
	 * @return the wirdAusgewertet
	 */
	public boolean isWirdAusgewertet() {
		return wirdAusgewertet;
	}

	/**
	 * @param aWirdAusgewertet the wirdAusgewertet
	 */
	public void setWirdAusgewertet(boolean aWirdAusgewertet) {
		wirdAusgewertet = aWirdAusgewertet;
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
	 * @return the jvzEinstufung
	 */
	public Integer getJvzEinstufung() {
		return jvzEinstufung;
	}

	/**
	 * @param aJvzEinstufung the jvzEinstufung
	 */
	public void setJvzEinstufung(Integer aJvzEinstufung) {
		jvzEinstufung = aJvzEinstufung;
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
	 * @return the istAktiv
	 */
	public boolean isIstAktiv() {
		return istAktiv;
	}

	/**
	 * @param aIstAktiv the istAktiv
	 */
	public void setIstAktiv(boolean aIstAktiv) {
		istAktiv = aIstAktiv;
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
	 * @return the planerStichtagPeriodeMessung
	 */
	public BCcPlanerStichtagPeriodeMessungEO getPlanerStichtagPeriodeMessung() {
		return planerStichtagPeriodeMessung;
	}

	/**
	 * @param aPlanerStichtagPeriodeMessung the planerStichtagPeriodeMessung
	 */
	public void setPlanerStichtagPeriodeMessung(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung) {
		planerStichtagPeriodeMessung = aPlanerStichtagPeriodeMessung;
	}
}
