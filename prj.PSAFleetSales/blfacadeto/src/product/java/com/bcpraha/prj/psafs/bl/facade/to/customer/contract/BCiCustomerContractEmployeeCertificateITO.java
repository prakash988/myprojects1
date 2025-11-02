package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateITO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 3. 12. 2015 16:52:41
 * @version $Rev$
 */
public interface BCiCustomerContractEmployeeCertificateITO extends BCiInputDataObject {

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
	
	/**
	 * @return the street
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_LENGTH)
	String getStreet();

	/**
	 * @return the street number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NUMBER_LENGTH)
	String getStreetNumber();

	/**
	 * @return the city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CITY_LENGTH)
	String getCity();

	/**
	 * @return the zip
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ZIP_LENGTH)
	String getZip();
	
}
