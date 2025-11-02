package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCustomerContractAdvertisingSubsidyDataITO}</p>
 * <p>Description: The customer contract advertising subsidy data ITO</p>
 * <p>Copyright: Copyright (c) 2016 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 4. 1. 2016 15:15:06
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerContractAdvertisingSubsidyDataITO extends BCiInputDataObject {

	/**
	 * @return Indicates whether there is supported advertising subsidy
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	boolean isAdvertisingSubsidy();

	/**
	 * @return Type of the advertising subsidy
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_TYPE_NULLABLE)
	BCnCustomerContractAdvertisingSubsidyType getAdvertisingSubsidyType();

	/**
	 * @return Type of the advertising subsidy
	 */
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_LENGTH)
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_NULLABLE)
	String getDealerNumberForCustomer();

	/**
	 * @return Type of the advertising subsidy assignment
	 */
	@Nullable(value = true)
	BCnCustomerContractAdvertisingSubsidyAssignmentType getAdvertisingSubsidyAssignmentType();

	/**
	 * @return the global advertising subsidy
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.GLOBAL_ADVERTISING_SUBSIDY_NULLABLE)
	BigDecimal getGlobalAdvertisingSubsidy();

	/**
	 * @return the list of advertising subsidy steps. The list has to contain at least one step in
	 *         case of assignment type is
	 *         {@link BCnCustomerContractAdvertisingSubsidyAssignmentType#APPLICATION_DEPENDENT_STEPS}
	 *         . Otherwise the list has to be empty.
	 */
	@Valid
	@Nullable(value = true)
	List<BCiCustomerContractAdvertisingSubsidyITO> getAdvertisingSubsidyList();
	
}
