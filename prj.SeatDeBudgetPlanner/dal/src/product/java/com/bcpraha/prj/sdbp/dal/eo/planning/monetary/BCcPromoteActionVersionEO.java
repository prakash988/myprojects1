package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.math.BigDecimal;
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
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.common.BCcTrafficLightEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionVersionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionVersionEO}
 * </p>
 * <p>
 * Description: Promote action version EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.02.2020 23:43
 */
@Entity
@Table(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionVersionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionVersionId;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	private BCcPromoteActionEO promoteAction;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VERSION_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VERSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VERSION_NUMBER_NULLABLE)
	private Integer versionNumber;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_STATE_NULLABLE)
	@Type(type = BCcPromoteActionVersionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_STATE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_STATE_NULLABLE)
	private BCnPromoteActionVersionState promoteActionVersionState;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VOLUME_PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VOLUME_PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VOLUME_PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VOLUME_PLANNING_SHEET_ID_NULLABLE)
	private BCcVolumePlanningSheetEO volumePlanningSheet;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.STATE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.STATE_CHANGED_AT_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO stateChangedBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.STATE_CHANGED_AT_NULLABLE)
	private Date stateChangedAt;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PUBLISHED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PUBLISHED_AT_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PUBLISHED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PUBLISHED_BY_NULLABLE)
	private BCcUserEO publishedBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PUBLISHED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PUBLISHED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PUBLISHED_AT_NULLABLE)
	private Date publishedAt;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.TOC_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.TOC_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.TOC_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.TOC_DESCRIPTION_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.TOC_DESCRIPTION_LENGTH)
	private String tocDescription;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_PLANNED_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_PLANNED_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_PLANNED_CAR_COUNT_NULLABLE)
	private Integer forecastWithPrognosisPlannedCarCount;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_ACTUAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_ACTUAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_ACTUAL_CAR_COUNT_NULLABLE)
	private Integer forecastWithPrognosisActualCarCount;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_CAR_TRAFFIC_LIGHT_NULLABLE)
	@Type(type = BCcTrafficLightEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_CAR_TRAFFIC_LIGHT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_CAR_TRAFFIC_LIGHT_NULLABLE)
	private BCnTrafficLight forecastWithPrognosisCarTrafficLight;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_PLANNED_BUDGET_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_PLANNED_BUDGET_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_PLANNED_BUDGET_NULLABLE)
	private BigDecimal forecastWithPrognosisPlannedBudget;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_ACTUAL_AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_ACTUAL_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_ACTUAL_AMOUNT_NULLABLE)
	private BigDecimal forecastWithPrognosisActualAmount;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_NULLABLE)
	@Type(type = BCcTrafficLightEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_NULLABLE)
	private BCnTrafficLight forecastWithPrognosisAmountTrafficLight;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.ACTUAL_DATA_REFERENCE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.ACTUAL_DATA_REFERENCE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.ACTUAL_DATA_REFERENCE_DATE_NULLABLE)
	private Date actualDataReferenceDate;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_SECTION_EO.PROMOTE_ACTION_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionSectionEO> promoteActionSectionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_CAR_MODEL_EO.PROMOTE_ACTION_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionCarModelEO> promoteActionCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_CUSTOMER_CATEGORY_EO.PROMOTE_ACTION_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionCustomerCategoryEO> promoteActionCustomerCategoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_EXTERNAL_ACTION_EO.PROMOTE_ACTION_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionExternalActionEO> promoteActionExternalActionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_DOCUMENT_EO.PROMOTE_ACTION_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionDocumentEO> promoteActionDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_TOC_TEXT_BLOCK_EO.PROMOTE_ACTION_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.PROMOTE_ACTION_TOC_TEXT_BLOCK_EO.SORT_ORDER)
	private final Collection<BCcPromoteActionTocTextBlockEO> promoteActionTocTextBlockCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPromoteActionVersionEO}
	 */
	public BCcPromoteActionVersionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionVersionId();
	}

	/**
	 * Gets promoteActionVersionId
	 *
	 * @return promoteActionVersionId
	 */
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	/**
	 * @return the promoteAction
	 */
	public BCcPromoteActionEO getPromoteAction() {
		return promoteAction;
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getPromoteActionId() {
		if (promoteAction == null) {
			return null;
		}
		else {
			return promoteAction.getPromoteActionId();
		}
	}

	/**
	 * @param aPromoteAction the promoteAction
	 */
	public void setPromoteAction(BCcPromoteActionEO aPromoteAction) {
		promoteAction = aPromoteAction;
	}

	/**
	 * @return the versionNumber
	 */
	public Integer getVersionNumber() {
		return versionNumber;
	}

	/**
	 * @param aVersionNumber the versionNumber
	 */
	public void setVersionNumber(Integer aVersionNumber) {
		versionNumber = aVersionNumber;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the promoteActionVersionState
	 */
	public BCnPromoteActionVersionState getPromoteActionVersionState() {
		return promoteActionVersionState;
	}

	/**
	 * @param aPromoteActionVersionState the promoteActionVersionState
	 */
	public void setPromoteActionVersionState(BCnPromoteActionVersionState aPromoteActionVersionState) {
		promoteActionVersionState = aPromoteActionVersionState;
	}

	/**
	 * @return the volumePlanningSheet
	 */
	public BCcVolumePlanningSheetEO getVolumePlanningSheet() {
		return volumePlanningSheet;
	}

	/**
	 * @param aVolumePlanningSheet the volumeBasisVersion
	 */
	public void setVolumePlanningSheet(BCcVolumePlanningSheetEO aVolumePlanningSheet) {
		volumePlanningSheet = aVolumePlanningSheet;
	}

	/**
	 * @return the stateChangedBy
	 */
	public BCcUserEO getStateChangedBy() {
		return stateChangedBy;
	}

	/**
	 * @param aStateChangedBy the stateChangedBy
	 */
	public void setStateChangedBy(BCcUserEO aStateChangedBy) {
		stateChangedBy = aStateChangedBy;
	}

	/**
	 * @return the stateChangedAt
	 */
	public Date getStateChangedAt() {
		return stateChangedAt;
	}

	/**
	 * @param aStateChangedAt the stateChangedAt
	 */
	public void setStateChangedAt(Date aStateChangedAt) {
		stateChangedAt = aStateChangedAt;
	}

	/**
	 * @return the publishedBy
	 */
	public BCcUserEO getPublishedBy() {
		return publishedBy;
	}

	/**
	 * @param aPublishedBy the publishedBy
	 */
	public void setPublishedBy(BCcUserEO aPublishedBy) {
		publishedBy = aPublishedBy;
	}

	/**
	 * @return the publishedAt
	 */
	public Date getPublishedAt() {
		return publishedAt;
	}

	/**
	 * @param aPublishedAt the publishedAt
	 */
	public void setPublishedAt(Date aPublishedAt) {
		publishedAt = aPublishedAt;
	}

	/**
	 * @return the tocDescription
	 */
	public String getTocDescription() {
		return tocDescription;
	}

	/**
	 * @param aTocDescription the tocDescription
	 */
	public void setTocDescription(String aTocDescription) {
		tocDescription = aTocDescription;
	}

	/**
	 * @return the forecastWithPrognosisPlannedCarCount
	 */
	public Integer getForecastWithPrognosisPlannedCarCount() {
		return forecastWithPrognosisPlannedCarCount;
	}

	/**
	 * @param aForecastWithPrognosisPlannedCarCount the forecastWithPrognosisPlannedCarCount
	 */
	public void setForecastWithPrognosisPlannedCarCount(Integer aForecastWithPrognosisPlannedCarCount) {
		forecastWithPrognosisPlannedCarCount = aForecastWithPrognosisPlannedCarCount;
	}

	/**
	 * @return the forecastWithPrognosisActualCarCount
	 */
	public Integer getForecastWithPrognosisActualCarCount() {
		return forecastWithPrognosisActualCarCount;
	}

	/**
	 * @param aForecastWithPrognosisActualCarCount the forecastWithPrognosisActualCarCount
	 */
	public void setForecastWithPrognosisActualCarCount(Integer aForecastWithPrognosisActualCarCount) {
		forecastWithPrognosisActualCarCount = aForecastWithPrognosisActualCarCount;
	}

	/**
	 * @return the forecastWithPrognosisCarTrafficLight
	 */
	public BCnTrafficLight getForecastWithPrognosisCarTrafficLight() {
		return forecastWithPrognosisCarTrafficLight;
	}

	/**
	 * @param aForecastWithPrognosisCarTrafficLight the forecastWithPrognosisCarTrafficLight
	 */
	public void setForecastWithPrognosisCarTrafficLight(BCnTrafficLight aForecastWithPrognosisCarTrafficLight) {
		forecastWithPrognosisCarTrafficLight = aForecastWithPrognosisCarTrafficLight;
	}

	/**
	 * @return the forecastWithPrognosisPlannedBudget
	 */
	public BigDecimal getForecastWithPrognosisPlannedBudget() {
		return forecastWithPrognosisPlannedBudget;
	}

	/**
	 * @param aForecastWithPrognosisPlannedBudget the forecastWithPrognosisPlannedBudget
	 */
	public void setForecastWithPrognosisPlannedBudget(BigDecimal aForecastWithPrognosisPlannedBudget) {
		forecastWithPrognosisPlannedBudget = aForecastWithPrognosisPlannedBudget;
	}

	/**
	 * @return the forecastWithPrognosisActualAmount
	 */
	public BigDecimal getForecastWithPrognosisActualAmount() {
		return forecastWithPrognosisActualAmount;
	}

	/**
	 * @param aForecastWithPrognosisActualAmount the forecastWithPrognosisActualAmount
	 */
	public void setForecastWithPrognosisActualAmount(BigDecimal aForecastWithPrognosisActualAmount) {
		forecastWithPrognosisActualAmount = aForecastWithPrognosisActualAmount;
	}

	/**
	 * @return the forecastWithPrognosisAmountTrafficLight
	 */
	public BCnTrafficLight getForecastWithPrognosisAmountTrafficLight() {
		return forecastWithPrognosisAmountTrafficLight;
	}

	/**
	 * @param aForecastWithPrognosisAmountTrafficLight the forecastWithPrognosisAmountTrafficLight
	 */
	public void setForecastWithPrognosisAmountTrafficLight(BCnTrafficLight aForecastWithPrognosisAmountTrafficLight) {
		forecastWithPrognosisAmountTrafficLight = aForecastWithPrognosisAmountTrafficLight;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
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
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the actualDataReferenceDate
	 */
	public Date getActualDataReferenceDate() {
		return actualDataReferenceDate;
	}

	/**
	 * @param aActualDataReferenceDate the actualDataReferenceDate
	 */
	public void setActualDataReferenceDate(Date aActualDataReferenceDate) {
		actualDataReferenceDate = aActualDataReferenceDate;
	}

	/**
	 * @return the promoteActionSectionCollection
	 */
	public Collection<BCcPromoteActionSectionEO> getPromoteActionSectionCollection() {
		return promoteActionSectionCollection;
	}

	/**
	 * @return promote action car model collection
	 */
	public Collection<BCcPromoteActionCarModelEO> getPromoteActionCarModelCollection() {
		return promoteActionCarModelCollection;
	}

	/**
	 * @return promote action customer category collection
	 */
	public Collection<BCcPromoteActionCustomerCategoryEO> getPromoteActionCustomerCategoryCollection() {
		return promoteActionCustomerCategoryCollection;
	}

	/**
	 * @return promote action external action collection
	 */
	public Collection<BCcPromoteActionExternalActionEO> getPromoteActionExternalActionCollection() {
		return promoteActionExternalActionCollection;
	}

	/**
	 * @return the promoteActionDocumentCollection
	 */
	public Collection<BCcPromoteActionDocumentEO> getPromoteActionDocumentCollection() {
		return promoteActionDocumentCollection;
	}

	/**
	 * @return promote action toc text block collection
	 */
	public Collection<BCcPromoteActionTocTextBlockEO> getPromoteActionTocTextBlockCollection() {
		return promoteActionTocTextBlockCollection;
	}

	/**
	 * Gets section of given type
	 *
	 * @param aPromoteActionSectionType promote section type
	 * @return promote section
	 */
	public BCcPromoteActionSectionEO getPromoteActionSection(BCnPromoteActionSectionType aPromoteActionSectionType) {

		if (aPromoteActionSectionType == null) {
			throw new IllegalArgumentException("The type can not be null!");
		}

		BCcPromoteActionSectionEO promoteActionSectionEO = getPromoteActionSectionCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(aPromoteActionSectionType, e.getPromoteActionSectionType()))
				.reduce((aElement, aOtherElement) -> {
					throw new IllegalStateException("There can not be multiple section of the same type!");
				})
				.orElse(null);

		return promoteActionSectionEO;
	}
}
