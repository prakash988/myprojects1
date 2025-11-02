package com.bcpraha.prj.hdsm.dal.eo.jvz;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerJvzVorschlagEO}
 * </p>
 * <p>
 * Description: EO mapping table HAENDLER_JVZ_VORSCHLAG
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/13/2019 1:46 PM
 */
@Entity
@Table(name = BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.ENTITY_NAME)
public class BCcHaendlerJvzVorschlagEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.ID_HAENDLER_JVZ_VORSCHLAG__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.JVZ_VORSCHLAG__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_VORSCHLAG_ENTITY.JVZ_VORSCHLAG__NAME)
	private Integer jvzVorschlag;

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
	 * @return the jahr
	 */
	public Integer getJahr() {
		return jahr;
	}

	/**
	 * @param aJahr the jahr
	 */
	public void setJahr(Integer aJahr) {
		jahr = aJahr;
	}

	/**
	 * @return the jvzVorschlag
	 */
	public Integer getJvzVorschlag() {
		return jvzVorschlag;
	}

	/**
	 * @param aJvzVorschlag the jvzVorschlag
	 */
	public void setJvzVorschlag(Integer aJvzVorschlag) {
		jvzVorschlag = aJvzVorschlag;
	}
}
