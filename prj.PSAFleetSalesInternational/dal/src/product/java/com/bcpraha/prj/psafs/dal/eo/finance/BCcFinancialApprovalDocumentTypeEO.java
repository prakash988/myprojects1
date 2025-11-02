package com.bcpraha.prj.psafs.dal.eo.finance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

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
 * Title: {@link BCcFinancialApprovalDocumentTypeEO}
 * </p>
 * <p>
 * Description: Financial Approval Document Type EO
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
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalDocumentTypeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalDocumentTypeId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_LENGTH)
	private String documentTypeName;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.IS_DEAL_SHEET_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.IS_DEAL_SHEET_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_NULLABLE)
	private boolean isDealSheet;

	/**
	 * Constructs {@link BCcFinancialApprovalDocumentTypeEO}
	 */
	public BCcFinancialApprovalDocumentTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalDocumentTypeId();
	}

	/**
	 * @return the financialApprovalDocumentTypeId
	 */
	public BCcDataId getFinancialApprovalDocumentTypeId() {
		return financialApprovalDocumentTypeId;
	}

	/**
	 * @return the documentTypeName
	 */
	public String getDocumentTypeName() {
		return documentTypeName;
	}

	/**
	 * @param aDocumentTypeName the documentTypeName
	 */
	public void setDocumentTypeName(String aDocumentTypeName) {
		documentTypeName = aDocumentTypeName;
	}

	/**
	 * @return the dealSheet
	 */
	public boolean isDealSheet() {
		return isDealSheet;
	}

	/**
	 * @param aDealSheet the dealSheet
	 */
	public void setDealSheet(boolean aDealSheet) {
		isDealSheet = aDealSheet;
	}

}
