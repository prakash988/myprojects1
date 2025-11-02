package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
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
import javax.persistence.OrderBy;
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
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelEO}
 * </p>
 * <p>
 * Description: protocol car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 6:09 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolCarModelId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	private BCcProfitabilityStudyCarModelEO profitabilityStudyCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_CODE_LENGTH)
	private String protocolCarModelCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_REFERENCE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_REFERENCE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_REFERENCE_DATE_NULLABLE)
	private Date protocolBaseConditionReferenceDate;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DISCOUNT_TYPE_NULLABLE)
	private BCnDiscountType discountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_NULLABLE)
	private BigDecimal dealerRestMargin;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal dealerRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.CAR_MODEL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	private String carModelComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PREMIUM_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PREMIUM_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PREMIUM_COMMENT_NULLABLE)
	private String premiumComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_FLEET_SALES_INCONSISTENCY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_FLEET_SALES_INCONSISTENCY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_FLEET_SALES_INCONSISTENCY_NULLABLE)
	private boolean isFleetSalesInconsistency;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_PROFLEETS_INCONSISTENCY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_PROFLEETS_INCONSISTENCY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_PROFLEETS_INCONSISTENCY_NULLABLE)
	private boolean isProfleetsInconsistency;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO deletedInProtocolRequest;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CAR_MODEL_OPTION_EO.PROTOCOL_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCarModelOptionEO> protocolCarModelOptionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CAR_MODEL_VERSION_EO.PROTOCOL_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCarModelVersionEO> protocolCarModelVersionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CAR_MODEL_HISTORY_EO.PROTOCOL_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_CAR_MODEL_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolCarModelHistoryEO> protocolCarModelHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_CAR_MODEL_EO.PROTOCOL_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolCarModelEO> externalProtocolCarModelCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolCarModelEO}
	 */
	public BCcProtocolCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCarModelId();
	}

	/**
	 * @return protocol car model ID
	 */
	public BCcDataId getProtocolCarModelId() {
		return protocolCarModelId;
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
	 * @return profitability study car model
	 */
	public BCcProfitabilityStudyCarModelEO getProfitabilityStudyCarModel() {
		return profitabilityStudyCarModel;
	}

	/**
	 * @param aProfitabilityStudyCarModel profitability study car model
	 */
	public void setProfitabilityStudyCarModel(BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModel) {
		profitabilityStudyCarModel = aProfitabilityStudyCarModel;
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
	 * @return the protocolBaseConditionReferenceDate
	 */
	public Date getProtocolBaseConditionReferenceDate() {
		return protocolBaseConditionReferenceDate;
	}

	/**
	 * @param aProtocolBaseConditionReferenceDate the protocolBaseConditionReferenceDate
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
	 * @return the fleetSalesInconsistency
	 */
	public boolean isFleetSalesInconsistency() {
		return isFleetSalesInconsistency;
	}

	/**
	 * @param aFleetSalesInconsistency the fleetSalesInconsistency
	 */
	public void setFleetSalesInconsistency(boolean aFleetSalesInconsistency) {
		isFleetSalesInconsistency = aFleetSalesInconsistency;
	}

	/**
	 * @return the profleetsInconsistency
	 */
	public boolean isProfleetsInconsistency() {
		return isProfleetsInconsistency;
	}

	/**
	 * @param aProfleetsInconsistency the profleetsInconsistency
	 */
	public void setProfleetsInconsistency(boolean aProfleetsInconsistency) {
		isProfleetsInconsistency = aProfleetsInconsistency;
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
	 * @return the deletedInProtocolRequest
	 */
	public BCcProtocolRequestEO getDeletedInProtocolRequest() {
		return deletedInProtocolRequest;
	}

	/**
	 * @param aDeletedInProtocolRequest the deletedInProtocolRequest
	 */
	public void setDeletedInProtocolRequest(BCcProtocolRequestEO aDeletedInProtocolRequest) {
		deletedInProtocolRequest = aDeletedInProtocolRequest;
	}

	/**
	 * @return protocol car model option collection
	 */
	public Collection<BCcProtocolCarModelOptionEO> getProtocolCarModelOptionCollection() {
		return protocolCarModelOptionCollection;
	}

	/**
	 * @return protocol car model version collection
	 */
	public Collection<BCcProtocolCarModelVersionEO> getProtocolCarModelVersionCollection() {
		return protocolCarModelVersionCollection;
	}

	/**
	 * @return protocol car model history collection
	 */
	public Collection<BCcProtocolCarModelHistoryEO> getProtocolCarModelHistoryCollection() {
		return protocolCarModelHistoryCollection;
	}

	/**
	 * @return the externalProtocolCarModelCollection
	 */
	public Collection<BCcExternalProtocolCarModelEO> getExternalProtocolCarModelCollection() {
		return externalProtocolCarModelCollection;
	}
}
