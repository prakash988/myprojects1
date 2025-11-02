package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoCodeSubSubChannelOTO}
 * </p>
 * <p>
 * Description: promo code sub sub channel OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 09.05.2023 10:46
 */
@PlTO
public interface BCiPromoCodeSubSubChannelOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return active flag
	 */
	boolean isActive();
}
