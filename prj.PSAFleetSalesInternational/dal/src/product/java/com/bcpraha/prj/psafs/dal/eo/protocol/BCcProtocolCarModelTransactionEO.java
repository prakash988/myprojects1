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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelTransactionEO}
 * </p>
 * <p>
 * Description: protocol car model transaction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 6:28 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCarModelTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolCarModelTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	private BCcCarModelTransactionEO carModelTransaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PROTOCOL_CAR_MODEL_CODE_LENGTH)
	private String protocolCarModelCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DISCOUNT_TYPE_NULLABLE)
	private BCnDiscountType discountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_NULLABLE)
	private BigDecimal dealerRestMargin;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal dealerRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_MODEL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	private String carModelComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PREMIUM_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PREMIUM_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.PREMIUM_COMMENT_NULLABLE)
	private String premiumComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolCarModelTransactionEO}
	 */
	public BCcProtocolCarModelTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCarModelTransactionId();
	}

	/**
	 * @return protocol car model transaction ID
	 */
	public BCcDataId getProtocolCarModelTransactionId() {
		return protocolCarModelTransactionId;
	}

	/**
	 * @return protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * Gets the effective protocol value
	 *
	 * @return the protocol
	 */
	public BCcProtocolEO getEffectiveProtocol() {

		if (protocol != null) {
			return protocol;
		}
		else if (protocolCarModel != null) {
			return protocolCarModel.getProtocol();
		}
		else {
			return null;
		}
	}

	/**
	 * @return protocol base condition car model
	 */
	public BCcProtocolBaseConditionCarModelEO getProtocolBaseConditionCarModel() {
		return protocolBaseConditionCarModel;
	}

	/**
	 * @param aProtocolBaseConditionCarModel protocol base condition car model
	 */
	public void setProtocolBaseConditionCarModel(BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModel) {
		protocolBaseConditionCarModel = aProtocolBaseConditionCarModel;
	}

	/**
	 * @return the protocolCarModel
	 */
	public BCcProtocolCarModelEO getProtocolCarModel() {
		return protocolCarModel;
	}

	/**
	 * @param aProtocolCarModel the protocolCarModel
	 */
	public void setProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModel) {
		protocolCarModel = aProtocolCarModel;
	}

	/**
	 * @return the carModelTransaction
	 */
	public BCcCarModelTransactionEO getCarModelTransaction() {
		return carModelTransaction;
	}

	/**
	 * @param aCarModelTransaction the carModelTransaction
	 */
	public void setCarModelTransaction(BCcCarModelTransactionEO aCarModelTransaction) {
		carModelTransaction = aCarModelTransaction;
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
	 * @return the protocolCarModelCode
	 */
	public String getProtocolCarModelCode() {
		return protocolCarModelCode;
	}

	/**
	 * @param aProtocolCarModelCode the protocolCarModelCode
	 */
	public void setProtocolCarModelCode(String aProtocolCarModelCode) {
		protocolCarModelCode = aProtocolCarModelCode;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return car count
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @param aCarCount car count
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}

	/**
	 * @return discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return the discountType
	 */
	public BCnDiscountType getDiscountType() {
		return discountType;
	}

	/**
	 * @param aDiscountType the discountType
	 */
	public void setDiscountType(BCnDiscountType aDiscountType) {
		discountType = aDiscountType;
	}

	/**
	 * @return dealer rest margin
	 */
	public BigDecimal getDealerRestMargin() {
		return dealerRestMargin;
	}

	/**
	 * @param aDealerRestMargin dealer rest margin
	 */
	public void setDealerRestMargin(BigDecimal aDealerRestMargin) {
		dealerRestMargin = aDealerRestMargin;
	}

	/**
	 * @return dealer rest margin
	 */
	public BigDecimal getDealerRestMarginAmount() {
		return dealerRestMarginAmount;
	}

	/**
	 * @param aDealerRestMarginAmount dealer rest margin
	 */
	public void setDealerRestMarginAmount(BigDecimal aDealerRestMarginAmount) {
		dealerRestMarginAmount = aDealerRestMarginAmount;
	}

	/**
	 * @return car model comment
	 */
	public String getCarModelComment() {
		return carModelComment;
	}

	/**
	 * @param aCarModelComment car model comment
	 */
	public void setCarModelComment(String aCarModelComment) {
		carModelComment = aCarModelComment;
	}

	/**
	 * @return premium comment
	 */
	public String getPremiumComment() {
		return premiumComment;
	}

	/**
	 * @param aPremiumComment premium comment
	 */
	public void setPremiumComment(String aPremiumComment) {
		premiumComment = aPremiumComment;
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
	 * @return original change date
	 */
	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * @param aOriginalChangeDate original change date
	 */
	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}

}
