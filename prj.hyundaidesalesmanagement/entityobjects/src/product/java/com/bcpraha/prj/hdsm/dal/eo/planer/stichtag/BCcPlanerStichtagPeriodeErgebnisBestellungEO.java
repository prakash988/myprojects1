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

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.dal.common.planer.BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeErgebnisBestellungEO}
 * </p>
 * <p>
 * Description: Planer Stichtag Periode Ergebnis Bestellung EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/29/2019 7:29 AM
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_ENTITY.ENTITY_NAME)
public class BCcPlanerStichtagPeriodeErgebnisBestellungEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name= BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET__NAME)
	private BCcPlanerStichtagPeriodeErgebnisModellSetEO planerStichtagPeriodErgebnisModellSet;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_ENTITY.ID_BESTELLUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_ENTITY.ID_BESTELLUNG__NAME)
	private Long idBestellung;

	@Type(type = BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_ENTITY.WERTUNG_TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG_ENTITY.WERTUNG_TYP__NAME)
	private BCnBestellungWertungTyp wertungTyp;

	/**
	 * Default constructor
	 */
	public BCcPlanerStichtagPeriodeErgebnisBestellungEO() {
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
	 * @return the planerStichtagPeriodErgebnisModellSet
	 */
	public BCcPlanerStichtagPeriodeErgebnisModellSetEO getPlanerStichtagPeriodErgebnisModellSet() {
		return planerStichtagPeriodErgebnisModellSet;
	}

	/**
	 * @param aPlanerStichtagPeriodErgebnisModellSet the planerStichtagPeriodErgebnisModellSet
	 */
	public void setPlanerStichtagPeriodErgebnisModellSet(BCcPlanerStichtagPeriodeErgebnisModellSetEO aPlanerStichtagPeriodErgebnisModellSet) {
		planerStichtagPeriodErgebnisModellSet = aPlanerStichtagPeriodErgebnisModellSet;
	}

	/**
	 * @return the idBestellung
	 */
	public Long getIdBestellung() {
		return idBestellung;
	}

	/**
	 * @param aIdBestellung the idBestellung
	 */
	public void setIdBestellung(Long aIdBestellung) {
		idBestellung = aIdBestellung;
	}

	/**
	 * @return the wertungTyp
	 */
	public BCnBestellungWertungTyp getWertungTyp() {
		return wertungTyp;
	}

	/**
	 * @param aWertungTyp the wertungTyp
	 */
	public void setWertungTyp(BCnBestellungWertungTyp aWertungTyp) {
		wertungTyp = aWertungTyp;
	}
}
