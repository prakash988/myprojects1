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
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelDefinitionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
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
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelEO extends BCcCommonPersistentEO implements BCiCarModelEO, BCiLibraryItemEO, BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId carModelId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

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

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DEFINITION_TYPE_NULLABLE)
	@Type(type = BCcCarModelDefinitionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DEFINITION_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DEFINITION_TYPE_NULLABLE)
	private BCnCarModelDefinitionType carModelDefinitionType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	private String carModelVersionCode;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.FULL_CAR_MODEL_VERSION_CODE_LENGTH)
	private String fullCarModelVersionCode;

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

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ORIGIN_TYPE_NULLABLE, length = BCcgMetadata.LCA_CAR_MODEL_ENTITY.ORIGIN_TYPE_LENGTH)
	private BCnDataOriginType originType;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_GENERATED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_GENERATED_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_CAR_MODEL_OPTION_DATA_GENERATED_NULLABLE)
	private boolean isCarModelOptionDataGenerated;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_CAR_MODEL_VERSION_DATA_GENERATED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_CAR_MODEL_VERSION_DATA_GENERATED_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.IS_CAR_MODEL_VERSION_DATA_GENERATED_NULLABLE)
	private boolean isCarModelVersionDataGenerated;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcCarModelVersionEO defaultCarModelVersion;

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

	@OneToOne(mappedBy = BCcgEntityMetadata.CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private BCcCalculatedCarModelAttributeConditionsEO calculatedCarModelAttributeConditions;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_ATTRIBUTE_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelAttributeEO> carModelAttributeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_VERSION_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelVersionEO> carModelVersionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_OPTION_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelOptionEO> carModelOptionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_SET_ITEM_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarModelSetItemEO> carModelSetItemCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CAR_MODEL_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCarModelEO> externalCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_MODEL_HISTORY_EO.CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CAR_MODEL_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcCarModelHistoryEO> carModelHistoryCollection = new ArrayList<>();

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
	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	@Override
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the year
	 */
	@Override
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	@Override
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the carModelCode
	 */
	@Override
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @param aCarModelCode the carModelCode to set
	 */
	@Override
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * @return the carModelName
	 */
	@Override
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @param aCarModelName the carModelName to set
	 */
	@Override
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * @return the carModelDescription
	 */
	@Override
	public String getCarModelDescription() {
		return carModelDescription;
	}

	/**
	 * @param aCarModelDescription the carModelDescription to set
	 */
	@Override
	public void setCarModelDescription(String aCarModelDescription) {
		carModelDescription = aCarModelDescription;
	}

	/**
	 * @return the car model type
	 */
	@Override
	public BCnCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * @param aCarModelType the car model type
	 */
	@Override
	public void setCarModelType(BCnCarModelType aCarModelType) {
		carModelType = aCarModelType;
	}

	/**
	 * @return the carModelDefinitionType
	 */
	@Override
	public BCnCarModelDefinitionType getCarModelDefinitionType() {
		return carModelDefinitionType;
	}

	/**
	 * @param aCarModelDefinitionType the carModelDefinitionType
	 */
	@Override
	public void setCarModelDefinitionType(BCnCarModelDefinitionType aCarModelDefinitionType) {
		carModelDefinitionType = aCarModelDefinitionType;
	}

	/**
	 * @return carModelVersionCode
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * @param aCarModelVersionCode carModelVersionCode
	 */
	public void setCarModelVersionCode(String aCarModelVersionCode) {
		carModelVersionCode = aCarModelVersionCode;
	}

	/**
	 * @return fullCarModelVersionCode
	 */
	public String getFullCarModelVersionCode() {
		return fullCarModelVersionCode;
	}

	/**
	 * @param aFullCarModelVersionCode fullCarModelVersionCode
	 */
	public void setFullCarModelVersionCode(String aFullCarModelVersionCode) {
		fullCarModelVersionCode = aFullCarModelVersionCode;
	}

	/**
	 * @return the activity flag
	 */
	@Override
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the activity flag
	 */
	@Override
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the specific car model flag
	 */
	@Override
	public boolean isSpecificCarModel() {
		return isSpecificCarModel;
	}

	/**
	 * @param aSpecificCarModel the specific car model flag
	 */
	@Override
	public void setSpecificCarModel(boolean aSpecificCarModel) {
		isSpecificCarModel = aSpecificCarModel;
	}

	/**
	 * @return the car model state
	 */
	@Override
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * @param aState the car model state
	 */
	@Override
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * @return the significant flag
	 */
	@Override
	public Boolean getSignificant() {
		return significant;
	}

	/**
	 * @param aSignificant the significant flag
	 */
	@Override
	public void setSignificant(Boolean aSignificant) {
		significant = aSignificant;
	}

	/**
	 * @return is update enabled
	 */
	@Override
	public boolean isUpdateEnabled() {
		return isUpdateEnabled;
	}

	/**
	 * @param aUpdateEnabled the update enabled
	 */
	@Override
	public void setUpdateEnabled(boolean aUpdateEnabled) {
		isUpdateEnabled = aUpdateEnabled;
	}

	/**
	 * @return the origin type
	 */
	@Override
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @param aOriginType the origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * @return the carModelOptionDataGenerated
	 */
	@Override
	public boolean isCarModelOptionDataGenerated() {
		return isCarModelOptionDataGenerated;
	}

	/**
	 * @param aCarModelOptionDataGenerated the carModelOptionDataGenerated
	 */
	@Override
	public void setCarModelOptionDataGenerated(boolean aCarModelOptionDataGenerated) {
		isCarModelOptionDataGenerated = aCarModelOptionDataGenerated;
	}

	/**
	 * @return the carModelVersionDataGenerated
	 */
	@Override
	public boolean isCarModelVersionDataGenerated() {
		return isCarModelVersionDataGenerated;
	}

	/**
	 * @param aCarModelVersionDataGenerated the carModelVersionDataGenerated
	 */
	@Override
	public void setCarModelVersionDataGenerated(boolean aCarModelVersionDataGenerated) {
		isCarModelVersionDataGenerated = aCarModelVersionDataGenerated;
	}

	@Override
	public BCcCarModelVersionEO getDefaultCarModelVersion() {
		return defaultCarModelVersion;
	}

	@Override
	public void setDefaultCarModelVersion(BCcCarModelVersionEO aDefaultCarModelVersion) {
		defaultCarModelVersion = aDefaultCarModelVersion;
	}

	/**
	 * @return the created by user
	 */
	@Override
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the created by
	 */
	@Override
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the created at
	 */
	@Override
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the created at
	 */
	@Override
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changed by user
	 */
	@Override
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changed by user
	 */
	@Override
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changed at
	 */
	@Override
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changed at
	 */
	@Override
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the calculatedCarModelAttributeConditions
	 */
	public BCcCalculatedCarModelAttributeConditionsEO getCalculatedCarModelAttributeConditions() {
		return calculatedCarModelAttributeConditions;
	}

	/**
	 * @param aCalculatedCarModelAttributeConditions the calculatedCarModelAttributeConditions
	 */
	public void setCalculatedCarModelAttributeConditions(BCcCalculatedCarModelAttributeConditionsEO aCalculatedCarModelAttributeConditions) {
		calculatedCarModelAttributeConditions = aCalculatedCarModelAttributeConditions;
	}

	/**
	 * @return the car model attribute collection
	 */
	@Override
	public Collection<BCcCarModelAttributeEO> getCarModelAttributeCollection() {
		return carModelAttributeCollection;
	}

	@Override
	public Collection<BCcCarModelVersionEO> getCarModelVersionCollection() {
		return carModelVersionCollection;
	}

	@Override
	public Collection<BCcCarModelOptionEO> getCarModelOptionCollection() {
		return carModelOptionCollection;
	}

	/**
	 * @return the car model set item collection
	 */
	public Collection<BCcCarModelSetItemEO> getCarModelSetItemCollection() {
		return carModelSetItemCollection;
	}

	/**
	 * @return the externalCarModelCollection
	 */
	public Collection<BCcExternalCarModelEO> getExternalCarModelCollection() {
		return externalCarModelCollection;
	}

	/**
	 * @return car model history collection
	 */
	public Collection<BCcCarModelHistoryEO> getCarModelHistoryCollection() {
		return carModelHistoryCollection;
	}
}
