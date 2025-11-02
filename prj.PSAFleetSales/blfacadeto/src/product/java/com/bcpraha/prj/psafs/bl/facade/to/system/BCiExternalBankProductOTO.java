package com.bcpraha.prj.psafs.bl.facade.to.system;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiExternalBankProductOTO}
 * </p>
 * <p>
 * Description: The external bank product OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.05.2019 10:36
 */
@PlTO
public interface BCiExternalBankProductOTO extends BCiOutputDataObject {

	/**
	 * @return the externalBankProductId
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.EXTERNAL_BANK_PRODUCT_ID_NULLABLE)
	BCcDataId getExternalBankProductId();

	/**
	 * @return the campaignName
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CAMPAIGN_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CAMPAIGN_NAME_LENGTH)
	String getCampaignName();

	/**
	 * @return the bankProductNumber
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NUMBER_LENGTH)
	String getBankProductNumber();

	/**
	 * @return the bankProductName
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.BANK_PRODUCT_NAME_LENGTH)
	String getBankProductName();

	/**
	 * @return the customerContractUsageTypes
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPES_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPES_LENGTH)
	String getCustomerContractUsageTypes();

	/**
	 * @return the vin
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.VIN_LENGTH)
	String getVin();

	/**
	 * @return the amount
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.AMOUNT_NULLABLE)
	BigDecimal getAmount();

	/**
	 * @return the invoiceDate
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_EXTERNAL_BANK_PRODUCT_ENTITY.INVOICE_DATE_NULLABLE)
	Date getInvoiceDate();

}
