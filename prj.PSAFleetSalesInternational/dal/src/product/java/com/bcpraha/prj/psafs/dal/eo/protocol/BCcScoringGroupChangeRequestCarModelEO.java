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
import javax.validation.constraints.Digits;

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
 * Title: {@link BCcScoringGroupChangeRequestCarModelEO}
 * </p>
 * <p>
 * Description: Scoring group change request car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.11.2023 9:29
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringGroupChangeRequestCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId scoringGroupChangeRequestCarModelId;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_NULLABLE)
	private BCcScoringGroupChangeRequestEO scoringGroupChangeRequest;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE)
	private BCcScoringGroupProtocolTypeEO scoringGroupProtocolType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	/**
	 * {@link BCcScoringGroupChangeRequestCarModelEO}
	 */
	public BCcScoringGroupChangeRequestCarModelEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringGroupChangeRequestCarModelId();
	}

	/**
	 * Gets scoring group change request car model id.
	 *
	 * @return the scoring group change request car model id
	 */
	public BCcDataId getScoringGroupChangeRequestCarModelId() {
		return scoringGroupChangeRequestCarModelId;
	}

	/**
	 * Gets scoring group change request.
	 *
	 * @return the scoring group change request
	 */
	public BCcScoringGroupChangeRequestEO getScoringGroupChangeRequest() {
		return scoringGroupChangeRequest;
	}

	/**
	 * Sets scoring group change request.
	 *
	 * @param aScoringGroupChangeRequest the scoring group change request
	 */
	public void setScoringGroupChangeRequest(BCcScoringGroupChangeRequestEO aScoringGroupChangeRequest) {
		scoringGroupChangeRequest = aScoringGroupChangeRequest;
	}

	/**
	 * Gets scoring group protocol type.
	 *
	 * @return the scoring group protocol type
	 */
	public BCcScoringGroupProtocolTypeEO getScoringGroupProtocolType() {
		return scoringGroupProtocolType;
	}

	/**
	 * Sets scoring group protocol type.
	 *
	 * @param aScoringGroupProtocolType the scoring group protocol type
	 */
	public void setScoringGroupProtocolType(BCcScoringGroupProtocolTypeEO aScoringGroupProtocolType) {
		scoringGroupProtocolType = aScoringGroupProtocolType;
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
	 * Gets discount.
	 *
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * Sets discount.
	 *
	 * @param aDiscount the discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}
}
