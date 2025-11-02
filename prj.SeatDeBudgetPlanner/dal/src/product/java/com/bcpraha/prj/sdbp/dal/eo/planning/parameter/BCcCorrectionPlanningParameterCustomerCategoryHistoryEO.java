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
 * Title: {@link BCcCorrectionPlanningParameterCustomerCategoryHistoryEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter Customer Category History EO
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
@Table(name = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterCustomerCategoryHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CORRECTION_PP_CC_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CORRECTION_PP_CC_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CORRECTION_PP_CC_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterCustomerCategoryHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE)
	private BCcCorrectionPlanningParameterHistoryEO correctionPlanningParameterHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECT_PP_CC_HISTORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * {@link BCcCorrectionPlanningParameterCustomerCategoryHistoryEO}
	 */
	public BCcCorrectionPlanningParameterCustomerCategoryHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterCustomerCategoryHistoryId();
	}

	/**
	 * Gets correction planning parameter customer category history id.
	 *
	 * @return the correction planning parameter customer category history id
	 */
	public BCcDataId getCorrectionPlanningParameterCustomerCategoryHistoryId() {
		return correctionPlanningParameterCustomerCategoryHistoryId;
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
