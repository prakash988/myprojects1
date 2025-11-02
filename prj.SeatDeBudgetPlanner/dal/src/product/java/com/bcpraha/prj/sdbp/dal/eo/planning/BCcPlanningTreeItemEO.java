package com.bcpraha.prj.sdbp.dal.eo.planning;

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
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningTreeItemEO}
 * </p>
 * <p>
 * Description: Planning Tree Item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 1.10.2021 8:30
 */

@Entity
@Table(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningTreeItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_TREE_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_TREE_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_TREE_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId planningTreeItemId;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_TREE_CONFIGURATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_TREE_CONFIGURATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_TREE_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_TREE_CONFIGURATION_ID_NULLABLE)
	private BCcPlanningTreeConfigurationEO planningTreeConfiguration;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_YEAR_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	private BCcPlanningYearEO planningYear;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_INSTRUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	private BCcPlanningInstrumentEO planningInstrument;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.FORECAST_PI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.FORECAST_PI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.FORECAST_PI_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.FORECAST_PI_ID_NULLABLE)
	private BCcForecastPlanningInstrumentEO forecastPlanningInstrument;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.MONTHLY_PI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.MONTHLY_PI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.MONTHLY_PI_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.MONTHLY_PI_ID_NULLABLE)
	private BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrument;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_INPUT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_INPUT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_INPUT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_INPUT_ID_NULLABLE)
	private BCcPlanningInstrumentInputEO planningInstrumentInput;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.PI_VERSION_ID_NULLABLE)
	private BCcPlanningInstrumentVersionEO planningInstrumentVersion;

	@Nullable(BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.IS_EXPANDED_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.IS_EXPANDED_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_TREE_ITEM_ENTITY.IS_EXPANDED_NULLABLE)
	private boolean isExpanded;

	/**
	 * Constructs {@link BCcPlanningTreeItemEO}
	 */
	public BCcPlanningTreeItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningTreeItemId();
	}

	/**
	 * Gets planning tree item id.
	 *
	 * @return the planning tree item id
	 */
	public BCcDataId getPlanningTreeItemId() {
		return planningTreeItemId;
	}

	/**
	 * Gets planning tree configuration.
	 *
	 * @return the planning tree configuration
	 */
	public BCcPlanningTreeConfigurationEO getPlanningTreeConfiguration() {
		return planningTreeConfiguration;
	}

	/**
	 * Sets planning tree configuration.
	 *
	 * @param aPlanningTreeConfiguration the planning tree configuration
	 */
	public void setPlanningTreeConfiguration(BCcPlanningTreeConfigurationEO aPlanningTreeConfiguration) {
		planningTreeConfiguration = aPlanningTreeConfiguration;
	}

	/**
	 * Gets planning year.
	 *
	 * @return the planning year
	 */
	public BCcPlanningYearEO getPlanningYear() {
		return planningYear;
	}

	/**
	 * Sets planning year.
	 *
	 * @param aPlanningYear the planning year
	 */
	public void setPlanningYear(BCcPlanningYearEO aPlanningYear) {
		planningYear = aPlanningYear;
	}

	/**
	 * Gets planning instrument.
	 *
	 * @return the planning instrument
	 */
	public BCcPlanningInstrumentEO getPlanningInstrument() {
		return planningInstrument;
	}

	/**
	 * Sets planning instrument.
	 *
	 * @param aPlanningInstrument the planning instrument
	 */
	public void setPlanningInstrument(BCcPlanningInstrumentEO aPlanningInstrument) {
		planningInstrument = aPlanningInstrument;
	}

	/**
	 * Gets forecast planning instrument.
	 *
	 * @return the forecast planning instrument
	 */
	public BCcForecastPlanningInstrumentEO getForecastPlanningInstrument() {
		return forecastPlanningInstrument;
	}

	/**
	 * Sets forecast planning instrument.
	 *
	 * @param aForecastPlanningInstrument the forecast planning instrument
	 */
	public void setForecastPlanningInstrument(BCcForecastPlanningInstrumentEO aForecastPlanningInstrument) {
		forecastPlanningInstrument = aForecastPlanningInstrument;
	}

	/**
	 * Gets monthly planning instrument.
	 *
	 * @return the monthly planning instrument
	 */
	public BCcMonthlyPlanningInstrumentEO getMonthlyPlanningInstrument() {
		return monthlyPlanningInstrument;
	}

	/**
	 * Sets monthly planning instrument.
	 *
	 * @param aMonthlyPlanningInstrument the monthly planning instrument
	 */
	public void setMonthlyPlanningInstrument(BCcMonthlyPlanningInstrumentEO aMonthlyPlanningInstrument) {
		monthlyPlanningInstrument = aMonthlyPlanningInstrument;
	}

	/**
	 * Gets planning instrument input.
	 *
	 * @return the planning instrument input
	 */
	public BCcPlanningInstrumentInputEO getPlanningInstrumentInput() {
		return planningInstrumentInput;
	}

	/**
	 * Sets planning instrument input.
	 *
	 * @param aPlanningInstrumentInput the planning instrument input
	 */
	public void setPlanningInstrumentInput(BCcPlanningInstrumentInputEO aPlanningInstrumentInput) {
		planningInstrumentInput = aPlanningInstrumentInput;
	}

	/**
	 * Gets planning instrument version.
	 *
	 * @return the planning instrument version
	 */
	public BCcPlanningInstrumentVersionEO getPlanningInstrumentVersion() {
		return planningInstrumentVersion;
	}

	/**
	 * Sets planning instrument version.
	 *
	 * @param aPlanningInstrumentVersion the planning instrument version
	 */
	public void setPlanningInstrumentVersion(BCcPlanningInstrumentVersionEO aPlanningInstrumentVersion) {
		planningInstrumentVersion = aPlanningInstrumentVersion;
	}

	/**
	 * Is expanded boolean.
	 *
	 * @return the boolean
	 */
	public boolean isExpanded() {
		return isExpanded;
	}

	/**
	 * Sets expanded.
	 *
	 * @param aExpanded the expanded
	 */
	public void setExpanded(boolean aExpanded) {
		isExpanded = aExpanded;
	}
}

