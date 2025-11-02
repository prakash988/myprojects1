package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionTypeBudgetGroupEO}
 * </p>
 * <p>
 * Description: Promote action type budget group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2021 15:06
 */
@Entity
@Table(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionTypeBudgetGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PA_TYPE_BUDGET_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PA_TYPE_BUDGET_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PA_TYPE_BUDGET_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionTypeBudgetGroupId;

	@Nullable(BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PAT_BUDGET_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PAT_BUDGET_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PAT_BUDGET_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PAT_BUDGET_GROUP_NAME_NULLABLE, length = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PAT_BUDGET_GROUP_NAME_LENGTH)
	private String promoteActionTypeBudgetGroupName;

	@Nullable(value = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	private BCcPromoteActionTypeGroupEO promoteActionTypeGroup;

	@Nullable(BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	private BCcPromoteActionTypeEO promoteActionType;

	@Nullable(BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.IS_BB_PENETRATION_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.IS_BB_PENETRATION_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.IS_BB_PENETRATION_SUPPORTED_NULLABLE)
	private boolean isBaselineBudgetPenetrationSupported;

	@Nullable(BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LPA_PAT_BUDGET_GROUP_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionTypeBudgetGroupId();
	}

	/**
	 * Gets promote action type budget group id.
	 *
	 * @return the promote action type budget group id
	 */
	public BCcDataId getPromoteActionTypeBudgetGroupId() {
		return promoteActionTypeBudgetGroupId;
	}

	/**
	 * Gets promote action type budget group name.
	 *
	 * @return the promote action type budget group name
	 */
	public String getPromoteActionTypeBudgetGroupName() {
		return promoteActionTypeBudgetGroupName;
	}

	/**
	 * Sets promote action type budget group name.
	 *
	 * @param aPromoteActionTypeBudgetGroupName the promote action type budget group name
	 */
	public void setPromoteActionTypeBudgetGroupName(String aPromoteActionTypeBudgetGroupName) {
		promoteActionTypeBudgetGroupName = aPromoteActionTypeBudgetGroupName;
	}

	/**
	 * Gets promote action type group.
	 *
	 * @return the promote action type group
	 */
	public BCcPromoteActionTypeGroupEO getPromoteActionTypeGroup() {
		return promoteActionTypeGroup;
	}

	/**
	 * Sets promote action type group.
	 *
	 * @param aPromoteActionTypeGroup the promote action type group
	 */
	public void setPromoteActionTypeGroup(BCcPromoteActionTypeGroupEO aPromoteActionTypeGroup) {
		promoteActionTypeGroup = aPromoteActionTypeGroup;
	}

	/**
	 * Gets promote action type.
	 *
	 * @return the promote action type
	 */
	public BCcPromoteActionTypeEO getPromoteActionType() {
		return promoteActionType;
	}

	/**
	 * Sets promote action type.
	 *
	 * @param aPromoteActionType the promote action type
	 */
	public void setPromoteActionType(BCcPromoteActionTypeEO aPromoteActionType) {
		promoteActionType = aPromoteActionType;
	}

	/**
	 * Is baseline budget penetration supported boolean.
	 *
	 * @return the boolean
	 */
	public boolean isBaselineBudgetPenetrationSupported() {
		return isBaselineBudgetPenetrationSupported;
	}

	/**
	 * Sets baseline budget penetration supported.
	 *
	 * @param aBaselineBudgetPenetrationSupported the baseline budget penetration supported
	 */
	public void setBaselineBudgetPenetrationSupported(boolean aBaselineBudgetPenetrationSupported) {
		isBaselineBudgetPenetrationSupported = aBaselineBudgetPenetrationSupported;
	}

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return promote action type budget group code
	 */
	public String getPromoteActionTypeBudgetGroupCode() {
		BCcPromoteActionTypeEO promoteActionTypeEO = getPromoteActionType();
		if (promoteActionTypeEO != null) {
			return promoteActionTypeEO.getPromoteActionTypeCode();
		}
		BCcPromoteActionTypeGroupEO promoteActionTypeGroupEO = getPromoteActionTypeGroup();
		if (promoteActionTypeGroupEO != null) {
			return promoteActionTypeGroupEO.getPromoteActionTypeGroupCode();
		}
		return null;
	}
}
