package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPaymentTermApprovalTypeAuthorizationEO}
 * </p>
 * <p>
 * Description: Payment term approval type authorization
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.04.2023 13:19
 */
@Entity
@Table(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
})
public class BCcPaymentTermApprovalTypeAuthorizationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_NULLABLE, unique = true)
	private BCcDataId paymentTermApprovalTypeAuthorizationId;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	private BCcPaymentTermApprovalTypeVersionEO paymentTermApprovalTypeVersion;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	private BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroup;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.RANKING_NULLABLE)
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.RANKING_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.RANKING_NULLABLE)
	private Integer ranking;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * {@link BCcPaymentTermApprovalTypeAuthorizationEO}
	 */
	public BCcPaymentTermApprovalTypeAuthorizationEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermApprovalTypeAuthorizationId();
	}

	/**
	 * Gets payment term approval type authorization id.
	 *
	 * @return the payment term approval type authorization id
	 */
	public BCcDataId getPaymentTermApprovalTypeAuthorizationId() {
		return paymentTermApprovalTypeAuthorizationId;
	}

	/**
	 * Gets payment term approval type version.
	 *
	 * @return the payment term approval type version
	 */
	public BCcPaymentTermApprovalTypeVersionEO getPaymentTermApprovalTypeVersion() {
		return paymentTermApprovalTypeVersion;
	}

	/**
	 * Sets payment term approval type version.
	 *
	 * @param aPaymentTermApprovalTypeVersion the payment term approval type version
	 */
	public void setPaymentTermApprovalTypeVersion(BCcPaymentTermApprovalTypeVersionEO aPaymentTermApprovalTypeVersion) {
		paymentTermApprovalTypeVersion = aPaymentTermApprovalTypeVersion;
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
