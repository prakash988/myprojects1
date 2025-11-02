package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractBonusOTO}
 * </p>
 * <p>
 * Description: Customer contract bonus OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 10. 1. 2014 15:58:02
 */
@PlTO
public interface BCiCustomerContractBonusOTO extends BCiOutputDataObject {

	/**
	 * @return the selected contract period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_PERIOD_ID_NULLABLE)
	BCiCustomerContractPeriodOTO getContractPeriod();

	/**
	 * @return the associated contract condition identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	BCcDataId getCustomerContractConditionId();

	/**
	 * @return the associated contract condition identifier with the last customer contract period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_PERIOD_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	BCcDataId getLastContractPeriodCustomerContractConditionId();

	/**
	 * @return the list of car models with bonuses
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerContractCarModelBonusOTO> getCarModelBonusList();

	/**
	 * @return the list of customer contract special bonuses
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerContractSpecialBonusOTO> getCustomerContractSpecialBonusList();

	/**
	 * @return the total number of the cars
	 */
	Integer getTotalCarCount();

	/**
	 * @return the total number of the paid applications (for the whole contract)
	 */
	Integer getTotalPaidApplicationCount();

	/* Action securities */

	/**
	 * @return permission level for accessing car bonus application list for the customer
	 */
	BCnPermissionLevel getViewCarBonusApplicationListPermissionLevel();

	/**
	 * @return permission level for accessing the list of special bonuses
	 */
	BCnPermissionLevel getViewCustomerContractSpecialBonusListPermissionLevel();

	/**
	 * @return permission level for modification of the list of special bonuses
	 */
	BCnPermissionLevel getCustomerContractSpecialBonusListModificationPermissionLevel();

	/* Field securities */

	/**
	 * Indicates whether the "affected LCDV code report" column is supported or not
	 *
	 * @return <code>true</code> if the affected LCDV code report is supported; <code>false</code> otherwise
	 */
	boolean isAffectedLcdvCodesReportGenerationSupported();

	/**
	 * Indicates whether the "volume bonus" column is supported or not
	 *
	 * @return <code>true</code> if the volume bonus is supported; <code>false</code> otherwise
	 */
	boolean isVolumeBonusSupported();

	/**
	 * Indicates whether the "action bonus" column is supported or not
	 *
	 * @return <code>true</code> if the action bonus is supported; <code>false</code> otherwise
	 */
	boolean isActionBonusSupported();

	/**
	 * Indicates whether the "bonus comment" column is supported or not
	 *
	 * @return <code>true</code> if the bonus comment is supported; <code>false</code> otherwise
	 */
	boolean isBonusCommentSupported();

	/**
	 * Indicates whether the "advertising subsidy" column is supported or not
	 *
	 * @return <code>true</code> if the advertising subsidy is supported; <code>false</code> otherwise
	 */
	boolean isAdvertisingSubsidySupported();

	/**
	 * Indicates whether the "action code" column is supported or not
	 *
	 * @return <code>true</code> if the action code is supported; <code>false</code> otherwise
	 */
	boolean isActionCodeSupported();

	/* Available data */

	/**
	 * @return the list of available contract periods
	 */
	@Nullable(false)
	List<BCiCustomerContractPeriodOTO> getAvailableContractPeriodList();

	/**
	 * @return the minimal start date for the new contract period
	 */
	@Nullable(true)
	Date getMinimalNewContractPeriodDate();

	/**
	 * @return the maximal start date for the new contract period
	 */
	@Nullable(true)
	Date getMaximalNewContractPeriodDate();

	/**
	 * @return the recommended start date for the new contract period
	 */
	@Nullable(true)
	Date getRecommendedNewContractPeriodDate();

	/**
	 * @return the sales contract date which is associated with the last car bonus application; it can be <code>null</code>
	 */
	@Nullable(true)
	Date getLastCarBonusApplicationSalesContractDate();

	/**
	 * Gets the new contract period start date if the new contract period has to be created
	 *
	 * @return the new contract period start date or <code>null</code>
	 */
	@Nullable(true)
	Date getNewContractPeriodStartDate();

}
