package com.bcpraha.prj.sdsc.bl.common.to.sales;

import java.util.Date;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationValidityRestrictionOTO}
 * </p>
 * <p>
 * Description: Sale registration validity restriction OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.09.2017 15:05
 */
public interface BCiSaleRegistrationValidityRestrictionOTO extends BCiOutputDataObject {

	/**
	 * @return start selling date
	 */
	Date getSellingStartDate();

	/**
	 * @return selling end date
	 */
	Date getSellingEndDate();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return customer category code set
	 */
	Set<String> getCustomerCategoryCodeSet();

	/**
	 * @return car line code set
	 */
	Set<String> getCarLineCodeSet();

	/**
	 * @return excluded car line codes set
	 */
	Set<String> getExcludedCarLineCodeSet();

	/**
	 * @return required pr codes
	 */
	Set<String> getRequiredPrCodeSet();

	/**
	 * @return invalid customer name set
	 */
	Set<String> getInvalidCustomerNameSet();

}
