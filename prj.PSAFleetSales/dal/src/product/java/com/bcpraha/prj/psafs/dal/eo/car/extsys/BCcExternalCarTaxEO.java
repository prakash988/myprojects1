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
 * Title: {@link BCcExternalCarTaxEO}
 * </p>
 * <p>
 * Description: External car tax EO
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
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarTaxEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiExternalCarModelAttributeEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.EXTERNAL_CAR_TAX_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.EXTERNAL_CAR_TAX_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.EXTERNAL_CAR_TAX_ID_NULLABLE, unique = true)
	private BCcDataId externalCarTaxId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_CODE_LENGTH)
	private String carTaxCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.CAR_TAX_NAME_LENGTH)
	private String carTaxName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_TAX_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	/**
	 * Constructs {@link BCcExternalCarTaxEO}
	 */
	public BCcExternalCarTaxEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarTaxId();
	}

	/**
	 * Gets externalCarTaxId
	 *
	 * @return value of externalCarTaxId
	 */
	public BCcDataId getExternalCarTaxId() {
		return externalCarTaxId;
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
	 * Gets carTaxCode
	 *
	 * @return value of carTaxCode
	 */
	public String getCarTaxCode() {
		return carTaxCode;
	}

	/**
	 * Sets carTaxCode
	 *
	 * @param aCarTaxCode carTaxCode
	 */
	public void setCarTaxCode(String aCarTaxCode) {
		carTaxCode = aCarTaxCode;
	}

	/**
	 * Gets carTaxName
	 *
	 * @return value of carTaxName
	 */
	public String getCarTaxName() {
		return carTaxName;
	}

	/**
	 * Sets carTaxName
	 *
	 * @param aCarTaxName carTaxName
	 */
	public void setCarTaxName(String aCarTaxName) {
		carTaxName = aCarTaxName;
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
		return getCarTaxCode();
	}

	/**
	 * @return attribute name
	 */
	@Override
	public String getAttributeName() {
		return getCarTaxName();
	}
}
