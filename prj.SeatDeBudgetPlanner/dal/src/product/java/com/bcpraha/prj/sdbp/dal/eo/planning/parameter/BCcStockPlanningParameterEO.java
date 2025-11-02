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
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterEO}
 * </p>
 * <p>
 * Description: Stock planning parameter EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14/05/2021 16:04
 */
@Entity
@Table(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_STOCK_PP_ENTITY.SEQUENCE_NAME)
})
public class BCcStockPlanningParameterEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_STOCK_PP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE, unique = true)
	private BCcDataId stockPlanningParameterId;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_CODE_NULLABLE, length = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_CODE_LENGTH)
	private String stockPlanningParameterCode;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_IN_DAYS_NULLABLE)
	private Integer stockInDays;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	@Nullable(BCcgMetadata.DPL_STOCK_PP_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_STOCK_PP_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@OneToMany(mappedBy = BCcgEntityMetadata.STOCK_PLANNING_PARAMETER_CAR_MODEL_EO.STOCK_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcStockPlanningParameterCarModelEO> stockPlanningParameterCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.STOCK_PLANNING_PARAMETER_CUSTOMER_CATEGORY_EO.STOCK_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcStockPlanningParameterCustomerCategoryEO> stockPlanningParameterCustomerCategoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.STOCK_PLANNING_PARAMETER_HISTORY_EO.STOCK_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.STOCK_PLANNING_PARAMETER_HISTORY_EO.CHANGED_AT + " DESC")
	private final Collection<BCcStockPlanningParameterHistoryEO> stockPlanningParameterHistoryCollection = new ArrayList<>();

	/**
	 * {@link BCcStockPlanningParameterEO}
	 */
	public BCcStockPlanningParameterEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getStockPlanningParameterId();
	}

	/**
	 * Gets stock planning parameter id.
	 *
	 * @return the stock planning parameter id
	 */
	public BCcDataId getStockPlanningParameterId() {
		return stockPlanningParameterId;
	}

	/**
	 * Gets stock planning parameter code.
	 *
	 * @return the stock planning parameter code
	 */
	public String getStockPlanningParameterCode() {
		return stockPlanningParameterCode;
	}

	/**
	 * Sets stock planning parameter code.
	 *
	 * @param aStockPlanningParameterCode the stock planning parameter code
	 */
	public void setStockPlanningParameterCode(String aStockPlanningParameterCode) {
		stockPlanningParameterCode = aStockPlanningParameterCode;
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
	 * Gets stock planning parameter car model list.
	 *
	 * @return the stock planning parameter car model list
	 */
	public Collection<BCcStockPlanningParameterCarModelEO> getStockPlanningParameterCarModelCollection() {
		return stockPlanningParameterCarModelCollection;
	}

	/**
	 * Gets stock planning parameter customer category list.
	 *
	 * @return the stock planning parameter customer category list
	 */
	public Collection<BCcStockPlanningParameterCustomerCategoryEO> getStockPlanningParameterCustomerCategoryCollection() {
		return stockPlanningParameterCustomerCategoryCollection;
	}

	/**
	 * Gets stock planning parameter history list.
	 *
	 * @return the stock planning parameter history list
	 */
	public Collection<BCcStockPlanningParameterHistoryEO> getStockPlanningParameterHistoryCollection() {
		return stockPlanningParameterHistoryCollection;
	}

}
