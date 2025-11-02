package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationNumberSequenceEO}
 * </p>
 * <p>
 * Description: Car bonus application number sequence EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev: 231 $
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationNumberSequenceEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationNumberSequenceId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_BONUS_APPLICATION_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_BONUS_APPLICATION_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_BONUS_APPLICATION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_BONUS_APPLICATION_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_BONUS_APPLICATION_NUMBER_LENGTH)
	private String nextCarBonusApplicationNumber;

	/**
	 * Constructs {@link BCcCarBonusApplicationNumberSequenceEO}
	 */
	public BCcCarBonusApplicationNumberSequenceEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationNumberSequenceId();
	}

	/**
	 * @return the carBonusApplicationNumberSequenceId
	 */
	public BCcDataId getCarBonusApplicationNumberSequenceId() {
		return carBonusApplicationNumberSequenceId;
	}
	
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}
	
	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the nextCarBonusApplicationNumber
	 */
	public String getNextCarBonusApplicationNumber() {
		return nextCarBonusApplicationNumber;
	}

	/**
	 * @param aNextCarBonusApplicationNumber the nextCarBonusApplicationNumber to set
	 */
	public void setNextCarBonusApplicationNumber(String aNextCarBonusApplicationNumber) {
		nextCarBonusApplicationNumber = aNextCarBonusApplicationNumber;
	}

}
