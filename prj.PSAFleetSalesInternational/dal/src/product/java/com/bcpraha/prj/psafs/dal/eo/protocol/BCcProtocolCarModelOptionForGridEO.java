package com.bcpraha.prj.psafs.dal.eo.protocol;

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
 * Title: {@link BCcProtocolCarModelOptionForGridEO}
 * </p>
 * <p>
 * Description: protocol car model option for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2021 2:09 PM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolCarModelOptionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_ENTITY.PROTOCOL_CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_OPTION_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolCarModelOptionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelOptionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionName;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelOptionCategoryName;

	@Type(type = BCcCarModelOptionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.CAR_MODEL_OPTION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelOptionType carModelOptionType;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.MINIMAL_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal minimalPrice;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.MAXIMAL_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal maximalPrice;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.IS_SELECTED_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isSelected;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discountAmount;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CAR_MODEL_OPTION_FOR_GRID_ENTITY.PROTOCOL_CAR_MODEL_OPTION_CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolCarModelOptionChangeDate;

	/**
	 * Constructs {@link BCcProtocolCarModelOptionForGridEO}
	 */
	public BCcProtocolCarModelOptionForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCarModelOptionId();
	}

	/**
	 * @return protocol car model option id
	 */
	public BCcDataId getProtocolCarModelOptionId() {
		return protocolCarModelOptionId;
	}

	/**
	 * @return protocol car model id
	 */
	public BCcDataId getProtocolCarModelId() {
		return protocolCarModelId;
	}

	/**
	 * @return car model option id
	 */
	public BCcDataId getCarModelOptionId() {
		return carModelOptionId;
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
	 * @return the carModelOptionCategoryName
	 */
	public String getCarModelOptionCategoryName() {
		return carModelOptionCategoryName;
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
	 * @return selected
	 */
	public Boolean getSelected() {
		return isSelected;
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

	/**
	 * @return protocol car model option change date
	 */
	public Date getProtocolCarModelOptionChangeDate() {
		return protocolCarModelOptionChangeDate;
	}
}
