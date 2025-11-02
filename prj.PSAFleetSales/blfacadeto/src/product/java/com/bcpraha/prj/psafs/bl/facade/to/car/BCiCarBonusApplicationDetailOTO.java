package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiExternalBankProductOTO;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationDetailOTO}
 * </p>
 * <p>
 * Description: Car bonus application detail OTO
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
 * @date 18. 3. 2014 15:31:34
 */
@PlTO
public interface BCiCarBonusApplicationDetailOTO extends BCiCarBonusApplicationInfoOTO, BCiVersionable {

	/**
	 * @return the dealer key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DEALER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getDealer();

	/**
	 * @return the "car order" key value OTO (the key is the order number)
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_NULLABLE)
	BCiKeyValueOTO<String, String> getCarOrder();

	/**
	 * @return associated external car data
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EXTERNAL_CAR_ID_NULLABLE)
	BCiExternalCarInfoOTO getExternalCar();

	/**
	 * @return associated OPV data
	 */
	@Valid
	BCiCarBonusApplicationOpvDataOTO getOpvData();

	/**
	 * @return employee certificate number
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_LENGTH)
	String getEmployeeCertificateNumber();

	/**
	 * @return financing data
	 */
	@Valid
	@NotNull
	BCiCarBonusApplicationFinancingDataOTO getFinancingData();

	/**
	 * @return the list of customer contract special bonuses
	 */
	@Valid
	List<BCiCustomerContractSpecialBonusOTO> getCustomerContractSpecialBonusList();

	/**
	 * @return the list of external bank products
	 */
	@Valid
	List<BCiExternalBankProductOTO> getExternalBankProductList();

	/**
	 * Indicates whether special bonus is supported
	 *
	 * @return customer contract special bonus supported
	 */
	boolean isCustomerContractSpecialBonusSupported();

	/**
	 * @return application state
	 */
	BCnCarBonusApplicationState getApplicationState();

	/**
	 * @return application faults
	 */
	String getApplicationFaults();

	/**
	 * @return Deleted by user
	 */
	String getDeletedByUserName();

	/**
	 * @return Delete at
	 */
	Date getDeletedAt();

	/* Action securities */

	/**
	 * Indicates whether car bonus application can be modified or not
	 *
	 * @return permission level for the car bonus application modification
	 */
	BCnPermissionLevel getCarBonusApplicationModificationPermissionLevel();

	/**
	 * Indicates whether car bonus application can be deleted or not
	 *
	 * @return permission level for the car bonus application deletion
	 */
	BCnPermissionLevel getCarBonusApplicationDeletionPermissionLevel();

	/**
	 * Indicates whether car bonus application's dealer can be modified or not
	 *
	 * @return permission level for the dealer field modification
	 */
	BCnPermissionLevel getDealerModificationPermissionLevel();

	/**
	 * Indicates whether car bonus application's order number can be modified or not
	 *
	 * @return permission level for the order number field modification
	 */
	BCnPermissionLevel getCarOrderModificationPermissionLevel();

	/**
	 * Indicates whether external bank product can be shown
	 *
	 * @return permission level for the external bank product info view
	 */
	BCnPermissionLevel getViewExternalBankProductListPermissionLevel();

	/**
	 * Indicates whether the car bonus application can be recalculated
	 *
	 * @return permission level for the car bonus recalculation
	 */
	BCnPermissionLevel getCarBonusApplicationRecalculationPermissionLevel();

}
