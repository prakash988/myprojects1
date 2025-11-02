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
 * Title: {@link BCcFinancialApprovalCustomerCategoryEO}
 * </p>
 * <p>
 * Description: financial approval customer category
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 07.06.2022 16:09
 */
@Entity
@Table(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalCustomerCategoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalCustomerCategoryId;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH, insertable = false, updatable = false)
	private String customerCategoryName;

	/**
	 * Constructs {@link BCcFinancialApprovalCustomerCategoryEO}
	 */
	public BCcFinancialApprovalCustomerCategoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalCustomerCategoryId();
	}

	/**
	 * @return the financial approval customer category identifier
	 */
	public BCcDataId getFinancialApprovalCustomerCategoryId() {
		return financialApprovalCustomerCategoryId;
	}

	/**
	 * @return the customer category code
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @param aCustomerCategoryCode the customer category code
	 */
	public void setCustomerCategoryCode(String aCustomerCategoryCode) {
		customerCategoryCode = aCustomerCategoryCode;
	}

	/**
	 * @return the customer category name
	 */
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @param aCustomerCategoryName the customer category name
	 */
	public void setCustomerCategoryName(String aCustomerCategoryName) {
		customerCategoryName = aCustomerCategoryName;
	}
}
