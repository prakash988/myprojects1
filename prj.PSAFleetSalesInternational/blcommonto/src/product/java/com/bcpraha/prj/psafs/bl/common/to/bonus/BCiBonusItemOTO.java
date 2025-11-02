package com.bcpraha.prj.psafs.bl.common.to.bonus;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiBonusItemOTO}
 * </p>
 * <p>
 * Description: bonus item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 9:41 AM
 */
@PlTO(idProperty = "bonusId")
@BlTO
public interface BCiBonusItemOTO extends BCiOutputDataObject {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	BCcDataId getBonusId();

	/**
	 * @return bonus code
	 */
	String getBonusCode();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return bonus perimeter
	 */
	BCnBonusPerimeter getBonusPerimeter();

	/**
	 * @return bonus recipient type
	 */
	BCnBonusRecipientType getBonusRecipientType();

	/**
	 * @return recipient codes
	 */
	String getRecipientCodes();

	/**
	 * @return recipient names
	 */
	String getRecipientNames();

	/**
	 * @return bonus name
	 */
	String getBonusName();

	/**
	 * @return bonus short name
	 */
	String getBonusShortName();

	/**
	 * @return bonus type
	 */
	BCnBonusType getBonusType();

	/**
	 * @return bonus calculation type
	 */
	BCnBonusCalculationType getBonusCalculationType();

	/**
	 * @return owner user name
	 */
	String getOwnerUserName();

	/**
	 * @return reference date type
	 */
	BCnReferenceDateType getReferenceDateType();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return bonus state
	 */
	BCnBonusState getBonusState();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return total amount
	 */
	BigDecimal getTotalAmount();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();
}
