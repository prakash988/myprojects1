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
 * Title: {@link BCcCorrectionPlanningParameterPrCodeEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter Pr Code EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17/05/2021 08:31
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterPrCodeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.CORRECTION_PP_PR_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.CORRECTION_PP_PR_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.CORRECTION_PP_PR_CODE_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterPrCodeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.CORRECTION_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	private BCcCorrectionPlanningParameterEO correctionPlanningParameter;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.PR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.PR_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.PR_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.PR_CODE_NULLABLE, length = BCcgMetadata.DPL_CORRECTION_PP_PR_CODE_ENTITY.PR_CODE_LENGTH)
	private String prCode;

	/**
	 * {@link BCcCorrectionPlanningParameterPrCodeEO}
	 */
	public BCcCorrectionPlanningParameterPrCodeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterPrCodeId();
	}

	/**
	 * Gets correction planning parameter pr code id.
	 *
	 * @return the correction planning parameter pr code id
	 */
	public BCcDataId getCorrectionPlanningParameterPrCodeId() {
		return correctionPlanningParameterPrCodeId;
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
	 * Gets pr code.
	 *
	 * @return the pr Code
	 */
	public String getPrCode() {
		return prCode;
	}

	/**
	 * Sets pr code.
	 *
	 * @param aPrCode the pr Code
	 */
	public void setPrCode(String aPrCode) {
		prCode = aPrCode;
	}
}
