package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolPromoCodeOTO}
 * </p>
 * <p>
 * Description: protocol promo code OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/12/2021 2:09 PM
 */
@PlTO
public interface BCiProtocolPromoCodeOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the "valid since" warning flag
	 */
	boolean isValidSinceWarning();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return the "valid until" warning flag
	 */
	boolean isValidUntilWarning();

	/**
	 * @return true, if the validity period can be shown
	 */
	boolean isShowPromoCodeValidity();

	/**
	 * @return promo code deletion permission level
	 */
	BCnPermissionLevel getPromoCodeDeletionPermissionLevel();
}
