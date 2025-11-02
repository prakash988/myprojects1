package com.bcpraha.prj.psafs.dal.eo.car.extsys;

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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarEngineEO}
 * </p>
 * <p>
 * Description: External car engine EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.07.2018 10:54
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarEngineEO extends BCcCommonPersistentEO implements BCiExternalCarModelAttributeEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.EXTERNAL_CAR_ENGINE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.EXTERNAL_CAR_ENGINE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.EXTERNAL_CAR_ENGINE_ID_NULLABLE, unique = true)
	private BCcDataId externalCarEngineId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.EXTERNAL_CAR_LINE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	private BCcExternalCarLineEO externalCarLine;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_CODE_LENGTH)
	private String carEngineCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_NAME_LENGTH)
	private String carEngineName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	/**
	 * Constructs {@link BCcExternalCarEngineEO}
	 */
	public BCcExternalCarEngineEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarEngineId();
	}

	/**
	 * Gets externalCarEngineId
	 *
	 * @return value of externalCarEngineId
	 */
	public BCcDataId getExternalCarEngineId() {
		return externalCarEngineId;
	}

	/**
	 * Gets externalCarLine
	 *
	 * @return value of externalCarLine
	 */
	public BCcExternalCarLineEO getExternalCarLine() {
		return externalCarLine;
	}

	/**
	 * Sets externalCarLine
	 *
	 * @param aExternalCarLine externalCarLine
	 */
	public void setExternalCarLine(BCcExternalCarLineEO aExternalCarLine) {
		externalCarLine = aExternalCarLine;
	}

	/**
	 * Gets carEngineCode
	 *
	 * @return value of carEngineCode
	 */
	public String getCarEngineCode() {
		return carEngineCode;
	}

	/**
	 * Sets carEngineCode
	 *
	 * @param aCarEngineCode carEngineCode
	 */
	public void setCarEngineCode(String aCarEngineCode) {
		carEngineCode = aCarEngineCode;
	}

	/**
	 * Gets carEngineName
	 *
	 * @return value of carEngineName
	 */
	public String getCarEngineName() {
		return carEngineName;
	}

	/**
	 * Sets carEngineName
	 *
	 * @param aCarEngineName carEngineName
	 */
	public void setCarEngineName(String aCarEngineName) {
		carEngineName = aCarEngineName;
	}

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state
	 *
	 * @param aState state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sortOrder
	 *
	 * @param aSortOrder sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Gets importDate
	 *
	 * @return value of importDate
	 */
	public Date getImportDate() {
		return importDate;
	}

	/**
	 * Sets import date
	 *
	 * @param aImportDate importDate
	 */
	public void setImportDate(Date aImportDate) {
		importDate = aImportDate;
	}

	@Override
	public String getAttributeCode() {
		return getCarEngineCode();
	}

	@Override
	public String getAttributeName() {
		return getCarEngineName();
	}
}
