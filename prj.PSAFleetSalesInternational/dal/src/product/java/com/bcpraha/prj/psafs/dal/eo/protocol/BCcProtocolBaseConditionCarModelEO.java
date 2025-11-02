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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelEO}
 * </p>
 * <p>
 * Description: Protocol base condition car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionCarModelEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionCarModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_NULLABLE)
	private boolean isDefaultCarModelVersionDefined;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcCarModelVersionEO defaultCarModelVersion;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DISCOUNT_NULLABLE)
	private BigDecimal defaultDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_NULLABLE)
	private BigDecimal defaultDealerRestMargin;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_NULLABLE)
	private BigDecimal defaultDealerRestMarginAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcProtocolBaseConditionCarModelEO}
	 */
	public BCcProtocolBaseConditionCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionCarModelId();
	}

	/**
	 * @return the protocolBaseConditionCarModelId
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	/**
	 * @return the protocolBaseCondition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * @param aProtocolBaseCondition the protocolBaseCondition to set
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel to set
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the defaultCarModelVersionDefined
	 */
	public boolean isDefaultCarModelVersionDefined() {
		return isDefaultCarModelVersionDefined;
	}

	/**
	 * @param aDefaultCarModelVersionDefined the defaultCarModelVersionDefined
	 */
	public void setDefaultCarModelVersionDefined(boolean aDefaultCarModelVersionDefined) {
		isDefaultCarModelVersionDefined = aDefaultCarModelVersionDefined;
	}

	/**
	 * @return the defaultCarModelVersion
	 */
	public BCcCarModelVersionEO getDefaultCarModelVersion() {
		return defaultCarModelVersion;
	}

	/**
	 * @param aDefaultCarModelVersion the defaultCarModelVersion
	 */
	public void setDefaultCarModelVersion(BCcCarModelVersionEO aDefaultCarModelVersion) {
		defaultCarModelVersion = aDefaultCarModelVersion;
	}

	/**
	 * @return the defaultDiscount
	 */
	public BigDecimal getDefaultDiscount() {
		return defaultDiscount;
	}

	/**
	 * @param aDefaultDiscount the defaultDiscount
	 */
	public void setDefaultDiscount(BigDecimal aDefaultDiscount) {
		defaultDiscount = aDefaultDiscount;
	}

	/**
	 * @return the defaultDealerRestMargin
	 */
	public BigDecimal getDefaultDealerRestMargin() {
		return defaultDealerRestMargin;
	}

	/**
	 * @param aDefaultDealerRestMargin the defaultDealerRestMargin
	 */
	public void setDefaultDealerRestMargin(BigDecimal aDefaultDealerRestMargin) {
		defaultDealerRestMargin = aDefaultDealerRestMargin;
	}

	/**
	 * @return the defaultDealerRestMarginAmount
	 */
	public BigDecimal getDefaultDealerRestMarginAmount() {
		return defaultDealerRestMarginAmount;
	}

	/**
	 * @param aDefaultDealerRestMarginAmount the defaultDealerRestMarginAmount
	 */
	public void setDefaultDealerRestMarginAmount(BigDecimal aDefaultDealerRestMarginAmount) {
		defaultDealerRestMarginAmount = aDefaultDealerRestMarginAmount;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
