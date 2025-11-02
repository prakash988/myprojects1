package com.bcpraha.prj.sdbp.dal.eo.planning.parameter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterNadinActionEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter NADIN Action EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17/05/2021 08:45
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterNadinActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PP_NA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PP_NA_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PP_NA_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterNadinActionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	private BCcCorrectionPlanningParameterEO correctionPlanningParameter;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.NADIN_ACTION_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.NADIN_ACTION_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.NADIN_ACTION_DEF_ID_NULLABLE)
	private BCcExternalNadinActionDefinitionEO externalNadinActionDefinition;

	/**
	 * {@link BCcCorrectionPlanningParameterNadinActionEO}
	 */
	public BCcCorrectionPlanningParameterNadinActionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterNadinActionId();
	}

	/**
	 * Gets correction planning parameter NADIN action id.
	 *
	 * @return the correction planning parameter NADIN action id
	 */
	public BCcDataId getCorrectionPlanningParameterNadinActionId() {
		return correctionPlanningParameterNadinActionId;
	}

	/**
	 * Gets correction planning parameter.
	 *
	 * @return the correction planning parameter
	 */
	public BCcCorrectionPlanningParameterEO getCorrectionPlanningParameter() {
		return correctionPlanningParameter;
	}

	/**
	 * Sets correction planning parameter.
	 *
	 * @param aCorrectionPlanningParameter the correction planning parameter
	 */
	public void setCorrectionPlanningParameter(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameter) {
		correctionPlanningParameter = aCorrectionPlanningParameter;
	}

	/**
	 * Gets external NADIN action definition.
	 *
	 * @return the external NADIN action definition
	 */
	public BCcExternalNadinActionDefinitionEO getExternalNadinActionDefinition() {
		return externalNadinActionDefinition;
	}

	/**
	 * Sets external NADIN action definition.
	 *
	 * @param aExternalNadinActionDefinition the external NADIN action definition
	 */
	public void setExternalNadinActionDefinition(BCcExternalNadinActionDefinitionEO aExternalNadinActionDefinition) {
		externalNadinActionDefinition = aExternalNadinActionDefinition;
	}
}
