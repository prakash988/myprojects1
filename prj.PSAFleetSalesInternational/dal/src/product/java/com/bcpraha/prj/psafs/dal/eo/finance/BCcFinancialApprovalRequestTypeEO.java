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
 * Title: {@link BCcFinancialApprovalRequestTypeEO}
 * </p>
 * <p>
 * Description: financial approval request type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 14:24
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalRequestTypeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalRequestTypeId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_LENGTH)
	private String requestTypeName;

	/**
	 * Constructs {@link BCcFinancialApprovalRequestTypeEO}
	 */
	public BCcFinancialApprovalRequestTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalRequestTypeId();
	}

	/**
	 * @return the financialApprovalRequestTypeId
	 */
	public BCcDataId getFinancialApprovalRequestTypeId() {
		return financialApprovalRequestTypeId;
	}

	/**
	 * @return request type name
	 */
	public String getRequestTypeName() {
		return requestTypeName;
	}

	/**
	 * @param aRequestTypeName request type name
	 */
	public void setRequestTypeName(String aRequestTypeName) {
		requestTypeName = aRequestTypeName;
	}
}
