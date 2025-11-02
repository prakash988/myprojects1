package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;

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
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermApprovalStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalItemEO}
 * </p>
 * <p>
 * Description: Customer payment term approval item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.04.2023 10:35
 */
@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPaymentTermApprovalItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId customerPaymentTermApprovalItemId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_NULLABLE)
	private BCcCustomerPaymentTermApprovalEO customerPaymentTermApproval;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	private BCcCustomerPaymentTermEO customerPaymentTerm;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_RELATION_TYPE_NULLABLE)
	@Type(type = BCcCustomerRelationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_RELATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_RELATION_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_RELATION_TYPE_LENGTH)
	private BCnCustomerRelationType customerRelationType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_RELATION_TYPE_NULLABLE)
	@Type(type = BCcCustomerPaymentTermApprovalStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.STATE_LENGTH)
	private BCnCustomerPaymentTermApprovalState customerPaymentTermApprovalState;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_RANKING_GROUP_EO.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_RANKING_GROUP_EO.RANKING)
	private final Collection<BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO> customerPaymentTermApprovalAuthorizationRankingGroupCollection = new ArrayList<>();

	/**
	 * {@link BCcCustomerPaymentTermApprovalItemEO}
	 */
	public BCcCustomerPaymentTermApprovalItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPaymentTermApprovalItemId();
	}

	/**
	 * Gets customer payment term approval item id.
	 *
	 * @return the customer payment term approval item id
	 */
	public BCcDataId getCustomerPaymentTermApprovalItemId() {
		return customerPaymentTermApprovalItemId;
	}

	/**
	 * Gets customer payment term approval.
	 *
	 * @return the customer payment term approval
	 */
	public BCcCustomerPaymentTermApprovalEO getCustomerPaymentTermApproval() {
		return customerPaymentTermApproval;
	}

	/**
	 * Sets customer payment term approval.
	 *
	 * @param aCustomerPaymentTermApproval the customer payment term approval
	 */
	public void setCustomerPaymentTermApproval(BCcCustomerPaymentTermApprovalEO aCustomerPaymentTermApproval) {
		customerPaymentTermApproval = aCustomerPaymentTermApproval;
	}

	/**
	 * Gets customer payment term.
	 *
	 * @return the customer payment term
	 */
	public BCcCustomerPaymentTermEO getCustomerPaymentTerm() {
		return customerPaymentTerm;
	}

	/**
	 * Sets customer payment term.
	 *
	 * @param aCustomerPaymentTerm the customer payment term
	 */
	public void setCustomerPaymentTerm(BCcCustomerPaymentTermEO aCustomerPaymentTerm) {
		customerPaymentTerm = aCustomerPaymentTerm;
	}

	/**
	 * Gets customer relation type.
	 *
	 * @return the customer relation type
	 */
	public BCnCustomerRelationType getCustomerRelationType() {
		return customerRelationType;
	}

	/**
	 * Sets customer relation type.
	 *
	 * @param aCustomerRelationType the customer relation type
	 */
	public void setCustomerRelationType(BCnCustomerRelationType aCustomerRelationType) {
		customerRelationType = aCustomerRelationType;
	}

	/**
	 * @return state
	 */
	public BCnCustomerPaymentTermApprovalState getCustomerPaymentTermApprovalState() {
		return customerPaymentTermApprovalState;
	}

	/**
	 * @param aCustomerPaymentTermApprovalState state
	 */
	public void setCustomerPaymentTermApprovalState(BCnCustomerPaymentTermApprovalState aCustomerPaymentTermApprovalState) {
		customerPaymentTermApprovalState = aCustomerPaymentTermApprovalState;
	}

	/**
	 * @return customer payment term approval authorization ranking group list
	 */
	public Collection<BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO> getCustomerPaymentTermApprovalAuthorizationRankingGroupCollection() {
		return customerPaymentTermApprovalAuthorizationRankingGroupCollection;
	}
}
