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
 * Title: {@link BCcVbPeriodeEO}
 * </p>
 * <p>
 * Description: EO mappin VB_PERIODE table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/13/2019 1:51 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.VB_PERIODE_ENTITY.ENTITY_NAME)
public class BCcVbPeriodeEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VB_PERIODE_ENTITY.ID_VB_PERIODE__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VB_PERIODE_ENTITY.ID_VB_JAHR__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.VB_PERIODE_ENTITY.ID_VB_JAHR__NULLABLE)
	private BCcVbJahrEO vbJahr;

	@Size(max = BCcgDbMetadata.VB_PERIODE_ENTITY.NAME__LENGTH)
	@Nullable(BCcgDbMetadata.VB_PERIODE_ENTITY.NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_PERIODE_ENTITY.NAME__NAME)
	private String name;

	@Size(max = BCcgDbMetadata.VB_PERIODE_ENTITY.KURZNAME__LENGTH)
	@Nullable(BCcgDbMetadata.VB_PERIODE_ENTITY.KURZNAME__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_PERIODE_ENTITY.KURZNAME__NAME)
	private String kurzname;

	@Nullable(BCcgDbMetadata.VB_PERIODE_ENTITY.SORTIERUNG_INDEX__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_PERIODE_ENTITY.SORTIERUNG_INDEX__NAME)
	private Integer sortierungIndex;

	@Nullable(value = BCcgDbMetadata.VB_PERIODE_ENTITY.MONAT_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_PERIODE_ENTITY.MONAT_VON__NAME)
	private Integer monatVon;

	@Nullable(value = BCcgDbMetadata.VB_PERIODE_ENTITY.MONAT_BIS__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_PERIODE_ENTITY.MONAT_BIS__NAME)
	private Integer monatBis;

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
	 * @return the sortierungIndex
	 */
	public Integer getSortierungIndex() {
		return sortierungIndex;
	}

	/**
	 * @return the monatVon
	 */
	public Integer getMonatVon() {
		return monatVon;
	}

	/**
	 * @return the monatBis
	 */
	public Integer getMonatBis() {
		return monatBis;
	}

	/**
	 * @return the kurzname
	 */
	public String getKurzname() {
		return kurzname;
	}

}
