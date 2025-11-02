package com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.dal.common.planning.volume.potential.BCcPotentialVolumePlanningSheetStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSheetEO}
 * </p>
 * <p>
 * Description: Potential volume planning sheet EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:04
 */
@Entity
@Table(name = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_FIELD_NAME)
public class BCcPotentialVolumePlanningSheetEO extends BCcPlanningSheetEO {

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_NULLABLE)
	@Type(type = BCcPotentialVolumePlanningSheetStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_LENGTH)
	private BCnPotentialVolumePlanningSheetState potentialVolumePlanningSheetState;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_AT_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO potentialVolumePlanningSheetStateChangedBy;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_AT_NULLABLE)
	private Date potentialVolumePlanningSheetStateChangedAt;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@OneToMany(mappedBy = BCcgEntityMetadata.POTENTIAL_VOLUME_PLANNING_SECTION_EO.POTENTIAL_VOLUME_PLANNING_SHEET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPotentialVolumePlanningSheetTotalItemEO> potentialVolumePlanningSheetTotalItemCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.POTENTIAL_VOLUME_PLANNING_SECTION_EO.POTENTIAL_VOLUME_PLANNING_SHEET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPotentialVolumePlanningSectionEO> potentialVolumePlanningSectionCollection = new ArrayList<>();

	/**
	 * Gets potential volume planning sheet state.
	 *
	 * @return the potential volume planning sheet state
	 */
	public BCnPotentialVolumePlanningSheetState getPotentialVolumePlanningSheetState() {
		return potentialVolumePlanningSheetState;
	}

	/**
	 * Sets potential volume planning sheet state.
	 *
	 * @param aPotentialVolumePlanningSheetState the potential volume planning sheet state
	 */
	public void setPotentialVolumePlanningSheetState(BCnPotentialVolumePlanningSheetState aPotentialVolumePlanningSheetState) {
		potentialVolumePlanningSheetState = aPotentialVolumePlanningSheetState;
	}

	/**
	 * Gets potential volume planning sheet state changed by.
	 *
	 * @return the potential volume planning sheet state changed by
	 */
	public BCcUserEO getPotentialVolumePlanningSheetStateChangedBy() {
		return potentialVolumePlanningSheetStateChangedBy;
	}

	/**
	 * Sets potential volume planning sheet state changed by.
	 *
	 * @param aPotentialVolumePlanningSheetStateChangedBy the potential volume planning sheet state changed by
	 */
	public void setPotentialVolumePlanningSheetStateChangedBy(BCcUserEO aPotentialVolumePlanningSheetStateChangedBy) {
		potentialVolumePlanningSheetStateChangedBy = aPotentialVolumePlanningSheetStateChangedBy;
	}

	/**
	 * Gets potential volume planning sheet state changed at.
	 *
	 * @return the potential volume planning sheet state changed at
	 */
	public Date getPotentialVolumePlanningSheetStateChangedAt() {
		return potentialVolumePlanningSheetStateChangedAt;
	}

	/**
	 * Sets potential volume planning sheet state changed at.
	 *
	 * @param aPotentialVolumePlanningSheetStateChangedAt the potential volume planning sheet state changed at
	 */
	public void setPotentialVolumePlanningSheetStateChangedAt(Date aPotentialVolumePlanningSheetStateChangedAt) {
		potentialVolumePlanningSheetStateChangedAt = aPotentialVolumePlanningSheetStateChangedAt;
	}

	@Override
	public BCnPlanningSheetType getPlanningSheetType() {
		return BCnPlanningSheetType.POTENTIAL_VOLUME;
	}

	/**
	 * @param aPlanningInstrumentInput input
	 */
	public void setPlanningInstrumentInput(BCcMonthlyPlanningInstrumentInputEO aPlanningInstrumentInput) {
		super.setPlanningInstrumentInput(aPlanningInstrumentInput);
	}

	/**
	 * @return the carModelSet
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * @param aCarModelSet the carModelSet
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * @return total item collection
	 */
	public Collection<BCcPotentialVolumePlanningSheetTotalItemEO> getPotentialVolumePlanningSheetTotalItemCollection() {
		return potentialVolumePlanningSheetTotalItemCollection;
	}

	/**
	 * @return section collection
	 */
	public Collection<BCcPotentialVolumePlanningSectionEO> getPotentialVolumePlanningSectionCollection() {
		return potentialVolumePlanningSectionCollection;
	}
}
