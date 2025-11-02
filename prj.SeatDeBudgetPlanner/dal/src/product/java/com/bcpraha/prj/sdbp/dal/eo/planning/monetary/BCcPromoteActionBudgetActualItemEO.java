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
 * Title: {@link BCcPromoteActionBudgetActualItemEO}
 * </p>
 * <p>
 * Description: Promote action budget actual item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2020 15:06
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionBudgetActualItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.PA_BUDGET_ACTUAL_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.PA_BUDGET_ACTUAL_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.PA_BUDGET_ACTUAL_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionBudgetActualItemId;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	private BCcPromoteActionSectionEO promoteActionSection;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.VALUE_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	private BCcValueLevelEO valueLevel;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_VOLUME_VALUE_NULLABLE)
	private Integer actualVolumeValue;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_CAR_COUNT_NULLABLE)
	private Integer actualCarCount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_AMOUNT_PER_CAR_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_AMOUNT_PER_CAR_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_AMOUNT_PER_CAR_NULLABLE)
	private BigDecimal actualAmountPerCar;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_AMOUNT_NULLABLE)
	private BigDecimal actualAmount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_UPE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_UPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.ACTUAL_UPE_NULLABLE)
	private BigDecimal actualUpe;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_CAR_COUNT_NULLABLE)
	private Integer forecastCarCount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_AMOUNT_PER_CAR_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_AMOUNT_PER_CAR_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_AMOUNT_PER_CAR_NULLABLE)
	private BigDecimal forecastAmountPerCar;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_AMOUNT_NULLABLE)
	private BigDecimal forecastAmount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_UPE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_UPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FORECAST_UPE_NULLABLE)
	private BigDecimal forecastUpe;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	private Integer totalCarCount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_AMOUNT_PER_CAR_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_AMOUNT_PER_CAR_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_AMOUNT_PER_CAR_NULLABLE)
	private BigDecimal totalAmountPerCar;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_AMOUNT_NULLABLE)
	private BigDecimal totalAmount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_UPE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_UPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.TOTAL_UPE_NULLABLE)
	private BigDecimal totalUpe;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWOP_PLANNED_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWOP_PLANNED_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWOP_PLANNED_CAR_COUNT_NULLABLE)
	private Integer forecastWithoutPrognosisPlannedCarCount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWOP_FORECAST_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWOP_FORECAST_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWOP_FORECAST_AMOUNT_NULLABLE)
	private BigDecimal forecastWithoutPrognosisForecastAmount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_PLANNED_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_PLANNED_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_PLANNED_CAR_COUNT_NULLABLE)
	private BigDecimal forecastWithPrognosisPlannedCarCount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_ACTUAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_ACTUAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_ACTUAL_CAR_COUNT_NULLABLE)
	private BigDecimal forecastWithPrognosisActualCarCount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_FORECAST_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_FORECAST_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_FORECAST_AMOUNT_NULLABLE)
	private BigDecimal forecastWithPrognosisForecastAmount;

	@Nullable(BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_ACTUAL_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_ACTUAL_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY.FWIP_ACTUAL_AMOUNT_NULLABLE)
	private BigDecimal forecastWithPrognosisActualAmount;

	/**
	 * Constructs {@link BCcPromoteActionBudgetActualItemEO}
	 */
	public BCcPromoteActionBudgetActualItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionBudgetActualItemId();
	}

	/**
	 * @return the promoteActionBudgetActualItemId
	 */
	public BCcDataId getPromoteActionBudgetActualItemId() {
		return promoteActionBudgetActualItemId;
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
	 * @return the actualVolumeValue
	 */
	public Integer getActualVolumeValue() {
		return actualVolumeValue;
	}

	/**
	 * @param aActualVolumeValue the actualVolumeValue
	 */
	public void setActualVolumeValue(Integer aActualVolumeValue) {
		actualVolumeValue = aActualVolumeValue;
	}

	/**
	 * @return the actualCarCount
	 */
	public Integer getActualCarCount() {
		return actualCarCount;
	}

	/**
	 * @param aActualCarCount the actualCarCount
	 */
	public void setActualCarCount(Integer aActualCarCount) {
		actualCarCount = aActualCarCount;
	}

	/**
	 * @return the actualAmountPerCar
	 */
	public BigDecimal getActualAmountPerCar() {
		return actualAmountPerCar;
	}

	/**
	 * @param aActualAmountPerCar the actualAmountPerCar
	 */
	public void setActualAmountPerCar(BigDecimal aActualAmountPerCar) {
		actualAmountPerCar = aActualAmountPerCar;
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
	 * @return the forecastCarCount
	 */
	public Integer getForecastCarCount() {
		return forecastCarCount;
	}

	/**
	 * @param aForecastCarCount the forecastCarCount
	 */
	public void setForecastCarCount(Integer aForecastCarCount) {
		forecastCarCount = aForecastCarCount;
	}

	/**
	 * @return the forecastAmountPerCar
	 */
	public BigDecimal getForecastAmountPerCar() {
		return forecastAmountPerCar;
	}

	/**
	 * @param aForecastAmountPerCar the forecastAmountPerCar
	 */
	public void setForecastAmountPerCar(BigDecimal aForecastAmountPerCar) {
		forecastAmountPerCar = aForecastAmountPerCar;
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
	 * @return the totalCarCount
	 */
	public Integer getTotalCarCount() {
		return totalCarCount;
	}

	/**
	 * @param aTotalCarCount the totalCarCount
	 */
	public void setTotalCarCount(Integer aTotalCarCount) {
		totalCarCount = aTotalCarCount;
	}

	/**
	 * @return the totalAmountPerCar
	 */
	public BigDecimal getTotalAmountPerCar() {
		return totalAmountPerCar;
	}

	/**
	 * @param aTotalAmountPerCar the totalAmountPerCar
	 */
	public void setTotalAmountPerCar(BigDecimal aTotalAmountPerCar) {
		totalAmountPerCar = aTotalAmountPerCar;
	}

	/**
	 * @return the totalAmount
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	/**
	 * @param aTotalAmount the totalAmount
	 */
	public void setTotalAmount(BigDecimal aTotalAmount) {
		totalAmount = aTotalAmount;
	}

	/**
	 * @return the totalUpe
	 */
	public BigDecimal getTotalUpe() {
		return totalUpe;
	}

	/**
	 * @param aTotalUpe the totalUpe
	 */
	public void setTotalUpe(BigDecimal aTotalUpe) {
		totalUpe = aTotalUpe;
	}

	/**
	 * @return the forecastWithoutPrognosisPlannedCarCount
	 */
	public Integer getForecastWithoutPrognosisPlannedCarCount() {
		return forecastWithoutPrognosisPlannedCarCount;
	}

	/**
	 * @param aForecastWithoutPrognosisPlannedCarCount the forecastWithoutPrognosisPlannedCarCount
	 */
	public void setForecastWithoutPrognosisPlannedCarCount(Integer aForecastWithoutPrognosisPlannedCarCount) {
		forecastWithoutPrognosisPlannedCarCount = aForecastWithoutPrognosisPlannedCarCount;
	}

	/**
	 * @return the forecastWithoutPrognosisForecastAmount
	 */
	public BigDecimal getForecastWithoutPrognosisForecastAmount() {
		return forecastWithoutPrognosisForecastAmount;
	}

	/**
	 * @param aForecastWithoutPrognosisForecastAmount the forecastWithoutPrognosisForecastAmount
	 */
	public void setForecastWithoutPrognosisForecastAmount(BigDecimal aForecastWithoutPrognosisForecastAmount) {
		forecastWithoutPrognosisForecastAmount = aForecastWithoutPrognosisForecastAmount;
	}

	/**
	 * @return the forecastWithPrognosisPlannedCarCount
	 */
	public BigDecimal getForecastWithPrognosisPlannedCarCount() {
		return forecastWithPrognosisPlannedCarCount;
	}

	/**
	 * @param aForecastWithPrognosisPlannedCarCount the forecastWithPrognosisPlannedCarCount
	 */
	public void setForecastWithPrognosisPlannedCarCount(BigDecimal aForecastWithPrognosisPlannedCarCount) {
		forecastWithPrognosisPlannedCarCount = aForecastWithPrognosisPlannedCarCount;
	}

	/**
	 * @return the forecastWithPrognosisActualCarCount
	 */
	public BigDecimal getForecastWithPrognosisActualCarCount() {
		return forecastWithPrognosisActualCarCount;
	}

	/**
	 * @param aForecastWithPrognosisActualCarCount the forecastWithPrognosisActualCarCount
	 */
	public void setForecastWithPrognosisActualCarCount(BigDecimal aForecastWithPrognosisActualCarCount) {
		forecastWithPrognosisActualCarCount = aForecastWithPrognosisActualCarCount;
	}

	/**
	 * @return the forecastWithPrognosisForecastAmount
	 */
	public BigDecimal getForecastWithPrognosisForecastAmount() {
		return forecastWithPrognosisForecastAmount;
	}

	/**
	 * @param aForecastWithPrognosisForecastAmount the forecastWithPrognosisForecastAmount
	 */
	public void setForecastWithPrognosisForecastAmount(BigDecimal aForecastWithPrognosisForecastAmount) {
		forecastWithPrognosisForecastAmount = aForecastWithPrognosisForecastAmount;
	}

	/**
	 * @return the forecastWithPrognosisActualAmount
	 */
	public BigDecimal getForecastWithPrognosisActualAmount() {
		return forecastWithPrognosisActualAmount;
	}

	/**
	 * @param aForecastWithPrognosisActualAmount the forecastWithPrognosisActualAmount
	 */
	public void setForecastWithPrognosisActualAmount(BigDecimal aForecastWithPrognosisActualAmount) {
		forecastWithPrognosisActualAmount = aForecastWithPrognosisActualAmount;
	}
}
