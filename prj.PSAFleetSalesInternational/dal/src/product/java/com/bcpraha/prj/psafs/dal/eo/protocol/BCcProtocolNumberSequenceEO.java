package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolNumberSequenceEO}
 * </p>
 * <p>
 * Description: Protocol number sequence EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 22.9.2020 22:14:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolNumberSequenceEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.PROTOCOL_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.PROTOCOL_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.PROTOCOL_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId protocolNumberSequenceId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_NUMBER_NULLABLE)
	private Integer nextProtocolNumber;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_CAR_MODEL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_CAR_MODEL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_CAR_MODEL_NUMBER_NULLABLE)
	private Integer nextProtocolCarModelNumber;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_REQUEST_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_REQUEST_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_REQUEST_NUMBER_NULLABLE)
	private Integer nextProtocolRequestNumber;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_REQUEST_CAR_MODEL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_REQUEST_CAR_MODEL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_REQUEST_CAR_MODEL_NUMBER_NULLABLE)
	private Integer nextProtocolRequestCarModelNumber;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_TYPE_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_TYPE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_TYPE_NUMBER_NULLABLE)
	private Integer nextProtocolTypeNumber;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_BASE_CONDITION_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_BASE_CONDITION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_PROTOCOL_BASE_CONDITION_NUMBER_NULLABLE)
	private Integer nextProtocolBaseConditionNumber;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_SCORING_GROUP_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_SCORING_GROUP_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY.NEXT_SCORING_GROUP_NUMBER_NULLABLE)
	private Integer nextScoringGroupNumber;

	/**
	 * Constructs {@link BCcProtocolNumberSequenceEO}
	 */
	public BCcProtocolNumberSequenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolNumberSequenceId();
	}

	/**
	 * @return the protocolNumberSequenceId
	 */
	public BCcDataId getProtocolNumberSequenceId() {
		return protocolNumberSequenceId;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the nextProtocolNumber
	 */
	public Integer getNextProtocolNumber() {
		return nextProtocolNumber;
	}

	/**
	 * @param aNextProtocolNumber the nextProtocolNumber to set
	 */
	public void setNextProtocolNumber(Integer aNextProtocolNumber) {
		nextProtocolNumber = aNextProtocolNumber;
	}

	/**
	 * @return the nextProtocolCarModelNumber
	 */
	public Integer getNextProtocolCarModelNumber() {
		return nextProtocolCarModelNumber;
	}

	/**
	 * @param aNextProtocolCarModelNumber the nextProtocolCarModelNumber
	 */
	public void setNextProtocolCarModelNumber(Integer aNextProtocolCarModelNumber) {
		nextProtocolCarModelNumber = aNextProtocolCarModelNumber;
	}

	/**
	 * @return the nextProtocolRequestNumber
	 */
	public Integer getNextProtocolRequestNumber() {
		return nextProtocolRequestNumber;
	}

	/**
	 * @param aNextProtocolRequestNumber the nextProtocolRequestNumber
	 */
	public void setNextProtocolRequestNumber(Integer aNextProtocolRequestNumber) {
		nextProtocolRequestNumber = aNextProtocolRequestNumber;
	}

	/**
	 * @return the nextProtocolRequestCarModelNumber
	 */
	public Integer getNextProtocolRequestCarModelNumber() {
		return nextProtocolRequestCarModelNumber;
	}

	/**
	 * @param aNextProtocolRequestCarModelNumber the nextProtocolRequestCarModelNumber
	 */
	public void setNextProtocolRequestCarModelNumber(Integer aNextProtocolRequestCarModelNumber) {
		nextProtocolRequestCarModelNumber = aNextProtocolRequestCarModelNumber;
	}

	/**
	 * @return the nextProtocolTypeNumber
	 */
	public Integer getNextProtocolTypeNumber() {
		return nextProtocolTypeNumber;
	}

	/**
	 * @param aNextProtocolTypeNumber the nextProtocolTypeNumber
	 */
	public void setNextProtocolTypeNumber(Integer aNextProtocolTypeNumber) {
		nextProtocolTypeNumber = aNextProtocolTypeNumber;
	}

	/**
	 * @return the nextProtocolBaseConditionNumber
	 */
	public Integer getNextProtocolBaseConditionNumber() {
		return nextProtocolBaseConditionNumber;
	}

	/**
	 * @param aNextProtocolBaseConditionNumber the nextProtocolBaseConditionNumber
	 */
	public void setNextProtocolBaseConditionNumber(Integer aNextProtocolBaseConditionNumber) {
		nextProtocolBaseConditionNumber = aNextProtocolBaseConditionNumber;
	}

	/**
	 * @return the nextScoringGroupNumber
	 */
	public Integer getNextScoringGroupNumber() {
		return nextScoringGroupNumber;
	}

	/**
	 * @param aNextScoringGroupNumber the nextScoringGroupNumber
	 */
	public void setNextScoringGroupNumber(Integer aNextScoringGroupNumber) {
		nextScoringGroupNumber = aNextScoringGroupNumber;
	}
}
