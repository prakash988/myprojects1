package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetGruppeEO}
 * </p>
 * <p>
 * Description: Model set gruppe EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 27.02 15:00:50
 */

@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.ENTITY_NAME)
@Inheritance(strategy = InheritanceType.JOINED)
public class BCcModellSetGruppeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.ID_MODELL_SET_GRUPPE__NAME, unique = true)
	private Long id;

	@Size(max = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.NUTZUNG_TYP__LENGTH)
	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.NUTZUNG_TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.NUTZUNG_TYP__NAME)
	/* LPTASK ladislav.nagy 19.10.2021 0:14  Rename the field to nutzungTyp */
	private String nutzungType;

	@OneToMany(mappedBy = BCcgEOMetadata.MODELL_SET_EO.MODELL_SET_GRUPPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEOMetadata.MODELL_SET_EO.SORTING_INDEX)
	private List<BCcModellSetEO> modellSetList = new ArrayList<>();

	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.JAHR__NAME)
	private Integer jahr;

	/* LPTASK ladislav.nagy 20.04.2020 23:15  int instead of Integer ?? */
	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.KARENZZEIT_IN_TAGEN__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.KARENZZEIT_IN_TAGEN__NAME)
	private int karenzzeitInTagen;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.ID_DOKUMENT_ALS_REPORT_SCHABLONE__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.ID_DOKUMENT_ALS_REPORT_SCHABLONE__NAME, insertable = false, updatable = false)
	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY.ID_DOKUMENT_ALS_REPORT_SCHABLONE__NULLABLE)
	private BCcDokumentEO dokumentAlsReportSchablone;

	/**
	 * Default constructor
	 */
	public BCcModellSetGruppeEO() {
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
	 * @return the nutzungType
	 */
	public String getNutzungType() {
		return nutzungType;
	}

	/**
	 * @return the jahr
	 */
	public Integer getJahr() {
		return jahr;
	}

	/**
	 * @return the modellSetList
	 */
	public List<BCcModellSetEO> getModellSetList() {
		return modellSetList;
	}

	/**
	 * @return the karenzzeitInTagen
	 */
	public int getKarenzzeitInTagen() {
		return karenzzeitInTagen;
	}

	/**
	 * @return the dokument als report schablone
	 */
	public BCcDokumentEO getDokumentAlsReportSchablone() {
		return dokumentAlsReportSchablone;
	}

}
