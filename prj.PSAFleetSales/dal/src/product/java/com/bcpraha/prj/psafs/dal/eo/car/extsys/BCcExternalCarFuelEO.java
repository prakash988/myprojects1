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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarFuelEO}
 * </p>
 * <p>
 * Description: External car fuel EO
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
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarFuelEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiExternalCarModelAttributeEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.EXTERNAL_CAR_FUEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.EXTERNAL_CAR_FUEL_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.EXTERNAL_CAR_FUEL_ID_NULLABLE, unique = true)
	private BCcDataId externalCarFuelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_CODE_LENGTH)
	private String carFuelCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.CAR_FUEL_NAME_LENGTH)
	private String carFuelName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_FUEL_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	/**
	 * Constructs {@link BCcExternalCarFuelEO}
	 */
	public BCcExternalCarFuelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarFuelId();
	}

	/**
	 * Gets externalCarFuelId
	 *
	 * @return value of externalCarFuelId
	 */
	public BCcDataId getExternalCarFuelId() {
		return externalCarFuelId;
	}

	/**
	 * Gets mandant
	 *
	 * @return value of mandant
	 */
	public BCcMandantEO getMandant() {
		return mandant;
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
	 * Gets carFuelCode
	 *
	 * @return value of carFuelCode
	 */
	public String getCarFuelCode() {
		return carFuelCode;
	}

	/**
	 * Sets carFuelCode
	 *
	 * @param aCarFuelCode carFuelCode
	 */
	public void setCarFuelCode(String aCarFuelCode) {
		carFuelCode = aCarFuelCode;
	}

	/**
	 * Gets carFuelName
	 *
	 * @return value of carFuelName
	 */
	public String getCarFuelName() {
		return carFuelName;
	}

	/**
	 * Sets carFuelName
	 *
	 * @param aCarFuelName carFuelName
	 */
	public void setCarFuelName(String aCarFuelName) {
		carFuelName = aCarFuelName;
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
	 * Sets importDate
	 *
	 * @param aImportDate importDate
	 */
	public void setImportDate(Date aImportDate) {
		importDate = aImportDate;
	}

	@Override
	public String getAttributeCode() {
		return getCarFuelCode();
	}

	@Override
	public String getAttributeName() {
		return getCarFuelName();
	}
}
