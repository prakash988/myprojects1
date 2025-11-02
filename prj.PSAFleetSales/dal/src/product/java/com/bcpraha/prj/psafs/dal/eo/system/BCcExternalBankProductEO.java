package com.bcpraha.prj.psafs.dal.eo.system;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalBankProductDeletionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalBankProductDeletionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalBankProductEO}
 * </p>
 * <p>
 * Description: External bank product EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 22 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalBankProductEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.EXTERNAL_BANK_PRODUCT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.EXTERNAL_BANK_PRODUCT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.EXTERNAL_BANK_PRODUCT_ID_NULLABLE, unique = true)
	private BCcDataId externalBankProductId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NUMBER_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NUMBER_LENGTH)
	private String bankProductNumber;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_CODE_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_CODE_LENGTH)
	private String bankProductCode;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NAME_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NAME_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NAME_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NAME_LENGTH)
	private String bankProductName;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CAMPAIGN_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CAMPAIGN_NAME_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CAMPAIGN_NAME_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CAMPAIGN_NAME_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CAMPAIGN_NAME_LENGTH)
	private String campaignName;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPES_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPES_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPES_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPES_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPES_LENGTH)
	private String customerContractUsageTypes;

	@Transient
	private Set<String> customerContractUsageTypeSet;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.VIN_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.VIN_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.VIN_LENGTH)
	private String vin;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.REQUEST_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.REQUEST_DATE_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.REQUEST_DATE_NULLABLE)
	private Date requestDate;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.AMOUNT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.AMOUNT_NULLABLE)
	private BigDecimal amount;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.INVOICE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.INVOICE_DATE_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.INVOICE_DATE_NULLABLE)
	private Date invoiceDate;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.UPDATE_ENABLED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.UPDATE_ENABLED_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.UPDATE_ENABLED_NULLABLE)
	private boolean updateEnabled;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.DELETED_NULLABLE)
	private boolean deleted;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_DELETION_TYPE_NULLABLE)
	@Type(type = BCcExternalBankProductDeletionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_DELETION_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_DELETION_TYPE_NULLABLE)
	private BCnExternalBankProductDeletionType bankProductDeletionType;

	/**
	 * Constructs {@link BCcExternalBankProductEO}
	 */
	public BCcExternalBankProductEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalBankProductId();
	}

	/**
	 * @return the externalBankProductId
	 */
	public BCcDataId getExternalBankProductId() {
		return externalBankProductId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandant.getMandantId();
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the bankProductNumber
	 */
	public String getBankProductNumber() {
		return bankProductNumber;
	}

	/**
	 * @param aBankProductNumber the bankProductNumber
	 */
	public void setBankProductNumber(String aBankProductNumber) {
		bankProductNumber = aBankProductNumber;
	}

	/**
	 * @return the bankProductCode
	 */
	public String getBankProductCode() {
		return bankProductCode;
	}

	/**
	 * @param aBankProductCode the bankProductCode
	 */
	public void setBankProductCode(String aBankProductCode) {
		bankProductCode = aBankProductCode;
	}

	/**
	 * @return the bankProductName
	 */
	public String getBankProductName() {
		return bankProductName;
	}

	/**
	 * @param aBankProductName the bankProductName
	 */
	public void setBankProductName(String aBankProductName) {
		bankProductName = aBankProductName;
	}

	/**
	 * @return the campaignName
	 */
	public String getCampaignName() {
		return campaignName;
	}

	/**
	 * @param aCampaignName the campaignName
	 */
	public void setCampaignName(String aCampaignName) {
		campaignName = aCampaignName;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the customerContractUsageTypes
	 */
	public String getCustomerContractUsageTypes() {
		return customerContractUsageTypes;
	}

	/**
	 * @param aCustomerContractUsageTypes the customerContractUsageTypes
	 */
	public void setCustomerContractUsageTypes(String aCustomerContractUsageTypes) {
		customerContractUsageTypes = aCustomerContractUsageTypes;
		customerContractUsageTypeSet = null;
	}

	/**
	 * @return customer contract usage type set
	 */
	public Set<String> getCustomerContractUsageTypeSet() {
		if (customerContractUsageTypeSet == null) {
			customerContractUsageTypeSet = createCustomerContractUsageTypeSet(customerContractUsageTypes);
		}
		return customerContractUsageTypeSet;
	}

	private Set<String> createCustomerContractUsageTypeSet(String aCustomerContractUsageTypes) {

		if (aCustomerContractUsageTypes == null) {
			return Collections.emptySet();
		}
		String s = aCustomerContractUsageTypes.replaceAll("\\s", "");
		String[] customerContractUsageTypes = s.split(",");

		return new HashSet<>(Arrays.asList(customerContractUsageTypes));
	}

	/**
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @param aVin the vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @return the requestDate
	 */
	public Date getRequestDate() {
		return requestDate;
	}

	/**
	 * @param aRequestDate the requestDate
	 */
	public void setRequestDate(Date aRequestDate) {
		requestDate = aRequestDate;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param aAmount the amount
	 */
	public void setAmount(BigDecimal aAmount) {
		amount = aAmount;
	}

	/**
	 * @return the invoiceDate
	 */
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @param aInvoiceDate the invoiceDate
	 */
	public void setInvoiceDate(Date aInvoiceDate) {
		invoiceDate = aInvoiceDate;
	}

	/**
	 * @return is update enabled
	 */
	public boolean isUpdateEnabled() {
		return updateEnabled;
	}

	/**
	 * @param aUpdateEnabled is update enabled
	 */
	public void setUpdateEnabled(boolean aUpdateEnabled) {
		updateEnabled = aUpdateEnabled;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return deleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		deleted = aDeleted;
	}

	/**
	 * @return the bankProductDeletionType
	 */
	public BCnExternalBankProductDeletionType getBankProductDeletionType() {
		return bankProductDeletionType;
	}

	/**
	 * @param aBankProductDeletionType the bankProductDeletionType
	 */
	public void setBankProductDeletionType(BCnExternalBankProductDeletionType aBankProductDeletionType) {
		bankProductDeletionType = aBankProductDeletionType;
	}
}
