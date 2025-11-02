package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoCodeHistoryItemOTO}
 * </p>
 * <p>
 * Description: Promo code history item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.06.2021 9:29
 */
@PlTO(idProperty = "promoCodeHistoryId")
public interface BCiPromoCodeHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return promo code history id
	 */
	BCcDataId getPromoCodeHistoryId();

	/**
	 * @return promo code
	 */
	String getPromoCode();

	/**
	 * @return promo code name
	 */
	String getPromoCodeName();

	/**
	 * @return promo code group name
	 */
	String getPromoCodeGroupName();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

}
