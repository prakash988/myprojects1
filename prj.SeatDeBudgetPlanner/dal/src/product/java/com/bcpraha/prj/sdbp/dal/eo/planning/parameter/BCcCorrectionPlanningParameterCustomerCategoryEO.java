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
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterCustomerCategoryEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter Customer Category EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17/05/2021 08:57
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterCustomerCategoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CORRECTION_PP_CC_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CORRECTION_PP_CC_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CORRECTION_PP_CC_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterCustomerCategoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CORRECTION_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	private BCcCorrectionPlanningParameterEO correctionPlanningParameter;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * {@link BCcCorrectionPlanningParameterCustomerCategoryEO}
	 */
	public BCcCorrectionPlanningParameterCustomerCategoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterCustomerCategoryId();
	}

	/**
	 * Gets correction planning parameter customer category id.
	 *
	 * @return the correction planning parameter customer category id
	 */
	public BCcDataId getCorrectionPlanningParameterCustomerCategoryId() {
		return correctionPlanningParameterCustomerCategoryId;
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
	 * Gets customer category.
	 *
	 * @return the customer category
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * Sets customer category.
	 *
	 * @param aCustomerCategory the customer category
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}
}
