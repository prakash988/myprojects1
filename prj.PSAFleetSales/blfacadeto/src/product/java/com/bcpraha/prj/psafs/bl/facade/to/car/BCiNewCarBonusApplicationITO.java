package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewCarBonusApplicationITO}
 * </p>
 * <p>
 * Description: New car bonus application ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 3. 2014 15:31:34
 */
@PlTO
public interface BCiNewCarBonusApplicationITO extends BCiCarBonusApplicationITO {

	/**
	 * @return identifier of the customer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

}
