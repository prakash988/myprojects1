package com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetLwEO}
 * </p>
 * <p>
 * Description: Modell set LW EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 27.02 14:54:16
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_LW_ENTITY.ENTITY_NAME)
public class BCcModellSetLwEO extends BCcModellSetEO {

	@Nullable(BCcgDbMetadata.MODELL_SET_LW_ENTITY.MAX_ALTER_IN_TAGEN__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_LW_ENTITY.MAX_ALTER_IN_TAGEN__NAME)
	private Integer maxAlterInTagen;

	@Nullable(BCcgDbMetadata.MODELL_SET_LW_ENTITY.TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_LW_ENTITY.TYP__NAME)
	private String typ;

	/**
	 * Default constructor
	 */
	public BCcModellSetLwEO() {
		super();
	}

	/**
	 * @return the maxAlterInTagen
	 */
	public Integer getMaxAlterInTagen() {
		return maxAlterInTagen;
	}

	/**
	 * @return the typ
	 */
	/* NPTASK ladislav.nagy 21.04.2020 19:54 Change to enum */
	public String getTyp() {
		return typ;
	}
}
