package com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSectionCarEO}
 * </p>
 * <p>
 * Description: Potential volume planning section car
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:23
 */
@Entity
@Table(name = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.SEQUENCE_NAME)
})
public class BCcPotentialVolumePlanningSectionCarEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.PBV_PS_CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.PBV_PS_CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.PBV_PS_CAR_ID_NULLABLE, unique = true)
	private BCcDataId potentialVolumePlanningSectionCarId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.PBV_PLANNING_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	private BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSection;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.CAR_ID_NULLABLE)
	private BCcCarEO car;

	@Nullable(BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.EFF_ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE)
	private Date effectiveActualCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.EFF_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CAR_ENTITY.EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	private Date effectiveActualTransshipPointArrivalDate;

	/**
	 * {@link BCcPotentialVolumePlanningSectionCarEO}
	 */
	public BCcPotentialVolumePlanningSectionCarEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPotentialVolumePlanningSectionCarId();
	}

	/**
	 * Gets potential volume planning section car id.
	 *
	 * @return the potential volume planning section car id
	 */
	public BCcDataId getPotentialVolumePlanningSectionCarId() {
		return potentialVolumePlanningSectionCarId;
	}

	/**
	 * Gets potential volume planning section.
	 *
	 * @return the potential volume planning section
	 */
	public BCcPotentialVolumePlanningSectionEO getPotentialVolumePlanningSection() {
		return potentialVolumePlanningSection;
	}

	/**
	 * Sets potential volume planning section.
	 *
	 * @param aPotentialVolumePlanningSection the potential volume planning section
	 */
	public void setPotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSection) {
		potentialVolumePlanningSection = aPotentialVolumePlanningSection;
	}

	/**
	 * Gets car.
	 *
	 * @return the car
	 */
	public BCcCarEO getCar() {
		return car;
	}

	/**
	 * Sets car.
	 *
	 * @param aCar the car
	 */
	public void setCar(BCcCarEO aCar) {
		car = aCar;
	}

	/**
	 * Gets effective actual customer delivery date.
	 *
	 * @return the effective actual customer delivery date
	 */
	public Date getEffectiveActualCustomerDeliveryDate() {
		return effectiveActualCustomerDeliveryDate;
	}

	/**
	 * Sets effective actual customer delivery date.
	 *
	 * @param aEffectiveActualCustomerDeliveryDate the effective actual customer delivery date
	 */
	public void setEffectiveActualCustomerDeliveryDate(Date aEffectiveActualCustomerDeliveryDate) {
		effectiveActualCustomerDeliveryDate = aEffectiveActualCustomerDeliveryDate;
	}

	/**
	 * Gets effective actual transship point arrival date.
	 *
	 * @return the effective actual transship point arrival date
	 */
	public Date getEffectiveActualTransshipPointArrivalDate() {
		return effectiveActualTransshipPointArrivalDate;
	}

	/**
	 * Sets effective actual transship point arrival date.
	 *
	 * @param aEffectiveActualTransshipPointArrivalDate the effective actual transship point arrival date
	 */
	public void setEffectiveActualTransshipPointArrivalDate(Date aEffectiveActualTransshipPointArrivalDate) {
		effectiveActualTransshipPointArrivalDate = aEffectiveActualTransshipPointArrivalDate;
	}
}
