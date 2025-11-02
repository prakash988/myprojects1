package com.bcpraha.prj.sdbp.dal.eo.budget.analysis;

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
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisCarModelEO}
 * </p>
 * <p>
 * Description: Budget analysis - car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.6.2021 22:08
 */

@Entity
@Table(name = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcBudgetAnalysisCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.BUDGET_ANALYSIS_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.BUDGET_ANALYSIS_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.BUDGET_ANALYSIS_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId budgetAnalysisCarModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.BUDGET_ANALYSIS_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	private BCcBudgetAnalysisEO budgetAnalysis;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	/**
	 * Constructs {@link BCcBudgetAnalysisCarModelEO}
	 */
	public BCcBudgetAnalysisCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBudgetAnalysisCarModelId();
	}

	/**
	 * @return budget analysis car model id
	 */
	public BCcDataId getBudgetAnalysisCarModelId() {
		return budgetAnalysisCarModelId;
	}

	/**
	 * @return the budgetAnalysis
	 */
	public BCcBudgetAnalysisEO getBudgetAnalysis() {
		return budgetAnalysis;
	}

	/**
	 * @param aBudgetAnalysis the budgetAnalysis
	 */
	public void setBudgetAnalysis(BCcBudgetAnalysisEO aBudgetAnalysis) {
		budgetAnalysis = aBudgetAnalysis;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

}
