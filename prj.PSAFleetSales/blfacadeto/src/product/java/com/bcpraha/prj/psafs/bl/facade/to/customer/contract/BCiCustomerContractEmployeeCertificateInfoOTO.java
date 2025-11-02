package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateInfoOTO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 3. 12. 2015 16:34:31
 * @version $Rev$
 */
public interface BCiCustomerContractEmployeeCertificateInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the customer contract employee certificate
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_NULLABLE)
	BCcDataId getCustomerContractEmployeeCertificateId();

	/**
	 * @return the certificate number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CERTIFICATE_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CERTIFICATE_NUMBER_LENGTH)
	String getCertificateNumber();

	/**
	 * @return the end date of the certificate validity
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the first name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.FIRST_NAME_LENGTH)
	String getFirstName();

	/**
	 * @return the last name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.LAST_NAME_LENGTH)
	String getLastName();

}
