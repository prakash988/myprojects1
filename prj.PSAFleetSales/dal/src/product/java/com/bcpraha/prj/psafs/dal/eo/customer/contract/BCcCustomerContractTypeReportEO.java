package com.bcpraha.prj.psafs.dal.eo.customer.contract;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractReportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractReportTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractTypeReportEO}
 * </p>
 * <p>
 * Description: Customer contract type report EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 131 $
 * @date 30.5.2018 17:32:58
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractTypeReportEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_REPORT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_REPORT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_REPORT_ID_NULLABLE, unique = true)
	private BCcDataId customerContractTypeReportId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	private BCcCustomerContractTypeEO customerContractType;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.REPORT_TYPE_NULLABLE)
	@Type(type = BCcCustomerContractReportTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.REPORT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.REPORT_TYPE_NULLABLE)
	private BCnCustomerContractReportType reportType;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ALIAS_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ALIAS_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ALIAS_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ALIAS_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.CONTRACT_TYPE_ALIAS_LENGTH)
	private String customerContractTypeAlias;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.DISCOUNT_VALUE_ALIAS_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.DISCOUNT_VALUE_ALIAS_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.DISCOUNT_VALUE_ALIAS_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.DISCOUNT_VALUE_ALIAS_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.DISCOUNT_VALUE_ALIAS_LENGTH)
	private String discountValueAlias;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.IS_INTERNAL_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.IS_INTERNAL_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_REPORT_ENTITY.IS_INTERNAL_NULLABLE)
	private boolean isInternal;

	/**
	 * Constructs {@link BCcCustomerContractTypeReportEO}
	 */
	public BCcCustomerContractTypeReportEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractTypeReportId();
	}

	/**
	 * @return the customerContractTypeReportId
	 */
	public BCcDataId getCustomerContractTypeReportId() {
		return customerContractTypeReportId;
	}

	/**
	 * @return the customerContractType
	 */
	public BCcCustomerContractTypeEO getCustomerContractType() {
		return customerContractType;
	}

	/**
	 * @param aCustomerContractType the customerContractType to set
	 */
	public void setCustomerContractType(BCcCustomerContractTypeEO aCustomerContractType) {
		customerContractType = aCustomerContractType;
	}

	/**
	 * @return the report type
	 */
	public BCnCustomerContractReportType getReportType() {
		return reportType;
	}

	/**
	 * @param aReportType the report type
	 */
	public void setReportType(BCnCustomerContractReportType aReportType) {
		reportType = aReportType;
	}

	/**
	 * @return the customer contract type alias
	 */
	public String getCustomerContractTypeAlias() {
		return customerContractTypeAlias;
	}

	/**
	 * @param aCustomerContractTypeAlias the customer contract type alias
	 */
	public void setCustomerContractTypeAlias(String aCustomerContractTypeAlias) {
		customerContractTypeAlias = aCustomerContractTypeAlias;
	}

	/**
	 * @return the discount value alias
	 */
	public String getDiscountValueAlias() {
		return discountValueAlias;
	}

	/**
	 * @param aDiscountValueAlias the discount value alias
	 */
	public void setDiscountValueAlias(String aDiscountValueAlias) {
		discountValueAlias = aDiscountValueAlias;
	}

	/**
	 * @return isInternal flag
	 */
	public boolean isInternal() {
		return isInternal;
	}

	/**
	 * @param aInternal isInternal flag
	 */
	public void setInternal(boolean aInternal) {
		isInternal = aInternal;
	}
}
