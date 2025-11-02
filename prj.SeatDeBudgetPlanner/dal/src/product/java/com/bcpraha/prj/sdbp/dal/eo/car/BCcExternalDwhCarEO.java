package com.bcpraha.prj.sdbp.dal.eo.car;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFuelType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnInvoiceType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarFuelTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcInvoiceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhCarEO}
 * </p>
 * <p>
 * Description: The external DWH car entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/24/2021 1:36 PM
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.ENTITY_NAME)
public class BCcExternalDwhCarEO extends BCcCommonEO {

	@Id
	private BCcExternalDwhCarPrimaryKeyEO primaryKey;

	@ManyToOne(fetch = FetchType.LAZY, optional = true)
	@JoinColumns({
			@JoinColumn(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, referencedColumnName = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_NULLABLE, insertable = false, updatable = false),
			@JoinColumn(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, referencedColumnName = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_YEAR_NULLABLE, insertable = false, updatable = false)
	})
	private BCcCarEO car;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_BRAND_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBrand carBrand;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_LINE_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineGroupName;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_MODEL_EXTENSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelExtensionCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String specialCarModelName;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_MODEL_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYear;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carEquipmentLineCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carEquipmentLineName;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_COLOR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carColorCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_COLOR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carColorName;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_MOTOR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carMotorCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_MOTOR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carMotorName;

	@Type(type = BCcCarFuelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_FUEL_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarFuelType carFuelType;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_STATUS_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carStatusCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_STATUS_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carStatusName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SELLING_CONTRACT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date sellingContractDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SELLING_CONTRACT_REPORT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date sellingContractReportDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String customerNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CUSTOMER_ASSIGNMENT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date customerAssignmentDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.PROCESSING_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.NADIN_ORDER_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String nadinOrderDealerNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.NADIN_ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date nadinOrderDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.ORDER_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String orderDealerNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.ORDER_CANCELLATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderCancellationDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SUPPLIER_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String supplierDealerNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.IMPORTER_INVOICE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date importerInvoiceDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.PRODUCTION_WEEK_FIELD_NAME, insertable = false, updatable = false)
	private Integer productionWeek;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.PRODUCTION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date productionDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.ARRIVED_TO_IMPORTER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date arrivedToImporterDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SHIPPED_FROM_IMPORTER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date shippedFromImporterDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.TRANSSHIP_POINT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String transshipPointCode;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.TRANSSHIP_POINT_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date transshipPointArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.TRANSSHIP_POINT_DEPARTURE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date transshipPointDepartureDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.DEALER_STOCK_ARRIVAL_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date dealerStockArrivalDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.PLANNED_INVOICE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date plannedInvoiceDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.DESIRED_WEEK_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date desiredWeekDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SCHEDULED_WEEK_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date scheduledWeekDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.INVOICE_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String invoiceDealerNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.INVOICE_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String invoiceNumber;

	@Type(type = BCcInvoiceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.INVOICE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnInvoiceType invoiceType;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.INVOICE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date invoiceDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.INVOICE_DUE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date invoiceDueDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_MODEL_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal carModelPrice;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CAR_COLOR_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal carColorPrice;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal upe;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.HEP_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal hep;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.GHS_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal ghs;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.GHS_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal ghsPercentage;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.ZHS_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal zhs;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.ZHS_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal zhsPercentage;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.DEALER_PORTION_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal dealerPortion;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.DEALER_PORTION_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal dealerPortionPercentage;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SERVICE_FLAT_RATE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal serviceFlatRate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.SCRAPPING_FLAT_RATE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal scrappingFlatRate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.VAT_RATE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal vatRate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.VAT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal vat;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.NADIN_EXPECTED_CUST_DELIV_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date nadinExpectedCustomerDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.NADIN_REPORTED_CUST_DELIV_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date nadinReportedCustomerDeliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.NADIN_CUSTOMER_DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date nadinCustomerDeliveryDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CUST_DELIVERY_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String customerDeliveryDealerNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.NADIN_FIRST_REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date nadinFirstRegistrationDate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.FR_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String firstRegistrationDealerNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.LICENSE_PLATE_FIELD_NAME, insertable = false, updatable = false)
	private String licensePlate;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CURRENT_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String currentDealerNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.IS_DATA_CONSISTENT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDataConsistent;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcExternalDwhCarEO}
	 */
	public BCcExternalDwhCarEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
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
	 * @return the car
	 */
	protected BCcCarEO getCar() {
		return car;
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
	 * @return the carModelExtensionCode
	 */
	public String getCarModelExtensionCode() {
		return carModelExtensionCode;
	}

	/**
	 * @return the specialCarModelName
	 */
	public String getSpecialCarModelName() {
		return specialCarModelName;
	}

	/**
	 * @return the carModelYear
	 */
	public String getCarModelYear() {
		return carModelYear;
	}

	/**
	 * @return the carEquipmentLineCode
	 */
	public String getCarEquipmentLineCode() {
		return carEquipmentLineCode;
	}

	/**
	 * @return the carEquipmentLineName
	 */
	public String getCarEquipmentLineName() {
		return carEquipmentLineName;
	}

	/**
	 * @return the carColorCode
	 */
	public String getCarColorCode() {
		return carColorCode;
	}

	/**
	 * @return the carColorName
	 */
	public String getCarColorName() {
		return carColorName;
	}

	/**
	 * @return the carMotorCode
	 */
	public String getCarMotorCode() {
		return carMotorCode;
	}

	/**
	 * @return the carMotorName
	 */
	public String getCarMotorName() {
		return carMotorName;
	}

	/**
	 * @return the carFuelType
	 */
	public BCnCarFuelType getCarFuelType() {
		return carFuelType;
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
	 * @return the sellingContractDate
	 */
	public Date getSellingContractDate() {
		return sellingContractDate;
	}

	/**
	 * @return the sellingContractReportDate
	 */
	public Date getSellingContractReportDate() {
		return sellingContractReportDate;
	}

	/**
	 * @return the customerNumber
	 */
	public String getCustomerNumber() {
		return customerNumber;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @return the customerAssignmentDate
	 */
	public Date getCustomerAssignmentDate() {
		return customerAssignmentDate;
	}

	/**
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @return the processingTypeCode
	 */
	public String getProcessingTypeCode() {
		return processingTypeCode;
	}

	/**
	 * @return the nadinOrderDealerNumber
	 */
	public String getNadinOrderDealerNumber() {
		return nadinOrderDealerNumber;
	}

	/**
	 * @return the nadinOrderDate
	 */
	public Date getNadinOrderDate() {
		return nadinOrderDate;
	}

	/**
	 * @return the orderDealerNumber
	 */
	public String getOrderDealerNumber() {
		return orderDealerNumber;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @return the orderCancellationDate
	 */
	public Date getOrderCancellationDate() {
		return orderCancellationDate;
	}

	/**
	 * @return the supplierDealerNumber
	 */
	public String getSupplierDealerNumber() {
		return supplierDealerNumber;
	}

	/**
	 * @return the importerInvoiceDate
	 */
	public Date getImporterInvoiceDate() {
		return importerInvoiceDate;
	}

	/**
	 * @return the productionWeek
	 */
	public Integer getProductionWeek() {
		return productionWeek;
	}

	/**
	 * @return the productionDate
	 */
	public Date getProductionDate() {
		return productionDate;
	}

	/**
	 * @return the arrivedToImporterDate
	 */
	public Date getArrivedToImporterDate() {
		return arrivedToImporterDate;
	}

	/**
	 * @return the shippedFromImporterDate
	 */
	public Date getShippedFromImporterDate() {
		return shippedFromImporterDate;
	}

	/**
	 * @return the transshipPointCode
	 */
	public String getTransshipPointCode() {
		return transshipPointCode;
	}

	/**
	 * @return the transshipPointArrivalDate
	 */
	public Date getTransshipPointArrivalDate() {
		return transshipPointArrivalDate;
	}

	/**
	 * @return the transshipPointDepartureDate
	 */
	public Date getTransshipPointDepartureDate() {
		return transshipPointDepartureDate;
	}

	/**
	 * @return the dealerStockArrivalDate
	 */
	public Date getDealerStockArrivalDate() {
		return dealerStockArrivalDate;
	}

	/**
	 * @return the plannedInvoiceDate
	 */
	public Date getPlannedInvoiceDate() {
		return plannedInvoiceDate;
	}

	/**
	 * @return the desiredWeekDate
	 */
	public Date getDesiredWeekDate() {
		return desiredWeekDate;
	}

	/**
	 * @return the scheduledWeekDate
	 */
	public Date getScheduledWeekDate() {
		return scheduledWeekDate;
	}

	/**
	 * @return the invoiceDealerNumber
	 */
	public String getInvoiceDealerNumber() {
		return invoiceDealerNumber;
	}

	/**
	 * @return the invoiceNumber
	 */
	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	/**
	 * @return the invoiceType
	 */
	public BCnInvoiceType getInvoiceType() {
		return invoiceType;
	}

	/**
	 * @return the invoiceDate
	 */
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @return the invoiceDueDate
	 */
	public Date getInvoiceDueDate() {
		return invoiceDueDate;
	}

	/**
	 * @return the carModelPrice
	 */
	public BigDecimal getCarModelPrice() {
		return carModelPrice;
	}

	/**
	 * @return the carColorPrice
	 */
	public BigDecimal getCarColorPrice() {
		return carColorPrice;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @return the hep
	 */
	public BigDecimal getHep() {
		return hep;
	}

	/**
	 * @return the ghs
	 */
	public BigDecimal getGhs() {
		return ghs;
	}

	/**
	 * @return the ghsPercentage
	 */
	public BigDecimal getGhsPercentage() {
		return ghsPercentage;
	}

	/**
	 * @return the zhs
	 */
	public BigDecimal getZhs() {
		return zhs;
	}

	/**
	 * @return the zhsPercentage
	 */
	public BigDecimal getZhsPercentage() {
		return zhsPercentage;
	}

	/**
	 * @return the dealerPortion
	 */
	public BigDecimal getDealerPortion() {
		return dealerPortion;
	}

	/**
	 * @return the dealerPortionPercentage
	 */
	public BigDecimal getDealerPortionPercentage() {
		return dealerPortionPercentage;
	}

	/**
	 * @return the serviceFlatRate
	 */
	public BigDecimal getServiceFlatRate() {
		return serviceFlatRate;
	}

	/**
	 * @return the scrappingFlatRate
	 */
	public BigDecimal getScrappingFlatRate() {
		return scrappingFlatRate;
	}

	/**
	 * @return the vatRate
	 */
	public BigDecimal getVatRate() {
		return vatRate;
	}

	/**
	 * @return the vat
	 */
	public BigDecimal getVat() {
		return vat;
	}

	/**
	 * @return the nadinExpectedCustomerDeliveryDate
	 */
	public Date getNadinExpectedCustomerDeliveryDate() {
		return nadinExpectedCustomerDeliveryDate;
	}

	/**
	 * @return the nadinReportedCustomerDeliveryDate
	 */
	public Date getNadinReportedCustomerDeliveryDate() {
		return nadinReportedCustomerDeliveryDate;
	}

	/**
	 * @return the nadinCustomerDeliveryDate
	 */
	public Date getNadinCustomerDeliveryDate() {
		return nadinCustomerDeliveryDate;
	}

	/**
	 * @return the customerDeliveryDealerNumber
	 */
	public String getCustomerDeliveryDealerNumber() {
		return customerDeliveryDealerNumber;
	}

	/**
	 * @return the nadinFirstRegistrationDate
	 */
	public Date getNadinFirstRegistrationDate() {
		return nadinFirstRegistrationDate;
	}

	/**
	 * @return the firstRegistrationDealerNumber
	 */
	public String getFirstRegistrationDealerNumber() {
		return firstRegistrationDealerNumber;
	}

	/**
	 * @return the licensePlate
	 */
	public String getLicensePlate() {
		return licensePlate;
	}

	/**
	 * @return the currentDealerNumber
	 */
	public String getCurrentDealerNumber() {
		return currentDealerNumber;
	}

	/**
	 * @return the dataConsistent
	 */
	public boolean isDataConsistent() {
		return isDataConsistent;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

}