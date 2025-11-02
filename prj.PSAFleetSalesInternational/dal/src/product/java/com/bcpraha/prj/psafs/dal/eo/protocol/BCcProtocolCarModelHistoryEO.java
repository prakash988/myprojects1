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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelHistoryEO}
 * </p>
 * <p>
 * Description: protocol car model history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/4/2021 1:24 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCarModelHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolCarModelHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	private BCcProtocolHistoryEO protocolHistory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolRequestCarModelEO protocolRequestCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_REFERENCE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_REFERENCE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_REFERENCE_DATE_NULLABLE)
	private Date protocolBaseConditionReferenceDate;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DISCOUNT_TYPE_NULLABLE)
	private BCnDiscountType discountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_NULLABLE)
	private BigDecimal dealerRestMargin;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal dealerRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	private String carModelComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PREMIUM_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PREMIUM_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PREMIUM_COMMENT_NULLABLE)
	private String premiumComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_FLEET_SALES_INCONSISTENCY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_FLEET_SALES_INCONSISTENCY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_FLEET_SALES_INCONSISTENCY_NULLABLE)
	private boolean isFleetSalesInconsistency;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_PROFLEETS_INCONSISTENCY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_PROFLEETS_INCONSISTENCY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_PROFLEETS_INCONSISTENCY_NULLABLE)
	private boolean isProfleetsInconsistency;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO deletedInProtocolRequest;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcProtocolCarModelHistoryEO}
	 */
	public BCcProtocolCarModelHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCarModelHistoryId();
	}

	/**
	 * @return protocol car model history id
	 */
	public BCcDataId getProtocolCarModelHistoryId() {
		return protocolCarModelHistoryId;
	}

	/**
	 * @return the protocolHistory
	 */
	public BCcProtocolHistoryEO getProtocolHistory() {
		return protocolHistory;
	}

	/**
	 * @param aProtocolHistory the protocolHistory
	 */
	public void setProtocolHistory(BCcProtocolHistoryEO aProtocolHistory) {
		protocolHistory = aProtocolHistory;
	}

	/**
	 * @return protocol car model
	 */
	public BCcProtocolCarModelEO getProtocolCarModel() {
		return protocolCarModel;
	}

	/**
	 * @param aProtocolCarModel protocol car model
	 */
	public void setProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModel) {
		protocolCarModel = aProtocolCarModel;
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
	 * @return protocol base condition reference date
	 */
	public Date getProtocolBaseConditionReferenceDate() {
		return protocolBaseConditionReferenceDate;
	}

	/**
	 * @param aProtocolBaseConditionReferenceDate protocol base condition reference date
	 */
	public void setProtocolBaseConditionReferenceDate(Date aProtocolBaseConditionReferenceDate) {
		protocolBaseConditionReferenceDate = aProtocolBaseConditionReferenceDate;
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
	 * @return the dealerRestMargin
	 */
	public BigDecimal getDealerRestMargin() {
		return dealerRestMargin;
	}

	/**
	 * @param aDealerRestMargin the dealerRestMargin
	 */
	public void setDealerRestMargin(BigDecimal aDealerRestMargin) {
		dealerRestMargin = aDealerRestMargin;
	}

	/**
	 * @return the dealerRestMarginAmount
	 */
	public BigDecimal getDealerRestMarginAmount() {
		return dealerRestMarginAmount;
	}

	/**
	 * @param aDealerRestMarginAmount the dealerRestMarginAmount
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
	 * @return fleet sales inconsistency
	 */
	public boolean isFleetSalesInconsistency() {
		return isFleetSalesInconsistency;
	}

	/**
	 * @param aFleetSalesInconsistency fleet sales inconsistency
	 */
	public void setFleetSalesInconsistency(boolean aFleetSalesInconsistency) {
		isFleetSalesInconsistency = aFleetSalesInconsistency;
	}

	/**
	 * @return profleets inconsistency
	 */
	public boolean isProfleetsInconsistency() {
		return isProfleetsInconsistency;
	}

	/**
	 * @param aProfleetsInconsistency profleets inconsistency
	 */
	public void setProfleetsInconsistency(boolean aProfleetsInconsistency) {
		isProfleetsInconsistency = aProfleetsInconsistency;
	}

	/**
	 * @return deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return deleted in protocol request
	 */
	public BCcProtocolRequestEO getDeletedInProtocolRequest() {
		return deletedInProtocolRequest;
	}

	/**
	 * @param aDeletedInProtocolRequest deleted in protocol request
	 */
	public void setDeletedInProtocolRequest(BCcProtocolRequestEO aDeletedInProtocolRequest) {
		deletedInProtocolRequest = aDeletedInProtocolRequest;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
