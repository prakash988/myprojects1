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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionSectionEO}
 * </p>
 * <p>
 * Description: Promote action section EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.02.2020 9:36
 */
@Entity
@Table(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionSectionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionSectionId;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO promoteActionVersion;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_TYPE_NULLABLE)
	@Type(type = BCcPromoteActionSectionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_TYPE_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_TYPE_LENGTH)
	private BCnPromoteActionSectionType promoteActionSectionType;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_STATE_NULLABLE)
	@Type(type = BCcPromoteActionSectionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_STATE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_STATE_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PROMOTE_ACTION_SECTION_STATE_LENGTH)
	private BCnPromoteActionSectionState promoteActionSectionState;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.STATE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO stateChangedBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.STATE_CHANGED_AT_NULLABLE)
	private Date stateChangedAt;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_BUDGET_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_BUDGET_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_BUDGET_NULLABLE)
	private BigDecimal plannedBudget;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_VOLUME_VALUE_NULLABLE)
	private Integer plannedVolumeValue;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.ACTUAL_BUDGET_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.ACTUAL_BUDGET_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.ACTUAL_BUDGET_NULLABLE)
	private BigDecimal actualBudget;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.ACTUAL_VOLUME_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.ACTUAL_VOLUME_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.ACTUAL_VOLUME_VALUE_NULLABLE)
	private Integer actualVolumeValue;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_SECTION_APPROVAL_EO.PROMOTE_ACTION_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionSectionDocumentEO> promoteActionSectionDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_SECTION_APPROVAL_EO.PROMOTE_ACTION_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_BUDGET_PLAN_ITEM_EO.PROMOTE_ACTION_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_ANALYSIS_ITEM_EO.PROMOTE_ACTION_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionAnalysisItemEO> promoteActionAnalysisItemCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_SECTION_APPROVAL_EO.PROMOTE_ACTION_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.PROMOTE_ACTION_SECTION_APPROVAL_EO.SORT_ORDER)
	private final Collection<BCcPromoteActionSectionApprovalEO> promoteActionSectionApprovalCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPromoteActionSectionEO}
	 */
	public BCcPromoteActionSectionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionSectionId();
	}

	/**
	 * @return the promoteActionSectionId
	 */
	public BCcDataId getPromoteActionSectionId() {
		return promoteActionSectionId;
	}

	/**
	 * @return the promoteActionVersion
	 */
	public BCcPromoteActionVersionEO getPromoteActionVersion() {
		return promoteActionVersion;
	}

	/**
	 * @param aPromoteActionVersion the promoteActionVersion
	 */
	public void setPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersion) {
		promoteActionVersion = aPromoteActionVersion;
	}

	/**
	 * @return the promoteActionSectionType
	 */
	public BCnPromoteActionSectionType getPromoteActionSectionType() {
		return promoteActionSectionType;
	}

	/**
	 * @param aPromoteActionSectionType the promoteActionSectionType
	 */
	public void setPromoteActionSectionType(BCnPromoteActionSectionType aPromoteActionSectionType) {
		promoteActionSectionType = aPromoteActionSectionType;
	}

	/**
	 * @return the promoteActionSectionState
	 */
	public BCnPromoteActionSectionState getPromoteActionSectionState() {
		return promoteActionSectionState;
	}

	/**
	 * @param aPromoteActionSectionState the promoteActionSectionState
	 */
	public void setPromoteActionSectionState(BCnPromoteActionSectionState aPromoteActionSectionState) {
		promoteActionSectionState = aPromoteActionSectionState;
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
	 * @return the plannedBudget
	 */
	public BigDecimal getPlannedBudget() {
		return plannedBudget;
	}

	/**
	 * @param aPlannedBudget the plannedBudget
	 */
	public void setPlannedBudget(BigDecimal aPlannedBudget) {
		plannedBudget = aPlannedBudget;
	}

	/**
	 * @return the plannedVolumeValue
	 */
	public Integer getPlannedVolumeValue() {
		return plannedVolumeValue;
	}

	/**
	 * @param aPlannedVolumeValue the plannedVolumeValue
	 */
	public void setPlannedVolumeValue(Integer aPlannedVolumeValue) {
		plannedVolumeValue = aPlannedVolumeValue;
	}

	/**
	 * @return the actualBudget
	 */
	public BigDecimal getActualBudget() {
		return actualBudget;
	}

	/**
	 * @param aActualBudget the actualBudget
	 */
	public void setActualBudget(BigDecimal aActualBudget) {
		actualBudget = aActualBudget;
	}

	/**
	 * @return the actualVolumeValue
	 */
	public Integer getActualVolumeValue() {
		return actualVolumeValue;
	}

	/**
	 * @param aActualVolumeValue the actualVolumeValue
	 */
	public void setActualVolumeValue(Integer aActualVolumeValue) {
		actualVolumeValue = aActualVolumeValue;
	}

	/**
	 * @return the promoteActionSectionDocumentCollection
	 */
	public Collection<BCcPromoteActionSectionDocumentEO> getPromoteActionSectionDocumentCollection() {
		return promoteActionSectionDocumentCollection;
	}

	/**
	 * @return the promoteActionBudgetPlanItemCollection
	 */
	public Collection<BCcPromoteActionBudgetPlanItemEO> getPromoteActionBudgetPlanItemCollection() {
		return promoteActionBudgetPlanItemCollection;
	}

	/**
	 * @return the promoteActionBudgetActualItemCollection
	 */
	public Collection<BCcPromoteActionBudgetActualItemEO> getPromoteActionBudgetActualItemCollection() {
		return promoteActionBudgetActualItemCollection;
	}

	/**
	 * @return the promoteActionAnalysisItemCollection
	 */
	public Collection<BCcPromoteActionAnalysisItemEO> getPromoteActionAnalysisItemCollection() {
		return promoteActionAnalysisItemCollection;
	}

	/**
	 * @return the promoteActionSectionApprovalCollection
	 */
	public Collection<BCcPromoteActionSectionApprovalEO> getPromoteActionSectionApprovalCollection() {
		return promoteActionSectionApprovalCollection;
	}

	/**
	 * Gets document of given type.
	 *
	 * @param aPromoteActionSectionDocumentType promote action section document
	 * @return promote action section document
	 */
	public BCcPromoteActionSectionDocumentEO getPromoteActionSectionDocument(BCnPromoteActionSectionDocumentType aPromoteActionSectionDocumentType) {

		if (aPromoteActionSectionDocumentType == null) {
			throw new IllegalArgumentException("The type can not be null!");
		}

		BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = getPromoteActionSectionDocumentCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(aPromoteActionSectionDocumentType, e.getDocumentType()))
				.reduce((aElement, aOtherElement) -> {
					throw new IllegalStateException("There can not be multiple documents of the same type!");
				})
				.orElse(null);

		return promoteActionSectionDocumentEO;
	}
}
