package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerContractEmployeeCertificateITO}
 * </p>
 * <p>
 * Description: Changed customer contract employee certificate ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 4. 12. 2015 7:43:33
 * @version $Rev$
 */
@PlTO
public interface BCiChangedCustomerContractEmployeeCertificateITO extends BCiCustomerContractEmployeeCertificateITO, BCiVersionable {

	/**
	 * @return the identifier of the customer contract employee certificate
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_NULLABLE)
	BCcDataId getCustomerContractEmployeeCertificateId();

	/**
	 * @return the "is used" flag
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.IS_USED_NULLABLE)
	Boolean getIsUsed();

}
