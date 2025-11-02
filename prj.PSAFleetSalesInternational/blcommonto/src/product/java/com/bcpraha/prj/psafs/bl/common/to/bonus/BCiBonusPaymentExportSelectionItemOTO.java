package com.bcpraha.prj.psafs.bl.common.to.bonus;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentScheduleType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiBonusPaymentExportSelectionItemOTO}
 * </p>
 * <p>
 * Description: bonus payment export selection item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 3.4.2022 17:30:00
 */
@PlTO(idProperty = "bonusPaymentId")
@BlTO
public interface BCiBonusPaymentExportSelectionItemOTO extends BCiOutputDataObject {

	/**
	 * @return bonus payment id
	 */
	BCcDataId getBonusPaymentId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/* Customer / recipient */

	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	/**
	 * @return bonus recipient type
	 */
	BCnBonusRecipientType getBonusRecipientType();

	/**
	 * @return recipient code
	 */
	String getRecipientCode();

	/**
	 * @return recipient name
	 */
	String getRecipientName();

	/* Protocol */

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return the protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * @return the protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return promo code
	 */
	String getPromoCode();

	/* car model */

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return vin
	 */
	String getVin();

	/**
	 * @return the leaser order number
	 */
	String getOrderNumber();

	/* Bonus */

	/**
	 * @return the bonus id
	 */
	BCcDataId getBonusId();

	/**
	 * @return the bonus code
	 */
	String getBonusCode();

	/**
	 * @return the bonus name
	 */
	String getBonusName();

	/**
	 * @return bonus type
	 */
	BCnBonusType getBonusType();

	/**
	 * @return bonus level
	 */
	String getBonusLevel();

	/**
	 * @return bonus payment type
	 */
	BCnBonusPaymentType getBonusPaymentType();

	/**
	 * @return bonus calculation type
	 */
	BCnBonusCalculationType getBonusCalculationType();

	/**
	 * @return counted cars
	 */
	Integer getCarCount();

	/**
	 * @return the price without taxes
	 */
	BigDecimal getBonusCalculationBaseAmount();

	/**
	 * @return percentage
	 */
	BigDecimal getBonusCalculationBasePercentage();

	/**
	 * @return bonus is paid
	 */
	Boolean getIsBonusPaid();

	/**
	 * @return bonus schedule payment
	 */
	BCnBonusPaymentScheduleType getBonusPaymentScheduleType();

	/**
	 * @return sales type
	 */
	BCnSalesType getSalesType();
}
