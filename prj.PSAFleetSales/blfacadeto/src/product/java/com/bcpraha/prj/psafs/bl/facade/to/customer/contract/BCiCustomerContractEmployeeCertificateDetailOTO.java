package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateDetailOTO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 3. 12. 2015 16:40:41
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractEmployeeCertificateDetailOTO extends BCiCustomerContractEmployeeCertificateInfoOTO, BCiVersionable {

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

	/**
	 * @return the "used" flag
	 */
	@Nullable(value = true)
	Boolean getIsUsed();

	/* Action securities */

	/**
	 * Indicates whether "customer contract employee certificate" can be modified or not
	 * 
	 * @return permission level for the "customer contract employee certificate" modification
	 */
	BCnPermissionLevel getCustomerContractEmployeeCertificateModificationPermissionLevel();

	/**
	 * Indicates whether "customer contract employee certificate" can be modified or not
	 * 
	 * @return permission level for the "customer contract employee certificate" modification
	 */
	BCnPermissionLevel getCustomerContractEmployeeCertificateDeletionPermissionLevel();

}
