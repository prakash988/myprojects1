package com.bcpraha.prj.sdbp.dal.eo.planning;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningSheetCustomerCategoryContextEO}
 * </p>
 * <p>
 * Description: Planning sheet customer category context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 5:10 PM
 */
@Entity
@Table(name = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningSheetCustomerCategoryContextEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PS_CC_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PS_CC_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PS_CC_CONTEXT_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetCustomerCategoryContextId;

	@Nullable(BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO planningSheet;

	@Nullable(BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PLANNING_CUSTOMER_CATEGORY_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PLANNING_CUSTOMER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CC_CONTEXT_ENTITY.PLANNING_CUSTOMER_CATEGORY_NULLABLE)
	private boolean planningCustomerCategory;

	/**
	 * Constructs {@link BCcPlanningSheetCustomerCategoryContextEO}
	 */
	public BCcPlanningSheetCustomerCategoryContextEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetCustomerCategoryContextId();
	}

	/**
	 * @return the planningSheetCommentId
	 */
	public BCcDataId getPlanningSheetCustomerCategoryContextId() {
		return planningSheetCustomerCategoryContextId;
	}

	/**
	 * @return the planningSheetId
	 */
	public BCcDataId getPlanningSheetId() {
		if (planningSheet == null) {
			return null;
		}
		else {
			return planningSheet.getPlanningSheetId();
		}
	}

	/**
	 * @return the planningSheet
	 */
	public BCcPlanningSheetEO getPlanningSheet() {
		return planningSheet;
	}

	/**
	 * @param aPlanningSheet the planningSheet to set
	 */
	public void setPlanningSheet(BCcPlanningSheetEO aPlanningSheet) {
		planningSheet = aPlanningSheet;
	}

	/**
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @param aCustomerCategory the customerCategory to set
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the planningCustomerCategory
	 */
	public boolean isPlanningCustomerCategory() {
		return planningCustomerCategory;
	}

	/**
	 * @param aPlanningCustomerCategory the planningCustomerCategory to set
	 */
	public void setPlanningCustomerCategory(boolean aPlanningCustomerCategory) {
		planningCustomerCategory = aPlanningCustomerCategory;
	}
}
