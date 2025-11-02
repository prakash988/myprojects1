package com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential;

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
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSheetTotalItemEO}
 * </p>
 * <p>
 * Description: Potential volume planning sheet total item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:22
 */
@Entity
@Table(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcPotentialVolumePlanningSheetTotalItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PBVP_TOTAL_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PBVP_TOTAL_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PBVP_TOTAL_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId potentialVolumePlanningSheetTotalItemId;

	@Nullable(BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheet;

	@Nullable(BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.POTENTIAL_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.POTENTIAL_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.POTENTIAL_VOLUME_VALUE_NULLABLE)
	private Integer potentialVolumeValue;

	@Nullable(BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.ACTUAL_VOLUME_PORTION_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.ACTUAL_VOLUME_PORTION_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.ACTUAL_VOLUME_PORTION_NULLABLE)
	private Integer actualVolumePortion;

	@Nullable(BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNED_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNED_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNED_VOLUME_VALUE_NULLABLE)
	private Integer plannedVolumeValue;

	@Nullable(BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNED_VOLUME_VALUE_RATE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNED_VOLUME_VALUE_RATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.PLANNED_VOLUME_VALUE_RATE_NULLABLE)
	private BigDecimal plannedVolumeRate;

	@Nullable(BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.ACTUAL_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.ACTUAL_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBVP_TOTAL_ITEM_ENTITY.ACTUAL_VOLUME_VALUE_NULLABLE)
	private Integer actualVolumeValue;

	/**
	 * {@link BCcPotentialVolumePlanningSheetEO}
	 */
	public BCcPotentialVolumePlanningSheetTotalItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPotentialVolumePlanningSheetTotalItemId();
	}

	/**
	 * Gets potential volume planning sheet total item id.
	 *
	 * @return the potential volume planning sheet total item id
	 */
	public BCcDataId getPotentialVolumePlanningSheetTotalItemId() {
		return potentialVolumePlanningSheetTotalItemId;
	}

	/**
	 * Gets potential volume planning sheet.
	 *
	 * @return the potential volume planning sheet
	 */
	public BCcPotentialVolumePlanningSheetEO getPotentialVolumePlanningSheet() {
		return potentialVolumePlanningSheet;
	}

	/**
	 * Sets potential volume planning sheet.
	 *
	 * @param aPotentialVolumePlanningSheet the potential volume planning sheet
	 */
	public void setPotentialVolumePlanningSheet(BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheet) {
		potentialVolumePlanningSheet = aPotentialVolumePlanningSheet;
	}

	/**
	 * Gets car model.
	 *
	 * @return the car model
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * Sets car model.
	 *
	 * @param aCarModel the car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * Gets potential volume value.
	 *
	 * @return the potential volume value
	 */
	public Integer getPotentialVolumeValue() {
		return potentialVolumeValue;
	}

	/**
	 * Sets potential volume value.
	 *
	 * @param aPotentialVolumeValue the potential volume value
	 */
	public void setPotentialVolumeValue(Integer aPotentialVolumeValue) {
		potentialVolumeValue = aPotentialVolumeValue;
	}

	/**
	 * Gets actual volume portion.
	 *
	 * @return the actual volume portion
	 */
	public Integer getActualVolumePortion() {
		return actualVolumePortion;
	}

	/**
	 * Sets actual volume portion.
	 *
	 * @param aActualVolumePortion the actual volume portion
	 */
	public void setActualVolumePortion(Integer aActualVolumePortion) {
		actualVolumePortion = aActualVolumePortion;
	}

	/**
	 * Gets planned volume value.
	 *
	 * @return the planned volume value
	 */
	public Integer getPlannedVolumeValue() {
		return plannedVolumeValue;
	}

	/**
	 * Sets planned volume value.
	 *
	 * @param aPlannedVolumeValue the planned volume value
	 */
	public void setPlannedVolumeValue(Integer aPlannedVolumeValue) {
		plannedVolumeValue = aPlannedVolumeValue;
	}

	/**
	 * Gets planned volume rate.
	 *
	 * @return the planned volume rate
	 */
	public BigDecimal getPlannedVolumeRate() {
		return plannedVolumeRate;
	}

	/**
	 * Sets planned volume rate.
	 *
	 * @param aPlannedVolumeRate the planned volume rate
	 */
	public void setPlannedVolumeRate(BigDecimal aPlannedVolumeRate) {
		plannedVolumeRate = aPlannedVolumeRate;
	}

	/**
	 * Gets actual volume value.
	 *
	 * @return the actual volume value
	 */
	public Integer getActualVolumeValue() {
		return actualVolumeValue;
	}

	/**
	 * Sets actual volume value.
	 *
	 * @param aActualVolumeValue the actual volume value
	 */
	public void setActualVolumeValue(Integer aActualVolumeValue) {
		actualVolumeValue = aActualVolumeValue;
	}
}
