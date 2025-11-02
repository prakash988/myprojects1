package com.bcpraha.prj.psafs.dal.eo.finance;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalFieldTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTooltipForGridEO}
 * </p>
 * <p>
 * Description: financial approval tooltip for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.10.2022 13:58
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalTooltipForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.FINANCIAL_APPROVAL_TOOLTIP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TOOLTIP_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalTooltipId;

	@Type(type = BCcFinancialApprovalFieldTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_FIELD_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalFieldType financialApprovalFieldType;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.TOOLTIP_FIELD_NAME, insertable = false, updatable = false)
	private String tooltip;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TOOLTIP_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcFinancialApprovalTooltipForGridEO}
	 */
	public BCcFinancialApprovalTooltipForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTooltipId();
	}

	/**
	 * @return financial approval tootip id
	 */
	public BCcDataId getFinancialApprovalTooltipId() {
		return financialApprovalTooltipId;
	}

	/**
	 * @return financial approval field type
	 */
	public BCnFinancialApprovalFieldType getFinancialApprovalFieldType() {
		return financialApprovalFieldType;
	}

	/**
	 * @return tooltip
	 */
	public String getTooltip() {
		return tooltip;
	}

	/**
	 * @return created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
