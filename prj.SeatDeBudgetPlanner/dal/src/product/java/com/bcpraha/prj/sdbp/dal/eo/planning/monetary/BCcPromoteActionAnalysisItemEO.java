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
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningMonthEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisItemEO}
 * </p>
 * <p>
 * Description: Pa Analysis Item E O
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 28.03.2023 8:49
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionAnalysisItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PA_ANALYSIS_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PA_ANALYSIS_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PA_ANALYSIS_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionAnalysisItemId;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	private BCcPromoteActionSectionEO promoteActionSection;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.VALUE_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	private BCcValueLevelEO valueLevel;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.MONTH_NULLABLE)
	@Type(type = BCcPlanningMonthEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.MONTH_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.MONTH_NULLABLE, length = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.MONTH_LENGTH)
	private BCnPlanningMonth month;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_UNITS_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_UNITS_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_UNITS_NULLABLE)
	private BigDecimal plannedUnits;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_UNITS_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_UNITS_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_UNITS_NULLABLE)
	private BigDecimal forecastUnits;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_UNITS_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_UNITS_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_UNITS_NULLABLE)
	private BigDecimal actualUnits;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_UPE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_UPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_UPE_NULLABLE)
	private BigDecimal plannedUpe;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_UPE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_UPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_UPE_NULLABLE)
	private BigDecimal forecastUpe;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_UPE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_UPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_UPE_NULLABLE)
	private BigDecimal actualUpe;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_AMOUNT_PER_UNIT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_AMOUNT_PER_UNIT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_AMOUNT_PER_UNIT_NULLABLE)
	private BigDecimal plannedAmountPerUnit;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_AMOUNT_PER_UNIT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_AMOUNT_PER_UNIT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_AMOUNT_PER_UNIT_NULLABLE)
	private BigDecimal forecastAmountPerUnit;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_AMOUNT_PER_UNIT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_AMOUNT_PER_UNIT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_AMOUNT_PER_UNIT_NULLABLE)
	private BigDecimal actualAmountPerUnit;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.PLANNED_AMOUNT_NULLABLE)
	private BigDecimal plannedAmount;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.FORECAST_AMOUNT_NULLABLE)
	private BigDecimal forecastAmount;

	@Nullable(BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_ANALYSIS_ITEM_ENTITY.ACTUAL_AMOUNT_NULLABLE)
	private BigDecimal actualAmount;

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionAnalysisItemId();
	}

	/**
	 * @return the promoteActionAnalysisItemId
	 */
	public BCcDataId getPromoteActionAnalysisItemId() {
		return promoteActionAnalysisItemId;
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
	 * @return the month
	 */
	public BCnPlanningMonth getMonth() {
		return month;
	}

	/**
	 * @param aMonth the month
	 */
	public void setMonth(BCnPlanningMonth aMonth) {
		month = aMonth;
	}

	/**
	 * @return the plannedUnits
	 */
	public BigDecimal getPlannedUnits() {
		return plannedUnits;
	}

	/**
	 * @param aPlannedUnits the plannedUnits
	 */
	public void setPlannedUnits(BigDecimal aPlannedUnits) {
		plannedUnits = aPlannedUnits;
	}

	/**
	 * @return the forecastUnits
	 */
	public BigDecimal getForecastUnits() {
		return forecastUnits;
	}

	/**
	 * @param aForecastUnits the forecastUnits
	 */
	public void setForecastUnits(BigDecimal aForecastUnits) {
		forecastUnits = aForecastUnits;
	}

	/**
	 * @return the actualUnits
	 */
	public BigDecimal getActualUnits() {
		return actualUnits;
	}

	/**
	 * @param aActualUnits the actualUnits
	 */
	public void setActualUnits(BigDecimal aActualUnits) {
		actualUnits = aActualUnits;
	}

	/**
	 * @return the plannedUpe
	 */
	public BigDecimal getPlannedUpe() {
		return plannedUpe;
	}

	/**
	 * @param aPlannedUpe the plannedUpe
	 */
	public void setPlannedUpe(BigDecimal aPlannedUpe) {
		plannedUpe = aPlannedUpe;
	}

	/**
	 * @return the forecastUpe
	 */
	public BigDecimal getForecastUpe() {
		return forecastUpe;
	}

	/**
	 * @param aForecastUpe the forecastUpe
	 */
	public void setForecastUpe(BigDecimal aForecastUpe) {
		forecastUpe = aForecastUpe;
	}

	/**
	 * @return the actualUpe
	 */
	public BigDecimal getActualUpe() {
		return actualUpe;
	}

	/**
	 * @param aActualUpe the actualUpe
	 */
	public void setActualUpe(BigDecimal aActualUpe) {
		actualUpe = aActualUpe;
	}

	/**
	 * @return the plannedAmountPerUnit
	 */
	public BigDecimal getPlannedAmountPerUnit() {
		return plannedAmountPerUnit;
	}

	/**
	 * @param aPlannedAmountPerUnit the plannedAmountPerUnit
	 */
	public void setPlannedAmountPerUnit(BigDecimal aPlannedAmountPerUnit) {
		plannedAmountPerUnit = aPlannedAmountPerUnit;
	}

	/**
	 * @return the forecastAmountPerUnit
	 */
	public BigDecimal getForecastAmountPerUnit() {
		return forecastAmountPerUnit;
	}

	/**
	 * @param aForecastAmountPerUnit the forecastAmountPerUnit
	 */
	public void setForecastAmountPerUnit(BigDecimal aForecastAmountPerUnit) {
		forecastAmountPerUnit = aForecastAmountPerUnit;
	}

	/**
	 * @return the actualAmountPerUnit
	 */
	public BigDecimal getActualAmountPerUnit() {
		return actualAmountPerUnit;
	}

	/**
	 * @param aActualAmountPerUnit the actualAmountPerUnit
	 */
	public void setActualAmountPerUnit(BigDecimal aActualAmountPerUnit) {
		actualAmountPerUnit = aActualAmountPerUnit;
	}

	/**
	 * @return the plannedAmount
	 */
	public BigDecimal getPlannedAmount() {
		return plannedAmount;
	}

	/**
	 * @param aPlannedAmount the plannedAmount
	 */
	public void setPlannedAmount(BigDecimal aPlannedAmount) {
		plannedAmount = aPlannedAmount;
	}

	/**
	 * @return the forecastAmount
	 */
	public BigDecimal getForecastAmount() {
		return forecastAmount;
	}

	/**
	 * @param aForecastAmount the forecastAmount
	 */
	public void setForecastAmount(BigDecimal aForecastAmount) {
		forecastAmount = aForecastAmount;
	}

	/**
	 * @return the actualAmount
	 */
	public BigDecimal getActualAmount() {
		return actualAmount;
	}

	/**
	 * @param aActualAmount the actualAmount
	 */
	public void setActualAmount(BigDecimal aActualAmount) {
		actualAmount = aActualAmount;
	}
}
