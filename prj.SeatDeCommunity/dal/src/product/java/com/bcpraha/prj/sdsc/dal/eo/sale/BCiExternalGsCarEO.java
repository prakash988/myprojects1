package com.bcpraha.prj.sdsc.dal.eo.sale;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarFuelType;

/**
 * <p>Title: {@link BCiExternalGsCarEO}</p>
 * <p>Description: The external GS car EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev: $
 * @date 20. 11. 2014 20:10:02
 */
public interface BCiExternalGsCarEO {

	/**
	 * @return the commissionNumber
	 */
	String getCommissionNumber();

	/**
	 * @return the commissionYear
	 */
	Integer getCommissionYear();

	/**
	 * @return the vin
	 */
	String getVin();

	/**
	 * @return brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return the carModelCode
	 */
	String getCarModelCode();

	/**
	 * @return the carModelName
	 */
	String getCarModelName();

	/**
	 * @return the carLineName
	 */
	String getCarLineName();

	/**
	 * @return the carModelEquipment
	 */
	String getCarModelEquipment();

	/**
	 * @return the carFuelType
	 */
	BCnCarFuelType getCarFuelType();

	/**
	 * @return the carPrCodes
	 */
	String getCarPrCodes();

	/**
	 * @return the carActionCodes
	 */
	String getCarActionCodes();

	/**
	 * @return the carDeliveredDirectly
	 */
	Boolean getCarDeliveredDirectly();

	/**
	 * @return the customerName1
	 */
	String getCustomerName1();

	/**
	 * @return the customerName2
	 */
	String getCustomerName2();

	/**
	 * @return the customerCategoryCode
	 */
	String getCustomerCategoryCode();

	/**
	 * @return the wholesaleContractNumber
	 */
	String getWholesaleContractNumber();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the sellingDate
	 */
	Date getSellingDate();

	/**
	 * @return the saleReportingDate
	 */
	Date getCustomerSaleReportingDate();

	/**
	 * @return the saleReportingDate
	 */
	Date getSaleReportingDate();

	/**
	 * @return the firstRegistrationDate
	 */
	Date getFirstRegistrationDate();

	/**
	 * @return the invoiceUpe
	 */
	BigDecimal getInvoiceUpe();

	/**
	 * @return the catalogUpe
	 */
	BigDecimal getCatalogUpe();

	/**
	 * @return the usedCar
	 */
	Boolean getUsedCar();

}