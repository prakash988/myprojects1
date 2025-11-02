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
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelTransactionEO}
 * </p>
 * <p>
 * Description: Protocol base condition car model transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2022 10:38
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionCarModelTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionCarModelTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_NULLABLE)
	private Boolean isDefaultCarModelVersionDefined;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcCarModelVersionEO defaultCarModelVersion;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DISCOUNT_NULLABLE)
	private BigDecimal defaultDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_NULLABLE)
	private BigDecimal defaultDealerRestMargin;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal defaultDealerRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolBaseConditionCarModelTransactionEO}
	 */
	public BCcProtocolBaseConditionCarModelTransactionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionCarModelTransactionId();
	}

	/**
	 * Gets protocol base condition car model transaction id.
	 *
	 * @return the protocol base condition car model transaction id
	 */
	public BCcDataId getProtocolBaseConditionCarModelTransactionId() {
		return protocolBaseConditionCarModelTransactionId;
	}

	/**
	 * Gets protocol base condition.
	 *
	 * @return the protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * Sets protocol base condition.
	 *
	 * @param aProtocolBaseCondition the protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * Gets car model.
	 *
	 * @return the car model
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * Sets car model.
	 *
	 * @param aCarModel the car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * Gets protocol base condition car model.
	 *
	 * @return the protocol base condition car model
	 */
	public BCcProtocolBaseConditionCarModelEO getProtocolBaseConditionCarModel() {
		return protocolBaseConditionCarModel;
	}

	/**
	 * Sets protocol base condition car model.
	 *
	 * @param aProtocolBaseConditionCarModel the protocol base condition car model
	 */
	public void setProtocolBaseConditionCarModel(BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModel) {
		protocolBaseConditionCarModel = aProtocolBaseConditionCarModel;
	}

	/**
	 * Gets transaction.
	 *
	 * @return the transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * Sets transaction.
	 *
	 * @param aTransaction the transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return the defaultCarModelVersionDefined
	 */
	public Boolean getDefaultCarModelVersionDefined() {
		return isDefaultCarModelVersionDefined;
	}

	/**
	 * @param aDefaultCarModelVersionDefined the defaultCarModelVersionDefined
	 */
	public void setDefaultCarModelVersionDefined(Boolean aDefaultCarModelVersionDefined) {
		isDefaultCarModelVersionDefined = aDefaultCarModelVersionDefined;
	}

	/**
	 * Gets default car model version.
	 *
	 * @return the default car model version
	 */
	public BCcCarModelVersionEO getDefaultCarModelVersion() {
		return defaultCarModelVersion;
	}

	/**
	 * Sets default car model version.
	 *
	 * @param aDefaultCarModelVersion the default car model version
	 */
	public void setDefaultCarModelVersion(BCcCarModelVersionEO aDefaultCarModelVersion) {
		defaultCarModelVersion = aDefaultCarModelVersion;
	}

	/**
	 * Gets default discount.
	 *
	 * @return the default discount
	 */
	public BigDecimal getDefaultDiscount() {
		return defaultDiscount;
	}

	/**
	 * Sets default discount.
	 *
	 * @param aDefaultDiscount the default discount
	 */
	public void setDefaultDiscount(BigDecimal aDefaultDiscount) {
		defaultDiscount = aDefaultDiscount;
	}

	/**
	 * Gets default dealer rest margin.
	 *
	 * @return the default dealer rest margin
	 */
	public BigDecimal getDefaultDealerRestMargin() {
		return defaultDealerRestMargin;
	}

	/**
	 * Sets default dealer rest margin.
	 *
	 * @param aDefaultDealerRestMargin the default dealer rest margin
	 */
	public void setDefaultDealerRestMargin(BigDecimal aDefaultDealerRestMargin) {
		defaultDealerRestMargin = aDefaultDealerRestMargin;
	}

	/**
	 * Gets default dealer rest margin amount.
	 *
	 * @return the default dealer rest margin amount
	 */
	public BigDecimal getDefaultDealerRestMarginAmount() {
		return defaultDealerRestMarginAmount;
	}

	/**
	 * Sets default dealer rest margin amount.
	 *
	 * @param aDefaultDealerRestMarginAmount the default dealer rest margin amount
	 */
	public void setDefaultDealerRestMarginAmount(BigDecimal aDefaultDealerRestMarginAmount) {
		defaultDealerRestMarginAmount = aDefaultDealerRestMarginAmount;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}
}
