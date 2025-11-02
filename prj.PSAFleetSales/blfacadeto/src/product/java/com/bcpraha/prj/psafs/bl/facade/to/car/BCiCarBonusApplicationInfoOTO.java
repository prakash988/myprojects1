package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelOTO;

/**
 * <p>Title: {@link BCiCarBonusApplicationInfoOTO}</p>
 * <p>Description: Car bonus application info OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 3. 2014 15:15:27
 */
@PlTO
public interface BCiCarBonusApplicationInfoOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the car bonus application
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	BCcDataId getCarBonusApplicationId();

	/**
	 * @return the car order origin
	 */
	@NotNull
	BCnCarOrderOrigin getCarOrderOrigin();

	/**
	 * @return the order number
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_LENGTH)
	String getOrderNumber();

	/**
	 * @return sales contract date
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SALES_CONTRACT_DATE_NULLABLE)
	Date getSalesContractDate();

	/**
	 * @return the name of the associated car model
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE)
	BCiCustomerContractCarModelOTO getCustomerContractCarModel();

	/**
	 * @return the discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DISCOUNT_NULLABLE)
	BigDecimal getDiscount();

	/**
	 * @return the bonus
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BONUS_NULLABLE)
	BigDecimal getBonus();

}
