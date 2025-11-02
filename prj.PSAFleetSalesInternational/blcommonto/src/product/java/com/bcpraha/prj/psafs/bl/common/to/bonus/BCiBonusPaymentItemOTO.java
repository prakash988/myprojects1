package com.bcpraha.prj.psafs.bl.common.to.bonus;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentScheduleType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiBonusPaymentItemOTO}
 * </p>
 * <p>
 * Description: bonus payment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/15/2022 10:01 AM
 */
@PlTO(idProperty = "bonusPaymentId")
@BlTO
public interface BCiBonusPaymentItemOTO extends BCiOutputDataObject {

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

	/**
	 * @return the bonus recipient care type
	 */
	BCnCustomerCareType getBonusRecipientCareType();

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

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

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
	 * @return reference date type
	 */
	BCnReferenceDateType getReferenceDateType();

	/**
	 * @return valid since
	 */
	Date getBonusValidSince();

	/**
	 * @return valid until
	 */
	Date getBonusValidUntil();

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
	 * @return bonus to be paid
	 */
	BigDecimal getBonusAmount();

	/**
	 * @return bonus schedule payment
	 */
	BCnBonusPaymentScheduleType getBonusPaymentScheduleType();

	/**
	 * @return order date
	 */
	Date getOrderDate();

	/**
	 * @return the delivery date
	 */
	Date getDeliveryDate();

	/**
	 * @return registration date
	 */
	Date getRegistrationDate();

	/**
	 * @return sales type
	 */
	BCnSalesType getSalesType();

	/* Sale */

	/**
	 * @return sales is cancelled
	 */
	Boolean getIsSaleCancelled();

	/**
	 * @return sale cancellation date
	 */
	Date getSaleCancellationDate();

	/**
	 * @return bonus is paid
	 */
	Boolean getIsBonusPaid();

	/**
	 * @return is exported
	 */
	Boolean getIsExported();

	/**
	 * @return exported by user name
	 */
	String getExportedByUserName();

	/**
	 * @return exported at
	 */
	Date getExportedAt();

}
