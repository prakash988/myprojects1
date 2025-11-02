package com.bcpraha.prj.sdbp.bl.facade.to.car;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarDetailOTO}
 * </p>
 * <p>
 * Description: Car Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 9:44
 */
@PlTO(idProperty = "carId")
public interface BCiCarDetailOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the car
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_ID_NULLABLE)
	BCcDataId getCarId();

	/**
	 * @return the VIN
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.VIN_LENGTH)
	String getVin();

	/**
	 * @return the commission number
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_NULLABLE
			&& BCcgTOConstraintMetadata.DCA_CAR_ENTITY.COMMISSION_YEAR_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_LENGTH + 8)
	String getCommissionNumberAndYear();

	/**
	 * @return the code of the customer category
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	String getCustomerCategoryCode();

	/**
	 * @return the brand
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_BRAND_NULLABLE)
	BCnCarBrand getCarBrand();

	/**
	 * @return the code of the car line
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_LENGTH)
	String getCarLineCode();

	/**
	 * @return the code of the car model
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_LENGTH + 3)
	String getCarModelCode();

	/**
	 * @return the name of the car model
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_LENGTH)
	String getCarModelName();

	/**
	 * @return the name of the car line
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_LENGTH)
	String getCarLineName();

	/**
	 * @return the dealer number of the selling dealer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.SELLING_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	String getSellingDealerNumber();

	/**
	 * @return the dealer number of the delivery dealer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.DELIVERY_DEALER_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	String getDeliveryDealerNumber();

	/* Security actions */

	/**
	 * @return permission level for accessing car basic data
	 */
	BCnPermissionLevel getViewCarBasicDataPermissionLevel();

	/**
	 * @return permission level for accessing car order data
	 */
	BCnPermissionLevel getViewCarOrderDataPermissionLevel();

	/**
	 * @return permission level for accessing car planning data
	 */
	BCnPermissionLevel getViewCarPlanningDataPermissionLevel();
}
