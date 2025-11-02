package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractAdvertisingSubsidyTO}
 * </p>
 * <p>
 * Description: The customer contract advertising subsidy TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13. 10. 2015 9:31:12
 * @version $Rev$
 */
public interface BCiCustomerContractAdvertisingSubsidyTO {

	/**
	 * @return the identification of the customer contract advertising subsidy step
	 */
	@NotNull
	String getCustomerContractAdvertisingSubsidyIdent();

	/**
	 * @return the application "from" value
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_FROM_NULLABLE)
	@Min(value = 1)
	@Max(value = 999999)
	Integer getApplicationFrom();

	/**
	 * @return the application "to" value
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_TO_NULLABLE)
	@Min(value = 1)
	@Max(value = 999999)
	Integer getApplicationTo();

	/**
	 * @return the advertising subsidy value
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	BigDecimal getAdvertisingSubsidy();

}
