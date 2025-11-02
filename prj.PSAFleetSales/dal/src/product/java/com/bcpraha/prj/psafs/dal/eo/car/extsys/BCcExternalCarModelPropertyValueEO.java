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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarModelPropertyValueEO}
 * </p>
 * <p>
 * Description: External car model property value EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.07.2018 14:12
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarModelPropertyValueEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ID_NULLABLE, unique = true)
	private BCcDataId externalCarModelPropertyValueId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcExternalCarModelVersionEO externalCarModelVersion;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_PROPERTY_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_PROPERTY_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.EXTERNAL_CAR_PROPERTY_TYPE_ID_NULLABLE)
	private BCcExternalCarPropertyTypeEO externalCarPropertyType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.PROPERTY_VALUE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.PROPERTY_VALUE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.PROPERTY_VALUE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.PROPERTY_VALUE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY.PROPERTY_VALUE_LENGTH)
	private String propertyValue;

	/**
	 * @return the business key
	 */
	@Override
	protected Object getBusinessKey() {
		return getExternalCarModelPropertyValueId();
	}

	/**
	 * Gets externalCarModelPropertyValueId
	 *
	 * @return value of externalCarModelPropertyValueId
	 */
	public BCcDataId getExternalCarModelPropertyValueId() {
		return externalCarModelPropertyValueId;
	}

	/**
	 * Gets externalCarModelVersion
	 *
	 * @return value of externalCarModelVersion
	 */
	public BCcExternalCarModelVersionEO getExternalCarModelVersion() {
		return externalCarModelVersion;
	}

	/**
	 * Sets externalCarModelVersion
	 *
	 * @param aExternalCarModelVersion externalCarModelVersion
	 */
	public void setExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersion) {
		externalCarModelVersion = aExternalCarModelVersion;
	}

	/**
	 * Gets externalCarPropertyType
	 *
	 * @return value of externalCarPropertyType
	 */
	public BCcExternalCarPropertyTypeEO getExternalCarPropertyType() {
		return externalCarPropertyType;
	}

	/**
	 * Sets externalCarPropertyType
	 *
	 * @param aExternalCarPropertyType externalCarPropertyType
	 */
	public void setExternalCarPropertyType(BCcExternalCarPropertyTypeEO aExternalCarPropertyType) {
		externalCarPropertyType = aExternalCarPropertyType;
	}

	/**
	 * Gets propertyValue
	 *
	 * @return value of propertyValue
	 */
	public String getPropertyValue() {
		return propertyValue;
	}

	/**
	 * Sets propertyValue
	 *
	 * @param aPropertyValue propertyValue
	 */
	public void setPropertyValue(String aPropertyValue) {
		propertyValue = aPropertyValue;
	}
}
