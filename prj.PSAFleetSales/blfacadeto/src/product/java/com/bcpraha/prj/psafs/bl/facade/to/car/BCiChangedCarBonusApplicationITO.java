package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCarBonusApplicationITO}
 * </p>
 * <p>
 * Description: Changed car bonus application ITO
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
public interface BCiChangedCarBonusApplicationITO extends BCiCarBonusApplicationITO, BCiVersionable {

	/**
	 * @return car bonus application id
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	BCcDataId getCarBonusApplicationId();

}
