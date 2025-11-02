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
import javax.persistence.Transient;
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
 * Title: {@link BCcCorrectionPlanningParameterCarModelHistoryEO}
 * </p>
 * <p>
 * Description: Correction planning parameter car model history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 31.10.2023 14:38
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterCarModelHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CORRECTION_PP_CM_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CORRECTION_PP_CM_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CORRECTION_PP_CM_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterCarModelHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	private BCcCorrectionPlanningParameterHistoryEO correctionPlanningParameterHistory;

	@Nullable(BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.IS_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.IS_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.IS_INCLUDED_NULLABLE)
	private boolean isIncluded;

	@Nullable(BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_CODE_LENGTH)
	private String carModelCode;

	@Nullable(BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_EXTENSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_EXTENSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_EXTENSION_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_EXTENSION_CODE_NULLABLE, length = BCcgMetadata.DPL_CORRECT_PP_CM_HISTORY_ENTITY.CAR_MODEL_EXTENSION_CODE_LENGTH)
	private String carModelExtensionCode;

	/**
	 * {@link BCcCorrectionPlanningParameterCarModelHistoryEO}
	 */
	public BCcCorrectionPlanningParameterCarModelHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterCarModelHistoryId();
	}

	/**
	 * @return the correctionPlanningParameterCarModelHistoryId
	 */
	public BCcDataId getCorrectionPlanningParameterCarModelHistoryId() {
		return correctionPlanningParameterCarModelHistoryId;
	}

	/**
	 * @return the correctionPlanningParameterHistory
	 */
	public BCcCorrectionPlanningParameterHistoryEO getCorrectionPlanningParameterHistory() {
		return correctionPlanningParameterHistory;
	}

	/**
	 * @param aCorrectionPlanningParameterHistory the correctionPlanningParameterHistory
	 */
	public void setCorrectionPlanningParameterHistory(BCcCorrectionPlanningParameterHistoryEO aCorrectionPlanningParameterHistory) {
		correctionPlanningParameterHistory = aCorrectionPlanningParameterHistory;
	}

	/**
	 * @return the included
	 */
	public boolean isIncluded() {
		return isIncluded;
	}

	/**
	 * @param aIncluded the included
	 */
	public void setIncluded(boolean aIncluded) {
		isIncluded = aIncluded;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @param aCarModelCode the carModelCode
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * @return the carModelExtensionCode
	 */
	public String getCarModelExtensionCode() {
		return carModelExtensionCode;
	}

	/**
	 * @param aCarModelExtensionCode the carModelExtensionCode
	 */
	public void setCarModelExtensionCode(String aCarModelExtensionCode) {
		carModelExtensionCode = aCarModelExtensionCode;
	}
}
