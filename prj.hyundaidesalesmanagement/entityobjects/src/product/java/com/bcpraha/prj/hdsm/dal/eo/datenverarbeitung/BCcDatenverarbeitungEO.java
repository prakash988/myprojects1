package com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungEO}
 * </p>
 * <p>
 * Description: Base data for Datenverarbeitung definition EO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/9/2019 11:01 AM
 */
@Entity
@Table(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ENTITY_NAME)
public class BCcDatenverarbeitungEO extends BCcAbstractCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ID_DATENVERARBEITUNG__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ID_DATENVERARBEITUNG_TYP__NAME)
	@Nullable(value = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ID_DATENVERARBEITUNG_TYP__NULLABLE)
	private BCcDatenverarbeitungTypEO datenverarbeitungTyp;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(value = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.DATUM_START__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.DATUM_START__NAME)
	private Date datumStart;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(value = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.DATUM_ENDE__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.DATUM_ENDE__NAME)
	private Date datumEnde;

	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_ALLE_WARTENDE__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_ALLE_WARTENDE__NAME)
	private Integer anzahlAlleWartende;

	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_ERFOLGREICH_VERARBEITET__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_ERFOLGREICH_VERARBEITET__NAME)
	private Integer anzahlErfolgreichVerarbeitet;

	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_IGNORIERT__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_IGNORIERT__NAME)
	private Integer anzahlIgnoriert;

	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_FEHLERHAFT__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_ENTITY.ANZAHL_FEHLERHAFT__NAME)
	private Integer anzahlFehlerhaft;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = BCcgEOMetadata.DATENVERARBEITUNG_MELDUNG_EO.DATENVERARBEITUNG)
	@Cascade({
			CascadeType.SAVE_UPDATE
	})
	private List<BCcDatenverarbeitungMeldungEO> datenverarbeitungMeldungList = new ArrayList<>();

	/**
	 * Default constructor
	 */
	public BCcDatenverarbeitungEO() {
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
	 * @return the datumStart
	 */
	public Date getDatumStart() {
		return datumStart;
	}

	/**
	 * @param aDatumStart the datumStart
	 */
	public void setDatumStart(Date aDatumStart) {
		datumStart = aDatumStart;
	}

	/**
	 * @return the datumEnde
	 */
	public Date getDatumEnde() {
		return datumEnde;
	}

	/**
	 * @param aDatumEnde the datumEnde
	 */
	public void setDatumEnde(Date aDatumEnde) {
		datumEnde = aDatumEnde;
	}

	/**
	 * @return the anzahlAlleWartende
	 */
	public Integer getAnzahlAlleWartende() {
		return anzahlAlleWartende;
	}

	/**
	 * @param aAnzahlAlleWartende the anzahlAlleWartende
	 */
	public void setAnzahlAlleWartende(Integer aAnzahlAlleWartende) {
		anzahlAlleWartende = aAnzahlAlleWartende;
	}

	/**
	 * @return the anzahlErfolgreichVerarbeitet
	 */
	public Integer getAnzahlErfolgreichVerarbeitet() {
		return anzahlErfolgreichVerarbeitet;
	}

	/**
	 * @param aAnzahlErfolgreichVerarbeitet the anzahlErfolgreichVerarbeitet
	 */
	public void setAnzahlErfolgreichVerarbeitet(Integer aAnzahlErfolgreichVerarbeitet) {
		anzahlErfolgreichVerarbeitet = aAnzahlErfolgreichVerarbeitet;
	}

	/**
	 * @return the anzahlIgnoriert
	 */
	public Integer getAnzahlIgnoriert() {
		return anzahlIgnoriert;
	}

	/**
	 * @param aAnzahlIgnoriert the anzahlIgnoriert
	 */
	public void setAnzahlIgnoriert(Integer aAnzahlIgnoriert) {
		anzahlIgnoriert = aAnzahlIgnoriert;
	}

	/**
	 * @return the anzahlFehlerhaft
	 */
	public Integer getAnzahlFehlerhaft() {
		return anzahlFehlerhaft;
	}

	/**
	 * @param aAnzahlFehlerhaft the anzahlFehlerhaft
	 */
	public void setAnzahlFehlerhaft(Integer aAnzahlFehlerhaft) {
		anzahlFehlerhaft = aAnzahlFehlerhaft;
	}

	/**
	 * @return the datenverarbeitungTyp
	 */
	public BCcDatenverarbeitungTypEO getDatenverarbeitungTyp() {
		return datenverarbeitungTyp;
	}

	/**
	 * @param aDatenverarbeitungTyp the datenverarbeitungTyp
	 */
	public void setDatenverarbeitungTyp(BCcDatenverarbeitungTypEO aDatenverarbeitungTyp) {
		datenverarbeitungTyp = aDatenverarbeitungTyp;
	}

	/**
	 * @return list of all Meldungen
	 */
	public List<BCcDatenverarbeitungMeldungEO> getDatenverarbeitungMeldungList() {
		return datenverarbeitungMeldungList;
	}

	/**
	 * @param aDatenverarbeitungMeldungList the datenverarbeitungMeldungList
	 */
	public void setDatenverarbeitungMeldungList(List<BCcDatenverarbeitungMeldungEO> aDatenverarbeitungMeldungList) {
		datenverarbeitungMeldungList = aDatenverarbeitungMeldungList;
	}
}
