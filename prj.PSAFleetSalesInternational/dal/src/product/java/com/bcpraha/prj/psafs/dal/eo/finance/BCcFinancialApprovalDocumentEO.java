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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalDocumentOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalDocumentOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentEO}
 * </p>
 * <p>
 * Description: Financial Approval Document EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.06.2022 10:09
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalDocumentId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE)
	private BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalDocumentOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.ORIGIN_TYPE_NULLABLE)
	private BCnFinancialApprovalDocumentOriginType originType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_FINANCIAL_APPROVAL_DOCUMENT_EO.FINANCIAL_APPROVAL_DOCUMENT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalFinancialApprovalDocumentEO> externalFinancialApprovalDocumentCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcFinancialApprovalDocumentEO}
	 */
	public BCcFinancialApprovalDocumentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalDocumentId();
	}

	/**
	 * @return the financialApprovalDocumentId
	 */
	public BCcDataId getFinancialApprovalDocumentId() {
		return financialApprovalDocumentId;
	}

	/**
	 * @return the financialApproval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * @param aFinancialApproval the financialApproval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
	}

	/**
	 * @return the financialApprovalDocumentType
	 */
	public BCcFinancialApprovalDocumentTypeEO getFinancialApprovalDocumentType() {
		return financialApprovalDocumentType;
	}

	/**
	 * @param aFinancialApprovalDocumentType the financialApprovalDocumentType
	 */
	public void setFinancialApprovalDocumentType(BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentType) {
		financialApprovalDocumentType = aFinancialApprovalDocumentType;
	}

	/**
	 * @return the originType
	 */
	public BCnFinancialApprovalDocumentOriginType getOriginType() {
		return originType;
	}

	/**
	 * @param aOriginType the originType
	 */
	public void setOriginType(BCnFinancialApprovalDocumentOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument the document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return external financial approval document EOs
	 */
	public Collection<BCcExternalFinancialApprovalDocumentEO> getExternalFinancialApprovalDocumentCollection() {
		return externalFinancialApprovalDocumentCollection;
	}
}
