package com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVDatenstandEO}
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
 * @date 26.06.2020 15:04
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_DATENSTAND_ENTITY.ENTITY_NAME)
public class BCcVDatenstandEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_DATENSTAND_ENTITY.ID_DATENSTAND__NAME)
	private Long idDatenstand;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_DATENSTAND_ENTITY.DATUM_LAST_IMPORTED_DATENSTAND__NAME)
	private Date datumLastImportedDatenstand;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_DATENSTAND_ENTITY.DATUM_LAST_IMPORTED_DATENSTAND_WAS_PREPARED_BY_IT__NAME)
	private Date datumLastImportedDatenstandWasPreparedByIt;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_DATENSTAND_ENTITY.DATUM_LAST_IMPORTED_DATENSTAND_WAS_IMPORTED__NAME)
	private Date datumLastImportedDatenstandWasImported;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_DATENSTAND_ENTITY.DATUM_NEWER_DATENSTAND__NAME)
	private Date datumNewerDatenstand;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_DATENSTAND_ENTITY.DATUM_NEWER_DATENSTAND_WAS_PREPARED_BY_IT__NAME)
	private Date datumNewerDatenstandWasPreparedByIt;

	/**
	 * @return the idDatenstand
	 */
	public Long getIdDatenstand() {
		return idDatenstand;
	}

	/**
	 * @return the datumLastImportedDatenstand
	 */
	public Date getDatumLastImportedDatenstand() {
		return datumLastImportedDatenstand;
	}

	/**
	 * @return the datumLastImportedDatenstandWasPreparedByIt
	 */
	public Date getDatumLastImportedDatenstandWasPreparedByIt() {
		return datumLastImportedDatenstandWasPreparedByIt;
	}

	/**
	 * @return the datumLastImportedDatenstandWasImported
	 */
	public Date getDatumLastImportedDatenstandWasImported() {
		return datumLastImportedDatenstandWasImported;
	}

	/**
	 * @return the datumNewerDatenstand
	 */
	public Date getDatumNewerDatenstand() {
		return datumNewerDatenstand;
	}

	/**
	 * @return the datumNewerDatenstandWasPreparedByIt
	 */
	public Date getDatumNewerDatenstandWasPreparedByIt() {
		return datumNewerDatenstandWasPreparedByIt;
	}

	@Override
	protected Object getBusinessKey() {
		return idDatenstand;
	}

}
