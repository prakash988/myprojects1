package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalAuthorizationEO}
 * </p>
 * <p>
 * Description: Customer payment term approval authorization EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.04.2023 10:36
 */
@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPaymentTermApprovalAuthorizationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_NULLABLE, unique = true)
	private BCcDataId customerPaymentTermApprovalAuthorizationId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_NULLABLE)
	private BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroup;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	private BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroup;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	@Type(type = BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	private BCnCustomerPaymentTermApprovalAuthorizationState authorizationState;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * {@link BCcCustomerPaymentTermApprovalAuthorizationEO}
	 */
	public BCcCustomerPaymentTermApprovalAuthorizationEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPaymentTermApprovalAuthorizationId();
	}

	/**
	 * Gets customer payment term approval authorization id.
	 *
	 * @return the customer payment term approval authorization id
	 */
	public BCcDataId getCustomerPaymentTermApprovalAuthorizationId() {
		return customerPaymentTermApprovalAuthorizationId;
	}

	/**
	 * Gets customer payment term approval authorization ranking group.
	 *
	 * @return the customer payment term approval authorization ranking group
	 */
	public BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO getCustomerPaymentTermApprovalAuthorizationRankingGroup() {
		return customerPaymentTermApprovalAuthorizationRankingGroup;
	}

	/**
	 * Sets customer payment term approval authorization ranking group.
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationRankingGroup the customer payment term approval authorization ranking group
	 */
	public void setCustomerPaymentTermApprovalAuthorizationRankingGroup(BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO aCustomerPaymentTermApprovalAuthorizationRankingGroup) {
		customerPaymentTermApprovalAuthorizationRankingGroup = aCustomerPaymentTermApprovalAuthorizationRankingGroup;
	}

	/**
	 * Gets payment term approval authorization group.
	 *
	 * @return the payment term approval authorization group
	 */
	public BCcPaymentTermApprovalAuthorizationGroupEO getPaymentTermApprovalAuthorizationGroup() {
		return paymentTermApprovalAuthorizationGroup;
	}

	/**
	 * Sets payment term approval authorization group.
	 *
	 * @param aPaymentTermApprovalAuthorizationGroup the payment term approval authorization group
	 */
	public void setPaymentTermApprovalAuthorizationGroup(BCcPaymentTermApprovalAuthorizationGroupEO aPaymentTermApprovalAuthorizationGroup) {
		paymentTermApprovalAuthorizationGroup = aPaymentTermApprovalAuthorizationGroup;
	}

	/**
	 * Gets authorization state.
	 *
	 * @return theuthorization state
	 */
	public BCnCustomerPaymentTermApprovalAuthorizationState getAuthorizationState() {
		return authorizationState;
	}

	/**
	 * Sets authorization state.
	 *
	 * @param aAuthorizationState the authorization state
	 */
	public void setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState aAuthorizationState) {
		authorizationState = aAuthorizationState;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Sets comment.
	 *
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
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
}
