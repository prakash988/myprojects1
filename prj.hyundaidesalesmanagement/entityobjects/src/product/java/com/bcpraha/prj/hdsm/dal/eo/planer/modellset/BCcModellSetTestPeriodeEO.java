package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetTestPeriodeEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 28.04.2020 23:04
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.ENTITY_NAME)
public class BCcModellSetTestPeriodeEO extends BCcCommonPersistentEO {

	@Id
	@Column(name = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.ID_MODELL_SET_TEST_PERIODE__NAME)
	private Long idModellSetTestPeriode;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.ID_MODELL_SET__NAME)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.DATUM_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.DATUM_VON__NAME)
	private Date datumVon;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.DATUM_BIS__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_TEST_PERIODE_ENTITY.DATUM_BIS__NAME)
	private Date datumBis;


	@Override
	protected Object getBusinessKey() {
		return getIdModellSetTestPeriode();
	}

	/**
	 * @return the id
	 */
	public Long getIdModellSetTestPeriode() {
		return idModellSetTestPeriode;
	}

	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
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
		return datumBis;
	}

}
