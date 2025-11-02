package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionPromoCodeKeyValueOTO}
 * </p>
 * <p>
 * Description: The promo code key value OTO (for protocol base condition)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.10.2020 13:50
 */
@PlTO
public interface BCiProtocolBaseConditionPromoCodeKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return Indicates the "default" promo code
	 */
	Boolean getIsDefault();
}
