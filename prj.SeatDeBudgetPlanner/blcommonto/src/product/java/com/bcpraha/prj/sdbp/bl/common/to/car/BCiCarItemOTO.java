package com.bcpraha.prj.sdbp.bl.common.to.car;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiSelectableItemOTO;

/**
 * <p>
 * Title: {@link BCiCarItemOTO}
 * </p>
 * <p>
 * Description: Car Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 9:45
 */
@PlTO(idProperty = "carId")
@BlTO
public interface BCiCarItemOTO extends BCiSelectableItemOTO {

	/**
	 * Gets identifier of the car
	 *
	 * @return identifier of the car
	 */
	BCcDataId getCarId();

	/**
	 * Gets the VIN number
	 *
	 * @return VIN number of the car
	 */
	String getVin();

	/**
	 * @return the carBrand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return the commissionNumber
	 */
	String getCommissionNumber();

	/**
	 * @return the commissionYear
	 */
	Integer getCommissionYear();

	/**
	 * @return the carLineCode
	 */
	String getCarLineCode();

	/**
	 * @return the carLineName
	 */
	String getCarLineName();

	/**
	 * @return the carLineGroupName
	 */
	String getCarLineGroupName();

	/**
	 * @return the carModelCode
	 */
	String getCarModelCode();

	/**
	 * @return the carModelName
	 */
	String getCarModelName();

	/**
	 * @return the specialCarModelName
	 */
	String getSpecialCarModelName();

	/**
	 * @return the carStatusCode
	 */
	String getCarStatusCode();

	/**
	 * @return the carStatusName
	 */
	String getCarStatusName();

	/**
	 * @return customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * @return the processingTypeCode
	 */
	String getProcessingTypeCode();

	/**
	 * @return the carNadinActionCodes
	 */
	String getCarNadinActionCodes();

	/**
	 * @return order date
	 */
	Date getOrderDate();

	/**
	 * @return invoice date
	 */
	Date getInvoiceDate();

	/**
	 * @return the supplierDealerNumber
	 */
	String getSupplierDealerNumber();

	/**
	 * @return the sellingDealerNumber
	 */
	String getSellingDealerNumber();

	/**
	 * @return the sellingDealerNumber
	 */
	String getDeliveryDealerNumber();

	/**
	 * @return is presale
	 */
	boolean isReservedBySeat();

	/**
	 * @return is assigned to customer
	 */
	boolean isAssignedToCustomer();

	/**
	 * @return transship point name
	 */
	String getTransshipPointName();

	/**
	 * @return production date
	 */
	Date getProductionDate();

	/**
	 * @return the productionWeek
	 */
	Integer getProductionWeek();

	/**
	 * @return is produced
	 */
	boolean isProduced();

	/**
	 * @return planned transship point arrival date
	 */
	Date getPlannedTransshipPointArrivalDate();

	/**
	 * @return calculated transship point arrival date
	 */
	Date getCalculatedTransshipPointArrivalDate();

	/**
	 * @return actual transship point arrival date
	 */
	Date getActualTransshipPointArrivalDate();

	/**
	 * @return corrected actual transship point arrival date
	 */
	Date getCorrectedActualTransshipPointArrivalDate();

	/**
	 * @return current transship point arrival date
	 */
	Date getCurrentTransshipPointArrivalDate();

	/**
	 * @return planned transship point departure date
	 */
	Date getPlannedTransshipPointDepartureDate();

	/**
	 * @return calculated transship point departure date
	 */
	Date getCalculatedTransshipPointDepartureDate();

	/**
	 * @return actual transship point departure date
	 */
	Date getActualTransshipPointDepartureDate();

	/**
	 * @return corrected actual transship point departure date
	 */
	Date getCorrectedActualTransshipPointDepartureDate();

	/**
	 * @return current transship point departure date
	 */
	Date getCurrentTransshipPointDepartureDate();

	/**
	 * @return planned stock  arrival date
	 */
	Date getPlannedStockArrivalDate();

	/**
	 * @return calculated stock  arrival date
	 */
	Date getCalculatedStockArrivalDate();

	/**
	 * @return actual stock  arrival date
	 */
	Date getActualStockArrivalDate();

	/**
	 * @return corrected actual stock  arrival date
	 */
	Date getCorrectedActualStockArrivalDate();

	/**
	 * @return current stock  arrival date
	 */
	Date getCurrentStockArrivalDate();

	/**
	 * @return planned customer delivery date
	 */
	Date getPlannedCustomerDeliveryDate();

	/**
	 * @return calculated customer delivery date
	 */
	Date getCalculatedCustomerDeliveryDate();

	/**
	 * @return expected customer delivery date
	 */
	Date getExpectedCustomerDeliveryDate();

	/**
	 * @return reported customer delivery date
	 */
	Date getReportedCustomerDeliveryDate();

	/**
	 * @return actual customer delivery date
	 */
	Date getActualCustomerDeliveryDate();

	/**
	 * @return current customer delivery date
	 */
	Date getCurrentCustomerDeliveryDate();
}
