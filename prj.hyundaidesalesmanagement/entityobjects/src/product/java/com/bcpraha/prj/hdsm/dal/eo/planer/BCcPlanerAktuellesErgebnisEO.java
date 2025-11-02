package com.bcpraha.prj.hdsm.dal.eo.planer;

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
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerAktuellesErgebnisEO}
 * </p>
 * <p>
 * Description: Planer Aktuelles ergebnis EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/28/2019 7:47 AM
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ENTITY_NAME)
public class BCcPlanerAktuellesErgebnisEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ID_PLANER_AKTUELLES_ERGEBNIS__NAME, unique = true)
	private Long id;

	@Nullable(value = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendlerEO;

	@Size(max = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.NUTZUNG_TYP__LENGTH)
	@Nullable(BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.NUTZUNG_TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.NUTZUNG_TYP__NAME)
	private String nutzungTyp;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(value = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.DATUM__NAME)
	private Date datum;

	@Nullable(BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_GEWERTET__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_GEWERTET__NAME)
	private Integer anzahlGewertet;

	@Nullable(BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_GEWERTET_OHNE_KARENZ__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_GEWERTET_OHNE_KARENZ__NAME)
	private Integer anzahlGewertetOhneKarenz;

	@Nullable(BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_ROT__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_ROT__NAME)
	private Integer anzahlRot;

	@Nullable(BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_GRAU__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_AKTUELLES_ERGEBNIS_ENTITY.ANZAHL_GRAU__NAME)
	private Integer anzahlGrau;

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
	 * @return the haendlerEO
	 */
	public BCcHaendlerEO getHaendlerEO() {
		return haendlerEO;
	}

	/**
	 * @param aHaendlerEO the haendlerEO
	 */
	public void setHaendlerEO(BCcHaendlerEO aHaendlerEO) {
		haendlerEO = aHaendlerEO;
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
	 * @param aId the id
	 */
	public void setId(Long aId) {
		id = aId;
	}

	/**
	 * @return the nutzungTyp
	 */
	public String getNutzungTyp() {
		return nutzungTyp;
	}

	/**
	 * @param aNutzungTyp the nutzungTyp
	 */
	public void setNutzungTyp(String aNutzungTyp) {
		nutzungTyp = aNutzungTyp;
	}

	/**
	 * @return the datum
	 */
	public Date getDatum() {
		return datum;
	}

	/**
	 * @param aDatum the datum
	 */
	public void setDatum(Date aDatum) {
		datum = aDatum;
	}

	/**
	 * @return the anzahlGewertet
	 */
	public Integer getAnzahlGewertet() {
		return anzahlGewertet;
	}

	/**
	 * @param aAnzahlGewertet the anzahlGewertet
	 */
	public void setAnzahlGewertet(Integer aAnzahlGewertet) {
		anzahlGewertet = aAnzahlGewertet;
	}

	/**
	 * @return the anzahlGewertetOhneKarenz
	 */
	public Integer getAnzahlGewertetOhneKarenz() {
		return anzahlGewertetOhneKarenz;
	}

	/**
	 * @param aAnzahlGewertetOhneKarenz the anzahlGewertetOhneKarenz
	 */
	public void setAnzahlGewertetOhneKarenz(Integer aAnzahlGewertetOhneKarenz) {
		anzahlGewertetOhneKarenz = aAnzahlGewertetOhneKarenz;
	}

	/**
	 * @return the anzahlRot
	 */
	public Integer getAnzahlRot() {
		return anzahlRot;
	}

	/**
	 * @param aAnzahlRot the anzahlRot
	 */
	public void setAnzahlRot(Integer aAnzahlRot) {
		anzahlRot = aAnzahlRot;
	}

	/**
	 * @return the anzahlGrau
	 */
	public Integer getAnzahlGrau() {
		return anzahlGrau;
	}

	/**
	 * @param aAnzahlGrau the anzahlGrau
	 */
	public void setAnzahlGrau(Integer aAnzahlGrau) {
		anzahlGrau = aAnzahlGrau;
	}
}
