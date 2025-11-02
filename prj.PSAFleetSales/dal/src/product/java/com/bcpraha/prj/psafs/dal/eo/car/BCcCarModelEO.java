package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelEO}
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
@Table(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId carModelId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_LENGTH)
	private String carModelCode;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_LENGTH)
	private String carModelName;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE)
	private String carModelDescription;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_TYPE_NULLABLE)
	@Type(type = BCcCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_TYPE_NULLABLE)
	private BCnCarModelType carModelType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.LCDV_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.LCDV_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.LCDV_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.LCDV_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.LCDV_CODE_LENGTH)
	private String lcdvCode;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_LCDV_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_LCDV_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_LCDV_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_LCDV_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_LCDV_CODE_LENGTH)
	private String fullLcdvCode;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_SPECIFIC_CAR_MODEL_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_SPECIFIC_CAR_MODEL_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_SPECIFIC_CAR_MODEL_NULLABLE)
	private boolean isSpecificCarModel;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_SIGNIFICANT_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_SIGNIFICANT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_SIGNIFICANT_NULLABLE)
	private Boolean significant;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_UPDATE_ENABLED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_UPDATE_ENABLED_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_UPDATE_ENABLED_NULLABLE)
	private boolean isUpdateEnabled;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_ATTRIBUTE_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelAttributeEO> carModelAttributeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_SET_ITEM_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelSetItemEO> carModelSetItemCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarModelEO}
	 */
	public BCcCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCarModelId();
	}

	@Override
	public String getItemCode() {
		return getCarModelCode();
	}

	@Override
	public String getItemName() {
		return getCarModelName();
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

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
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @param aCarModelCode the carModelCode to set
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @param aCarModelName the carModelName to set
	 */
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * @return the carModelDescription
	 */
	public String getCarModelDescription() {
		return carModelDescription;
	}

	/**
	 * @param aCarModelDescription the carModelDescription to set
	 */
	public void setCarModelDescription(String aCarModelDescription) {
		carModelDescription = aCarModelDescription;
	}

	/**
	 * @return the car model type
	 */
	public BCnCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * @param aCarModelType the car model type
	 */
	public void setCarModelType(BCnCarModelType aCarModelType) {
		carModelType = aCarModelType;
	}

	/**
	 * @return lcdvCode
	 */
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * @param aLcdvCode lcdvCode
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

	/**
	 * @return fullLcdvCode
	 */
	public String getFullLcdvCode() {
		return fullLcdvCode;
	}

	/**
	 * @param aFullLcdvCode fullLcdvCode
	 */
	public void setFullLcdvCode(String aFullLcdvCode) {
		fullLcdvCode = aFullLcdvCode;
	}

	/**
	 * @return the activity flag
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the activity flag
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the specific car model flag
	 */
	public boolean isSpecificCarModel() {
		return isSpecificCarModel;
	}

	/**
	 * @param aSpecificCarModel the specific car model flag
	 */
	public void setSpecificCarModel(boolean aSpecificCarModel) {
		isSpecificCarModel = aSpecificCarModel;
	}

	/**
	 * @return the car model state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * @param aState the car model state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * @return the significant flag
	 */
	public Boolean getSignificant() {
		return significant;
	}

	/**
	 * @param aSignificant the significant flag
	 */
	public void setSignificant(Boolean aSignificant) {
		significant = aSignificant;
	}

	/**
	 * @return is update enabled
	 */
	public boolean isUpdateEnabled() {
		return isUpdateEnabled;
	}

	/**
	 * @param aUpdateEnabled the update enabled
	 */
	public void setUpdateEnabled(boolean aUpdateEnabled) {
		isUpdateEnabled = aUpdateEnabled;
	}

	/**
	 * @return the created by user
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changed by user
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changed by user
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the car model attribute collection
	 */
	public Collection<BCcCarModelAttributeEO> getCarModelAttributeCollection() {
		return carModelAttributeCollection;
	}

	/**
	 * @return the car model set item collection
	 */
	public Collection<BCcCarModelSetItemEO> getCarModelSetItemCollection() {
		return carModelSetItemCollection;
	}
}
