package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionTransactionEO}
 * </p>
 * <p>
 * Description: Protocol Request Car Model Option Transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.11.2021 16:21
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestCarModelOptionTransactionEO extends BCcCommonPersistentEO
		implements BCiTransactionalDataEO, BCiCarModelOptionAssignableTransactionEO<BCcProtocolRequestCarModelOptionEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestCarModelOptionTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolRequestCarModelEO protocolRequestCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcCarModelOptionEO carModelOption;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcProtocolRequestCarModelOptionEO protocolRequestCarModelOption;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal discountAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolCarModelOptionTransactionEO}
	 */
	public BCcProtocolRequestCarModelOptionTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarModelOptionTransactionId();
	}

	/**
	 * @return the protocolRequestCarModelOptionTransactionId
	 */
	public BCcDataId getProtocolRequestCarModelOptionTransactionId() {
		return protocolRequestCarModelOptionTransactionId;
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

	/**
	 * @param aCarModelOption the carModelOption
	 */
	public void setCarModelOption(BCcCarModelOptionEO aCarModelOption) {
		carModelOption = aCarModelOption;
	}

	/**
	 * @return the protocolRequestCarModelOption
	 */
	public BCcProtocolRequestCarModelOptionEO getProtocolRequestCarModelOption() {
		return protocolRequestCarModelOption;
	}

	/**
	 * @param aProtocolRequestCarModelOption the protocolRequestCarModelOption
	 */
	public void setProtocolRequestCarModelOption(BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOption) {
		protocolRequestCarModelOption = aProtocolRequestCarModelOption;
	}

	@Override
	public BCcProtocolRequestCarModelOptionEO getCarModelOptionAssignableEntity() {
		return getProtocolRequestCarModelOption();
	}

	@Override
	public void setCarModelOptionAssignableEntity(BCcProtocolRequestCarModelOptionEO aCarModelOptionAssignableEntity) {
		setProtocolRequestCarModelOption(aCarModelOptionAssignableEntity);
	}

	/**
	 * @return the transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * @param aTransaction the transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return selected
	 */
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
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return the originalChangeDate
	 */
	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * @param aOriginalChangeDate the originalChangeDate
	 */
	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}
}
