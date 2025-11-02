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
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationCarModelEO}
 * </p>
 * <p>
 * Description: Protocol solicitation car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.03.2023 16:28
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationCarModelId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO protocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.IS_OTHER_CAR_MODELS_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.IS_OTHER_CAR_MODELS_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.IS_OTHER_CAR_MODELS_NULLABLE)
	private boolean isOtherCarModels;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_CAR_COUNT_NULLABLE)
	private Integer currentCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CURRENT_DISCOUNT_NULLABLE)
	private BigDecimal currentDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_CAR_COUNT_NULLABLE)
	private Integer requestedCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.REQUESTED_DISCOUNT_NULLABLE)
	private BigDecimal requestedDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CAR_MODEL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	private String carModelComment;

	/**
	 * {@link BCcProtocolSolicitationCarModelEO}
	 */
	public BCcProtocolSolicitationCarModelEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolSolicitationCarModelId();
	}

	/**
	 * Gets protocol solicitation car model id.
	 *
	 * @return the protocol solicitation car model id
	 */
	public BCcDataId getProtocolSolicitationCarModelId() {
		return protocolSolicitationCarModelId;
	}

	/**
	 * Gets protocol solicitation.
	 *
	 * @return the protocol solicitation
	 */
	public BCcProtocolSolicitationEO getProtocolSolicitation() {
		return protocolSolicitation;
	}

	/**
	 * Sets protocol solicitation.
	 *
	 * @param aProtocolSolicitation the protocol solicitation
	 */
	public void setProtocolSolicitation(BCcProtocolSolicitationEO aProtocolSolicitation) {
		protocolSolicitation = aProtocolSolicitation;
	}

	/**
	 * Gets protocol car model.
	 *
	 * @return the protocol car model
	 */
	public BCcProtocolCarModelEO getProtocolCarModel() {
		return protocolCarModel;
	}

	/**
	 * Sets protocol car model.
	 *
	 * @param aProtocolCarModel the protocol car model
	 */
	public void setProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModel) {
		protocolCarModel = aProtocolCarModel;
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
	 * @return the otherCarModels
	 */
	public boolean isOtherCarModels() {
		return isOtherCarModels;
	}

	/**
	 * @param aOtherCarModels the otherCarModels
	 */
	public void setOtherCarModels(boolean aOtherCarModels) {
		isOtherCarModels = aOtherCarModels;
	}

	/**
	 * Gets current car count.
	 *
	 * @return the current car count
	 */
	public Integer getCurrentCarCount() {
		return currentCarCount;
	}

	/**
	 * Sets current car count.
	 *
	 * @param aCurrentCarCount the current car count
	 */
	public void setCurrentCarCount(Integer aCurrentCarCount) {
		currentCarCount = aCurrentCarCount;
	}

	/**
	 * Gets current discount.
	 *
	 * @return the current discount
	 */
	public BigDecimal getCurrentDiscount() {
		return currentDiscount;
	}

	/**
	 * Sets current discount.
	 *
	 * @param aCurrentDiscount the current discount
	 */
	public void setCurrentDiscount(BigDecimal aCurrentDiscount) {
		currentDiscount = aCurrentDiscount;
	}

	/**
	 * Gets requested car count.
	 *
	 * @return the requested car count
	 */
	public Integer getRequestedCarCount() {
		return requestedCarCount;
	}

	/**
	 * Sets requested car count.
	 *
	 * @param aRequestedCarCount the requested car count
	 */
	public void setRequestedCarCount(Integer aRequestedCarCount) {
		requestedCarCount = aRequestedCarCount;
	}

	/**
	 * Gets requested discount.
	 *
	 * @return the requested discount
	 */
	public BigDecimal getRequestedDiscount() {
		return requestedDiscount;
	}

	/**
	 * Sets requested discount.
	 *
	 * @param aRequestedDiscount the requested discount
	 */
	public void setRequestedDiscount(BigDecimal aRequestedDiscount) {
		requestedDiscount = aRequestedDiscount;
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
}
