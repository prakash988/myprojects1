package com.bcpraha.prj.hdsm.dal.eo.planer.stichtag;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeErgebnisModellSetEO}
 * </p>
 * <p>
 * Description: Planer Stichtag Periode Ergebnis Modell Set EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/28/2019 15:32 AM
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.ENTITY_NAME)
public class BCcPlanerStichtagPeriodeErgebnisModellSetEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS__NAME)
	private Long idPlanerStichtagPeriodeErgebnis;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.ID_MODELL_SET__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.MIN_ANZAHL__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.MIN_ANZAHL__NAME)
	private Integer minAnzahl;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL__NAME)
	private Integer istAnzahl;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL_GUELTIG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL_GUELTIG__NAME)
	private Integer istAnzahlGueltig;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL_IN_KARENZZEIT__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL_IN_KARENZZEIT__NAME)
	private Integer istAnzahlInKarenzzeit;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL_AUSNAHMEGENEHMIGUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_ANZAHL_AUSNAHMEGENEHMIGUNG__NAME)
	private Integer istAnzahlAusnahmegenehmigung;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_BASIS_BEDINGUNG_ERFUELLT__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_ENTITY.IST_BASIS_BEDINGUNG_ERFUELLT__NAME)
	private boolean istBasisBedingungErfuellt;

	@OneToMany(mappedBy = BCcgEOMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_EO.PLANER_STICHTAG_PERIOD_ERGEBNIS_MODELL_SET, cascade =  javax.persistence.CascadeType.ALL)
	@Cascade({
			CascadeType.ALL
	})
	private List<BCcPlanerStichtagPeriodeErgebnisBestellungEO> planerStichtagPeriodErgebnisBestellungEOList = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEOMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_EO.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET, cascade =  javax.persistence.CascadeType.ALL)
	@Cascade({
			CascadeType.ALL,
	})
	private List<BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO> planerStichtagPeriodeErgebnisAusnahmegenehmigungList = new ArrayList<>();

	/**
	 * Default constructor
	 */
	public BCcPlanerStichtagPeriodeErgebnisModellSetEO() {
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
	 * @return the idPlanerStichtagPeriodeErgebnis
	 */
	public Long getIdPlanerStichtagPeriodeErgebnis() {
		return idPlanerStichtagPeriodeErgebnis;
	}

	/**
	 * @param aIdPlanerStichtagPeriodeErgebnis the idPlanerStichtagPeriodeErgebnis
	 */
	public void setIdPlanerStichtagPeriodeErgebnis(Long aIdPlanerStichtagPeriodeErgebnis) {
		idPlanerStichtagPeriodeErgebnis = aIdPlanerStichtagPeriodeErgebnis;
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}

	/**
	 * @param aIdModellSet the idModellSet
	 */
	public void setIdModellSet(Long aIdModellSet) {
		idModellSet = aIdModellSet;
	}

	/**
	 * @return the minAnzahl
	 */
	public Integer getMinAnzahl() {
		return minAnzahl;
	}

	/**
	 * @param aMinAnzahl the minAnzahl
	 */
	public void setMinAnzahl(Integer aMinAnzahl) {
		minAnzahl = aMinAnzahl;
	}

	/**
	 * @return the istAnzahl
	 */
	public Integer getIstAnzahl() {
		return istAnzahl;
	}

	/**
	 * @param aIstAnzahl the istAnzahl
	 */
	public void setIstAnzahl(Integer aIstAnzahl) {
		istAnzahl = aIstAnzahl;
	}

	/**
	 * @return the istAnzahlGueltig
	 */
	public Integer getIstAnzahlGueltig() {
		return istAnzahlGueltig;
	}

	/**
	 * @param aIstAnzahlGueltig the istAnzahlGueltig
	 */
	public void setIstAnzahlGueltig(Integer aIstAnzahlGueltig) {
		istAnzahlGueltig = aIstAnzahlGueltig;
	}

	/**
	 * @return the istAnzahlInKarenzzeit
	 */
	public Integer getIstAnzahlInKarenzzeit() {
		return istAnzahlInKarenzzeit;
	}

	/**
	 * @param aIstAnzahlInKarenzzeit the istAnzahlInKarenzzeit
	 */
	public void setIstAnzahlInKarenzzeit(Integer aIstAnzahlInKarenzzeit) {
		istAnzahlInKarenzzeit = aIstAnzahlInKarenzzeit;
	}

	/**
	 * @return the istAnzahlAusnahmegenehmigung
	 */
	public Integer getIstAnzahlAusnahmegenehmigung() {
		return istAnzahlAusnahmegenehmigung;
	}

	/**
	 * @param aIstAnzahlAusnahmegenehmigung the istAnzahlAusnahmegenehmigung
	 */
	public void setIstAnzahlAusnahmegenehmigung(Integer aIstAnzahlAusnahmegenehmigung) {
		istAnzahlAusnahmegenehmigung = aIstAnzahlAusnahmegenehmigung;
	}

	/**
	 * @return the istBasisBedingungErfuellt
	 */
	public boolean isIstBasisBedingungErfuellt() {
		return istBasisBedingungErfuellt;
	}

	/**
	 * @param aIstBasisBedingungErfuellt the istBasisBedingungErfuellt
	 */
	public void setIstBasisBedingungErfuellt(boolean aIstBasisBedingungErfuellt) {
		istBasisBedingungErfuellt = aIstBasisBedingungErfuellt;
	}

	/**
	 * @return the planerStichtagPeriodErgebnisBestellungEOList
	 */
	public List<BCcPlanerStichtagPeriodeErgebnisBestellungEO> getPlanerStichtagPeriodErgebnisBestellungEOList() {
		return planerStichtagPeriodErgebnisBestellungEOList;
	}

	/**
	 * @param aPlanerStichtagPeriodErgebnisBestellungEOList the planerStichtagPeriodErgebnisBestellungEOList
	 */
	public void setPlanerStichtagPeriodErgebnisBestellungEOList(List<BCcPlanerStichtagPeriodeErgebnisBestellungEO> aPlanerStichtagPeriodErgebnisBestellungEOList) {
		planerStichtagPeriodErgebnisBestellungEOList = aPlanerStichtagPeriodErgebnisBestellungEOList;
	}

	/**
	 * @return the planerStichtagPeriodeErgebnisAusnahmegenehmigungList
	 */
	public List<BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO> getPlanerStichtagPeriodeErgebnisAusnahmegenehmigungList() {
		return planerStichtagPeriodeErgebnisAusnahmegenehmigungList;
	}

	/**
	 * @param aPlanerStichtagPeriodeErgebnisAusnahmegenehmigungList the planerStichtagPeriodeErgebnisAusnahmegenehmigungList
	 */
	public void setPlanerStichtagPeriodeErgebnisAusnahmegenehmigungList(List<BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO> aPlanerStichtagPeriodeErgebnisAusnahmegenehmigungList) {
		planerStichtagPeriodeErgebnisAusnahmegenehmigungList = aPlanerStichtagPeriodeErgebnisAusnahmegenehmigungList;
	}
}
