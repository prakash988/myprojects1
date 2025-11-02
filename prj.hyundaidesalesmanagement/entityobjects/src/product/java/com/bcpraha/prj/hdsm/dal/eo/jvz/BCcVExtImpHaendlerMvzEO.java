package com.bcpraha.prj.hdsm.dal.eo.jvz;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpHaendlerMvzEO}
 * </p>
 * <p>
 * Description: Entity object which is responsible for mapping of view V_EXT_IMP_HAENDLER_MVZ which hold actual values from external system.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/4/2019 4:42 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.ENTITY_NAME)
@NamedQuery(name = BCsNamedQueries.NQ_GET_HAENDLER_MVZ_IMPORT, query = "SELECT mvzi from " + BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.ENTITY
		+ " as mvzi"
		+ " INNER JOIN " + BCcgEOMetadata.HAENDLER_EO.ENTITY + " as h on mvzi."
		+ BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__HAENDLER_NUMMER + " = h." + BCcgEOMetadata.HAENDLER_EO.NUMMER
		+ " LEFT JOIN " + BCcgEOMetadata.HAENDLER_MVZ_EO.ENTITY + " as mvz on mvzi."
		+ BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__JAHR + " = mvz." + BCcgEOMetadata.HAENDLER_MVZ_EO.JAHR
		+ " AND mvzi." + BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__MONAT + " = mvz."
		+ BCcgEOMetadata.HAENDLER_MVZ_EO.MONAT
		+ " AND mvz." + BCcgEOMetadata.HAENDLER_MVZ_EO.ID_HAENDLER + " = h." + BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER
		+ " where mvz." + BCcgEOMetadata.HAENDLER_MVZ_EO.DWH_DATE_CHG + " is null OR mvz." + BCcgEOMetadata.HAENDLER_MVZ_EO.DWH_DATE_CHG
		+ " < mvzi." + BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.DATE_CHG)
public class BCcVExtImpHaendlerMvzEO extends BCcCommonEO implements Serializable {

	private static final long serialVersionUID = -3618230169362464453L;

	@EmbeddedId
	private BCcVExtImpHaendlerMvzIdEO extImpHaendlerMvzPK;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.MVZ__NAME, updatable = false)
	private Integer mvz;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.DATE_CHG__NAME)
	private Date dateChg;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.DATE_INS__NAME)
	private Date dateIns;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.DATE_UPD__NAME)
	private Date dateUpd;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.DATE_DEL__NAME)
	private Date dateDel;

	/**
	 * Default constructor
	 */
	public BCcVExtImpHaendlerMvzEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return extImpHaendlerMvzPK;
	}

	/**
	 * @return the extImpHaendlerMvzPK
	 */
	public BCcVExtImpHaendlerMvzIdEO getExtImpHaendlerMvzPK() {
		return extImpHaendlerMvzPK;
	}

	/**
	 * @return the mvz
	 */
	public Integer getMvz() {
		return mvz;
	}

	/**
	 * @return the dateChg
	 */
	public Date getDateChg() {
		return dateChg;
	}

	/**
	 * @return the dateIns
	 */
	public Date getDateIns() {
		return dateIns;
	}

	/**
	 * @return the dateUpd
	 */
	public Date getDateUpd() {
		return dateUpd;
	}

	/**
	 * @return the dateDel
	 */
	public Date getDateDel() {
		return dateDel;
	}
}
