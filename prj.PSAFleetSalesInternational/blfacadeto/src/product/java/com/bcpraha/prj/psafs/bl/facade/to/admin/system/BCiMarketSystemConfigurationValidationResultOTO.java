package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationValidationResultOTO}
 * </p>
 * <p>
 * Description: Market system configuration validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.09.2024 13:25
 */
@PlTO
public interface BCiMarketSystemConfigurationValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is customer protocol mass creation supported
	 */
	boolean isMultiMandantProtocolCreationSupported();

	/**
	 * @return is default discount generated in protocol solicitation
	 */
	boolean isDefaultDiscountGeneratedInProtocolSolicitation();

	/* Field permissions */

	/**
	 * @return is customer protocol mass creation supported field permission level
	 */
	BCnPermissionLevel getIsMultiMandantProtocolCreationSupportedFieldPermissionLevel();

	/**
	 * @return is default discount generated in protocol solicitation field permission level
	 */
	BCnPermissionLevel getIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel();
}
