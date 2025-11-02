package com.bcpraha.prj.psafs.dal.eo.car.extsys;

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
 * Title: {@link BCcExternalCarLcdvCodeEO}
 * </p>
 * <p>
 * Description: External car lcdv code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.06.2019 14:16
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarLcdvCodeEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.EXTERNAL_CAR_LCDV_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.EXTERNAL_CAR_LCDV_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.EXTERNAL_CAR_LCDV_CODE_ID_NULLABLE, unique = true)
	private BCcDataId externalCarLcdvCodeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.CAR_MODEL_VERSION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.CAR_MODEL_VERSION_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.CAR_MODEL_VERSION_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.CAR_MODEL_VERSION_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.CAR_MODEL_VERSION_NAME_LENGTH)
	private String carModelVersionName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.LCDV_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.LCDV_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.LCDV_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.LCDV_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY.LCDV_CODE_LENGTH)
	private String lcdvCode;

	@Override
	protected Object getBusinessKey() {
		return getExternalCarLcdvCodeId();
	}

	/**
	 * Gets externalCarLcdvCodeId
	 *
	 * @return value of externalCarLcdvCodeId
	 */
	public BCcDataId getExternalCarLcdvCodeId() {
		return externalCarLcdvCodeId;
	}

	/**
	 * Gets mandant
	 *
	 * @return value of mandant
	 */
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
	 * Sets mandant
	 *
	 * @param aMandant mandant
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the carModelVersionName
	 */
	public String getCarModelVersionName() {
		return carModelVersionName;
	}

	/**
	 * @param aCarModelVersionName the carModelVersionName
	 */
	public void setCarModelVersionName(String aCarModelVersionName) {
		carModelVersionName = aCarModelVersionName;
	}

	/**
	 * Gets lcdvCode
	 *
	 * @return value of lcdvCode
	 */
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * Sets lcdvCode
	 *
	 * @param aLcdvCode lcdvCode
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

}
