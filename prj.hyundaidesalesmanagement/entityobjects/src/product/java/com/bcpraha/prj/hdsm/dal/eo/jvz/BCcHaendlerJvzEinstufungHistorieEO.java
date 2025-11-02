package com.bcpraha.prj.hdsm.dal.eo.jvz;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerJvzEinstufungHistorieEO}
 * </p>
 * <p>
 * Description: Entity object Haendler JVZ einstufung history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/19/2019 6:53 AM
 */

@Entity
@Table(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.ENTITY_NAME)
public class BCcHaendlerJvzEinstufungHistorieEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.ID_HAENDLER_JVZ_EINSTUFUNG_HISTORIE__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.ID_HAENDLER__NULLABLE)
  @Column(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;
  
	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Size(max = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.BEGRUENDUNG__LENGTH)
	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.BEGRUENDUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.BEGRUENDUNG__NAME)
	private String begruendung;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JVZ_EINSTUFUNG_LW__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JVZ_EINSTUFUNG_LW__NAME)
	private Integer jvzEinstufungLw;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JVZ_EINSTUFUNG_VFW__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JVZ_EINSTUFUNG_VFW__NAME)
	private Integer jvzEinstufungVfw;

	@Nullable(BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JVZ_EINSTUFUNG_VB__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_ENTITY.JVZ_EINSTUFUNG_VB__NAME)
	private Integer jvzEinstufungVb;

	/**
	 * Constructor
	 */
	public BCcHaendlerJvzEinstufungHistorieEO() {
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
	 * @return the begruendung
	 */
	public String getBegruendung() {
		return begruendung;
	}

	/**
	 * @param aBegruendung the begruendung
	 */
	public void setBegruendung(String aBegruendung) {
		begruendung = aBegruendung;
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
	 * @return the jvz einstufung LW
	 */
	public Integer getJvzEinstufungLw() {
		return jvzEinstufungLw;
	}

	/**
	 * @param aJvzEinstufungLw the jvz einstufung LW
	 */
	public void setJvzEinstufungLw(Integer aJvzEinstufungLw) {
		jvzEinstufungLw = aJvzEinstufungLw;
	}

	/**
	 * @return the jvzEinstufungVfw
	 */
	public Integer getJvzEinstufungVfw() {
		return jvzEinstufungVfw;
	}

	/**
	 * @param aJvzEinstufungVfw the jvzEinstufungVfw
	 */
	public void setJvzEinstufungVfw(Integer aJvzEinstufungVfw) {
		jvzEinstufungVfw = aJvzEinstufungVfw;
	}

	/**
	 * @return the jvzEinstufungVb
	 */
	public Integer getJvzEinstufungVb() {
		return jvzEinstufungVb;
	}

	/**
	 * @param aJvzEinstufungVb the jvzEinstufungVb
	 */
	public void setJvzEinstufungVb(Integer aJvzEinstufungVb) {
		jvzEinstufungVb = aJvzEinstufungVb;
	}
}
