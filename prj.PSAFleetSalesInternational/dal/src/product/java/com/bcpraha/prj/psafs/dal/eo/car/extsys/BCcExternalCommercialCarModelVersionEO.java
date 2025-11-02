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
 * Title: {@link BCcExternalCommercialCarModelVersionEO}
 * </p>
 * <p>
 * Description: External commercial car model version EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2023 10:54
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCommercialCarModelVersionEO extends BCcCommonPersistentEO implements BCiExternalCarModelAttributeEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId externalCommercialCarModelVersionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_GEAR_BOX_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_GEAR_BOX_ENTITY.EXTERNAL_CAR_LINE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_GEAR_BOX_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	private BCcExternalCarLineEO externalCarLine;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_LENGTH)
	private String commercialCarModelVersionCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_NAME_LENGTH)
	private String commercialCarModelVersionName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	/**
	 * Constructs {@link BCcExternalCommercialCarModelVersionEO}
	 */
	public BCcExternalCommercialCarModelVersionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCommercialCarModelVersionId();
	}

	/**
	 * Gets externalCommercialCarModelVersionId
	 *
	 * @return value of externalCommercialCarModelVersionId
	 */
	public BCcDataId getExternalCommercialCarModelVersionId() {
		return externalCommercialCarModelVersionId;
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
	 * Gets commercialCarModelVersionCode
	 *
	 * @return value of commercialCarModelVersionCode
	 */
	public String getCommercialCarModelVersionCode() {
		return commercialCarModelVersionCode;
	}

	/**
	 * Sets commercialCarModelVersionCode
	 *
	 * @param aCommercialCarModelVersionCode commercialCarModelVersionCode
	 */
	public void setCommercialCarModelVersionCode(String aCommercialCarModelVersionCode) {
		commercialCarModelVersionCode = aCommercialCarModelVersionCode;
	}

	/**
	 * Gets commercialCarModelVersionName
	 *
	 * @return value of commercialCarModelVersionName
	 */
	public String getCommercialCarModelVersionName() {
		return commercialCarModelVersionName;
	}

	/**
	 * Sets commercialCarModelVersionName
	 *
	 * @param aCommercialCarModelVersionName commercialCarModelVersionName
	 */
	public void setCommercialCarModelVersionName(String aCommercialCarModelVersionName) {
		commercialCarModelVersionName = aCommercialCarModelVersionName;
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
		return getCommercialCarModelVersionCode();
	}

	@Override
	public String getAttributeName() {
		return getCommercialCarModelVersionName();
	}
}
