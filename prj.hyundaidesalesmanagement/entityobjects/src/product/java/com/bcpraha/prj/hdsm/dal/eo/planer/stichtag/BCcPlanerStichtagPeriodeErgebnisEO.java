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

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnStichtagPeriodeErgebnisQuelle;
import com.bcpraha.prj.hdsm.dal.common.planer.BCcStichtagPeriodeErgebnisQuelleEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeErgebnisEO}
 * </p>
 * <p>
 * Description: Planer stichtag period Ergebnis EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 3/26/2019 07:24 PM
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ENTITY_NAME)
public class BCcPlanerStichtagPeriodeErgebnisEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS__NAME, unique = true)
	private Long id;

	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ID_PLANER_STICHTAG_PERIODE_MESSUNG__NAME)
	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ID_PLANER_STICHTAG_PERIODE_MESSUNG__NULLABLE)
	private BCcPlanerStichtagPeriodeMessungEO planerStichtagPeriodeMessung;

	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.SIND_BASIS_BEDINGUNGEN_ERFUELLT__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.SIND_BASIS_BEDINGUNGEN_ERFUELLT__NAME)
	private boolean sindBasisBedingungenErfuellt;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.BASIS_BEDINGUNGEN_TEST_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.BASIS_BEDINGUNGEN_TEST_DATUM__NAME)
	private Date basisBedingungenTestDatum;

	@Type(type = BCcStichtagPeriodeErgebnisQuelleEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ERGEBNIS_QUELLE__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ERGEBNIS_QUELLE__NAME)
	private BCnStichtagPeriodeErgebnisQuelle ergebnisQuelle;

	/**
	 * Default constructor
	 */
	public BCcPlanerStichtagPeriodeErgebnisEO() {
		super();
	}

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

	/**
	 * @return the sindBasisBedingungenErfuellt
	 */
	public boolean isSindBasisBedingungenErfuellt() {
		return sindBasisBedingungenErfuellt;
	}

	/**
	 * @param aSindBasisBedingungenErfuellt the sindBasisBedingungenErfuellt
	 */
	public void setSindBasisBedingungenErfuellt(boolean aSindBasisBedingungenErfuellt) {
		sindBasisBedingungenErfuellt = aSindBasisBedingungenErfuellt;
	}

	/**
	 * @return the basisBedingungenTestDatum
	 */
	public Date getBasisBedingungenTestDatum() {
		return basisBedingungenTestDatum;
	}

	/**
	 * @param aBasisBedingungenTestDatum the basisBedingungenTestDatum
	 */
	public void setBasisBedingungenTestDatum(Date aBasisBedingungenTestDatum) {
		basisBedingungenTestDatum = aBasisBedingungenTestDatum;
	}

	/**
	 * @return the ergebnisQuelle
	 */
	public BCnStichtagPeriodeErgebnisQuelle getErgebnisQuelle() {
		return ergebnisQuelle;
	}

	/**
	 * @param aErgebnisQuelle the ergebnisQuelle
	 */
	public void setErgebnisQuelle(BCnStichtagPeriodeErgebnisQuelle aErgebnisQuelle) {
		ergebnisQuelle = aErgebnisQuelle;
	}

}
