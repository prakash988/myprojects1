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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelNumberSequenceEO}
 * </p>
 * <p>
 * Description: Car model number sequence EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 17.5.2018 22:10:58
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelNumberSequenceEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.CAR_MODEL_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.CAR_MODEL_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.CAR_MODEL_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId carModelNumberSequenceId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.CAR_MODEL_TYPE_NULLABLE)
	@Type(type = BCcCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.CAR_MODEL_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.CAR_MODEL_TYPE_NULLABLE)
	private BCnCarModelType carModelType;

	@Nullable(BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_MODEL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_MODEL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_MODEL_NUMBER_NULLABLE)
	private Integer nextCarModelNumber;

	@Nullable(BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_MODEL_SET_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_MODEL_SET_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY.NEXT_CAR_MODEL_SET_NUMBER_NULLABLE)
	private Integer nextCarModelSetNumber;

	/**
	 * Constructs {@link BCcCarModelNumberSequenceEO}
	 */
	public BCcCarModelNumberSequenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelNumberSequenceId();
	}

	/**
	 * @return the carModelNumberSequenceId
	 */
	public BCcDataId getCarModelNumberSequenceId() {
		return carModelNumberSequenceId;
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
	 * @return the car model type
	 */
	public BCnCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * @param aCarModelType the car model type
	 */
	public void setCarModelType(BCnCarModelType aCarModelType) {
		carModelType = aCarModelType;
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
	 * @return the nextCarModelNumber
	 */
	public Integer getNextCarModelNumber() {
		return nextCarModelNumber;
	}

	/**
	 * @param aNextCarModelNumber the nextCarModelNumber to set
	 */
	public void setNextCarModelNumber(Integer aNextCarModelNumber) {
		nextCarModelNumber = aNextCarModelNumber;
	}

	/**
	 * @return the next car model set number
	 */
	public Integer getNextCarModelSetNumber() {
		return nextCarModelSetNumber;
	}

	/**
	 * @param aNextCarModelSetNumber the next car model set number
	 */
	public void setNextCarModelSetNumber(Integer aNextCarModelSetNumber) {
		nextCarModelSetNumber = aNextCarModelSetNumber;
	}

}
