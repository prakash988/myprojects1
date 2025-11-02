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
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterHistoryEO}
 * </p>
 * <p>
 * Description: Transport planning parameter history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2021 10:01
 */
@Entity
@Table(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcTransportPlanningParameterHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSPORT_PP_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSPORT_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSPORT_PP_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId transportPlanningParameterHistoryId;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	private BCcTransportPlanningParameterEO transportPlanningParameter;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSSHIP_POINT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	private BCcTransshipPointEO transshipPoint;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSIT_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSIT_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSIT_IN_DAYS_NULLABLE)
	private Integer transitInDays;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSSHIP_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSSHIP_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSSHIP_IN_DAYS_NULLABLE)
	private Integer transshipInDays;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_NULLABLE)
	private Integer transitToDealerInDays;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.STOCK_OFFER_DELAY_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.STOCK_OFFER_DELAY_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.STOCK_OFFER_DELAY_IN_DAYS_NULLABLE)
	@Deprecated
	/* HPTASK simon.kohout 14.05.2021 10:06 to be removed */
	private Integer stockOfferDelayInDays;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_TRANSPORT_PP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.TRANSPORT_PLANNING_PARAMETER_CAR_MODEL_HISTORY_EO.TRANSPORT_PLANNING_PARAMETER_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcTransportPlanningParameterCarModelHistoryEO> transportPlanningParameterCarModelHistoryCollection = new ArrayList<>();

	/**
	 * {@link BCcTransportPlanningParameterHistoryEO}
	 */
	public BCcTransportPlanningParameterHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getTransportPlanningParameterHistoryId();
	}

	/**
	 * Gets transport planning parameter history id.
	 *
	 * @return the transport planning parameter history id
	 */
	public BCcDataId getTransportPlanningParameterHistoryId() {
		return transportPlanningParameterHistoryId;
	}

	/**
	 * Gets transport planning parameter.
	 *
	 * @return the transport planning parameter
	 */
	public BCcTransportPlanningParameterEO getTransportPlanningParameter() {
		return transportPlanningParameter;
	}

	/**
	 * Sets transport planning parameter.
	 *
	 * @param aTransportPlanningParameter the transport planning parameter
	 */
	public void setTransportPlanningParameter(BCcTransportPlanningParameterEO aTransportPlanningParameter) {
		transportPlanningParameter = aTransportPlanningParameter;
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
	 * Gets stock offer delay in days.
	 *
	 * @return the stock offer delay in days
	 */
	public Integer getStockOfferDelayInDays() {
		return stockOfferDelayInDays;
	}

	/**
	 * Sets stock offer delay in days.
	 *
	 * @param aStockOfferDelayInDays the stock offer delay in days
	 */
	public void setStockOfferDelayInDays(Integer aStockOfferDelayInDays) {
		stockOfferDelayInDays = aStockOfferDelayInDays;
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
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets transport planning parameter car mode history list.
	 *
	 * @return the transport planning parameter car mode history list
	 */
	public Collection<BCcTransportPlanningParameterCarModelHistoryEO> getTransportPlanningParameterCarModelHistoryCollection() {
		return transportPlanningParameterCarModelHistoryCollection;
	}
}
