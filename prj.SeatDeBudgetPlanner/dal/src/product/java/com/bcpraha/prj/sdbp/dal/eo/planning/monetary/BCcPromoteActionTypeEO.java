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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionBudgetStrategyType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalActionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionBudgetStrategyTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSalesTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalActionTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionTypeEO}
 * </p>
 * <p>
 * Description: Promote action type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2019 2:03 PM
 */

@Entity
@Table(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionTypeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.BUDGET_STRATEGY_TYPE_NULLABLE, unique = true)
	private BCcDataId promoteActionTypeId;

	@Nullable(value = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	private BCcPromoteActionTypeGroupEO promoteActionTypeGroup;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_CODE_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_CODE_NULLABLE, length = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_CODE_LENGTH)
	private String promoteActionTypeCode;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_NAME_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_NAME_NULLABLE, length = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_NAME_LENGTH)
	private String promoteActionTypeName;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.BUDGET_STRATEGY_TYPE_NULLABLE)
	@Type(type = BCcPromoteActionBudgetStrategyTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.BUDGET_STRATEGY_TYPE_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.BUDGET_STRATEGY_TYPE_NULLABLE, length = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.BUDGET_STRATEGY_TYPE_LENGTH)
	private BCnPromoteActionBudgetStrategyType promoteActionBudgetStrategyType;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.EXTERNAL_ACTION_TYPE_NULLABLE)
	@Type(type = BCcExternalActionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.EXTERNAL_ACTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.EXTERNAL_ACTION_TYPE_NULLABLE, length = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.EXTERNAL_ACTION_TYPE_LENGTH)
	private BCnExternalActionType externalActionType;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_DATA_SOURCE_TYPE_NULLABLE, length = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_DATA_SOURCE_TYPE_LENGTH)
	private BCnDataSourceType defaultDataSourceType;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_SALES_TYPE_NULLABLE)
	@Type(type = BCcPromoteActionSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_SALES_TYPE_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_SALES_TYPE_NULLABLE, length = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.DEFAULT_SALES_TYPE_LENGTH)
	private BCnPromoteActionSalesType defaultSalesType;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.IS_TOC_TEXT_BLOCK_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.IS_TOC_TEXT_BLOCK_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.IS_TOC_TEXT_BLOCK_SUPPORTED_NULLABLE)
	private boolean isTocTextBlockSupported;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcPromoteActionTypeEO}
	 */
	public BCcPromoteActionTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionTypeId();
	}

	/**
	 * @return promote action type group id
	 */
	public BCcDataId getPromoteActionTypeId() {
		return promoteActionTypeId;
	}

	/**
	 * @return the promoteActionTypeGroup
	 */
	public BCcPromoteActionTypeGroupEO getPromoteActionTypeGroup() {
		return promoteActionTypeGroup;
	}

	/**
	 * @param aPromoteActionTypeGroup the promoteActionTypeGroup
	 */
	public void setPromoteActionTypeGroup(BCcPromoteActionTypeGroupEO aPromoteActionTypeGroup) {
		promoteActionTypeGroup = aPromoteActionTypeGroup;
	}

	/**
	 * @return the promoteActionTypeCode
	 */
	public String getPromoteActionTypeCode() {
		return promoteActionTypeCode;
	}

	/**
	 * @param aPromoteActionTypeCode the promoteActionTypeCode
	 */
	public void setPromoteActionTypeCode(String aPromoteActionTypeCode) {
		promoteActionTypeCode = aPromoteActionTypeCode;
	}

	/**
	 * @return the promoteActionTypeName
	 */
	public String getPromoteActionTypeName() {
		return promoteActionTypeName;
	}

	/**
	 * @param aPromoteActionTypeName the promoteActionTypeName
	 */
	public void setPromoteActionTypeName(String aPromoteActionTypeName) {
		promoteActionTypeName = aPromoteActionTypeName;
	}

	/**
	 * @return the promoteActionBudgetStrategyType
	 */
	public BCnPromoteActionBudgetStrategyType getPromoteActionBudgetStrategyType() {
		return promoteActionBudgetStrategyType;
	}

	/**
	 * @param aPromoteActionBudgetStrategyType the promoteActionBudgetStrategyType
	 */
	public void setPromoteActionBudgetStrategyType(BCnPromoteActionBudgetStrategyType aPromoteActionBudgetStrategyType) {
		promoteActionBudgetStrategyType = aPromoteActionBudgetStrategyType;
	}

	/**
	 * @return the externalActionType
	 */
	public BCnExternalActionType getExternalActionType() {
		return externalActionType;
	}

	/**
	 * @param aExternalActionType the externalActionType
	 */
	public void setExternalActionType(BCnExternalActionType aExternalActionType) {
		externalActionType = aExternalActionType;
	}

	/**
	 * @return the defaultDataSourceType
	 */
	public BCnDataSourceType getDefaultDataSourceType() {
		return defaultDataSourceType;
	}

	/**
	 * @param aDefaultDataSourceType the defaultDataSourceType
	 */
	public void setDefaultDataSourceType(BCnDataSourceType aDefaultDataSourceType) {
		defaultDataSourceType = aDefaultDataSourceType;
	}

	/**
	 * @return the defaultSalesType
	 */
	public BCnPromoteActionSalesType getDefaultSalesType() {
		return defaultSalesType;
	}

	/**
	 * @param aDefaultSalesType the defaultSalesType
	 */
	public void setDefaultSalesType(BCnPromoteActionSalesType aDefaultSalesType) {
		defaultSalesType = aDefaultSalesType;
	}

	/**
	 * @return the tocTextBlockSupported
	 */
	public boolean isTocTextBlockSupported() {
		return isTocTextBlockSupported;
	}

	/**
	 * @param aTocTextBlockSupported the tocTextBlockSupported
	 */
	public void setTocTextBlockSupported(boolean aTocTextBlockSupported) {
		isTocTextBlockSupported = aTocTextBlockSupported;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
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
