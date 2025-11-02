package com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSectionNadinActionEO}
 * </p>
 * <p>
 * Description: Potential volume planning section nadin action EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:23
 */
@Entity
@Table(name = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcPotentialVolumePlanningSectionNadinActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.PBV_PS_NADIN_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.PBV_PS_NADIN_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId potentialVolumePlanningSectionNadinActionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.PBV_PLANNING_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	private BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSection;

	@Nullable(BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_NULLABLE, length = BCcgMetadata.DPL_PBV_PS_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_LENGTH)
	private String nadinActionCode;

	/**
	 * {@link BCcPotentialVolumePlanningSectionNadinActionEO}
	 */
	public BCcPotentialVolumePlanningSectionNadinActionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPotentialVolumePlanningSectionNadinActionId();
	}

	/**
	 * Gets potential volume planning section nadin action id.
	 *
	 * @return the potential volume planning section nadin action id
	 */
	public BCcDataId getPotentialVolumePlanningSectionNadinActionId() {
		return potentialVolumePlanningSectionNadinActionId;
	}

	/**
	 * Sets potential volume planning section nadin action id.
	 *
	 * @param aPotentialVolumePlanningSectionNadinActionId the potential volume planning section nadin action id
	 */
	public void setPotentialVolumePlanningSectionNadinActionId(BCcDataId aPotentialVolumePlanningSectionNadinActionId) {
		potentialVolumePlanningSectionNadinActionId = aPotentialVolumePlanningSectionNadinActionId;
	}

	/**
	 * Gets potential volume planning section.
	 *
	 * @return the potential volume planning section
	 */
	public BCcPotentialVolumePlanningSectionEO getPotentialVolumePlanningSection() {
		return potentialVolumePlanningSection;
	}

	/**
	 * Sets potential volume planning section.
	 *
	 * @param aPotentialVolumePlanningSection the potential volume planning section
	 */
	public void setPotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSection) {
		potentialVolumePlanningSection = aPotentialVolumePlanningSection;
	}

	/**
	 * Gets nadin action code.
	 *
	 * @return the nadin action code
	 */
	public String getNadinActionCode() {
		return nadinActionCode;
	}

	/**
	 * @param aNadinActionCode nadin action code
	 */
	public void setNadinActionCode(String aNadinActionCode) {
		nadinActionCode = aNadinActionCode;
	}
}
