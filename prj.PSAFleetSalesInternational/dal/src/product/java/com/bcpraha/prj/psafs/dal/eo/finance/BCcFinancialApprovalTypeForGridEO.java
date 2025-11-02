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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalTypeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeForGridEO}
 * </p>
 * <p>
 * Description: Financial Approval Type For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 26.06.2022 14:47
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalTypeForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalTypeId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String financialApprovalTypeCode;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String financialApprovalTypeName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryNames;

	@Type(type = BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.CAR_UTILIZATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalTypeCarUtilizationType carUtilizationType;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.HIGHEST_RANKING_FIELD_NAME, insertable = false, updatable = false)
	private Integer highestRanking;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.IS_USED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isUsed;

	@Type(type = BCcFinancialApprovalTypeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_TYPE_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalTypeState financialApprovalTypeState;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_TYPE_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcFinancialApprovalTypeForGridEO}
	 */
	public BCcFinancialApprovalTypeForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTypeId();
	}

	/**
	 * @return the financialApprovalTypeId
	 */
	public BCcDataId getFinancialApprovalTypeId() {
		return financialApprovalTypeId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the financialApprovalTypeCode
	 */
	public String getFinancialApprovalTypeCode() {
		return financialApprovalTypeCode;
	}

	/**
	 * @return the financialApprovalTypeName
	 */
	public String getFinancialApprovalTypeName() {
		return financialApprovalTypeName;
	}

	/**
	 * @return the customerCategoryNames
	 */
	public String getCustomerCategoryNames() {
		return customerCategoryNames;
	}

	/**
	 * @return the carUtilizationType
	 */
	public BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * @return the highestRanking
	 */
	public Integer getHighestRanking() {
		return highestRanking;
	}

	/**
	 * @return the used
	 */
	public boolean isUsed() {
		return isUsed;
	}

	/**
	 * @return the financialApprovalTypeState
	 */
	public BCnFinancialApprovalTypeState getFinancialApprovalTypeState() {
		return financialApprovalTypeState;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
