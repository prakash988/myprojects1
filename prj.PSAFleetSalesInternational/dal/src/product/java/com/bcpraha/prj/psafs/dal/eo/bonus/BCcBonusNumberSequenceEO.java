package com.bcpraha.prj.psafs.dal.eo.bonus;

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
 * Title: {@link BCcBonusNumberSequenceEO}
 * </p>
 * <p>
 * Description: bonus number sequence
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/27/2021 12:37 AM
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusNumberSequenceEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.BONUS_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.BONUS_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.BONUS_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId bonusNumberSequenceId;

	@Nullable(BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_NUMBER_NULLABLE)
	private Integer nextBonusNumber;

	@Nullable(BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_CUSTOMER_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_CUSTOMER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_CUSTOMER_NUMBER_NULLABLE)
	private Integer nextBonusCustomerNumber;

	@Nullable(BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_CAR_MODEL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_CAR_MODEL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_NUMBER_SEQUENCE_ENTITY.NEXT_BONUS_CAR_MODEL_NUMBER_NULLABLE)
	private Integer nextBonusCarModelNumber;

	/**
	 * Constructs {@link BCcBonusNumberSequenceEO}
	 */
	public BCcBonusNumberSequenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusNumberSequenceId();
	}

	/**
	 * @return bonus number sequence id
	 */
	public BCcDataId getBonusNumberSequenceId() {
		return bonusNumberSequenceId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return next bonus number
	 */
	public Integer getNextBonusNumber() {
		return nextBonusNumber;
	}

	/**
	 * @param aNextBonusNumber next bonus number
	 */
	public void setNextBonusNumber(Integer aNextBonusNumber) {
		nextBonusNumber = aNextBonusNumber;
	}

	/**
	 * @return next bonus customer number
	 */
	public Integer getNextBonusCustomerNumber() {
		return nextBonusCustomerNumber;
	}

	/**
	 * @param aNextBonusCustomerNumber next bonus customer number
	 */
	public void setNextBonusCustomerNumber(Integer aNextBonusCustomerNumber) {
		nextBonusCustomerNumber = aNextBonusCustomerNumber;
	}

	/**
	 * @return next bonus car model number
	 */
	public Integer getNextBonusCarModelNumber() {
		return nextBonusCarModelNumber;
	}

	/**
	 * @param aNextBonusCarModelNumber next bonus car model number
	 */
	public void setNextBonusCarModelNumber(Integer aNextBonusCarModelNumber) {
		nextBonusCarModelNumber = aNextBonusCarModelNumber;
	}
}
