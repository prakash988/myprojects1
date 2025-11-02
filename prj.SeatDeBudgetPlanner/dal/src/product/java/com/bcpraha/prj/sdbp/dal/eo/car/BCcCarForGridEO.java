package com.bcpraha.prj.sdbp.dal.eo.car;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarForGridEO}
 * </p>
 * <p>
 * Description: Car for Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17.09.2021 14:20
 */
@Entity
@Table(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_ENTITY.CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_ID_FIELD_NAME)
	private BCcDataId carId;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_BRAND_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBrand carBrand;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_LINE_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineGroupName;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.SPECIAL_CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String specialCarModelName;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_STATUS_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carStatusCode;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_STATUS_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carStatusName;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.IS_CUSTOMER_ASSIGNED_FIELD_NAME, insertable = false, updatable = false)
	private boolean assignedToCustomer;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.PROCESSING_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeCode;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CAR_NADIN_ACTION_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String carNadinActionCodes;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.INVOICE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date invoiceDate;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.SUPPLIER_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String supplierDealerNumber;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.SELLING_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String sellingDealerNumber;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.DELIVERY_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String deliveryDealerNumber;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.IS_RESERVED_BY_SEAT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isReservedBySeat;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.TRANSSHIP_POINT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String transshipPointName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.PRODUCTION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date productionDate;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.PRODUCTION_WEEK_FIELD_NAME, insertable = false, updatable = false)
	private Integer productionWeek;

	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.IS_PRODUCED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isProduced;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.PLANNED_TP_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date plannedTransshipPointArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CALCULATED_TP_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date calculatedTransshipPointArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date actualTransshipPointArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CORR_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date correctedActualTransshipPointArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CURRENT_TP_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date currentTransshipPointArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.PLANNED_TP_DEPARTURE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date plannedTransshipPointDepartureDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CALCULATED_TP_DEPARTURE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date calculatedTransshipPointDepartureDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date actualTransshipPointDepartureDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CORR_ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date correctedActualTransshipPointDepartureDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CURRENT_TP_DEPARTURE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date currentTransshipPointDepartureDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.PLANNED_STOCK_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date plannedStockArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CALCULATED_STOCK_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date calculatedStockArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date actualStockArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CORR_ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date correctedActualStockArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CURRENT_STOCK_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date currentStockArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.PLANNED_CUST_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date plannedCustomerDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CALCULATED_CUST_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date calculatedCustomerDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.EXPECTED_CUST_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date expectedCustomerDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.REPORTED_CUST_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date reportedCustomerDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date actualCustomerDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_FOR_GRID_ENTITY.CURRENT_CUST_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date currentCustomerDeliveryDate;

	@Override
	protected Object getBusinessKey() {
		return getCarId();
	}

	/**
	 * @return the carId
	 */
	public BCcDataId getCarId() {
		return carId;
	}

	/**
	 * @return the commissionNumber
	 */
	public String getCommissionNumber() {
		return commissionNumber;
	}

	/**
	 * @return the commissionYear
	 */
	public Integer getCommissionYear() {
		return commissionYear;
	}

	/**
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @return the carBrand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @return the carLineGroupName
	 */
	public String getCarLineGroupName() {
		return carLineGroupName;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the specialCarModelName
	 */
	public String getSpecialCarModelName() {
		return specialCarModelName;
	}

	/**
	 * @return the carStatusCode
	 */
	public String getCarStatusCode() {
		return carStatusCode;
	}

	/**
	 * @return the carStatusName
	 */
	public String getCarStatusName() {
		return carStatusName;
	}

	/**
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @return assigned to customer
	 */
	public boolean isAssignedToCustomer() {
		return assignedToCustomer;
	}

	/**
	 * @return the processingTypeCode
	 */
	public String getProcessingTypeCode() {
		return processingTypeCode;
	}

	/**
	 * @return the carNadinActionCodes
	 */
	public String getCarNadinActionCodes() {
		return carNadinActionCodes;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @return the invoiceDate
	 */
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @return the supplierDealerNumber
	 */
	public String getSupplierDealerNumber() {
		return supplierDealerNumber;
	}

	/**
	 * @return the sellingDealerNumber
	 */
	public String getSellingDealerNumber() {
		return sellingDealerNumber;
	}

	/**
	 * @return the deliveryDealerNumber
	 */
	public String getDeliveryDealerNumber() {
		return deliveryDealerNumber;
	}

	/**
	 * @return the reservedBySeat
	 */
	public boolean isReservedBySeat() {
		return isReservedBySeat;
	}

	/**
	 * @return the transshipPointName
	 */
	public String getTransshipPointName() {
		return transshipPointName;
	}

	/**
	 * @return the productionDate
	 */
	public Date getProductionDate() {
		return productionDate;
	}

	/**
	 * @return the productionWeek
	 */
	public Integer getProductionWeek() {
		return productionWeek;
	}

	/**
	 * @return the produced
	 */
	public boolean isProduced() {
		return isProduced;
	}

	/**
	 * @return the plannedTransshipPointArrivalDate
	 */
	public Date getPlannedTransshipPointArrivalDate() {
		return plannedTransshipPointArrivalDate;
	}

	/**
	 * @return the calculatedTransshipPointArrivalDate
	 */
	public Date getCalculatedTransshipPointArrivalDate() {
		return calculatedTransshipPointArrivalDate;
	}

	/**
	 * @return the actualTransshipPointArrivalDate
	 */
	public Date getActualTransshipPointArrivalDate() {
		return actualTransshipPointArrivalDate;
	}

	/**
	 * @return the correctedActualTransshipPointArrivalDate
	 */
	public Date getCorrectedActualTransshipPointArrivalDate() {
		return correctedActualTransshipPointArrivalDate;
	}

	/**
	 * @return the currentTransshipPointArrivalDate
	 */
	public Date getCurrentTransshipPointArrivalDate() {
		return currentTransshipPointArrivalDate;
	}

	/**
	 * @return the plannedTransshipPointDepartureDate
	 */
	public Date getPlannedTransshipPointDepartureDate() {
		return plannedTransshipPointDepartureDate;
	}

	/**
	 * @return the calculatedTransshipPointDepartureDate
	 */
	public Date getCalculatedTransshipPointDepartureDate() {
		return calculatedTransshipPointDepartureDate;
	}

	/**
	 * @return the actualTransshipPointDepartureDate
	 */
	public Date getActualTransshipPointDepartureDate() {
		return actualTransshipPointDepartureDate;
	}

	/**
	 * @return the correctedActualTransshipPointDepartureDate
	 */
	public Date getCorrectedActualTransshipPointDepartureDate() {
		return correctedActualTransshipPointDepartureDate;
	}

	/**
	 * @return the currentTransshipPointDepartureDate
	 */
	public Date getCurrentTransshipPointDepartureDate() {
		return currentTransshipPointDepartureDate;
	}

	/**
	 * @return the plannedStockArrivalDate
	 */
	public Date getPlannedStockArrivalDate() {
		return plannedStockArrivalDate;
	}

	/**
	 * @return the calculatedStockArrivalDate
	 */
	public Date getCalculatedStockArrivalDate() {
		return calculatedStockArrivalDate;
	}

	/**
	 * @return the actualStockArrivalDate
	 */
	public Date getActualStockArrivalDate() {
		return actualStockArrivalDate;
	}

	/**
	 * @return the correctedActualStockArrivalDate
	 */
	public Date getCorrectedActualStockArrivalDate() {
		return correctedActualStockArrivalDate;
	}

	/**
	 * @return the currentStockArrivalDate
	 */
	public Date getCurrentStockArrivalDate() {
		return currentStockArrivalDate;
	}

	/**
	 * @return the plannedCustomerDeliveryDate
	 */
	public Date getPlannedCustomerDeliveryDate() {
		return plannedCustomerDeliveryDate;
	}

	/**
	 * @return the calculatedCustomerDeliveryDate
	 */
	public Date getCalculatedCustomerDeliveryDate() {
		return calculatedCustomerDeliveryDate;
	}

	/**
	 * @return the expectedCustomerDeliveryDate
	 */
	public Date getExpectedCustomerDeliveryDate() {
		return expectedCustomerDeliveryDate;
	}

	/**
	 * @return the reportedCustomerDeliveryDate
	 */
	public Date getReportedCustomerDeliveryDate() {
		return reportedCustomerDeliveryDate;
	}

	/**
	 * @return the actualCustomerDeliveryDate
	 */
	public Date getActualCustomerDeliveryDate() {
		return actualCustomerDeliveryDate;
	}

	/**
	 * @return the currentCustomerDeliveryDate
	 */
	public Date getCurrentCustomerDeliveryDate() {
		return currentCustomerDeliveryDate;
	}
}
