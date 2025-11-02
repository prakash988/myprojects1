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
 * Title: {@link BCcFinancialApprovalTypeCustomerCategoryEO}
 * </p>
 * <p>
 * Description: Financial Approval Type Customer Category EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.06.2022 7:45
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalTypeCustomerCategoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalTypeCustomerCategoryId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	private BCcFinancialApprovalTypeEO financialApprovalType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategory;

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTypeCustomerCategoryId();
	}

	/**
	 * Gets financial approval type customer category id.
	 *
	 * @return the financial approval type customer category id
	 */
	public BCcDataId getFinancialApprovalTypeCustomerCategoryId() {
		return financialApprovalTypeCustomerCategoryId;
	}

	/**
	 * Gets financial approval type.
	 *
	 * @return the financial approval type
	 */
	public BCcFinancialApprovalTypeEO getFinancialApprovalType() {
		return financialApprovalType;
	}

	/**
	 * Sets financial approval type.
	 *
	 * @param aFinancialApprovalType the financial approval type
	 */
	public void setFinancialApprovalType(BCcFinancialApprovalTypeEO aFinancialApprovalType) {
		financialApprovalType = aFinancialApprovalType;
	}

	/**
	 * Gets financial approval customer category.
	 *
	 * @return the financial approval customer category
	 */
	public BCcFinancialApprovalCustomerCategoryEO getFinancialApprovalCustomerCategory() {
		return financialApprovalCustomerCategory;
	}

	/**
	 * Sets financial approval customer category.
	 *
	 * @param aFinancialApprovalCustomerCategory the financial approval customer category
	 */
	public void setFinancialApprovalCustomerCategory(BCcFinancialApprovalCustomerCategoryEO aFinancialApprovalCustomerCategory) {
		financialApprovalCustomerCategory = aFinancialApprovalCustomerCategory;
	}
}
