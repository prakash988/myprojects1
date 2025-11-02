package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionApprovalStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionSectionApprovalEO}
 * </p>
 * <p>
 * Description: Promote action section approval EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.02.2020 9:37
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionSectionApprovalEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PA_SECTION_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PA_SECTION_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PA_SECTION_APPROVAL_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionSectionApprovalId;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PROMOTE_ACTION_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	private BCcPromoteActionSectionEO promoteActionSection;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVAL_STATE_NULLABLE)
	@Type(type = BCcPromoteActionApprovalStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVAL_STATE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVAL_STATE_NULLABLE)
	private BCnPromoteActionApprovalState approvalState;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVED_IN_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVED_IN_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVED_IN_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVED_IN_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO approvedInPromoteActionVersion;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcPromoteActionSectionApprovalEO}
	 */
	public BCcPromoteActionSectionApprovalEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionSectionApprovalId();
	}

	/**
	 * @return the promoteActionSectionApprovalId
	 */
	public BCcDataId getPromoteActionSectionApprovalId() {
		return promoteActionSectionApprovalId;
	}

	/**
	 * @return the promoteActionSection
	 */
	public BCcPromoteActionSectionEO getPromoteActionSection() {
		return promoteActionSection;
	}

	/**
	 * @param aPromoteActionSection the promoteActionSection
	 */
	public void setPromoteActionSection(BCcPromoteActionSectionEO aPromoteActionSection) {
		promoteActionSection = aPromoteActionSection;
	}

	/**
	 * @return the userRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * @param aUserRoleDefinition the userRoleDefinition
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}

	/**
	 * @return the approvalState
	 */
	public BCnPromoteActionApprovalState getApprovalState() {
		return approvalState;
	}

	/**
	 * @param aApprovalState the approvalState
	 */
	public void setApprovalState(BCnPromoteActionApprovalState aApprovalState) {
		approvalState = aApprovalState;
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
	 * @return the promoteActionVersion
	 */
	public BCcPromoteActionVersionEO getApprovedInPromoteActionVersion() {
		return approvedInPromoteActionVersion;
	}

	/**
	 * @param aPromoteActionVersion the promoteActionVersion
	 */
	public void setApprovedInPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersion) {
		approvedInPromoteActionVersion = aPromoteActionVersion;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
