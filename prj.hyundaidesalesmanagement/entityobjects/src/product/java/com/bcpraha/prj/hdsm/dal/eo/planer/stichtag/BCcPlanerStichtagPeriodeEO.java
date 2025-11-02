package com.bcpraha.prj.hdsm.dal.eo.planer.stichtag;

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
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeEO}
 * </p>
 * <p>
 * Description: Planer stichtag period EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/4/2019 4:27 PM
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.ENTITY_NAME)
public class BCcPlanerStichtagPeriodeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME, unique = true)
	private Long id;

	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.ID_MODELL_SET_GRUPPE__NULLABLE)
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.ID_MODELL_SET_GRUPPE__NAME, insertable = false, updatable = false)
	private BCcModellSetGruppeEO modellSetGruppe;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.DATUM_BIS__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.DATUM_BIS__NAME)
	private Date datumBis;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.DATUM_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.DATUM_VON__NAME)
	private Date datumVon;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.STICHTAG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY.STICHTAG_DATUM__NAME)
	private Date stichtagDatum;

	@OneToMany(mappedBy = BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.PLANER_STICHTAG_PERIODE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.MESSUNG_DATUM)
	private List<BCcPlanerStichtagPeriodeMessungEO> planerStichtagPeriodeMessungList = new ArrayList<>();

	/**
	 * Default constructor
	 */
	public BCcPlanerStichtagPeriodeEO() {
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
	 * @return the modellSetGruppe
	 */
	public BCcModellSetGruppeEO getModellSetGruppe() {
		return modellSetGruppe;
	}

	/**
	 * @param aModellSetGruppe the modellSetGruppe
	 */
	public void setModellSetGruppe(BCcModellSetGruppeEO aModellSetGruppe) {
		modellSetGruppe = aModellSetGruppe;
	}

	/**
	 * @return the datumBis
	 */
	public Date getDatumBis() {
		return datumBis;
	}

	/**
	 * @param aDatumBis the datumBis
	 */
	public void setDatumBis(Date aDatumBis) {
		datumBis = aDatumBis;
	}

	/**
	 * @return the datumVon
	 */
	public Date getDatumVon() {
		return datumVon;
	}

	/**
	 * @param aDatumVon the datumVon
	 */
	public void setDatumVon(Date aDatumVon) {
		datumVon = aDatumVon;
	}

	/**
	 * @return the stichtagDatum
	 */
	public Date getStichtagDatum() {
		return stichtagDatum;
	}

	/**
	 * @param aStichtagDatum the stichtagDatum
	 */
	public void setStichtagDatum(Date aStichtagDatum) {
		stichtagDatum = aStichtagDatum;
	}

	/**
	 * @return the planerStichtagPeriodeMessungList
	 */
	public List<BCcPlanerStichtagPeriodeMessungEO> getPlanerStichtagPeriodeMessungList() {
		return planerStichtagPeriodeMessungList;
	}

	/**
	 * @param aPlanerStichtagPeriodeMessungList the planerStichtagPeriodeMessungList
	 */
	public void setPlanerStichtagPeriodeMessungList(List<BCcPlanerStichtagPeriodeMessungEO> aPlanerStichtagPeriodeMessungList) {
		planerStichtagPeriodeMessungList = aPlanerStichtagPeriodeMessungList;
	}
}
