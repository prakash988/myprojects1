package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationITO}
 * </p>
 * <p>
 * Description: Sale registration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 10:57
 */
@PlTO
public interface BCiSaleRegistrationITO extends BCiInputDataObject {

	/**
	 * @return Identifier of the salesman
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SALE_REGISTRATION_ENTITY.SALESMAN_ID_NULLABLE)
	BCcDataId getSalesmanId();

	/**
	 * @return the type of the sale registration
	 */
	@NotNull
	BCnSaleRegistrationType getSaleRegistrationType();

	/**
	 * Gets commission number (required for the types {@link BCnSaleRegistrationType#NADIN_SALESMAN_CAR} and
	 * {@link BCnSaleRegistrationType#MANUAL}).
	 *
	 * @return commission number
	 */
	@Size(max = BCcgTOConstraintMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_NUMBER_LENGTH)
	String getCommissionNumber();

	/**
	 * Gets commission year (required for the types {@link BCnSaleRegistrationType#NADIN_SALESMAN_CAR} and
	 * {@link BCnSaleRegistrationType#MANUAL}).
	 *
	 * @return commission year
	 */
	Integer getCommissionYear();

	/**
	 * Gets VIN (required for the type {@link BCnSaleRegistrationType#VIN})
	 *
	 * @return VIN
	 */
	@Size(max = BCcgTOConstraintMetadata.DSC_SALE_REGISTRATION_ENTITY.VIN_LENGTH)
	String getVin();

}