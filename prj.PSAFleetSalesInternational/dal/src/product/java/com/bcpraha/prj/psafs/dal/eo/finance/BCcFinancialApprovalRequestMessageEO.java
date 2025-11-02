package com.bcpraha.prj.psafs.dal.eo.finance;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestMessageEO}
 * </p>
 * <p>
 * Description: financial approval request message
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 14:44
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalRequestMessageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalRequestMessageId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	private BCcFinancialApprovalRequestEO financialApprovalRequest;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.MESSAGE_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.MESSAGE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.MESSAGE_NULLABLE)
	private String message;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_AUTHORIZATION_GROUP_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_AUTHORIZATION_GROUP_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_AUTHORIZATION_GROUP_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_AUTHORIZATION_GROUP_NULLABLE)
	private BCcFinancialApprovalAuthorizationGroupEO createdByAuthorizationGroup;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_EO.FINANCIAL_APPROVAL_REQUEST_MESSAGE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalRequestMessageDocumentEO> financialApprovalRequestMessageDocumentCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcFinancialApprovalRequestMessageEO}
	 */
	public BCcFinancialApprovalRequestMessageEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalRequestMessageId();
	}

	/**
	 * @return financial approval request message id
	 */
	public BCcDataId getFinancialApprovalRequestMessageId() {
		return financialApprovalRequestMessageId;
	}

	/**
	 * @return financial approval request
	 */
	public BCcFinancialApprovalRequestEO getFinancialApprovalRequest() {
		return financialApprovalRequest;
	}

	/**
	 * @param aFinancialApprovalRequest financial approval request
	 */
	public void setFinancialApprovalRequest(BCcFinancialApprovalRequestEO aFinancialApprovalRequest) {
		financialApprovalRequest = aFinancialApprovalRequest;
	}

	/**
	 * @return message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param aMessage message
	 */
	public void setMessage(String aMessage) {
		message = aMessage;
	}

	/**
	 * @return created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the createdByAuthorizationGroup
	 */
	public BCcFinancialApprovalAuthorizationGroupEO getCreatedByAuthorizationGroup() {
		return createdByAuthorizationGroup;
	}

	/**
	 * @param aCreatedByAuthorizationGroup the createdByAuthorizationGroup
	 */
	public void setCreatedByAuthorizationGroup(BCcFinancialApprovalAuthorizationGroupEO aCreatedByAuthorizationGroup) {
		createdByAuthorizationGroup = aCreatedByAuthorizationGroup;
	}

	/**
	 * @return financialApprovalRequestMessageDocumentCollection
	 */
	public Collection<BCcFinancialApprovalRequestMessageDocumentEO> getFinancialApprovalRequestMessageDocumentCollection() {
		return financialApprovalRequestMessageDocumentCollection;
	}
}
