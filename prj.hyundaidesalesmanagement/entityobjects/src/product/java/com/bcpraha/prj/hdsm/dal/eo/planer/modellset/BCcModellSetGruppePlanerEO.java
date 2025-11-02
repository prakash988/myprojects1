package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetGruppePlanerEO}
 * </p>
 * <p>
 * Description: BCcModellSetGruppePlanerEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 3/2/2021 8:29 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_GRUPPE_PLANER_ENTITY.ENTITY_NAME)
public class BCcModellSetGruppePlanerEO extends BCcModellSetGruppeEO {
	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_PLANER_ENTITY.IST_POOLING_AKTIV__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_PLANER_ENTITY.IST_POOLING_AKTIV__NAME)
	private Boolean istPoolingAktiv;

	/**
	 * Default constructor
	 */
	public BCcModellSetGruppePlanerEO() {
		super();
	}

	/**
	 * @return the istPoolingAktiv
	 */
	public Boolean getIstPoolingAktiv() {
		return istPoolingAktiv;
	}
}
