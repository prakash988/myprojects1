package com.bcpraha.prj.psafs.dal.eo.finance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalEmailNotificationBuybackTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalEmailNotificationConfidentialTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalEmailNotificationF2mTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationForGridEO}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 11:23
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalEmailNotificationForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalEmailNotificationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.AUTHORIZATION_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String authorizationGroupName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String mandantCode;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.CAR_SEGMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carSegmentName;

	@Type(type = BCcFinancialApprovalEmailNotificationBuybackTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.BUYBACK_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalEmailNotificationBuybackType buyback;

	@Type(type = BCcFinancialApprovalEmailNotificationF2mTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.F2M_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalEmailNotificationF2mType f2m;

	@Type(type = BCcFinancialApprovalEmailNotificationConfidentialTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.CONFIDENTIAL_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalEmailNotificationConfidentialType confidential;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_FOR_GRID_ENTITY.COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String comment;

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationForGridEO}
	 */
	public BCcFinancialApprovalEmailNotificationForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalEmailNotificationId();
	}

	/**
	 * @return the financialApprovalEmailNotificationId
	 */
	public BCcDataId getFinancialApprovalEmailNotificationId() {
		return financialApprovalEmailNotificationId;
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
	 * @return the authorizationGroupName
	 */
	public String getAuthorizationGroupName() {
		return authorizationGroupName;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandantCode
	 */
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * @return the customerCategoryName
	 */
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @return the carSegmentName
	 */
	public String getCarSegmentName() {
		return carSegmentName;
	}

	/**
	 * @return the buyback
	 */
	public BCnFinancialApprovalEmailNotificationBuybackType getBuyback() {
		return buyback;
	}

	/**
	 * @return the f2m
	 */
	public BCnFinancialApprovalEmailNotificationF2mType getF2m() {
		return f2m;
	}

	/**
	 * @return the confidential
	 */
	public BCnFinancialApprovalEmailNotificationConfidentialType getConfidential() {
		return confidential;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}
}
