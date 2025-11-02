package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationCreationDataOTO}
 * </p>
 * <p>
 * Description: The sale registration creation data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 12:00
 */
@PlTO
public interface BCiSaleRegistrationCreationDataOTO extends BCiOutputDataObject {

	/**
	 * @return Identifier of the salesman
	 */
	@NotNull
	BCcDataId getSalesmanId();

	/**
	 * @return the number of the salesman
	 */
	String getSalesmanNumber();

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @return sale registration type
	 */
	BCnSaleRegistrationType getSaleRegistrationType();

	/**
	 * Gets commission number
	 *
	 * @return commission number
	 */
	@Size(max = BCcgTOConstraintMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_NUMBER_LENGTH)
	String getCommissionNumber();

	/**
	 * Gets commission year
	 *
	 * @return commission year
	 */
	Integer getCommissionYear();

	/**
	 * Gets VIN or <code>null</code> if the registration is not valid
	 *
	 * @return VIN car
	 */
	@Size(max = BCcgTOConstraintMetadata.DSC_SALE_REGISTRATION_ENTITY.VIN_LENGTH)
	String getVin();

	/**
	 * @return available salesman sale list
	 */
	@Valid
	List<BCiAvailableSaleItemTO> getAvailableSalesmanSaleList();

	/**
	 * @return available salesman sale list
	 */
	@Valid
	List<BCiAvailableSaleItemTO> getAvailableDealerSaleList();

}
