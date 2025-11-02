package com.bcpraha.prj.psafs.dal.eo.finance;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalPropertyTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalPropertyEO}
 * </p>
 * <p>
 * Description: Financial approval property
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.03.2023 9:48
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalPropertyEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.FINANCIAL_APPROVAL_PROPERTY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.FINANCIAL_APPROVAL_PROPERTY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.FINANCIAL_APPROVAL_PROPERTY_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalPropertyId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.PROPERTY_CODE_NULLABLE)
	@Type(type = BCcFinancialApprovalPropertyTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.PROPERTY_CODE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.PROPERTY_CODE_NULLABLE)
	private BCnFinancialApprovalPropertyType propertyCode;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.INTEGER_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.INTEGER_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.INTEGER_VALUE_NULLABLE)
	private Integer integerValue;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.DECIMAL_VALUE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.DECIMAL_VALUE_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.DECIMAL_VALUE_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.DECIMAL_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.DECIMAL_VALUE_NULLABLE)
	private BigDecimal decimalValue;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.STRING_VALUE_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.STRING_VALUE_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.STRING_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.STRING_VALUE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.STRING_VALUE_LENGTH)
	private String stringValue;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.LOGICAL_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.LOGICAL_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY.LOGICAL_VALUE_NULLABLE)
	private Boolean logicalValue;

	/**
	 * Constructs {@link BCcFinancialApprovalPropertyEO}
	 */
	public BCcFinancialApprovalPropertyEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalPropertyId();
	}

	/**
	 * @return the financialApprovalPropertyId
	 */
	public BCcDataId getFinancialApprovalPropertyId() {
		return financialApprovalPropertyId;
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
	 * @return the propertyCode
	 */
	public BCnFinancialApprovalPropertyType getPropertyCode() {
		return propertyCode;
	}

	/**
	 * @param aPropertyCode the propertyCode
	 */
	public void setPropertyCode(BCnFinancialApprovalPropertyType aPropertyCode) {
		propertyCode = aPropertyCode;
	}

	/**
	 * @return the integerValue
	 */
	public Integer getIntegerValue() {
		return integerValue;
	}

	/**
	 * @param aIntegerValue the integerValue
	 */
	public void setIntegerValue(Integer aIntegerValue) {
		integerValue = aIntegerValue;
	}

	/**
	 * @return the decimalValue
	 */
	public BigDecimal getDecimalValue() {
		return decimalValue;
	}

	/**
	 * @param aDecimalValue the decimalValue
	 */
	public void setDecimalValue(BigDecimal aDecimalValue) {
		decimalValue = aDecimalValue;
	}

	/**
	 * @return the stringValue
	 */
	public String getStringValue() {
		return stringValue;
	}

	/**
	 * @param aStringValue the stringValue
	 */
	public void setStringValue(String aStringValue) {
		stringValue = aStringValue;
	}

	/**
	 * @return the logicalValue
	 */
	public Boolean getLogicalValue() {
		return logicalValue;
	}

	/**
	 * @param aLogicalValue the logicalValue
	 */
	public void setLogicalValue(Boolean aLogicalValue) {
		logicalValue = aLogicalValue;
	}

}
