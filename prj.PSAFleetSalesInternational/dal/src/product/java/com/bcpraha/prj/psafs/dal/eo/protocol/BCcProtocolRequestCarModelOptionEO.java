package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelOptionData;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionEO}
 * </p>
 * <p>
 * Description: Protocol Request Car Model Option EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.11.2021 15:57
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestCarModelOptionEO extends BCcCommonPersistentEO
		implements BCiProtocolRequestCarModelOptionData, BCiCarModelOptionAssignableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestCarModelOptionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolRequestCarModelEO protocolRequestCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcCarModelOptionEO carModelOption;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_CURRENT_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	private Boolean isCurrentSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_NULLABLE)
	private BigDecimal currentDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.CURRENT_DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal currentDiscountAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal discountAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY.IS_DELETED_NULLABLE)
	private Boolean isDeleted;

	/**
	 * Constructs {@link BCcProtocolRequestCarModelOptionEO}
	 */
	public BCcProtocolRequestCarModelOptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarModelOptionId();
	}

	/**
	 * @return the protocolRequestCarModelOptionId
	 */
	public BCcDataId getProtocolRequestCarModelOptionId() {
		return protocolRequestCarModelOptionId;
	}

	/**
	 * @return the protocolRequestCarModel
	 */
	public BCcProtocolRequestCarModelEO getProtocolRequestCarModel() {
		return protocolRequestCarModel;
	}

	/**
	 * @param aProtocolRequestCarModel the protocolRequestCarModel
	 */
	public void setProtocolRequestCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModel) {
		protocolRequestCarModel = aProtocolRequestCarModel;
	}

	/**
	 * @return the carModelOption
	 */
	public BCcCarModelOptionEO getCarModelOption() {
		return carModelOption;
	}

	@Override
	public BCcDataId getCarModelOptionId() {
		BCcCarModelOptionEO carModelOptionEO = getCarModelOption();
		return carModelOptionEO != null ? carModelOptionEO.getCarModelOptionId() : null;
	}

	/**
	 * @param aCarModelOption the carModelOption
	 */
	public void setCarModelOption(BCcCarModelOptionEO aCarModelOption) {
		carModelOption = aCarModelOption;
	}

	@Override
	public Boolean getCurrentSelected() {
		return isCurrentSelected;
	}

	/**
	 * @param aCurrentSelected current selected
	 */
	public void setCurrentSelected(Boolean aCurrentSelected) {
		isCurrentSelected = aCurrentSelected;
	}

	/**
	 * @return the currentDiscount
	 */
	public BigDecimal getCurrentDiscount() {
		return currentDiscount;
	}

	/**
	 * @param aCurrentDiscount the currentDiscount
	 */
	public void setCurrentDiscount(BigDecimal aCurrentDiscount) {
		currentDiscount = aCurrentDiscount;
	}

	/**
	 * @return the currentDiscountAmount
	 */
	public BigDecimal getCurrentDiscountAmount() {
		return currentDiscountAmount;
	}

	/**
	 * @param aCurrentDiscountAmount the currentDiscountAmount
	 */
	public void setCurrentDiscountAmount(BigDecimal aCurrentDiscountAmount) {
		currentDiscountAmount = aCurrentDiscountAmount;
	}

	@Override
	public Boolean getSelected() {
		return isSelected;
	}

	/**
	 * @param aSelected selected
	 */
	public void setSelected(Boolean aSelected) {
		isSelected = aSelected;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount the discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return the discountAmount
	 */
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @param aDiscountAmount the discountAmount
	 */
	public void setDiscountAmount(BigDecimal aDiscountAmount) {
		discountAmount = aDiscountAmount;
	}

	/**
	 * @return the deleted
	 */
	public Boolean getDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(Boolean aDeleted) {
		isDeleted = aDeleted;
	}
}
