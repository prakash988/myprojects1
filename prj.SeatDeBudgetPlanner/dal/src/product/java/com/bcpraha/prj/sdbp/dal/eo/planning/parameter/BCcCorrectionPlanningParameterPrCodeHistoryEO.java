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
 * Title: {@link BCcCorrectionPlanningParameterPrCodeHistoryEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter Pr Code History EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17/05/2021 09:09
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterPrCodeHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.CORRECTION_PP_PC_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.CORRECTION_PP_PC_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.CORRECTION_PP_PC_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterPrCodeHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	private BCcCorrectionPlanningParameterHistoryEO correctionPlanningParameterHistory;

	@Nullable(BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.PR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.PR_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.PR_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.PR_CODE_NULLABLE, length = BCcgMetadata.DPL_CORRECT_PP_PC_HISTORY_ENTITY.PR_CODE_LENGTH)
	private String prCode;

	/**
	 * {@link BCcCorrectionPlanningParameterPrCodeHistoryEO}
	 */
	public BCcCorrectionPlanningParameterPrCodeHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterPrCodeHistoryId();
	}

	/**
	 * Gets correction planning parameter pr code history id.
	 *
	 * @return the correction planning parameter pr code history id
	 */
	public BCcDataId getCorrectionPlanningParameterPrCodeHistoryId() {
		return correctionPlanningParameterPrCodeHistoryId;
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
	 * Gets pr code.
	 *
	 * @return the pr code
	 */
	public String getPrCode() {
		return prCode;
	}

	/**
	 * Sets pr code.
	 *
	 * @param aPrCode the pr code
	 */
	public void setPrCode(String aPrCode) {
		prCode = aPrCode;
	}
}
