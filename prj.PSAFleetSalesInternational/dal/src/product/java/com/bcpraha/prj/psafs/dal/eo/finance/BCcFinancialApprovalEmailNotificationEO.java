package com.bcpraha.prj.psafs.dal.eo.finance;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationEO}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2022 16:03
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalEmailNotificationEO extends BCcCommonPersistentEO implements BCiMarketDependentEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalEmailNotificationId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroup;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategory;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE)
	private BCcFinancialApprovalCarSegmentEO financialApprovalCarSegment;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_BUYBACK_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_BUYBACK_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_BUYBACK_NULLABLE)
	private Boolean isBuyback;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_F2M_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_F2M_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_F2M_NULLABLE)
	private Boolean isF2m;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	private Boolean isConfidential;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.COMMENT_NULLABLE)
	private String comment;

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationEO}
	 */
	public BCcFinancialApprovalEmailNotificationEO() {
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
	 * @return the financialApprovalAuthorizationGroup
	 */
	public BCcFinancialApprovalAuthorizationGroupEO getFinancialApprovalAuthorizationGroup() {
		return financialApprovalAuthorizationGroup;
	}

	/**
	 * @param aFinancialApprovalAuthorizationGroup the financialApprovalAuthorizationGroup
	 */
	public void setFinancialApprovalAuthorizationGroup(BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroup) {
		financialApprovalAuthorizationGroup = aFinancialApprovalAuthorizationGroup;
	}

	/**
	 * @return the market
	 */
	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the mandant
	 */
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @param aMandant the mandant
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the financialApprovalCustomerCategory
	 */
	public BCcFinancialApprovalCustomerCategoryEO getFinancialApprovalCustomerCategory() {
		return financialApprovalCustomerCategory;
	}

	/**
	 * @param aFinancialApprovalCustomerCategory the financialApprovalCustomerCategory
	 */
	public void setFinancialApprovalCustomerCategory(BCcFinancialApprovalCustomerCategoryEO aFinancialApprovalCustomerCategory) {
		financialApprovalCustomerCategory = aFinancialApprovalCustomerCategory;
	}

	/**
	 * @return the financialApprovalCarSegment
	 */
	public BCcFinancialApprovalCarSegmentEO getFinancialApprovalCarSegment() {
		return financialApprovalCarSegment;
	}

	/**
	 * @param aFinancialApprovalCarSegment the financialApprovalCarSegment
	 */
	public void setFinancialApprovalCarSegment(BCcFinancialApprovalCarSegmentEO aFinancialApprovalCarSegment) {
		financialApprovalCarSegment = aFinancialApprovalCarSegment;
	}

	/**
	 * @return the buyback
	 */
	public Boolean getBuyback() {
		return isBuyback;
	}

	/**
	 * @param aBuyback the buyback
	 */
	public void setBuyback(Boolean aBuyback) {
		isBuyback = aBuyback;
	}

	/**
	 * @return the f2m
	 */
	public Boolean getF2m() {
		return isF2m;
	}

	/**
	 * @param aF2m the f2m
	 */
	public void setF2m(Boolean aF2m) {
		isF2m = aF2m;
	}

	/**
	 * @return the confidential
	 */
	public Boolean getConfidential() {
		return isConfidential;
	}

	/**
	 * @param aConfidential the confidential
	 */
	public void setConfidential(Boolean aConfidential) {
		isConfidential = aConfidential;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}
}
