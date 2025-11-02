package com.bcpraha.prj.sdbp.dal.eo.planning.parameter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterEO}
 * </p>
 * <p>
 * Description: Transport planning parameter EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2021 9:49
 */
@Entity
@Table(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.SEQUENCE_NAME)
})
public class BCcTransportPlanningParameterEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE, unique = true)
	private BCcDataId transportPlanningParameterId;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_NULLABLE, length = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_LENGTH)
	private String transportPlanningParameterCode;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_POINT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	private BCcTransshipPointEO transshipPoint;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_IN_DAYS_NULLABLE)
	private Integer transitInDays;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_IN_DAYS_NULLABLE)
	private Integer transshipInDays;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_NULLABLE)
	private Integer transitToDealerInDays;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@OneToMany(mappedBy = BCcgEntityMetadata.TRANSPORT_PLANNING_PARAMETER_CAR_MODEL_EO.TRANSPORT_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcTransportPlanningParameterCarModelEO> transportPlanningParameterCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.TRANSPORT_PLANNING_PARAMETER_HISTORY_EO.TRANSPORT_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.TRANSPORT_PLANNING_PARAMETER_HISTORY_EO.CHANGED_AT + " DESC")
	private final Collection<BCcTransportPlanningParameterHistoryEO> transportPlanningParameterHistoryCollection = new ArrayList<>();

	/**
	 * {@link BCcTransportPlanningParameterEO}
	 */
	public BCcTransportPlanningParameterEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getTransportPlanningParameterId();
	}

	/**
	 * Gets transport planning parameter id.
	 *
	 * @return the transport planning parameter id
	 */
	public BCcDataId getTransportPlanningParameterId() {
		return transportPlanningParameterId;
	}

	/**
	 * Gets transport planning parameter code.
	 *
	 * @return the transport planning parameter code
	 */
	public String getTransportPlanningParameterCode() {
		return transportPlanningParameterCode;
	}

	/**
	 * Sets transport planning parameter code.
	 *
	 * @param aTransportPlanningParameterCode the transport planning parameter code
	 */
	public void setTransportPlanningParameterCode(String aTransportPlanningParameterCode) {
		transportPlanningParameterCode = aTransportPlanningParameterCode;
	}

	/**
	 * Gets transship point.
	 *
	 * @return the transship point
	 */
	public BCcTransshipPointEO getTransshipPoint() {
		return transshipPoint;
	}

	/**
	 * Sets transship point.
	 *
	 * @param aTransshipPoint the transship point
	 */
	public void setTransshipPoint(BCcTransshipPointEO aTransshipPoint) {
		transshipPoint = aTransshipPoint;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * Gets transit in days.
	 *
	 * @return the transit in days
	 */
	public Integer getTransitInDays() {
		return transitInDays;
	}

	/**
	 * Sets transit in days.
	 *
	 * @param aTransitInDays the transit in days
	 */
	public void setTransitInDays(Integer aTransitInDays) {
		transitInDays = aTransitInDays;
	}

	/**
	 * Gets transship in days.
	 *
	 * @return the transship in days
	 */
	public Integer getTransshipInDays() {
		return transshipInDays;
	}

	/**
	 * Sets transship in days.
	 *
	 * @param aTransshipInDays the transship in days
	 */
	public void setTransshipInDays(Integer aTransshipInDays) {
		transshipInDays = aTransshipInDays;
	}

	/**
	 * Gets transit to dealer in days.
	 *
	 * @return the transit to dealer in days
	 */
	public Integer getTransitToDealerInDays() {
		return transitToDealerInDays;
	}

	/**
	 * Sets transit to dealer in days.
	 *
	 * @param aTransitToDealerInDays the transit to dealer in days
	 */
	public void setTransitToDealerInDays(Integer aTransitToDealerInDays) {
		transitToDealerInDays = aTransitToDealerInDays;
	}

	/**
	 * Is default boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * Sets default.
	 *
	 * @param aDefault the default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}

	/**
	 * Is active boolean.
	 *
	 * @return the boolean
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets transport planning parameter car model list.
	 *
	 * @return the transport planning parameter car model list
	 */
	public Collection<BCcTransportPlanningParameterCarModelEO> getTransportPlanningParameterCarModelCollection() {
		return transportPlanningParameterCarModelCollection;
	}

	/**
	 * Gets transport planning parameter history list.
	 *
	 * @return the transport planning parameter history list
	 */
	public Collection<BCcTransportPlanningParameterHistoryEO> getTransportPlanningParameterHistoryCollection() {
		return transportPlanningParameterHistoryCollection;
	}
}
