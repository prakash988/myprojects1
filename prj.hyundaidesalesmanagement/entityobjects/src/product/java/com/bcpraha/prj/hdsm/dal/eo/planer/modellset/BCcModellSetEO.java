package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import java.util.ArrayList;
import java.util.Date;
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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;
import com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcModellSetWerkEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetEO}
 * </p>
 * <p>
 * Description: Model set EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 27.02 14:54:41
 */

@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_ENTITY.ENTITY_NAME)
@Inheritance(strategy = InheritanceType.JOINED)
public class BCcModellSetEO extends BCcCommonPersistentEO {

	/* LPTASK 7 16.04.2020 11:49  Rename to idModellSet*/
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_ALS_HAUPT__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_ALS_HAUPT__NULLABLE)
	private BCcModellSetEO modelSetAlsHaupt;

	@Nullable(BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_ALS_HAUPT__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_ALS_HAUPT__NAME, insertable = false, updatable = false)
	private Long idModellSetAlsHaupt;

	@OneToMany(mappedBy = BCcgEOMetadata.MODELL_GRUPPE_IN_MODELL_SET_EO.MODELL_SET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcModellGruppeInModellSetEO> modellGruppeList = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEOMetadata.MODELL_SET_MIN_ANZAHL_EO.MODELL_SET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcModellSetMinAnzahlEO> modellSetMinAnzahlList = new ArrayList<>();

	@Nullable(BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_GRUPPE__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_GRUPPE__NAME)
	private Long idModellSetGruppe;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_GRUPPE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET_GRUPPE__NULLABLE)
	private BCcModellSetGruppeEO modellSetGruppe;

	@OneToMany(mappedBy = BCcgEOMetadata.MODELL_SET_TEST_PERIODE_EO.MODELL_SET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcModellSetTestPeriodeEO> modellSetTestPeriodeList = new ArrayList<>();

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_ENTITY.DATUM_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.DATUM_VON__NAME)
	private Date datumVon;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_ENTITY.DATUM_BIS__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.DATUM_BIS__NAME)
	private Date datumBis;

	@Size(max = BCcgDbMetadata.MODELL_SET_ENTITY.NAME__LENGTH)
	@Nullable(BCcgDbMetadata.MODELL_SET_ENTITY.NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.NAME__NAME)
	private String name;

	@Nullable(BCcgDbMetadata.MODELL_SET_ENTITY.SORTIERUNG_INDEX__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.SORTIERUNG_INDEX__NAME)
	private Integer sortingIndex;

	@Nullable(BCcgDbMetadata.MODELL_SET_ENTITY.HAENDLER_VERTRAG_ART_ID__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.HAENDLER_VERTRAG_ART_ID__NAME)
	private Long haendlerVertragArtId;

	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.BESTELLUNGEN_BEIM_HAUPT_NUTZEN__NAME)
	private Boolean bestellungenBeimHauptNutzen;

	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.AUSNAHMEGENEHMIGUNGEN_BEIM_HAUPT_NUTZEN__NAME)
	private Boolean ausnahmegenehmigungenBeimHauptNutzen;

	@Type(type = BCcModellSetWerkEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.MODELL_SET_ENTITY.MODELL_SET_WERK__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_ENTITY.MODELL_SET_WERK__NAME)
	private BCnModellSetWerk modellSetWerk;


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
	 * @return the modelSetAlsHaupt
	 */
	public BCcModellSetEO getModelSetAlsHaupt() {
		return modelSetAlsHaupt;
	}

	/**
	 * @return the idModellSetAlsHaupt
	 */
	public Long getIdModellSetAlsHaupt() {
		return idModellSetAlsHaupt;
	}

	/**
	 * @return the modellGruppeList
	 */
	public List<BCcModellGruppeInModellSetEO> getModellGruppeList() {
		return modellGruppeList;
	}

	/**
	 * @return the modellSetTestIntervallList
	 */
	public List<BCcModellSetTestPeriodeEO> getModellSetTestPeriodeList() {
		return modellSetTestPeriodeList;
	}

	/**
	 * @return the datumVon
	 */
	public Date getDatumVon() {
		return datumVon;
	}

	/**
	 * @return the datumBis
	 */
	public Date getDatumBis() {
		return datumBis != null ? BCsCommonUtils.setTimeInDatum(datumBis, 23, 59, 59) : null;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the sortingIndex
	 */
	public Integer getSortingIndex() {
		return sortingIndex;
	}

	/**
	 * @return the modellSetMinAnzahlList
	 */
	public List<BCcModellSetMinAnzahlEO> getModellSetMinAnzahlList() {
		return modellSetMinAnzahlList;
	}

	/**
	 * @return the idModellSetGruppe
	 */
	public Long getIdModellSetGruppe() {
		return idModellSetGruppe;
	}

	/**
	 * @return the modellSetGruppe
	 */
	public BCcModellSetGruppeEO getModellSetGruppe() {
		return modellSetGruppe;
	}

	/**
	 * @return the haendlerVertragArtId
	 */
	public Long getHaendlerVertragArtId() {
		return haendlerVertragArtId;
	}

	/**
	 * @return the bestellungenBeimHauptNutzen
	 */
	public Boolean getBestellungenBeimHauptNutzen() {
		return bestellungenBeimHauptNutzen;
	}

	/**
	 * @return the ausnahmegenehmigungenBeimHauptNutzen
	 */
	public Boolean getAusnahmegenehmigungenBeimHauptNutzen() {
		return ausnahmegenehmigungenBeimHauptNutzen;
	}

	/**
	 * @return the modellSetWerk
	 */
	public BCnModellSetWerk getModellSetWerk() {
		return modellSetWerk;
	}
}
