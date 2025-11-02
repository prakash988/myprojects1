package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractITO}
 * </p>
 * <p>
 * Description: Customer contract ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 10. 1. 2014 15:25:41
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractITO extends BCiCustomerContractAdvertisingSubsidyDataITO, BCiInputDataObject {

	/**
	 * @return the start date of the contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the start date of the contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the identifier of the contract type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	BCcDataId getContractTypeId();

	/**
	 * @return the contract state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_NULLABLE)
	BCnCustomerContractState getContractState();

	/**
	 * @return the contract extension type
	 */
	@Nullable(true)
	BCnCustomerContractExtensionType getContractExtensionType();

	/**
	 * @return the responsible user role
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.RESPONSIBLE_USER_ROLE_DEF_ID_NULLABLE)
	BCnUserRole getResponsibleUserRole();

	/**
	 * @return the contract comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the contract internal comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.INTERNAL_COMMENT_NULLABLE)
	String getInternalComment();

	/**
	 * @return Indicates whether the certificate for subsidiaries exists
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.CERTIFICATE_SUBSIDIARIES_NULLABLE)
	boolean isCertificateSubsidiaries();

	/**
	 * @return Indicates whether the certificate for employee exists
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.CERTIFICATE_EMPLOYEE_NULLABLE)
	boolean isCertificateEmployee();

	/**
	 * @return Indicates whether there is generated appendix A
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.APPENDIX_A_NULLABLE)
	boolean isAppendixA();

	/**
	 * @return the maximal number of employee certificates that could be generated
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.MAX_EMPLOYEE_CERTIFICATES_NULLABLE)
	Integer getMaximalEmployeeCertificateCount();

	/*
	 * Advertising subsidy data is part of the composite {@link
	 * BCiCustomerContractAdvertisingSubsidyDataITO}
	 */

	/**
	 * @return the list of customer contract bonuses
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerContractBonusITO> getContractBonusList();

	/* Additional attributes */

	/**
	 * @return the new business customer number
	 */
	@Nullable(true)
	String getNewBusinessCustomerNumber();

}
