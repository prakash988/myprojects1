package com.bcpraha.prj.sdbp.dal.eo.car;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnValueChangeType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarValueTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.common.BCcValueChangeTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarValueHistoryEO}
 * </p>
 * <p>
 * Description: The car value history entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 15. 10. 2014 20:12:57
 */
@Entity
@Table(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCarValueHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_VALUE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_VALUE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_VALUE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId carValueHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_ID_NULLABLE)
	private BCcCarEO car;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_VALUE_TYPE_NULLABLE)
	@Type(type = BCcCarValueTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_VALUE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_VALUE_TYPE_NULLABLE, length = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CAR_VALUE_TYPE_LENGTH)
	private BCnCarValueType carValueType;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.STRING_VALUE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.STRING_VALUE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.STRING_VALUE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.STRING_VALUE_NULLABLE, length = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.STRING_VALUE_LENGTH)
	private String stringValue;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.LOGICAL_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.LOGICAL_VALUE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.LOGICAL_VALUE_NULLABLE)
	private Boolean logicalValue;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DATE_VALUE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DATE_VALUE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DATE_VALUE_NULLABLE)
	private Date dateValue;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.INTEGER_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.INTEGER_VALUE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.INTEGER_VALUE_NULLABLE)
	private Integer integerValue;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.VALUE_CHANGE_TYPE_NULLABLE)
	@Type(type = BCcValueChangeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.VALUE_CHANGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.VALUE_CHANGE_TYPE_NULLABLE)
	private BCnValueChangeType valueChangeType;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DCA_CAR_VALUE_HISTORY_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	/**
	 * Constructs {@link BCcCarValueHistoryEO}
	 */
	public BCcCarValueHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCarValueHistoryId();
	}

	/**
	 * @return the carValueHistoryId
	 */
	public BCcDataId getCarValueHistoryId() {
		return carValueHistoryId;
	}

	/**
	 * @return the car
	 */
	public BCcCarEO getCar() {
		return car;
	}

	/**
	 * @param aCar the car to set
	 */
	public void setCar(BCcCarEO aCar) {
		car = aCar;
	}

	/**
	 * @return the carValueType
	 */
	public BCnCarValueType getCarValueType() {
		return carValueType;
	}

	/**
	 * @param aCarValueType the carValueType to set
	 */
	public void setCarValueType(BCnCarValueType aCarValueType) {
		carValueType = aCarValueType;
	}

	/**
	 * @return the stringValue
	 */
	public String getStringValue() {
		return stringValue;
	}

	/**
	 * @param aStringValue the stringValue to set
	 */
	public void setStringValue(String aStringValue) {
		stringValue = aStringValue;
	}

	/**
	 * @return the logicalValue
	 */
	public Boolean getLogicalValue() {
		return logicalValue;
	}

	/**
	 * @param aLogicalValue the logicalValue to set
	 */
	public void setLogicalValue(Boolean aLogicalValue) {
		logicalValue = aLogicalValue;
	}

	/**
	 * @return the dateValue
	 */
	public Date getDateValue() {
		return dateValue;
	}

	/**
	 * @param aDateValue the dateValue to set
	 */
	public void setDateValue(Date aDateValue) {
		dateValue = aDateValue;
	}

	/**
	 * @return the integer value
	 */
	public Integer getIntegerValue() {
		return integerValue;
	}

	/**
	 * @param aIntegerValue the integer value
	 */
	public void setIntegerValue(Integer aIntegerValue) {
		integerValue = aIntegerValue;
	}

	/**
	 * @return the valueChangeType
	 */
	public BCnValueChangeType getValueChangeType() {
		return valueChangeType;
	}

	/**
	 * @param aValueChangeType the valueChangeType to set
	 */
	public void setValueChangeType(BCnValueChangeType aValueChangeType) {
		valueChangeType = aValueChangeType;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy to set
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt to set
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description to set
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

}
