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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestCarModelStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTransformTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelEO}
 * </p>
 * <p>
 * Description: protocol request EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 11:01 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestCarModelId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_CODE_LENGTH)
	private String protocolRequestCarModelCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	private BCcProfitabilityStudyCarModelEO profitabilityStudyCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_CAR_COUNT_NULLABLE)
	private Integer currentCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_NULLABLE)
	private BigDecimal currentDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_TYPE_NULLABLE)
	private BCnDiscountType currentDiscountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_NULLABLE)
	private BigDecimal currentDealerRestMargin;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.CURRENT_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal currentDealerRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.TRANSFORM_TYPE_NULLABLE)
	@Type(type = BCcProtocolRequestTransformTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.TRANSFORM_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.TRANSFORM_TYPE_NULLABLE)
	private BCnProtocolRequestTransformType transformType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_CHANGED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_CHANGED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_CHANGED_NULLABLE)
	private boolean isCarModelOptionDataChanged;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_VERSION_DATA_CHANGED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_VERSION_DATA_CHANGED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_CAR_MODEL_VERSION_DATA_CHANGED_NULLABLE)
	private boolean isCarModelVersionDataChanged;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_CAR_COUNT_NULLABLE)
	private Integer originalRequestedCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_NULLABLE)
	private BigDecimal originalRequestedDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.ORIGINAL_REQUESTED_DISCOUNT_TYPE_NULLABLE)
	private BCnDiscountType originalRequestedDiscountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_NULLABLE)
	private Integer requestedCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_NULLABLE)
	private BigDecimal requestedDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_TYPE_NULLABLE)
	private BCnDiscountType requestedDiscountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_NULLABLE)
	private BigDecimal requestedDealerRestMargin;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.REQUESTED_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal requestedDealerRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_FLEET_SALES_INCONSISTENCY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_FLEET_SALES_INCONSISTENCY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_FLEET_SALES_INCONSISTENCY_NULLABLE)
	private boolean isFleetSalesInconsistency;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_PROFLEETS_INCONSISTENCY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_PROFLEETS_INCONSISTENCY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.IS_PROFLEETS_INCONSISTENCY_NULLABLE)
	private boolean isProfleetsInconsistency;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.STATE_NULLABLE)
	@Type(type = BCcProtocolRequestCarModelStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.STATE_NULLABLE)
	private BCnProtocolRequestCarModelState state;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_CAR_MODEL_OPTION_EO.PROTOCOL_REQUEST_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestCarModelOptionEO> protocolRequestCarModelOptionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_CAR_MODEL_VERSION_EO.PROTOCOL_REQUEST_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestCarModelVersionEO> protocolRequestCarModelVersionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolRequestCarModelEO}
	 */
	public BCcProtocolRequestCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarModelId();
	}

	/**
	 * @return protocol request car model ID
	 */
	public BCcDataId getProtocolRequestCarModelId() {
		return protocolRequestCarModelId;
	}

	/**
	 * @return protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * @param aProtocolRequest protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * @return protocol request car model code
	 */
	public String getProtocolRequestCarModelCode() {
		return protocolRequestCarModelCode;
	}

	/**
	 * @param aProtocolRequestCarModelCode protocol request car model code
	 */
	public void setProtocolRequestCarModelCode(String aProtocolRequestCarModelCode) {
		protocolRequestCarModelCode = aProtocolRequestCarModelCode;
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
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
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
	 * @return current car count
	 */
	public Integer getCurrentCarCount() {
		return currentCarCount;
	}

	/**
	 * @param aCurrentCarCount current car count
	 */
	public void setCurrentCarCount(Integer aCurrentCarCount) {
		currentCarCount = aCurrentCarCount;
	}

	/**
	 * @return current discount
	 */
	public BigDecimal getCurrentDiscount() {
		return currentDiscount;
	}

	/**
	 * @param aCurrentDiscount current discount
	 */
	public void setCurrentDiscount(BigDecimal aCurrentDiscount) {
		currentDiscount = aCurrentDiscount;
	}

	/**
	 * @return the currentDiscountType
	 */
	public BCnDiscountType getCurrentDiscountType() {
		return currentDiscountType;
	}

	/**
	 * @param aCurrentDiscountType the currentDiscountType
	 */
	public void setCurrentDiscountType(BCnDiscountType aCurrentDiscountType) {
		currentDiscountType = aCurrentDiscountType;
	}

	/**
	 * @return current dealer rest margin
	 */
	public BigDecimal getCurrentDealerRestMargin() {
		return currentDealerRestMargin;
	}

	/**
	 * @param aCurrentDealerRestMargin current dealer rest margin
	 */
	public void setCurrentDealerRestMargin(BigDecimal aCurrentDealerRestMargin) {
		currentDealerRestMargin = aCurrentDealerRestMargin;
	}

	/**
	 * @return current dealer rest margin amount
	 */
	public BigDecimal getCurrentDealerRestMarginAmount() {
		return currentDealerRestMarginAmount;
	}

	/**
	 * @param aCurrentDealerRestMarginAmount current dealer rest margin amount
	 */
	public void setCurrentDealerRestMarginAmount(BigDecimal aCurrentDealerRestMarginAmount) {
		currentDealerRestMarginAmount = aCurrentDealerRestMarginAmount;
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
	 * @return the transformType
	 */
	public BCnProtocolRequestTransformType getTransformType() {
		return transformType;
	}

	/**
	 * @param aTransformType the transformType
	 */
	public void setTransformType(BCnProtocolRequestTransformType aTransformType) {
		transformType = aTransformType;
	}

	/**
	 * @return the carModelOptionDataChanged
	 */
	public boolean isCarModelOptionDataChanged() {
		return isCarModelOptionDataChanged;
	}

	/**
	 * @param aCarModelOptionDataChanged the carModelOptionDataChanged
	 */
	public void setCarModelOptionDataChanged(boolean aCarModelOptionDataChanged) {
		isCarModelOptionDataChanged = aCarModelOptionDataChanged;
	}

	/**
	 * @return the carModelVersionDataChanged
	 */
	public boolean isCarModelVersionDataChanged() {
		return isCarModelVersionDataChanged;
	}

	/**
	 * @param aCarModelVersionDataChanged the carModelVersionDataChanged
	 */
	public void setCarModelVersionDataChanged(boolean aCarModelVersionDataChanged) {
		isCarModelVersionDataChanged = aCarModelVersionDataChanged;
	}

	/**
	 * @return the originalRequestedCarCount
	 */
	public Integer getOriginalRequestedCarCount() {
		return originalRequestedCarCount;
	}

	/**
	 * @param aOriginalRequestedCarCount the originalRequestedCarCount
	 */
	public void setOriginalRequestedCarCount(Integer aOriginalRequestedCarCount) {
		originalRequestedCarCount = aOriginalRequestedCarCount;
	}

	/**
	 * @return the originalRequestedDiscount
	 */
	public BigDecimal getOriginalRequestedDiscount() {
		return originalRequestedDiscount;
	}

	/**
	 * @param aOriginalRequestedDiscount the originalRequestedDiscount
	 */
	public void setOriginalRequestedDiscount(BigDecimal aOriginalRequestedDiscount) {
		originalRequestedDiscount = aOriginalRequestedDiscount;
	}

	/**
	 * @return original requested discount type
	 */
	public BCnDiscountType getOriginalRequestedDiscountType() {
		return originalRequestedDiscountType;
	}

	/**
	 * @param aOriginalRequestedDiscountType original requested discount type
	 */
	public void setOriginalRequestedDiscountType(BCnDiscountType aOriginalRequestedDiscountType) {
		originalRequestedDiscountType = aOriginalRequestedDiscountType;
	}

	/**
	 * @return requested car count
	 */
	public Integer getRequestedCarCount() {
		return requestedCarCount;
	}

	/**
	 * @param aRequestedCarCount requested car count
	 */
	public void setRequestedCarCount(Integer aRequestedCarCount) {
		requestedCarCount = aRequestedCarCount;
	}

	/**
	 * @return requested discount
	 */
	public BigDecimal getRequestedDiscount() {
		return requestedDiscount;
	}

	/**
	 * @param aRequestedDiscount requested discount
	 */
	public void setRequestedDiscount(BigDecimal aRequestedDiscount) {
		requestedDiscount = aRequestedDiscount;
	}

	/**
	 * @return the requestedDiscountType
	 */
	public BCnDiscountType getRequestedDiscountType() {
		return requestedDiscountType;
	}

	/**
	 * @param aRequestedDiscountType the requestedDiscountType
	 */
	public void setRequestedDiscountType(BCnDiscountType aRequestedDiscountType) {
		requestedDiscountType = aRequestedDiscountType;
	}

	/**
	 * @return requested dealer rest margin
	 */
	public BigDecimal getRequestedDealerRestMargin() {
		return requestedDealerRestMargin;
	}

	/**
	 * @param aRequestedDealerRestMargin requested dealer rest margin
	 */
	public void setRequestedDealerRestMargin(BigDecimal aRequestedDealerRestMargin) {
		requestedDealerRestMargin = aRequestedDealerRestMargin;
	}

	/**
	 * @return requested dealer rest margin amount
	 */
	public BigDecimal getRequestedDealerRestMarginAmount() {
		return requestedDealerRestMarginAmount;
	}

	/**
	 * @param aRequestedDealerRestMarginAmount requested dealer rest margin amount
	 */
	public void setRequestedDealerRestMarginAmount(BigDecimal aRequestedDealerRestMarginAmount) {
		requestedDealerRestMarginAmount = aRequestedDealerRestMarginAmount;
	}

	/**
	 * @return comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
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
	 * @return the state
	 */
	public BCnProtocolRequestCarModelState getState() {
		return state;
	}

	/**
	 * @param aState the state
	 */
	public void setState(BCnProtocolRequestCarModelState aState) {
		state = aState;
	}

	/**
	 * @return the protocolRequestCarModelOptionCollection
	 */
	public Collection<BCcProtocolRequestCarModelOptionEO> getProtocolRequestCarModelOptionCollection() {
		return protocolRequestCarModelOptionCollection;
	}

	/**
	 * @return the protocolRequestCarModelVersionCollection
	 */
	public Collection<BCcProtocolRequestCarModelVersionEO> getProtocolRequestCarModelVersionCollection() {
		return protocolRequestCarModelVersionCollection;
	}
}
