package com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyInfoOTO}
 * </p>
 * <p>
 * Description: Profitability study
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 11:59
 */
@PlTO
public interface BCiProfitabilityStudyInfoOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets profitability study id.
	 *
	 * @return the profitability study id
	 */
	BCcDataId getProfitabilityStudyId();

	/**
	 * @return profitability study state
	 */
	BCnProfitabilityStudyState getState();

	/**
	 * Gets profitability study code.
	 *
	 * @return the profitability study code
	 */
	String getProfitabilityStudyCode();

	/**
	 * Gets profitability study external url.
	 *
	 * @return the profitability study external url
	 */
	String getExternalProfitabilityStudyUrl();

	/**
	 * Gets profitability date.
	 *
	 * @return the profitability date
	 */
	Date getProfitabilityDate();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return deal sheet document
	 */
	BCiKeyValueOTO<BCcDataId, String> getDealSheetDocument();

	/**
	 * /**
	 * Gets annual potential car count.
	 *
	 * @return the annual potential car count
	 */
	Integer getAnnualPotentialCarCount();

	/**
	 * Gets estimated rbcv percentage.
	 *
	 * @return the estimated rbcv percentage
	 */
	BigDecimal getEstimatedRbcvPercentage();

	/**
	 * Gets estimated rbcv per car.
	 *
	 * @return the estimated rbcv per car
	 */
	BigDecimal getEstimatedRbcvPerCar();

	/**
	 * @return targeted rbcv amount
	 */
	BigDecimal getTargetedRbcvAmount();

	/**
	 * @return currency exchange rate
	 */
	String getExchangeCurrency();

	/**
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * Is volume bonus considered boolean.
	 *
	 * @return the boolean
	 */
	boolean isVolumeBonusConsidered();

	/**
	 * Is special bonus considered boolean.
	 *
	 * @return the boolean
	 */
	boolean isSpecialBonusConsidered();

	/**
	 * Is range bonus considered boolean.
	 *
	 * @return the boolean
	 */
	boolean isRangeBonusConsidered();

	/**
	 * @return financing type
	 */
	BCnProtocolFinancingType getFinancingType();

	/**
	 * @return buyback type
	 */
	BCnProtocolBuybackType getProtocolBuybackType();

	/**
	 * @return buyback provision percentage
	 */
	BigDecimal getBuybackProvisionPercentage();

	/**
	 * @return buyback provision amount
	 */
	BigDecimal getBuybackProvisionAmount();

}
