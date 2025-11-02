package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionItemITO;

/**
 * <p>
 * Title: {@link BCiBonusTestParameter}
 * </p>
 * <p>
 * Description: bonus test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 10:05 AM
 */
public interface BCiBonusTestParameter extends BCiExpectedExceptionsProvider<BCiBonusExpectedExceptions> {

	/**
	 * @return bonus id
	 */
	BCcDataId getBonusId();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return new customer id
	 */
	BCcDataId getNewCustomerId();

	/**
	 * @return new market id
	 */
	BCcDataId getNewMarketId();

	/**
	 * @return new mandant id
	 */
	BCcDataId getNewMandantId();

	/**
	 * @return new bonus type
	 */
	BCnBonusType getNewBonusType();

	/**
	 * @return new bonus owner area id
	 */
	BCcDataId getNewBonusOwnerAreaId();

	/**
	 * @return new bonus perimeter
	 */
	BCnBonusPerimeter getNewBonusPerimeter();

	/**
	 * @return new valid since
	 */
	Date getNewValidSince();

	/**
	 * @return new valid until
	 */
	Date getNewValidUntil();

	/**
	 * @return new bonus state
	 */
	BCnBonusState getNewBonusState();

	/**
	 * @return new payment date
	 */
	Date getNewPaymentDate();

	/**
	 * @return new total amount
	 */
	BigDecimal getNewTotalAmount();

	/**
	 * @return car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();

	/**
	 * @return customer id list
	 */
	List<BCcDataId> getCustomerIdList();

	/**
	 * @return protocol id list
	 */
	List<BCcDataId> getProtocolIdList();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return customer item ITO list
	 */
	List<BCiBonusExclusionConditionItemITO> getExcludedCustomerItemList();

	/**
	 * @return customer item ITO list
	 */
	List<BCiBonusExclusionConditionItemITO> getExcludedCustomerSubsidiaryItemList();

	/**
	 * @return customer item ITO list
	 */
	List<BCiBonusExclusionConditionItemITO> getExcludedLeaserItemList();

	/**
	 * @return car model item ITO list
	 */
	List<BCiBonusExclusionConditionItemITO> getExcludedCarModelItemList();

	/**
	 * @return expected number of found Benefit
	 */
	int getExpectedBonusCount();
}
