package com.bcpraha.prj.hdsm.dal.eo.vbmonitor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVbJvzStufeEO}
 * </p>
 * <p>
 * Description: EO mapping table VB_JVZ_STUFE
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/13/2019 2:38 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.ENTITY_NAME)
public class BCcVbJvzStufeEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.ID_VB_JVZ_STUFE__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.ID_VB_JAHR__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.ID_VB_JAHR__NULLABLE)
	private BCcVbJahrEO vbJahr;

	@Size(max = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.NAME__LENGTH)
	@Nullable(BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.NAME__NAME)
	private String name;

	@Nullable(BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.JVZ_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.JVZ_VON__NAME)
	private Integer jvzVon;

	@Nullable(BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.JVZ_BIS__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.JVZ_BIS__NAME)
	private Integer jvzBis;

	@Nullable(BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.SORTIERUNG_INDEX__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_JVZ_STUFE_ENTITY.SORTIERUNG_INDEX__NAME)
	private Integer sortierungIndex;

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
	 * @return the vbJahr
	 */
	public BCcVbJahrEO getVbJahr() {
		return vbJahr;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the jvzVon
	 */
	public Integer getJvzVon() {
		return jvzVon;
	}

	/**
	 * @return the jvzBis
	 */
	public Integer getJvzBis() {
		return jvzBis;
	}

	/**
	 * @return the sortierungIndex
	 */
	public Integer getSortierungIndex() {
		return sortierungIndex;
	}

}
