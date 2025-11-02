package com.bcpraha.prj.psafs.dal.eo.car;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelOptionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelOptionForGridEO}
 * </p>
 * <p>
 * Description: Car Model Option For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.11.2021 16:34
 */
@Entity
@Table(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarModelOptionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelOptionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_TRN_ENTITY.CAR_MODEL_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_TRN_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelTransactionId;

	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionCode;

	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionName;

	@Type(type = BCcCarModelOptionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelOptionType carModelOptionType;

	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionCategoryName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.MINIMAL_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal minimalPrice;

	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.MAXIMAL_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal maximalPrice;

	@Column(name = BCcgMetadata.V_CAR_MODEL_OPTION_FOR_GRID_ENTITY.SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcCarModelOptionForGridEO}
	 */
	public BCcCarModelOptionForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelOptionId();
	}

	/**
	 * @return the carModelOptionId
	 */
	public BCcDataId getCarModelOptionId() {
		return carModelOptionId;
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the carModelTransactionId
	 */
	public BCcDataId getCarModelTransactionId() {
		return carModelTransactionId;
	}

	/**
	 * @return the carModelOptionCode
	 */
	public String getCarModelOptionCode() {
		return carModelOptionCode;
	}

	/**
	 * @return the carModelOptionName
	 */
	public String getCarModelOptionName() {
		return carModelOptionName;
	}

	/**
	 * @return the carModelOptionType
	 */
	public BCnCarModelOptionType getCarModelOptionType() {
		return carModelOptionType;
	}

	/**
	 * @return the carModelOptionCategoryName
	 */
	public String getCarModelOptionCategoryName() {
		return carModelOptionCategoryName;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the minimalPrice
	 */
	public BigDecimal getMinimalPrice() {
		return minimalPrice;
	}

	/**
	 * @return the maximalPrice
	 */
	public BigDecimal getMaximalPrice() {
		return maximalPrice;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}
}
