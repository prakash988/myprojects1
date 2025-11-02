package com.bcpraha.prj.hdsm.dal.eo.planer.vfwfillialenplaner;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetVfwFillialenEO}
 * </p>
 * <p>
 * Description: Modell Set for Vfw_Fillialen
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 25-02-2022 11:09
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_VFW_FILLIALEN_ENTITY.ENTITY_NAME)
public class BCcModellSetVfwFillialenEO extends BCcModellSetEO {

	@Nullable(BCcgDbMetadata.MODELL_SET_VFW_FILLIALEN_ENTITY.MAX_ALTER_IN_TAGEN__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_VFW_FILLIALEN_ENTITY.MAX_ALTER_IN_TAGEN__NAME)
	private Integer maxAlterInTagen;

	@Nullable(BCcgDbMetadata.MODELL_SET_VFW_FILLIALEN_ENTITY.MAX_HALTEDAUER_IN_TAGEN__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_VFW_FILLIALEN_ENTITY.MAX_HALTEDAUER_IN_TAGEN__NAME)
	private Integer maxHaltedauerInTagen;

	/**
	 * Default constructor
	 */
	public BCcModellSetVfwFillialenEO() {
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