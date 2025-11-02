package com.bcpraha.prj.psafs.bl.common.to.protocol.promocode;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiPromoCodeItemOTO}
 * </p>
 * <p>
 * Description: promo code item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/1/2020 3:38 PM
 */

@BlTO
@PlTO(idProperty = "promoCodeId")
public interface BCiPromoCodeItemOTO extends BCiOutputDataObject {

	/**
	 * @return promo code id
	 */
	BCcDataId getPromoCodeId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return origin type
	 */
	BCnDataOriginType getOriginType();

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
	 * @return state
	 */
	BCnDataLifecycleState getState();

	/**
	 * @return sub sub channel names
	 */
	String getSubSubChannelNames();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();
}
