package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPromoCodeValidationResultOTO}
 * </p>
 * <p>
 * Description: Promo code validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.05.2023 8:40
 */
@PlTO
public interface BCiPromoCodeValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();



	/**
	 * @return the dynamic list of sub sub channels
	 */
	@Valid
	List<BCiPromoCodeSubSubChannelOTO> getSubSubChannelList();

	/**
	 * @return gets sub sub channels field permission level
	 */
	BCnPermissionLevel getSubSubChannelListFieldPermissionLevel();
}
