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
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterHistoryEO}
 * </p>
 * <p>
 * Description: Stock planning parameter history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14 /05/2021 20:11
 */
@Entity
@Table(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcStockPlanningParameterHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId stockPlanningParameterHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	private BCcStockPlanningParameterEO stockPlanningParameter;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.STOCK_IN_DAYS_NULLABLE)
	private Integer stockInDays;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.STOCK_PLANNING_PARAMETER_CAR_MODEL_HISTORY_EO.STOCK_PLANNING_PARAMETER_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcStockPlanningParameterCarModelHistoryEO> stockPlanningParameterCarModelHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.STOCK_PLANNING_PARAMETER_CUSTOMER_CATEGORY_HISTORY_EO.STOCK_PLANNING_PARAMETER_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcStockPlanningParameterCustomerCategoryHistoryEO> stockPlanningParameterCustomerCategoryHistoryCollection = new ArrayList<>();

	/**
	 * {@link BCcStockPlanningParameterHistoryEO}
	 */
	public BCcStockPlanningParameterHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getStockPlanningParameterHistoryId();
	}

	/**
	 * Gets stock planning parameter history id.
	 *
	 * @return the stock planning parameter history id
	 */
	public BCcDataId getStockPlanningParameterHistoryId() {
		return stockPlanningParameterHistoryId;
	}

	/**
	 * Gets stock planning parameter.
	 *
	 * @return the stock planning parameter
	 */
	public BCcStockPlanningParameterEO getStockPlanningParameter() {
		return stockPlanningParameter;
	}

	/**
	 * Sets stock planning parameter.
	 *
	 * @param aStockPlanningParameter the stock planning parameter
	 */
	public void setStockPlanningParameter(BCcStockPlanningParameterEO aStockPlanningParameter) {
		stockPlanningParameter = aStockPlanningParameter;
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
	 * Gets stock in days.
	 *
	 * @return the stock in days
	 */
	public Integer getStockInDays() {
		return stockInDays;
	}

	/**
	 * Sets stock in days.
	 *
	 * @param aStockInDays the stock in days
	 */
	public void setStockInDays(Integer aStockInDays) {
		stockInDays = aStockInDays;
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
	 * @return the changed By
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed By.
	 *
	 * @param aChangedBy the changed By
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed At
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed At
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets stock planning parameter car model history list.
	 *
	 * @return the stock planning parameter car model history list
	 */
	public Collection<BCcStockPlanningParameterCarModelHistoryEO> getStockPlanningParameterCarModelHistoryCollection() {
		return stockPlanningParameterCarModelHistoryCollection;
	}

	/**
	 * Gets stock planning parameter customer category history list.
	 *
	 * @return the stock planning parameter customer category history list
	 */
	public Collection<BCcStockPlanningParameterCustomerCategoryHistoryEO> getStockPlanningParameterCustomerCategoryHistoryCollection() {
		return stockPlanningParameterCustomerCategoryHistoryCollection;
	}
}
