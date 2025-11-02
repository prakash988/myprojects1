package com.bcpraha.prj.hdsm.dal.eo.planer.stichtag;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO}
 * </p>
 * <p>
 * Description: Planer Stichtag Periode Ergebnis Ausnahmegenehmigung EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/29/2019 7:45 AM
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_ENTITY.ENTITY_NAME)
public class BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG__NAME, unique = true)
	private int id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name= BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET__NAME)
	private BCcPlanerStichtagPeriodeErgebnisModellSetEO planerStichtagPeriodeErgebnisModellSet;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_AUSNAHMEGENEHMIGUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_AUSNAHMEGENEHMIGUNG__NAME)
	private Long idPlanerAusnahmegenehmigung;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_ANZAHL_FAHRZEUGE__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG_ENTITY.MODELL_SET_ANZAHL_FAHRZEUGE__NAME)
	private Integer modellSetAnzahlFahrzeuge;

	/**
	 * Default constructor
	 */
	public BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getId();
	}

	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}

	/**
	 * @param aId the id
	 */
	public void setId(int aId) {
		id = aId;
	}

	/**
	 * @return the planerStichtagPeriodeErgebnisModellSet
	 */
	public BCcPlanerStichtagPeriodeErgebnisModellSetEO getPlanerStichtagPeriodeErgebnisModellSet() {
		return planerStichtagPeriodeErgebnisModellSet;
	}

	/**
	 * @param aPlanerStichtagPeriodeErgebnisModellSet the planerStichtagPeriodeErgebnisModellSet
	 */
	public void setPlanerStichtagPeriodeErgebnisModellSet(BCcPlanerStichtagPeriodeErgebnisModellSetEO aPlanerStichtagPeriodeErgebnisModellSet) {
		planerStichtagPeriodeErgebnisModellSet = aPlanerStichtagPeriodeErgebnisModellSet;
	}

	/**
	 * @return the idPlanerAusnahmegenehmigung
	 */
	public Long getIdPlanerAusnahmegenehmigung() {
		return idPlanerAusnahmegenehmigung;
	}

	/**
	 * @param aIdPlanerAusnahmegenehmigung the idPlanerAusnahmegenehmigung
	 */
	public void setIdPlanerAusnahmegenehmigung(Long aIdPlanerAusnahmegenehmigung) {
		idPlanerAusnahmegenehmigung = aIdPlanerAusnahmegenehmigung;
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
}
