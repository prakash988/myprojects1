package com.bcpraha.prj.hdsm.dal.eo.planer.stichtag;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeMessungEO}
 * </p>
 * <p>
 * Description: EO to persist information when Stichtagmessung (evaluation) has to be executed.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 15.10 05:35:42
 */
@Entity
@Table(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.ENTITY_NAME)
public class BCcPlanerStichtagPeriodeMessungEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE_MESSUNG__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE__NULLABLE)
	private BCcPlanerStichtagPeriodeEO planerStichtagPeriode;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.MESSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.MESSUNG_DATUM__NAME)
	private Date messungDatum;

	@Nullable(value = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.IST_LETZTE_MESSUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.IST_LETZTE_MESSUNG__NAME)
	private Boolean istLetzteMessung;

	/**
	 * Default constructor
	 */
	public BCcPlanerStichtagPeriodeMessungEO() {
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
	 * @return the planerStichtagPeriode
	 */
	public BCcPlanerStichtagPeriodeEO getPlanerStichtagPeriode() {
		return planerStichtagPeriode;
	}

	/**
	 * @param aPlanerStichtagPeriode the planerStichtagPeriode
	 */
	public void setPlanerStichtagPeriode(BCcPlanerStichtagPeriodeEO aPlanerStichtagPeriode) {
		planerStichtagPeriode = aPlanerStichtagPeriode;
	}

	/**
	 * @return the messungDatum
	 */
	public Date getMessungDatum() {
		return messungDatum;
	}

	/**
	 * @param aMessungDatum the messungDatum
	 */
	public void setMessungDatum(Date aMessungDatum) {
		messungDatum = aMessungDatum;
	}

	/**
	 * @return the istLetzteMessung
	 */
	public Boolean isIstLetzteMessung() {
		return istLetzteMessung;
	}

	/**
	 * @param aIstLetzteMessung the istLetzteMessung
	 */
	public void setIstLetzteMessung(Boolean aIstLetzteMessung) {
		istLetzteMessung = aIstLetzteMessung;
	}

}
