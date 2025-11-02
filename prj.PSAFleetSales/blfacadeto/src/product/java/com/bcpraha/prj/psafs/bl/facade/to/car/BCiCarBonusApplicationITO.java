package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationITO}
 * </p>
 * <p>
 * Description: Car bonus application ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2018 13:46
 */
@PlTO
public interface BCiCarBonusApplicationITO extends BCiInputDataObject {

	/**
	 * @return dealer ID
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

	/**
	 * @return the order number
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_LENGTH)
	String getOrderNumber();

	/**
	 * @return the OPV data
	 */
	@Valid
	BCiCarBonusApplicationOpvDataITO getOpvData();

	/**
	 * @return the identifier of the associated car model
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE)
	BCcDataId getCustomerContractCarModelId();

	/**
	 * @return the discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DISCOUNT_NULLABLE)
	BigDecimal getDiscount();

	/**
	 * @return the employee certificate number
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_LENGTH)
	String getEmployeeCertificateNumber();

	/**
	 * @return financing data
	 */
	@Valid
	@NotNull
	BCiCarBonusApplicationFinancingDataITO getFinancingData();

	/**
	 * @return the list of customer contract special bonus identifiers
	 */
	List<BCcDataId> getCustomerContractSpecialBonusList();
}
