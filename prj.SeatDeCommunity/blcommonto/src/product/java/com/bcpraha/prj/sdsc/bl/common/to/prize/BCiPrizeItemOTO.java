package com.bcpraha.prj.sdsc.bl.common.to.prize;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPrizeItemOTO}
 * </p>
 * <p>
 * Description: The prize item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.4.2019 10:53
 */
@PlTO(idProperty = "prizeId")
@BlTO
public interface BCiPrizeItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the prize
	 *
	 * @return identifier of the prize
	 */
	BCcDataId getPrizeId();

	/**
	 * @return the prize available year
	 */
	Integer getPrizeAvailableYear();

	/**
	 * @return the name of the prize
	 */
	String getPrizeName();

	/**
	 * @return the date/time when the prize is available and can be received by the used
	 */
	Date getPrizeAvailableAt();

	/**
	 * @return the price
	 */
	BigDecimal getPrice();

	/**
	 * @return the number of prize items
	 */
	Integer getCount();

	/**
	 * @return the total price
	 */
	BigDecimal getTotalPrice();

	/**
	 * @return true, if the prize is active
	 */
	boolean isActive();

	/**
	 * @return the date/time when the prize was won
	 */
	Date getWonAt();

	/**
	 * @return won by
	 */
	String getWonByUserName();

	/**
	 * @return the date/time till when the prize can be refused
	 */
	Date getRefusalDeadline();

	/**
	 * @return the date/time when the prize was refused
	 */
	Date getRefusedAt();

	/**
	 * @return the user who refused the prize
	 */
	String getRefusedByUserName();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return document id
	 */
	boolean isDocumentAttached();
}
