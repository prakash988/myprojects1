package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsItemEO}
 * </p>
 * <p>
 * Description: Promote action statistics item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2020 16:12
 */

@Entity
@Table(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.ENTITY_NAME)
public class BCcPromoteActionStatisticsItemEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.PA_STATISTICS_ITEM_IDENT_FIELD_NAME, unique = true)
	private String promoteActionStatisticsItemIdent;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId promoteActionVersionId;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.CAR_BRAND_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBrand carBrand;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.CAR_MODEL_ID_FIELD_NAME)
	private BCcCarModelEO carModel;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME)
	private BCcCustomerCategoryEO customerCategory;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.PLANNED_UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal plannedUpe;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.TOTAL_VOLUME_VALUE_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalVolumeValue;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.TOTAL_VOLUME_VALUE_RATE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal totalVolumeValueRate;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.PLANNED_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer plannedCarCount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.PLANNED_AMOUNT_PER_CAR_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal plannedAmountPerCar;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.PLANNED_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal plannedAmount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.ACTUAL_UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal actualUpe;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.ACTUAL_VOLUME_VALUE_FIELD_NAME, insertable = false, updatable = false)
	private Integer actualVolumeValue;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.ACTUAL_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer actualCarCount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.ACTUAL_AMOUNT_PER_CAR_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal actualAmountPerCar;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.ACTUAL_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal actualAmount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FORECAST_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer forecastCarCount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FORECAST_AMOUNT_PER_CAR_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastAmountPerCar;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FORECAST_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastAmount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.TOTAL_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalCarCount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.TOTAL_AMOUNT_PER_CAR_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal totalAmountPerCar;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.TOTAL_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal totalAmount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FWOP_PLANNED_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer forecastWithoutPrognosisPlannedCarCount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FWOP_FORECAST_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithoutPrognosisForecastAmount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FWIP_PLANNED_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisPlannedCarCount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FWIP_ACTUAL_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisActualCarCount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FWIP_FORECAST_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisForecastAmount;

	@Column(name = BCcgMetadata.V_PA_STATISTICS_ITEM_ENTITY.FWIP_ACTUAL_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisActualAmount;


	@Override
	protected Object getBusinessKey() {
		return promoteActionStatisticsItemIdent;
	}

	/**
	 * @return the promoteActionVersionId
	 */
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	/**
	 * @return the carBrand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @return the plannedUpe
	 */
	public BigDecimal getPlannedUpe() {
		return plannedUpe;
	}

	/**
	 * Gets total volume value
	 *
	 * @return total volume value
	 */
	public Integer getTotalVolumeValue() {
		return totalVolumeValue;
	}

	/**
	 * @return the totalVolumeValueRate
	 */
	public BigDecimal getTotalVolumeValueRate() {
		return totalVolumeValueRate;
	}

	/**
	 * @return the plannedCarCount
	 */
	public Integer getPlannedCarCount() {
		return plannedCarCount;
	}

	/**
	 * @return the plannedAmountPerCar
	 */
	public BigDecimal getPlannedAmountPerCar() {
		return plannedAmountPerCar;
	}

	/**
	 * @return the plannedAmount
	 */
	public BigDecimal getPlannedAmount() {
		return plannedAmount;
	}

	/**
	 * @return the actualUpe
	 */
	public BigDecimal getActualUpe() {
		return actualUpe;
	}

	/**
	 * @return the actualVolumeValue
	 */
	public Integer getActualVolumeValue() {
		return actualVolumeValue;
	}

	/**
	 * @return the actualCarCount
	 */
	public Integer getActualCarCount() {
		return actualCarCount;
	}

	/**
	 * @return the actualAmountPerCar
	 */
	public BigDecimal getActualAmountPerCar() {
		return actualAmountPerCar;
	}

	/**
	 * @return the actualAmount
	 */
	public BigDecimal getActualAmount() {
		return actualAmount;
	}

	/**
	 * @return the forecastCarCount
	 */
	public Integer getForecastCarCount() {
		return forecastCarCount;
	}

	/**
	 * @return the forecastAmountPerCar
	 */
	public BigDecimal getForecastAmountPerCar() {
		return forecastAmountPerCar;
	}

	/**
	 * @return the forecastAmount
	 */
	public BigDecimal getForecastAmount() {
		return forecastAmount;
	}

	/**
	 * @return the totalCarCount
	 */
	public Integer getTotalCarCount() {
		return totalCarCount;
	}

	/**
	 * @return the totalAmountPerCar
	 */
	public BigDecimal getTotalAmountPerCar() {
		return totalAmountPerCar;
	}

	/**
	 * @return the totalAmount
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	/**
	 * @return the forecastWithoutPrognosisPlannedCarCount
	 */
	public Integer getForecastWithoutPrognosisPlannedCarCount() {
		return forecastWithoutPrognosisPlannedCarCount;
	}

	/**
	 * @return the forecastWithoutPrognosisForecastAmount
	 */
	public BigDecimal getForecastWithoutPrognosisForecastAmount() {
		return forecastWithoutPrognosisForecastAmount;
	}

	/**
	 * @return the forecastWithPrognosisPlannedCarCount
	 */
	public BigDecimal getForecastWithPrognosisPlannedCarCount() {
		return forecastWithPrognosisPlannedCarCount;
	}

	/**
	 * @return the forecastWithPrognosisActualCarCount
	 */
	public BigDecimal getForecastWithPrognosisActualCarCount() {
		return forecastWithPrognosisActualCarCount;
	}

	/**
	 * @return the forecastWithPrognosisForecastAmount
	 */
	public BigDecimal getForecastWithPrognosisForecastAmount() {
		return forecastWithPrognosisForecastAmount;
	}

	/**
	 * @return the forecastWithPrognosisActualAmount
	 */
	public BigDecimal getForecastWithPrognosisActualAmount() {
		return forecastWithPrognosisActualAmount;
	}

}
