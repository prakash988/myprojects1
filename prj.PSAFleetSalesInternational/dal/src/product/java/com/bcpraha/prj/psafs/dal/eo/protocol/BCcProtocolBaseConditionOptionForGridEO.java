package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelOptionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionOptionForGridEO}
 * </p>
 * <p>
 * Description: protocol base condition option for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 05.09.2022 10:17
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolBaseConditionOptionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_OPTION_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolBaseConditionOptionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId protocolBaseConditionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionName;

	@Type(type = BCcCarModelOptionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelOptionType carModelOptionType;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionCategoryName;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_OPTION_FOR_GRID_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discountAmount;

	/**
	 * Constructs {@link BCcProtocolBaseConditionOptionForGridEO}
	 */
	public BCcProtocolBaseConditionOptionForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionOptionId();
	}

	/**
	 * @return the protocol base condition option id
	 */
	public BCcDataId getProtocolBaseConditionOptionId() {
		return protocolBaseConditionOptionId;
	}

	/**
	 * @return protocol base condition id
	 */
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	/**
	 * @return car model option code
	 */
	public String getCarModelOptionCode() {
		return carModelOptionCode;
	}

	/**
	 * @return car model option name
	 */
	public String getCarModelOptionName() {
		return carModelOptionName;
	}

	/**
	 * @return car model option type
	 */
	public BCnCarModelOptionType getCarModelOptionType() {
		return carModelOptionType;
	}

	/**
	 * @return car model option category name
	 */
	public String getCarModelOptionCategoryName() {
		return carModelOptionCategoryName;
	}

	/**
	 * @return discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @return discount amount
	 */
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}
}
