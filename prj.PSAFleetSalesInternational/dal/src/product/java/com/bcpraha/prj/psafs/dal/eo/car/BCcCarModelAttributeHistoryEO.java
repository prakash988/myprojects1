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
 * Title: {@link BCcCarModelAttributeHistoryEO}
 * </p>
 * <p>
 * Description: car model attribute history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/21/2021 9:01 AM
 */
@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelAttributeHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.CAR_MODEL_ATTRIBUTE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.CAR_MODEL_ATTRIBUTE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.CAR_MODEL_ATTRIBUTE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId carModelAttributeHistoryId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_NULLABLE)
	private BCcCarModelHistoryEO carModelHistory;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.ATTRIBUTE_TYPE_NULLABLE)
	@Type(type = BCcCarModelAttributeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.ATTRIBUTE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.ATTRIBUTE_TYPE_NULLABLE)
	private BCnCarModelAttributeType attributeType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.INCLUDED_NULLABLE)
	private boolean included;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.VALUE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.VALUE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.VALUE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.VALUE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY.VALUE_LENGTH)
	private String value;

	/**
	 * Constructs {@link BCcCarModelAttributeHistoryEO}
	 */
	public BCcCarModelAttributeHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelAttributeHistoryId();
	}

	/**
	 * @return car model attribute history identifier
	 */
	public BCcDataId getCarModelAttributeHistoryId() {
		return carModelAttributeHistoryId;
	}

	/**
	 * @return car model history
	 */
	public BCcCarModelHistoryEO getCarModelHistory() {
		return carModelHistory;
	}

	/**
	 * @param aCarModelHistory car model history
	 */
	public void setCarModelHistory(BCcCarModelHistoryEO aCarModelHistory) {
		carModelHistory = aCarModelHistory;
	}

	/**
	 * @return attribute type
	 */
	public BCnCarModelAttributeType getAttributeType() {
		return attributeType;
	}

	/**
	 * @param aAttributeType attribute type
	 */
	public void setAttributeType(BCnCarModelAttributeType aAttributeType) {
		attributeType = aAttributeType;
	}

	/**
	 * @return is included
	 */
	public boolean isIncluded() {
		return included;
	}

	/**
	 * @param aIncluded included
	 */
	public void setIncluded(boolean aIncluded) {
		included = aIncluded;
	}

	/**
	 * @return value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * @param aValue value
	 */
	public void setValue(String aValue) {
		value = aValue;
	}
}
