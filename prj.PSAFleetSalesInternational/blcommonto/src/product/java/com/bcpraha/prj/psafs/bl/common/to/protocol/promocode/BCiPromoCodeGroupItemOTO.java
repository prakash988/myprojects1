package com.bcpraha.prj.psafs.bl.common.to.protocol.promocode;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;

/**
 * <p>
 * Title: {@link BCiPromoCodeGroupItemOTO}
 * </p>
 * <p>
 * Description: Promo code group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.8.2020 22:09
 */
@BlTO
@PlTO(idProperty = "promoCodeGroupId")
public interface BCiPromoCodeGroupItemOTO extends BCiOutputDataObject {

	/**
	 * @return promo code group id
	 */
	BCcDataId getPromoCodeGroupId();

	/**
	 * @return promo code group name
	 */
	String getPromoCodeGroupName();

	/**
	 * @return the state
	 */
	BCnDataLifecycleState getState();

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

