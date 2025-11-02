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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelAttributeEO}
 * </p>
 * <p>
 * Description: Car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelAttributeEO extends BCcCommonPersistentEO implements BCiCarModelDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_ATTRIBUTE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_ATTRIBUTE_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_ATTRIBUTE_ID_NULLABLE, unique = true)
	private BCcDataId carModelAttributeId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	private BCcCarModelTransactionEO carModelTransaction;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.ATTRIBUTE_TYPE_NULLABLE)
	@Type(type = BCcCarModelAttributeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.ATTRIBUTE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.ATTRIBUTE_TYPE_NULLABLE)
	private BCnCarModelAttributeType attributeType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.INCLUDED_NULLABLE)
	private boolean included;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.VALUE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.VALUE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.VALUE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.VALUE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_ENTITY.VALUE_LENGTH)
	private String value;

	/**
	 * Constructs {@link BCcCarModelAttributeEO}
	 */
	public BCcCarModelAttributeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelAttributeId();
	}

	/**
	 * @return the carModelAttributeId
	 */
	public BCcDataId getCarModelAttributeId() {
		return carModelAttributeId;
	}

	/**
	 * @return the car model
	 */
	@Override
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the car model to set
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the carModelTransaction
	 */
	@Override
	public BCcCarModelTransactionEO getCarModelTransaction() {
		return carModelTransaction;
	}

	/**
	 * @param aCarModelTransaction the carModelTransaction
	 */
	public void setCarModelTransaction(BCcCarModelTransactionEO aCarModelTransaction) {
		carModelTransaction = aCarModelTransaction;
	}

	/**
	 * @return the attribute type
	 */
	public BCnCarModelAttributeType getAttributeType() {
		return attributeType;
	}

	/**
	 * @param aAttributeType the attribute type
	 */
	public void setAttributeType(BCnCarModelAttributeType aAttributeType) {
		attributeType = aAttributeType;
	}

	/**
	 * @return the included flag
	 */
	public boolean isIncluded() {
		return included;
	}

	/**
	 * @param aIncluded the included flag
	 */
	public void setIncluded(boolean aIncluded) {
		included = aIncluded;
	}

	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * @param aValue the value to set
	 */
	public void setValue(String aValue) {
		value = aValue;
	}

}
