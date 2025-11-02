package com.bcpraha.prj.sdbp.bl.facade.system;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcSystemTOHelper}
 * </p>
 * <p>
 * Description: system TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.10.2023 10:06
 */
@Service
public class BCcSystemTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO OTO to fill
	 * @param aDealerEO dealer
	 * @return Filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillDealerKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcDealerEO aDealerEO) {

		fillKeyValueOTO(aKeyValueOTO, aDealerEO.getDealerId(), aDealerEO.getDealerNumber() + "(" + aDealerEO.getDealerName() + ")");

		return aKeyValueOTO;
	}
}
