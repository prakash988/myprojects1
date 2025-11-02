package com.bcpraha.prj.sdbp.dal.eo.budget.baseline;

import java.math.BigDecimal;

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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetItemEO}
 * </p>
 * <p>
 * Description: Baseline BudgetEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 08.03.2021 12:48
 */
@Entity
@Table(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcBaselineBudgetItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BASELINE_BUDGET_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BASELINE_BUDGET_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId baselineBudgetItemId;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BASELINE_BUDGET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BASELINE_BUDGET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BASELINE_BUDGET_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BASELINE_BUDGET_ID_NULLABLE)
	private BCcBaselineBudgetEO baselineBudget;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.VALUE_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	private BCcValueLevelEO valueLevel;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.UPE_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.UPE_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.UPE_NULLABLE)
	private BigDecimal upe;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BUDGET_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BUDGET_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.BUDGET_NULLABLE)
	private BigDecimal budget;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.LEASING_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.LEASING_RATE_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.LEASING_RATE_NULLABLE)
	private BigDecimal leasingRate;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.FINANCING_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.FINANCING_RATE_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.FINANCING_RATE_NULLABLE)
	private BigDecimal financingRate;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.SERVICE_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.SERVICE_RATE_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.SERVICE_RATE_NULLABLE)
	private BigDecimal serviceRate;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.MAINTENANCE_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.MAINTENANCE_RATE_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ITEM_ENTITY.MAINTENANCE_RATE_NULLABLE)
	private BigDecimal maintenanceRate;

	/**
	 * Constructs {@link BCcBaselineBudgetItemEO}
	 */
	public BCcBaselineBudgetItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getBaselineBudgetItemId();
	}

	/**
	 * Gets baselineBudgetItemId
	 *
	 * @return baselineBudgetItemId
	 */
	public BCcDataId getBaselineBudgetItemId() {
		return baselineBudgetItemId;
	}

	/**
	 * @return baseline budget EO
	 */
	public BCcBaselineBudgetEO getBaselineBudget() {
		return baselineBudget;
	}

	/**
	 * @param aBaselineBudget baseline budget EO
	 */
	public void setBaselineBudget(BCcBaselineBudgetEO aBaselineBudget) {
		baselineBudget = aBaselineBudget;
	}

	/**
	 * @return value level EO
	 */
	public BCcValueLevelEO getValueLevel() {
		return valueLevel;
	}

	/**
	 * @param aValueLevel value level EO
	 */
	public void setValueLevel(BCcValueLevelEO aValueLevel) {
		valueLevel = aValueLevel;
	}

	/**
	 * @return UPE
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @param aUpe UPE
	 */
	public void setUpe(BigDecimal aUpe) {
		upe = aUpe;
	}

	/**
	 * @return budget
	 */
	public BigDecimal getBudget() {
		return budget;
	}

	/**
	 * @param aBudget budget
	 */
	public void setBudget(BigDecimal aBudget) {
		budget = aBudget;
	}

	/**
	 * @return leasing rate
	 */
	public BigDecimal getLeasingRate() {
		return leasingRate;
	}

	/**
	 * @param aLeasingRate leasing rate
	 */
	public void setLeasingRate(BigDecimal aLeasingRate) {
		leasingRate = aLeasingRate;
	}

	/**
	 * @return financing rate
	 */
	public BigDecimal getFinancingRate() {
		return financingRate;
	}

	/**
	 * @param aFinancingRate financing rate
	 */
	public void setFinancingRate(BigDecimal aFinancingRate) {
		financingRate = aFinancingRate;
	}

	/**
	 * @return service rate
	 */
	public BigDecimal getServiceRate() {
		return serviceRate;
	}

	/**
	 * @param aServiceRate service rate
	 */
	public void setServiceRate(BigDecimal aServiceRate) {
		serviceRate = aServiceRate;
	}

	/**
	 * @return maintenance rate
	 */
	public BigDecimal getMaintenanceRate() {
		return maintenanceRate;
	}

	/**
	 * @param aMaintenanceRate maintenance rate
	 */
	public void setMaintenanceRate(BigDecimal aMaintenanceRate) {
		maintenanceRate = aMaintenanceRate;
	}

}
