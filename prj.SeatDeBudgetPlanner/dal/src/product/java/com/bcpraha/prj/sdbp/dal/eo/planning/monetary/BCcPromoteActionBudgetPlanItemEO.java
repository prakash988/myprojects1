package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
 * Title: {@link BCcPromoteActionBudgetPlanItemEO}
 * </p>
 * <p>
 * Description: Promote action section approval EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.02.2020 9:37
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionBudgetPlanItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PA_BUDGET_PLAN_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PA_BUDGET_PLAN_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PA_BUDGET_PLAN_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionBudgetPlanItemId;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	private BCcPromoteActionSectionEO promoteActionSection;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.VALUE_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	private BCcValueLevelEO valueLevel;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.UPE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.UPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.UPE_NULLABLE)
	private BigDecimal upe;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.TOTAL_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.TOTAL_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.TOTAL_VOLUME_VALUE_NULLABLE)
	private Integer totalVolumeValue;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.TOTAL_VOLUME_VALUE_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.TOTAL_VOLUME_VALUE_RATE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.TOTAL_VOLUME_VALUE_RATE_NULLABLE)
	private BigDecimal totalVolumeValueRate;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.VOLUME_VALUE_NULLABLE)
	private Integer volumeValue;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_VOLUME_VALUE_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_VOLUME_VALUE_RATE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_VOLUME_VALUE_RATE_NULLABLE)
	private BigDecimal plannedVolumeValueRate;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_VOLUME_VALUE_NULLABLE)
	private Integer plannedVolumeValue;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_PER_CAR_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_PER_CAR_RATE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_PER_CAR_RATE_NULLABLE)
	private BigDecimal plannedBudgetPerCarRate;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_PER_CAR_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_PER_CAR_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_PER_CAR_NULLABLE)
	private BigDecimal plannedBudgetPerCar;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_PLAN_ITEM_ENTITY.PLANNED_BUDGET_NULLABLE)
	private BigDecimal plannedBudget;

	/**
	 * Constructs {@link BCcPromoteActionBudgetPlanItemEO}
	 */
	public BCcPromoteActionBudgetPlanItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionBudgetPlanItemId();
	}

	/**
	 * @return the promoteActionBudgetPlanItemId
	 */
	public BCcDataId getPromoteActionBudgetPlanItemId() {
		return promoteActionBudgetPlanItemId;
	}

	/**
	 * @return the promoteActionSection
	 */
	public BCcPromoteActionSectionEO getPromoteActionSection() {
		return promoteActionSection;
	}

	/**
	 * @param aPromoteActionSection the promoteActionSection
	 */
	public void setPromoteActionSection(BCcPromoteActionSectionEO aPromoteActionSection) {
		promoteActionSection = aPromoteActionSection;
	}

	/**
	 * @return the valueLevel
	 */
	public BCcValueLevelEO getValueLevel() {
		return valueLevel;
	}

	/**
	 * @param aValueLevel the valueLevel
	 */
	public void setValueLevel(BCcValueLevelEO aValueLevel) {
		valueLevel = aValueLevel;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @param aUpe the upe
	 */
	public void setUpe(BigDecimal aUpe) {
		upe = aUpe;
	}

	/**
	 * @return the totalVolumeValue
	 */
	public Integer getTotalVolumeValue() {
		return totalVolumeValue;
	}

	/**
	 * @param aTotalVolumeValue the totalVolumeValue
	 */
	public void setTotalVolumeValue(Integer aTotalVolumeValue) {
		totalVolumeValue = aTotalVolumeValue;
	}

	/**
	 * @return the totalVolumeValueRate
	 */
	public BigDecimal getTotalVolumeValueRate() {
		return totalVolumeValueRate;
	}

	/**
	 * @param aTotalVolumeValueRate the totalVolumeValueRate
	 */
	public void setTotalVolumeValueRate(BigDecimal aTotalVolumeValueRate) {
		totalVolumeValueRate = aTotalVolumeValueRate;
	}

	/**
	 * @return the volumeValue
	 */
	public Integer getVolumeValue() {
		return volumeValue;
	}

	/**
	 * @param aVolumeValue the volumeValue
	 */
	public void setVolumeValue(Integer aVolumeValue) {
		volumeValue = aVolumeValue;
	}

	/**
	 * @return the plannedVolumeValueRate
	 */
	public BigDecimal getPlannedVolumeValueRate() {
		return plannedVolumeValueRate;
	}

	/**
	 * @param aPlannedVolumeValueRate the plannedVolumeValueRate
	 */
	public void setPlannedVolumeValueRate(BigDecimal aPlannedVolumeValueRate) {
		plannedVolumeValueRate = aPlannedVolumeValueRate;
	}

	/**
	 * @return the plannedVolumeValue
	 */
	public Integer getPlannedVolumeValue() {
		return plannedVolumeValue;
	}

	/**
	 * @param aPlannedVolumeValue the plannedVolumeValue
	 */
	public void setPlannedVolumeValue(Integer aPlannedVolumeValue) {
		plannedVolumeValue = aPlannedVolumeValue;
	}

	/**
	 * @return the plannedBudgetPerCarRate
	 */
	public BigDecimal getPlannedBudgetPerCarRate() {
		return plannedBudgetPerCarRate;
	}

	/**
	 * @param aPlannedBudgetPerCarRate the plannedBudgetPerCarRate
	 */
	public void setPlannedBudgetPerCarRate(BigDecimal aPlannedBudgetPerCarRate) {
		plannedBudgetPerCarRate = aPlannedBudgetPerCarRate;
	}

	/**
	 * @return the plannedBudgetPerCar
	 */
	public BigDecimal getPlannedBudgetPerCar() {
		return plannedBudgetPerCar;
	}

	/**
	 * @param aPlannedBudgetPerCar the plannedBudgetPerCar
	 */
	public void setPlannedBudgetPerCar(BigDecimal aPlannedBudgetPerCar) {
		plannedBudgetPerCar = aPlannedBudgetPerCar;
	}

	/**
	 * @return the plannedBudget
	 */
	public BigDecimal getPlannedBudget() {
		return plannedBudget;
	}

	/**
	 * @param aPlannedBudget the plannedBudget
	 */
	public void setPlannedBudget(BigDecimal aPlannedBudget) {
		plannedBudget = aPlannedBudget;
	}
}
