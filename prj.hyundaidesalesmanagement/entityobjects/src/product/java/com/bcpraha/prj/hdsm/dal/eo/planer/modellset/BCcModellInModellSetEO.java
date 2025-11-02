package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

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
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellInModellSetEO}
 * </p>
 * <p>
 * Description: Modell in modell set EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/28/2019 10:30 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_IN_MODELL_SET_ENTITY.ENTITY_NAME)
public class BCcModellInModellSetEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.MODELL_IN_MODELL_SET_ENTITY.ID_MODELL_SET_MODELL_RESTRIKTION__NAME, unique = true)
	private Long id;

	@Size(max = BCcgDbMetadata.MODELL_IN_MODELL_SET_ENTITY.MODELL_NAME__LENGTH)
	@Nullable(BCcgDbMetadata.MODELL_IN_MODELL_SET_ENTITY.MODELL_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_IN_MODELL_SET_ENTITY.MODELL_NAME__NAME)
	private String modellName;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.MODELL_IN_MODELL_SET_ENTITY.ID_MODELL_GRUPPE_IN_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.MODELL_IN_MODELL_SET_ENTITY.ID_MODELL_GRUPPE_IN_MODELL_SET__NULLABLE)
	private BCcModellGruppeInModellSetEO modellGruppeEO;

	/**
	 * Default constructor
	 */
	public BCcModellInModellSetEO() {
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
	 * @return the modellName
	 */
	public String getModellName() {
		return modellName;
	}

	/**
	 * @return the modellGruppeEO
	 */
	public BCcModellGruppeInModellSetEO getModellGruppeEO() {
		return modellGruppeEO;
	}
}
