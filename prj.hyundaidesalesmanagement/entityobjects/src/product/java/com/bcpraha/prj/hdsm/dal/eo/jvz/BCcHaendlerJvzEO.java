package com.bcpraha.prj.hdsm.dal.eo.jvz;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerJvzEO}
 * </p>
 * <p>
 * Description: Entity Object for Haendler JVZ
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/18/2019 14:52 AM
 */
@Entity
@Table(name = BCcgDbMetadata.HAENDLER_JVZ_ENTITY.ENTITY_NAME)
public class BCcHaendlerJvzEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_ENTITY.ID_HAENDLER_JVZ__NAME, unique = true)
	private Long idHaendlerJvz;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_ENTITY.JVZ__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_ENTITY.JVZ__NAME)
	private Integer jvz;

	/**
	 * Constructor
	 */
	public BCcHaendlerJvzEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return idHaendlerJvz;
	}

	/**
	 * @return the idHaendlerJvz
	 */
	public Long getIdHaendlerJvz() {
		return idHaendlerJvz;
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
	 * @return the jvz
	 */
	public Integer getJvz() {
		return jvz;
	}

	/**
	 * @param aJvz the jvz
	 */
	public void setJvz(Integer aJvz) {
		jvz = aJvz;
	}
}
