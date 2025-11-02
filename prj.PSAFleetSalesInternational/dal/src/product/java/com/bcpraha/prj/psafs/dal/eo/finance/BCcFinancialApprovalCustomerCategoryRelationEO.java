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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalCustomerCategoryRelationEO}
 * </p>
 * <p>
 * Description: Financial Approval Customer Category Relation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.06.2022 10:10
 */
@Entity
@Table(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalCustomerCategoryRelationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ID_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalCustomerCategoryRelationId;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategory;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	private BCcCustomerBusinessTypeEO customerBusinessType;

	/**
	 * Constructs {@link BCcFinancialApprovalCustomerCategoryRelationEO}
	 */
	public BCcFinancialApprovalCustomerCategoryRelationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalCustomerCategoryRelationId();
	}

	/**
	 * @return the financialApprovalCustomerCategoryRelationId
	 */
	public BCcDataId getFinancialApprovalCustomerCategoryRelationId() {
		return financialApprovalCustomerCategoryRelationId;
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
	 * @return the customerBusinessType
	 */
	public BCcCustomerBusinessTypeEO getCustomerBusinessType() {
		return customerBusinessType;
	}

	/**
	 * @param aCustomerBusinessType the customerBusinessType
	 */
	public void setCustomerBusinessType(BCcCustomerBusinessTypeEO aCustomerBusinessType) {
		customerBusinessType = aCustomerBusinessType;
	}
}
