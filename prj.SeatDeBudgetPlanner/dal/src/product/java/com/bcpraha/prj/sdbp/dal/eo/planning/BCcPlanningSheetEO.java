package com.bcpraha.prj.sdbp.dal.eo.planning;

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
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningSheetStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningSheetEO}
 * </p>
 * <p>
 * Description: Planning sheet
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 1:49 PM
 */

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.SEQUENCE_NAME)
})
public abstract class BCcPlanningSheetEO extends BCcCommonPersistentEO implements Comparable<BCcPlanningSheetEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetId;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_VERSION_ID_NULLABLE)
	private BCcPlanningInstrumentVersionEO planningInstrumentVersion;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_INPUT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_INPUT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_INPUT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PI_INPUT_ID_NULLABLE)
	private BCcPlanningInstrumentInputEO planningInstrumentInput;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DATA_SOURCE_TYPE_NULLABLE, length = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DATA_SOURCE_TYPE_LENGTH)
	private BCnDataSourceType dataSourceType;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.STATE_NULLABLE)
	@Type(type = BCcPlanningSheetStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.STATE_LENGTH)
	private BCnPlanningSheetState state;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.LOCKED_BY_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.LOCKED_BY_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.LOCKED_BY_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.LOCKED_BY_USER_ID_NULLABLE)
	private BCcUserEO lockedByUser;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO customerCategoryStructure;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETED_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETED_NULLABLE)
	private boolean deleted;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETE_COMMENT_NULLABLE)
	@Size(max = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETE_COMMENT_LENGTH)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETE_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETE_COMMENT_NULLABLE, length = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.DELETE_COMMENT_LENGTH)
	private String deleteComment;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.BASIS_PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.BASIS_PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.BASIS_PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.BASIS_PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO basisPlanningSheet;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_SHEET_RELATION_EO.PLANNING_SHEET, fetch = FetchType.LAZY)
	private final Collection<BCcPlanningSheetRelationEO> comparedPlanningSheetCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_SHEET_USER_RELATION_EO.PLANNING_SHEET, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.PLANNING_SHEET_USER_RELATION_EO.CHANGE_DATE)
	private final Collection<BCcPlanningSheetUserRelationEO> planningSheetUserRelationCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_SHEET_COMMENT_EO.PLANNING_SHEET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PLANNING_SHEET_COMMENT_EO.CREATE_DATE)
	private final Collection<BCcPlanningSheetCommentEO> commentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_SHEET_STATE_HISTORY_EO.PLANNING_SHEET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PLANNING_SHEET_STATE_HISTORY_EO.CREATE_DATE)
	private final Collection<BCcPlanningSheetStateHistoryEO> stateHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_SHEET_CAR_MODEL_CONTEXT_EO.PLANNING_SHEET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPlanningSheetCarModelContextEO> carModelContextCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_SHEET_CUSTOMER_CATEGORY_CONTEXT_EO.PLANNING_SHEET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPlanningSheetCustomerCategoryContextEO> customerCategoryContextCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPlanningSheetEO}
	 */
	public BCcPlanningSheetEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetId();
	}

	/**
	 * Gets type of the planning sheet
	 *
	 * @return type of the planning sheet
	 */
	public abstract BCnPlanningSheetType getPlanningSheetType();

	@Override
	public int compareTo(BCcPlanningSheetEO aOtherPlanningSheetEO) {
		BCnPlanningSheetType planningSheetType1 = getPlanningSheetType();
		BCnPlanningSheetType planningSheetType2 = aOtherPlanningSheetEO.getPlanningSheetType();
		int locResult = planningSheetType1.compareTo(planningSheetType2);
		if (locResult != 0) {
			return locResult;
		}

		Integer planningSheetSortOrder1 = getSortOrder();
		Integer planningSheetSortOrder2 = aOtherPlanningSheetEO.getSortOrder();
		locResult = planningSheetSortOrder1.compareTo(planningSheetSortOrder2);
		return locResult;
	}

	/**
	 * Gets planning sheet sort order code
	 *
	 * @return planning sheet sort order code
	 */
	protected Integer getSortOrder() {
		BCnDataSourceType dataSourceType = getDataSourceType();
		if (dataSourceType == null) {
			return Integer.MAX_VALUE;
		}
		else {
			return dataSourceType.ordinal() + 1;
		}
	}

	/**
	 * @return the planningSheetId
	 */
	public BCcDataId getPlanningSheetId() {
		return planningSheetId;
	}

	/**
	 * @return the planningInstrumentVersionId
	 */
	@Transient
	public BCcDataId getPlanningInstrumentVersionId() {
		if (planningInstrumentVersion == null) {
			return null;
		}
		else {
			return planningInstrumentVersion.getPlanningInstrumentVersionId();
		}
	}

	/**
	 * @return the planningInstrumentVersion
	 */
	public BCcPlanningInstrumentVersionEO getPlanningInstrumentVersion() {
		return planningInstrumentVersion;
	}

	/**
	 * @param aPlanningInstrumentVersion the planningInstrumentVersion to set
	 */
	public void setPlanningInstrumentVersion(BCcPlanningInstrumentVersionEO aPlanningInstrumentVersion) {
		planningInstrumentVersion = aPlanningInstrumentVersion;
	}

	/**
	 * @return the planningInstrumentInput
	 */
	public BCcPlanningInstrumentInputEO getPlanningInstrumentInput() {
		return planningInstrumentInput;
	}

	/**
	 * @param aPlanningInstrumentInput the planningInstrumentInput
	 */
	public void setPlanningInstrumentInput(BCcPlanningInstrumentInputEO aPlanningInstrumentInput) {
		planningInstrumentInput = aPlanningInstrumentInput;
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

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @param aDataSourceType the dataSourceType to set
	 */
	public void setDataSourceType(BCnDataSourceType aDataSourceType) {
		dataSourceType = aDataSourceType;
	}

	/**
	 * @return the state
	 */
	public BCnPlanningSheetState getState() {
		return state;
	}

	/**
	 * @param aState the state to set
	 */
	public void setState(BCnPlanningSheetState aState) {
		state = aState;
	}

	/**
	 * @return the locked user
	 */
	public BCcUserEO getLockedByUser() {
		return lockedByUser;
	}

	/**
	 * @param aLockedByUser Locked by user
	 */
	public void setLockedByUser(BCcUserEO aLockedByUser) {
		lockedByUser = aLockedByUser;
	}

	/**
	 * @return the customerCategoryStructure
	 */
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
		return customerCategoryStructure;
	}

	/**
	 * @param aCustomerCategoryStructure the customerCategoryStructure to set
	 */
	public void setCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructure) {
		customerCategoryStructure = aCustomerCategoryStructure;
	}

	/**
	 * @return the basisPlanningSheet
	 */
	public BCcPlanningSheetEO getBasisPlanningSheet() {
		return basisPlanningSheet;
	}

	/**
	 * @return the basisPlanningSheetId
	 */
	public BCcDataId getBasisPlanningSheetId() {
		if (basisPlanningSheet == null) {
			return null;
		}
		else {
			return basisPlanningSheet.getPlanningSheetId();
		}
	}

	/**
	 * @param aBasisPlanningSheet the basisPlanningSheet to set
	 */
	public void setBasisPlanningSheet(BCcPlanningSheetEO aBasisPlanningSheet) {
		basisPlanningSheet = aBasisPlanningSheet;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return deleted;
	}

	/**
	 * @param aDeleted the deleted to set
	 */
	public void setDeleted(boolean aDeleted) {
		deleted = aDeleted;
	}

	/**
	 * @return the deleteComment
	 */
	public String getDeleteComment() {
		return deleteComment;
	}

	/**
	 * @param aDeleteComment the deleteComment to set
	 */
	public void setDeleteComment(String aDeleteComment) {
		deleteComment = aDeleteComment;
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
	 * @return the comparedPlanningSheets
	 */
	public Collection<BCcPlanningSheetRelationEO> getComparedPlanningSheetCollection() {
		return comparedPlanningSheetCollection;
	}

	/**
	 * @return the planningSheetUserRelationCollection
	 */
	public Collection<BCcPlanningSheetUserRelationEO> getPlanningSheetUserRelationCollection() {
		return planningSheetUserRelationCollection;
	}

	/**
	 * @return the commentCollection
	 */
	public Collection<BCcPlanningSheetCommentEO> getCommentCollection() {
		return commentCollection;
	}

	/**
	 * @return the stateHistoryCollection
	 */
	public Collection<BCcPlanningSheetStateHistoryEO> getStateHistoryCollection() {
		return stateHistoryCollection;
	}

	/**
	 * @return the carModelContextCollection
	 */
	public Collection<BCcPlanningSheetCarModelContextEO> getCarModelContextCollection() {
		return carModelContextCollection;
	}

	/**
	 * @return the customerCategoryContextCollection
	 */
	public Collection<BCcPlanningSheetCustomerCategoryContextEO> getCustomerCategoryContextCollection() {
		return customerCategoryContextCollection;
	}
}
