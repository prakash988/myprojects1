package com.bcpraha.prj.psafs.dal.eo.customer;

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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO}
 * </p>
 * <p>
 * Description: Customer payment term approval authorization ranking group EO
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
@Table(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId customerPaymentTermApprovalAuthorizationRankingGroupId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_NULLABLE)
	private BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItem;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.RANKING_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.RANKING_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.RANKING_NULLABLE)
	private Integer ranking;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	@Type(type = BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.AUTHORIZATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	private BCnCustomerPaymentTermApprovalAuthorizationState authorizationState;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.VALIDATION_STARTED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.VALIDATION_STARTED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.VALIDATION_STARTED_AT_NULLABLE)
	private Date validationStartedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.VALIDATION_FINISHED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.VALIDATION_FINISHED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY.VALIDATION_FINISHED_AT_NULLABLE)
	private Date validationFinishedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_EO.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_RANKING_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerPaymentTermApprovalAuthorizationEO> customerPaymentTermApprovalAuthorizationCollection = new ArrayList<>();

	/**
	 * {@link BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO}
	 */
	public BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPaymentTermApprovalAuthorizationRankingGroupId();
	}

	/**
	 * Gets customer payment term approval authorization ranking group id.
	 *
	 * @return the customer payment term approval authorization ranking group id
	 */
	public BCcDataId getCustomerPaymentTermApprovalAuthorizationRankingGroupId() {
		return customerPaymentTermApprovalAuthorizationRankingGroupId;
	}

	/**
	 * Gets customer payment term approval item.
	 *
	 * @return the customer payment term approval item
	 */
	public BCcCustomerPaymentTermApprovalItemEO getCustomerPaymentTermApprovalItem() {
		return customerPaymentTermApprovalItem;
	}

	/**
	 * Sets customer payment term approval item.
	 *
	 * @param aCustomerPaymentTermApprovalItem the customer payment term approval item
	 */
	public void setCustomerPaymentTermApprovalItem(BCcCustomerPaymentTermApprovalItemEO aCustomerPaymentTermApprovalItem) {
		customerPaymentTermApprovalItem = aCustomerPaymentTermApprovalItem;
	}

	/**
	 * Gets ranking.
	 *
	 * @return the ranking
	 */
	public Integer getRanking() {
		return ranking;
	}

	/**
	 * Sets ranking.
	 *
	 * @param aRanking the ranking
	 */
	public void setRanking(Integer aRanking) {
		ranking = aRanking;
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
	 * Gets validation started at.
	 *
	 * @return the validation started at
	 */
	public Date getValidationStartedAt() {
		return validationStartedAt;
	}

	/**
	 * Sets validation started at.
	 *
	 * @param aValidationStartedAt the validation started at
	 */
	public void setValidationStartedAt(Date aValidationStartedAt) {
		validationStartedAt = aValidationStartedAt;
	}

	/**
	 * Gets validation finished at.
	 *
	 * @return the validation finished at
	 */
	public Date getValidationFinishedAt() {
		return validationFinishedAt;
	}

	/**
	 * Sets validation finished at.
	 *
	 * @param aValidationFinishedAt the validation finished at
	 */
	public void setValidationFinishedAt(Date aValidationFinishedAt) {
		validationFinishedAt = aValidationFinishedAt;
	}

	/**
	 * @return customer payment term approval authorization list
	 */
	public Collection<BCcCustomerPaymentTermApprovalAuthorizationEO> getCustomerPaymentTermApprovalAuthorizationCollection() {
		return customerPaymentTermApprovalAuthorizationCollection;
	}
}
