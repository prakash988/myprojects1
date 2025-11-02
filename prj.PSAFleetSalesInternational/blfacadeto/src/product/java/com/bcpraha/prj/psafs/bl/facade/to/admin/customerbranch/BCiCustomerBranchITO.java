package com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerBranchITO}
 * </p>
 * <p>
 * Description: Customer branch ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:19
 */
@PlTO
public interface BCiCustomerBranchITO extends BCiInputDataObject {

	/**
	 * @return the customer branch code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_LENGTH)
	String getCustomerBranchCode();

	/**
	 * @return the customer branch name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_LENGTH)
	String getCustomerBranchName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return the customer branch externalCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.EXTERNAL_CUSTOMER_BRANCH_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.EXTERNAL_CUSTOMER_BRANCH_CODE_LENGTH)
	String getExternalCustomerBranchCode();

}
