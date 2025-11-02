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
 * Title: {@link BCcExternalCarDesignEO}
 * </p>
 * <p>
 * Description: Extenral car design EO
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
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarDesignEO extends BCcCommonPersistentEO implements BCiExternalCarModelAttributeEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.EXTERNAL_CAR_DESIGN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.EXTERNAL_CAR_DESIGN_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.EXTERNAL_CAR_DESIGN_ID_NULLABLE, unique = true)
	private BCcDataId externalCarDesignId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.EXTERNAL_CAR_LINE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	private BCcExternalCarLineEO externalCarLine;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_CODE_LENGTH)
	private String carDesignCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_NAME_LENGTH)
	private String carDesignName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	/**
	 * Constructs {@link BCcExternalCarDesignEO}
	 */
	public BCcExternalCarDesignEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarDesignId();
	}

	/**
	 * Gets externalCarDesignId
	 *
	 * @return value of externalCarDesignId
	 */
	public BCcDataId getExternalCarDesignId() {
		return externalCarDesignId;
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
	 * Gets carDesignCode
	 *
	 * @return value of carDesignCode
	 */
	public String getCarDesignCode() {
		return carDesignCode;
	}

	/**
	 * Sets carDesignCode
	 *
	 * @param aCarDesignCode carDesignCode
	 */
	public void setCarDesignCode(String aCarDesignCode) {
		carDesignCode = aCarDesignCode;
	}

	/**
	 * Gets carDesignName
	 *
	 * @return value of carDesignName
	 */
	public String getCarDesignName() {
		return carDesignName;
	}

	/**
	 * Sets carDesignName
	 *
	 * @param aCarDesignName carDesignName
	 */
	public void setCarDesignName(String aCarDesignName) {
		carDesignName = aCarDesignName;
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
		return getCarDesignCode();
	}

	@Override
	public String getAttributeName() {
		return getCarDesignName();
	}
}
