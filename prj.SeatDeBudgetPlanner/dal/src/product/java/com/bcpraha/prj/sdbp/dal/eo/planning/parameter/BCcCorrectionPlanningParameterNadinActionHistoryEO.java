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
 * Title: {@link BCcCorrectionPlanningParameterNadinActionHistoryEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter NADIN Action History EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17/05/2021 09:10
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterNadinActionHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.CORRECTION_PP_NA_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.CORRECTION_PP_NA_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.CORRECTION_PP_NA_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterNadinActionHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	private BCcCorrectionPlanningParameterHistoryEO correctionPlanningParameterHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.NADIN_ACTION_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.NADIN_ACTION_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_NA_HISTORY_ENTITY.NADIN_ACTION_DEF_ID_NULLABLE)
	private BCcExternalNadinActionDefinitionEO externalNadinActionDefinition;

	/**
	 * {@link BCcCorrectionPlanningParameterNadinActionHistoryEO}
	 */
	public BCcCorrectionPlanningParameterNadinActionHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterNadinActionHistoryId();
	}

	/**
	 * Gets correction planning parameter NADIN action history id.
	 *
	 * @return the correction planning parameter NADIN action history id
	 */
	public BCcDataId getCorrectionPlanningParameterNadinActionHistoryId() {
		return correctionPlanningParameterNadinActionHistoryId;
	}

	/**
	 * Gets correction planning parameter history.
	 *
	 * @return the correction planning parameter history
	 */
	public BCcCorrectionPlanningParameterHistoryEO getCorrectionPlanningParameterHistory() {
		return correctionPlanningParameterHistory;
	}

	/**
	 * Sets correction planning parameter history.
	 *
	 * @param aCorrectionPlanningParameterHistory the correction planning parameter history
	 */
	public void setCorrectionPlanningParameterHistory(BCcCorrectionPlanningParameterHistoryEO aCorrectionPlanningParameterHistory) {
		correctionPlanningParameterHistory = aCorrectionPlanningParameterHistory;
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
