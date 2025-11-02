package com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetVfwEO}
 * </p>
 * <p>
 * Description: Model set VFW EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 27.02 14:55:17
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_VFW_ENTITY.ENTITY_NAME)
public class BCcModellSetVfwEO extends BCcModellSetEO {

	@Nullable(BCcgDbMetadata.MODELL_SET_VFW_ENTITY.MAX_ALTER_IN_TAGEN__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_VFW_ENTITY.MAX_ALTER_IN_TAGEN__NAME)
	private Integer maxAlterInTagen;

	@Nullable(BCcgDbMetadata.MODELL_SET_VFW_ENTITY.MAX_HALTEDAUER_IN_TAGEN__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_VFW_ENTITY.MAX_HALTEDAUER_IN_TAGEN__NAME)
	private Integer maxHaltedauerInTagen;

	/**
	 * Default constructor
	 */
	public BCcModellSetVfwEO() {
		super();
	}

	/**
	 * @return the maxAlterInTagen
	 */
	public Integer getMaxAlterInTagen() {
		return maxAlterInTagen;
	}

	/**
	 * @return the maxHaltedauerInTagen
	 */
	public Integer getMaxHaltedauerInTagen() {
		return maxHaltedauerInTagen;
	}

}
