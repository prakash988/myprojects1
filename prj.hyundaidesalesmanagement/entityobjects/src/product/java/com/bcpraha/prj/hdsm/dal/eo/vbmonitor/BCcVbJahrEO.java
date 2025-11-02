package com.bcpraha.prj.hdsm.dal.eo.vbmonitor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVbJahrEO}
 * </p>
 * <p>
 * Description: EO for table VB_JAHR
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/13/2019 1:52 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.VB_JAHR_ENTITY.ENTITY_NAME)
public class BCcVbJahrEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VB_JAHR_ENTITY.ID_VB_JAHR__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.VB_JAHR_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_JAHR_ENTITY.JAHR__NAME)
	private Integer jahr;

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

}
