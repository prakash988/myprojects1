package com.bcpraha.prj.sdbp.dal.eo.car;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFuelType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarFuelTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarEO}
 * </p>
 * <p>
 * Description: The car entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8 /24/2021 1:33 PM
 */
@Entity
@Table(name = BCcgMetadata.DCA_CAR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_ENTITY.SEQUENCE_NAME)
})
public class BCcCarEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCA_CAR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_ENTITY.CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_ID_NULLABLE, unique = true)
	private BCcDataId carId;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_LENGTH)
	private String commissionNumber;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.COMMISSION_YEAR_NULLABLE)
	private Integer commissionYear;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.VIN_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.VIN_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.VIN_LENGTH)
	private String vin;

	@Nullable(BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_NULLABLE)
	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_FIELD_NAME, nullable = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_NULLABLE)
	private BCnCarBrand carBrand;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_LENGTH)
	private String carLineCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_LENGTH)
	private String carLineName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_GROUP_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_LINE_GROUP_NAME_LENGTH)
	private String carLineGroupName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_LENGTH)
	private String carModelCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_LENGTH)
	private String carModelName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_EXTENSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_EXTENSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_EXTENSION_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_EXTENSION_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_EXTENSION_CODE_LENGTH)
	private String carModelExtensionCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_LENGTH)
	private String specialCarModelName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_YEAR_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_YEAR_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_YEAR_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_YEAR_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_MODEL_YEAR_LENGTH)
	private String carModelYear;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_LENGTH)
	private String carEquipmentLineCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_LENGTH)
	private String carEquipmentLineName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_CODE_LENGTH)
	private String carColorCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_COLOR_NAME_LENGTH)
	private String carColorName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_CODE_LENGTH)
	private String carMotorCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_MOTOR_NAME_LENGTH)
	private String carMotorName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_FUEL_TYPE_NULLABLE)
	@Type(type = BCcCarFuelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_FUEL_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_FUEL_TYPE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_FUEL_TYPE_LENGTH)
	private BCnCarFuelType carFuelType;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_CODE_LENGTH)
	private String carStatusCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CAR_STATUS_NAME_LENGTH)
	private String carStatusName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_DATE_NULLABLE)
	private Date sellingContractDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_REPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_REPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.SELLING_CONTRACT_REPORT_DATE_NULLABLE)
	private Date sellingContractReportDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NUMBER_LENGTH)
	private String customerNumber;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_NAME_LENGTH)
	private String customerName;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_ASSIGNMENT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_ASSIGNMENT_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_ASSIGNMENT_DATE_NULLABLE)
	private Date customerAssignmentDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	private String customerCategoryCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PROCESSING_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.PROCESSING_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PROCESSING_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PROCESSING_TYPE_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.PROCESSING_TYPE_CODE_LENGTH)
	private String processingTypeCode;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DEALER_ID_NULLABLE)
	private BCcDealerEO nadinOrderDealer;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.NADIN_ORDER_DATE_NULLABLE)
	private Date nadinOrderDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ORDER_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.ORDER_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.ORDER_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ORDER_DEALER_ID_NULLABLE)
	private BCcDealerEO orderDealer;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ORDER_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.ORDER_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ORDER_DATE_NULLABLE)
	private Date orderDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ORDER_CANCELLATION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.ORDER_CANCELLATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ORDER_CANCELLATION_DATE_NULLABLE)
	private Date orderCancellationDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.IMPORTER_INVOICE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.IMPORTER_INVOICE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.IMPORTER_INVOICE_DATE_NULLABLE)
	private Date importerInvoiceDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PRODUCTION_WEEK_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PRODUCTION_WEEK_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PRODUCTION_WEEK_NULLABLE)
	private Integer productionWeek;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PRODUCTION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PRODUCTION_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PRODUCTION_DATE_NULLABLE)
	private Date productionDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ARRIVED_TO_IMPORTER_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.ARRIVED_TO_IMPORTER_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ARRIVED_TO_IMPORTER_DATE_NULLABLE)
	private Date arrivedToImporterDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.SHIPPED_FROM_IMPORTER_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.SHIPPED_FROM_IMPORTER_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.SHIPPED_FROM_IMPORTER_DATE_NULLABLE)
	private Date shippedFromImporterDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_INVOICE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_INVOICE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_INVOICE_DATE_NULLABLE)
	private Date plannedInvoiceDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.INVOICE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.INVOICE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.INVOICE_DATE_NULLABLE)
	private Date invoiceDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.DESIRED_WEEK_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.DESIRED_WEEK_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.DESIRED_WEEK_DATE_NULLABLE)
	private Date desiredWeekDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.SCHEDULED_WEEK_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.SCHEDULED_WEEK_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.SCHEDULED_WEEK_DATE_NULLABLE)
	private Date scheduledWeekDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.FIRST_REGISTRATION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.FIRST_REGISTRATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.FIRST_REGISTRATION_DATE_NULLABLE)
	private Date firstRegistrationDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.LICENSE_PLATE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_ENTITY.LICENSE_PLATE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.LICENSE_PLATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.LICENSE_PLATE_NULLABLE, length = BCcgMetadata.DCA_CAR_ENTITY.LICENSE_PLATE_LENGTH)
	private String licensePlate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.SUPPLIER_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.SUPPLIER_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.SUPPLIER_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.SUPPLIER_DEALER_ID_NULLABLE)
	private BCcDealerEO supplierDealer;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.SELLING_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.SELLING_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.SELLING_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.SELLING_DEALER_ID_NULLABLE)
	private BCcDealerEO sellingDealer;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.DELIVERY_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.DELIVERY_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.DELIVERY_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.DELIVERY_DEALER_ID_NULLABLE)
	private BCcDealerEO deliveryDealer;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.IS_RESERVED_BY_SEAT_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.IS_RESERVED_BY_SEAT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.IS_RESERVED_BY_SEAT_NULLABLE)
	private boolean isReservedBySeat;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.TRANSSHIP_POINT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	private BCcTransshipPointEO transshipPoint;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_NULLABLE)
	private Date plannedTransshipPointArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_VH_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_VH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_VH_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_VH_ID_NULLABLE)
	private BCcCarValueHistoryEO plannedTransshipPointArrivalDateValueHistory;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_TP_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_TP_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_TP_ARRIVAL_DATE_NULLABLE)
	private Date calculatedTransshipPointArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	private Date actualTransshipPointArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	private Date correctedActualTransshipPointArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_ARRIVAL_DATE_VH_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_ARRIVAL_DATE_VH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_ARRIVAL_DATE_VH_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_ARRIVAL_DATE_VH_ID_NULLABLE)
	private BCcCarValueHistoryEO correctedActualTransshipPointArrivalDateValueHistory;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE)
	private Date effectiveActualTransshipPointArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CURRENT_TP_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_TP_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_TP_ARRIVAL_DATE_NULLABLE)
	private Date currentTransshipPointArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_DATE_NULLABLE)
	private Date plannedTransshipPointDepartureDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_VH_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_VH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_VH_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_VH_ID_NULLABLE)
	private BCcCarValueHistoryEO plannedTransshipPointDepartureDateValueHistory;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_TP_DEPARTURE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_TP_DEPARTURE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_TP_DEPARTURE_DATE_NULLABLE)
	private Date calculatedTransshipPointDepartureDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	private Date actualTransshipPointDepartureDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	private Date correctedActualTransshipPointDepartureDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_DEPART_DATE_VH_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_DEPART_DATE_VH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_DEPART_DATE_VH_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_TP_DEPART_DATE_VH_ID_NULLABLE)
	private BCcCarValueHistoryEO correctedActualTransshipPointDepartureDateValueHistory;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_TP_DEPARTURE_DATE_NULLABLE)
	private Date effectiveActualTransshipPointDepartureDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CURRENT_TP_DEPARTURE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_TP_DEPARTURE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_TP_DEPARTURE_DATE_NULLABLE)
	private Date currentTransshipPointDepartureDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_DATE_NULLABLE)
	private Date plannedStockArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_VH_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_VH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_VH_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_VH_ID_NULLABLE)
	private BCcCarValueHistoryEO plannedStockArrivalDateValueHistory;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_STOCK_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_STOCK_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_STOCK_ARRIVAL_DATE_NULLABLE)
	private Date calculatedStockArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	private Date actualStockArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	private Date correctedActualStockArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_STOCK_ARRI_DATE_VH_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_STOCK_ARRI_DATE_VH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_STOCK_ARRI_DATE_VH_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CORR_ACT_STOCK_ARRI_DATE_VH_ID_NULLABLE)
	private BCcCarValueHistoryEO correctedActualStockArrivalDateValueHistory;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE)
	private Date effectiveStockArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CURRENT_STOCK_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_STOCK_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_STOCK_ARRIVAL_DATE_NULLABLE)
	private Date currentStockArrivalDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DELIVERY_DATE_NULLABLE)
	private Date plannedCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DEL_DATE_VH_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DEL_DATE_VH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DEL_DATE_VH_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DEL_DATE_VH_ID_NULLABLE)
	private BCcCarValueHistoryEO plannedCustomerDeliveryDateValueHistory;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CALCULATED_CUST_DELIVERY_DATE_NULLABLE)
	private Date calculatedCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.EXPECTED_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.EXPECTED_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.EXPECTED_CUST_DELIVERY_DATE_NULLABLE)
	private Date expectedCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.REPORTED_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.REPORTED_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.REPORTED_CUST_DELIVERY_DATE_NULLABLE)
	private Date reportedCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.ACTUAL_CUST_DELIVERY_DATE_NULLABLE)
	private Date actualCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE)
	private Date effectiveActualCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CURRENT_CUST_DELIVERY_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_CUST_DELIVERY_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_CUST_DELIVERY_DATE_NULLABLE)
	private Date currentCustomerDeliveryDate;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.CURRENT_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.CURRENT_DEALER_ID_NULLABLE)
	private BCcDealerEO currentDealer;

	@Nullable(BCcgMetadata.DCA_CAR_ENTITY.INCONSISTENCY_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_ENTITY.INCONSISTENCY_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_ENTITY.INCONSISTENCY_COUNT_NULLABLE)
	private Integer inconsistencyCount;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_EQUIPMENT_EO.CAR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarEquipmentEO> carEquipmentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_NADIN_ACTION_EO.CAR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarNadinActionEO> carNadinActionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_PLANNING_PARAMETER_EO.CAR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarPlanningParameterEO> carPlanningParameterCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCarEO> externalCarCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarEO}
	 */
	public BCcCarEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCarId();
	}

	/**
	 * Gets car id.
	 *
	 * @return the carId
	 */
	public BCcDataId getCarId() {
		return carId;
	}

	/**
	 * Gets commission number.
	 *
	 * @return the commissionNumber
	 */
	public String getCommissionNumber() {
		return commissionNumber;
	}

	/**
	 * Sets commission number.
	 *
	 * @param aCommissionNumber the commissionNumber to set
	 */
	public void setCommissionNumber(String aCommissionNumber) {
		commissionNumber = aCommissionNumber;
	}

	/**
	 * Gets commission year.
	 *
	 * @return the commissionYear
	 */
	public Integer getCommissionYear() {
		return commissionYear;
	}

	/**
	 * Sets commission year.
	 *
	 * @param aCommissionYear the commissionYear to set
	 */
	public void setCommissionYear(Integer aCommissionYear) {
		commissionYear = aCommissionYear;
	}

	/**
	 * Gets vin.
	 *
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * Sets vin.
	 *
	 * @param aVin the vin to set
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * Gets car brand.
	 *
	 * @return the car brand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * Sets car brand.
	 *
	 * @param aCarBrand the car brand
	 */
	public void setCarBrand(BCnCarBrand aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * Gets car line code.
	 *
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Sets car line code.
	 *
	 * @param aCarLineCode the carLineCode to set
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	/**
	 * Gets car line name.
	 *
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * Sets car line name.
	 *
	 * @param aCarLineName the carLineName to set
	 */
	public void setCarLineName(String aCarLineName) {
		carLineName = aCarLineName;
	}

	/**
	 * Gets car line group name.
	 *
	 * @return the carLineGroupName
	 */
	public String getCarLineGroupName() {
		return carLineGroupName;
	}

	/**
	 * Sets car line group name.
	 *
	 * @param aCarLineGroupName the carLineGroupName to set
	 */
	public void setCarLineGroupName(String aCarLineGroupName) {
		carLineGroupName = aCarLineGroupName;
	}

	/**
	 * Gets car model code.
	 *
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * Sets car model code.
	 *
	 * @param aCarModelCode the carModelCode to set
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * Gets car model name.
	 *
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * Sets car model name.
	 *
	 * @param aCarModelName the carModelName to set
	 */
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * @return the carModelExtensionCode
	 */
	public String getCarModelExtensionCode() {
		return carModelExtensionCode;
	}

	/**
	 * @param aCarModelExtensionCode the carModelExtensionCode
	 */
	public void setCarModelExtensionCode(String aCarModelExtensionCode) {
		carModelExtensionCode = aCarModelExtensionCode;
	}

	/**
	 * Gets special car model name.
	 *
	 * @return the specialCarModelName
	 */
	public String getSpecialCarModelName() {
		return specialCarModelName;
	}

	/**
	 * Sets special car model name.
	 *
	 * @param aSpecialCarModelName the specialCarModelName to set
	 */
	public void setSpecialCarModelName(String aSpecialCarModelName) {
		specialCarModelName = aSpecialCarModelName;
	}

	/**
	 * Gets car model year.
	 *
	 * @return the carModelYear
	 */
	public String getCarModelYear() {
		return carModelYear;
	}

	/**
	 * Sets car model year.
	 *
	 * @param aCarModelYear the carModelYear to set
	 */
	public void setCarModelYear(String aCarModelYear) {
		carModelYear = aCarModelYear;
	}

	/**
	 * Gets car equipment line code.
	 *
	 * @return the carEquipmentLineCode
	 */
	public String getCarEquipmentLineCode() {
		return carEquipmentLineCode;
	}

	/**
	 * Sets car equipment line code.
	 *
	 * @param aCarEquipmentLineCode the carEquipmentLineCode to set
	 */
	public void setCarEquipmentLineCode(String aCarEquipmentLineCode) {
		carEquipmentLineCode = aCarEquipmentLineCode;
	}

	/**
	 * Gets car equipment line name.
	 *
	 * @return the carEquipmentLineName
	 */
	public String getCarEquipmentLineName() {
		return carEquipmentLineName;
	}

	/**
	 * Sets car equipment line name.
	 *
	 * @param aCarEquipmentLineName the carEquipmentLineName to set
	 */
	public void setCarEquipmentLineName(String aCarEquipmentLineName) {
		carEquipmentLineName = aCarEquipmentLineName;
	}

	/**
	 * Gets car color code.
	 *
	 * @return the carColorCode
	 */
	public String getCarColorCode() {
		return carColorCode;
	}

	/**
	 * Sets car color code.
	 *
	 * @param aCarColorCode the carColorCode to set
	 */
	public void setCarColorCode(String aCarColorCode) {
		carColorCode = aCarColorCode;
	}

	/**
	 * Gets car color name.
	 *
	 * @return the carColorName
	 */
	public String getCarColorName() {
		return carColorName;
	}

	/**
	 * Sets car color name.
	 *
	 * @param aCarColorName the carColorName to set
	 */
	public void setCarColorName(String aCarColorName) {
		carColorName = aCarColorName;
	}

	/**
	 * Gets car motor code.
	 *
	 * @return the carMotorCode
	 */
	public String getCarMotorCode() {
		return carMotorCode;
	}

	/**
	 * Sets car motor code.
	 *
	 * @param aCarMotorCode the carMotorCode to set
	 */
	public void setCarMotorCode(String aCarMotorCode) {
		carMotorCode = aCarMotorCode;
	}

	/**
	 * Gets car motor name.
	 *
	 * @return the carMotorName
	 */
	public String getCarMotorName() {
		return carMotorName;
	}

	/**
	 * Sets car motor name.
	 *
	 * @param aCarMotorName the carMotorName to set
	 */
	public void setCarMotorName(String aCarMotorName) {
		carMotorName = aCarMotorName;
	}

	/**
	 * Gets car fuel type.
	 *
	 * @return the carFuelType
	 */
	public BCnCarFuelType getCarFuelType() {
		return carFuelType;
	}

	/**
	 * Sets car fuel type.
	 *
	 * @param aCarFuelType the carFuelType to set
	 */
	public void setCarFuelType(BCnCarFuelType aCarFuelType) {
		carFuelType = aCarFuelType;
	}

	/**
	 * @return the carStatusCode
	 */
	public String getCarStatusCode() {
		return carStatusCode;
	}

	/**
	 * @param aCarStatusCode the carStatusCode
	 */
	public void setCarStatusCode(String aCarStatusCode) {
		carStatusCode = aCarStatusCode;
	}

	/**
	 * Gets car status name.
	 *
	 * @return the carStatusName
	 */
	public String getCarStatusName() {
		return carStatusName;
	}

	/**
	 * Sets car status name.
	 *
	 * @param aCarStatusName the carStatusName to set
	 */
	public void setCarStatusName(String aCarStatusName) {
		carStatusName = aCarStatusName;
	}

	/**
	 * Gets selling contract date.
	 *
	 * @return the sellingContractDate
	 */
	public Date getSellingContractDate() {
		return sellingContractDate;
	}

	/**
	 * Sets selling contract date.
	 *
	 * @param aSellingContractDate the sellingContractDate to set
	 */
	public void setSellingContractDate(Date aSellingContractDate) {
		sellingContractDate = aSellingContractDate;
	}

	/**
	 * Gets selling contract report date.
	 *
	 * @return the sellingContractReportDate
	 */
	public Date getSellingContractReportDate() {
		return sellingContractReportDate;
	}

	/**
	 * Sets selling contract report date.
	 *
	 * @param aSellingContractReportDate the sellingContractReportDate to set
	 */
	public void setSellingContractReportDate(Date aSellingContractReportDate) {
		sellingContractReportDate = aSellingContractReportDate;
	}

	/**
	 * Gets customer number.
	 *
	 * @return the customerNumber
	 */
	public String getCustomerNumber() {
		return customerNumber;
	}

	/**
	 * Sets customer number.
	 *
	 * @param aCustomerNumber the customerNumber to set
	 */
	public void setCustomerNumber(String aCustomerNumber) {
		customerNumber = aCustomerNumber;
	}

	/**
	 * Gets customer name.
	 *
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * Sets customer name.
	 *
	 * @param aCustomerName the customerName to set
	 */
	public void setCustomerName(String aCustomerName) {
		customerName = aCustomerName;
	}

	/**
	 * @return the customerAssignmentDate
	 */
	public Date getCustomerAssignmentDate() {
		return customerAssignmentDate;
	}

	/**
	 * @param aCustomerAssignmentDate the customerAssignmentDate
	 */
	public void setCustomerAssignmentDate(Date aCustomerAssignmentDate) {
		customerAssignmentDate = aCustomerAssignmentDate;
	}

	/**
	 * Is assigned to customer boolean.
	 *
	 * @return the boolean
	 */
	public boolean isAssignedToCustomer() {
		return customerAssignmentDate != null;
	}

	/**
	 * Gets customer category code.
	 *
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * Sets customer category code.
	 *
	 * @param aCustomerCategoryCode the customerCategoryCode to set
	 */
	public void setCustomerCategoryCode(String aCustomerCategoryCode) {
		customerCategoryCode = aCustomerCategoryCode;
	}

	/**
	 * @return the processingTypeCode
	 */
	public String getProcessingTypeCode() {
		return processingTypeCode;
	}

	/**
	 * @param aProcessingTypeCode the processingTypeCode
	 */
	public void setProcessingTypeCode(String aProcessingTypeCode) {
		processingTypeCode = aProcessingTypeCode;
	}

	/**
	 * Gets nadin order dealer.
	 *
	 * @return the nadinOrderDealer
	 */
	public BCcDealerEO getNadinOrderDealer() {
		return nadinOrderDealer;
	}

	/**
	 * Sets nadin order dealer.
	 *
	 * @param aNadinOrderDealer the nadinOrderDealer to set
	 */
	public void setNadinOrderDealer(BCcDealerEO aNadinOrderDealer) {
		nadinOrderDealer = aNadinOrderDealer;
	}

	/**
	 * Gets nadin order date.
	 *
	 * @return the nadinOrderDate
	 */
	public Date getNadinOrderDate() {
		return nadinOrderDate;
	}

	/**
	 * Sets nadin order date.
	 *
	 * @param aNadinOrderDate the nadinOrderDate to set
	 */
	public void setNadinOrderDate(Date aNadinOrderDate) {
		nadinOrderDate = aNadinOrderDate;
	}

	/**
	 * Gets order dealer.
	 *
	 * @return the orderDealer
	 */
	public BCcDealerEO getOrderDealer() {
		return orderDealer;
	}

	/**
	 * Sets order dealer.
	 *
	 * @param aOrderDealer the orderDealer to set
	 */
	public void setOrderDealer(BCcDealerEO aOrderDealer) {
		orderDealer = aOrderDealer;
	}

	/**
	 * Gets order date.
	 *
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * Sets order date.
	 *
	 * @param aOrderDate the orderDate to set
	 */
	public void setOrderDate(Date aOrderDate) {
		orderDate = aOrderDate;
	}

	/**
	 * Gets order cancellation date.
	 *
	 * @return the orderCancellationDate
	 */
	public Date getOrderCancellationDate() {
		return orderCancellationDate;
	}

	/**
	 * Sets order cancellation date.
	 *
	 * @param aOrderCancellationDate the orderCancellationDate to set
	 */
	public void setOrderCancellationDate(Date aOrderCancellationDate) {
		orderCancellationDate = aOrderCancellationDate;
	}

	/**
	 * Gets importer invoice date.
	 *
	 * @return the importerInvoiceDate
	 */
	public Date getImporterInvoiceDate() {
		return importerInvoiceDate;
	}

	/**
	 * Sets importer invoice date.
	 *
	 * @param aImporterInvoiceDate the importerInvoiceDate to set
	 */
	public void setImporterInvoiceDate(Date aImporterInvoiceDate) {
		importerInvoiceDate = aImporterInvoiceDate;
	}

	/**
	 * Gets production week.
	 *
	 * @return the productionWeek
	 */
	public Integer getProductionWeek() {
		return productionWeek;
	}

	/**
	 * Sets production week.
	 *
	 * @param aProductionWeek the productionWeek to set
	 */
	public void setProductionWeek(Integer aProductionWeek) {
		productionWeek = aProductionWeek;
	}

	/**
	 * Gets production date.
	 *
	 * @return the production date
	 */
	public Date getProductionDate() {
		return productionDate;
	}

	/**
	 * Sets production date.
	 *
	 * @param aProductionDate the production date
	 */
	public void setProductionDate(Date aProductionDate) {
		productionDate = aProductionDate;
	}

	/**
	 * Gets arrived to importer date.
	 *
	 * @return the arrivedToImporterDate arrived to importer date
	 */
	public Date getArrivedToImporterDate() {
		return arrivedToImporterDate;
	}

	/**
	 * Sets arrived to importer date.
	 *
	 * @param aArrivedToImporterDate the arrivedToImporterDate to set
	 */
	public void setArrivedToImporterDate(Date aArrivedToImporterDate) {
		arrivedToImporterDate = aArrivedToImporterDate;
	}

	/**
	 * Gets shipped from importer date.
	 *
	 * @return the shippedFromImporterDate
	 */
	public Date getShippedFromImporterDate() {
		return shippedFromImporterDate;
	}

	/**
	 * Sets shipped from importer date.
	 *
	 * @param aShippedFromImporterDate the shippedFromImporterDate to set
	 */
	public void setShippedFromImporterDate(Date aShippedFromImporterDate) {
		shippedFromImporterDate = aShippedFromImporterDate;
	}

	/**
	 * Gets planned invoice date.
	 *
	 * @return planned invoice date
	 */
	public Date getPlannedInvoiceDate() {
		return plannedInvoiceDate;
	}

	/**
	 * Sets planned invoice date.
	 *
	 * @param aPlannedInvoiceDate planned invoice date
	 */
	public void setPlannedInvoiceDate(Date aPlannedInvoiceDate) {
		plannedInvoiceDate = aPlannedInvoiceDate;
	}

	/**
	 * @return invoice date
	 */
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @param aInvoiceDate invoice date
	 */
	public void setInvoiceDate(Date aInvoiceDate) {
		invoiceDate = aInvoiceDate;
	}

	/**
	 * Gets desired week date.
	 *
	 * @return the desiredWeekDate
	 */
	public Date getDesiredWeekDate() {
		return desiredWeekDate;
	}

	/**
	 * Sets desired week date.
	 *
	 * @param aDesiredWeekDate the desiredWeekDate to set
	 */
	public void setDesiredWeekDate(Date aDesiredWeekDate) {
		desiredWeekDate = aDesiredWeekDate;
	}

	/**
	 * Gets scheduled week date.
	 *
	 * @return the scheduledWeekDate
	 */
	public Date getScheduledWeekDate() {
		return scheduledWeekDate;
	}

	/**
	 * Sets scheduled week date.
	 *
	 * @param aScheduledWeekDate the scheduledWeekDate to set
	 */
	public void setScheduledWeekDate(Date aScheduledWeekDate) {
		scheduledWeekDate = aScheduledWeekDate;
	}

	/**
	 * Gets first registration date.
	 *
	 * @return the firstRegistrationDate
	 */
	public Date getFirstRegistrationDate() {
		return firstRegistrationDate;
	}

	/**
	 * Sets first registration date.
	 *
	 * @param aFirstRegistrationDate the firstRegistrationDate to set
	 */
	public void setFirstRegistrationDate(Date aFirstRegistrationDate) {
		firstRegistrationDate = aFirstRegistrationDate;
	}

	/**
	 * Gets license plate.
	 *
	 * @return the licensePlate
	 */
	public String getLicensePlate() {
		return licensePlate;
	}

	/**
	 * Sets license plate.
	 *
	 * @param aLicensePlate the licensePlate to set
	 */
	public void setLicensePlate(String aLicensePlate) {
		licensePlate = aLicensePlate;
	}

	/**
	 * @return the supplierDealer
	 */
	public BCcDealerEO getSupplierDealer() {
		return supplierDealer;
	}

	/**
	 * @param aSupplierDealer the supplierDealer
	 */
	public void setSupplierDealer(BCcDealerEO aSupplierDealer) {
		supplierDealer = aSupplierDealer;
	}

	/**
	 * Gets selling dealer.
	 *
	 * @return the sellingDealer
	 */
	public BCcDealerEO getSellingDealer() {
		return sellingDealer;
	}

	/**
	 * Sets selling dealer.
	 *
	 * @param aSellingDealer the sellingDealer to set
	 */
	public void setSellingDealer(BCcDealerEO aSellingDealer) {
		sellingDealer = aSellingDealer;
	}

	/**
	 * Gets delivery dealer.
	 *
	 * @return the delivery dealer
	 */
	public BCcDealerEO getDeliveryDealer() {
		return deliveryDealer;
	}

	/**
	 * Sets delivery dealer.
	 *
	 * @param aDeliveryDealer the delivery dealer
	 */
	public void setDeliveryDealer(BCcDealerEO aDeliveryDealer) {
		deliveryDealer = aDeliveryDealer;
	}

	/**
	 * Is reserved boolean.
	 *
	 * @return the boolean
	 */
	public boolean isReservedBySeat() {
		return isReservedBySeat;
	}

	/**
	 * Sets reserved.
	 *
	 * @param aReservedBySeat the reserved
	 */
	public void setReservedBySeat(boolean aReservedBySeat) {
		isReservedBySeat = aReservedBySeat;
	}

	/**
	 * Gets transship point.
	 *
	 * @return the transship point
	 */
	public BCcTransshipPointEO getTransshipPoint() {
		return transshipPoint;
	}

	/**
	 * Sets transship point.
	 *
	 * @param aTransshipPoint the transship point
	 */
	public void setTransshipPoint(BCcTransshipPointEO aTransshipPoint) {
		transshipPoint = aTransshipPoint;
	}

	/**
	 * Gets planned transship point arrival date.
	 *
	 * @return the planned transship point arrival date
	 */
	public Date getPlannedTransshipPointArrivalDate() {
		return plannedTransshipPointArrivalDate;
	}

	/**
	 * Sets planned transship point arrival date.
	 *
	 * @param aPlannedTransshipPointArrivalDate the planned transship point arrival date
	 */
	public void setPlannedTransshipPointArrivalDate(Date aPlannedTransshipPointArrivalDate) {
		plannedTransshipPointArrivalDate = aPlannedTransshipPointArrivalDate;
	}

	/**
	 * Gets planned transship point arrival date value history.
	 *
	 * @return the planned transship point arrival date value history
	 */
	public BCcCarValueHistoryEO getPlannedTransshipPointArrivalDateValueHistory() {
		return plannedTransshipPointArrivalDateValueHistory;
	}

	/**
	 * Sets planned transship point arrival date value history.
	 *
	 * @param aPlannedTransshipPointArrivalDateValueHistory the planned transship point arrival date value history
	 */
	public void setPlannedTransshipPointArrivalDateValueHistory(BCcCarValueHistoryEO aPlannedTransshipPointArrivalDateValueHistory) {
		plannedTransshipPointArrivalDateValueHistory = aPlannedTransshipPointArrivalDateValueHistory;
	}

	/**
	 * Gets calculated transship point arrival date.
	 *
	 * @return the calculated transship point arrival date
	 */
	public Date getCalculatedTransshipPointArrivalDate() {
		return calculatedTransshipPointArrivalDate;
	}

	/**
	 * Sets calculated transship point arrival date.
	 *
	 * @param aCalculatedTransshipPointArrivalDate the calculated transship point arrival date
	 */
	public void setCalculatedTransshipPointArrivalDate(Date aCalculatedTransshipPointArrivalDate) {
		calculatedTransshipPointArrivalDate = aCalculatedTransshipPointArrivalDate;
	}

	/**
	 * Gets actual transship point arrival date.
	 *
	 * @return the actual transship point arrival date
	 */
	public Date getActualTransshipPointArrivalDate() {
		return actualTransshipPointArrivalDate;
	}

	/**
	 * Sets actual transship point arrival date.
	 *
	 * @param aActualTransshipPointArrivalDate the actual transship point arrival date
	 */
	public void setActualTransshipPointArrivalDate(Date aActualTransshipPointArrivalDate) {
		actualTransshipPointArrivalDate = aActualTransshipPointArrivalDate;
	}

	/**
	 * Gets corrected actual transship point arrival date.
	 *
	 * @return the corrected actual transship point arrival date
	 */
	public Date getCorrectedActualTransshipPointArrivalDate() {
		return correctedActualTransshipPointArrivalDate;
	}

	/**
	 * Sets corrected actual transship point arrival date.
	 *
	 * @param aCorrectedActualTransshipPointArrivalDate the corrected actual transship point arrival date
	 */
	public void setCorrectedActualTransshipPointArrivalDate(Date aCorrectedActualTransshipPointArrivalDate) {
		correctedActualTransshipPointArrivalDate = aCorrectedActualTransshipPointArrivalDate;
	}

	/**
	 * Gets corrected actual transship point arrival date value history.
	 *
	 * @return the corrected actual transship point arrival date value history
	 */
	public BCcCarValueHistoryEO getCorrectedActualTransshipPointArrivalDateValueHistory() {
		return correctedActualTransshipPointArrivalDateValueHistory;
	}

	/**
	 * Sets corrected actual transship point arrival date value history.
	 *
	 * @param aCorrectedActualTransshipPointArrivalDateValueHistory the corrected actual transship point arrival date value history
	 */
	public void setCorrectedActualTransshipPointArrivalDateValueHistory(BCcCarValueHistoryEO aCorrectedActualTransshipPointArrivalDateValueHistory) {
		correctedActualTransshipPointArrivalDateValueHistory = aCorrectedActualTransshipPointArrivalDateValueHistory;
	}

	/**
	 * @return the effectiveActualTransshipPointArrivalDate
	 */
	public Date getEffectiveActualTransshipPointArrivalDate() {
		return effectiveActualTransshipPointArrivalDate;
	}

	/**
	 * @param aEffectiveActualTransshipPointArrivalDate the effectiveActualTransshipPointArrivalDate
	 */
	public void setEffectiveActualTransshipPointArrivalDate(Date aEffectiveActualTransshipPointArrivalDate) {
		effectiveActualTransshipPointArrivalDate = aEffectiveActualTransshipPointArrivalDate;
	}

	/**
	 * Gets current transship point arrival date.
	 *
	 * @return the current transship point arrival date
	 */
	public Date getCurrentTransshipPointArrivalDate() {
		return currentTransshipPointArrivalDate;
	}

	/**
	 * Sets current transship point arrival date.
	 *
	 * @param aCurrentTransshipPointArrivalDate the current transship point arrival date
	 */
	public void setCurrentTransshipPointArrivalDate(Date aCurrentTransshipPointArrivalDate) {
		currentTransshipPointArrivalDate = aCurrentTransshipPointArrivalDate;
	}

	/**
	 * Gets planned transship point departure date.
	 *
	 * @return the planned transship point departure date
	 */
	public Date getPlannedTransshipPointDepartureDate() {
		return plannedTransshipPointDepartureDate;
	}

	/**
	 * Sets planned transship point departure date.
	 *
	 * @param aPlannedTransshipPointDepartureDate the planned transship point departure date
	 */
	public void setPlannedTransshipPointDepartureDate(Date aPlannedTransshipPointDepartureDate) {
		plannedTransshipPointDepartureDate = aPlannedTransshipPointDepartureDate;
	}

	/**
	 * Gets planned transship point departure date value history.
	 *
	 * @return the planned transship point departure date value history
	 */
	public BCcCarValueHistoryEO getPlannedTransshipPointDepartureDateValueHistory() {
		return plannedTransshipPointDepartureDateValueHistory;
	}

	/**
	 * Sets planned transship point departure date value history.
	 *
	 * @param aPlannedTransshipPointDepartureDateValueHistory the planned transship point departure date value history
	 */
	public void setPlannedTransshipPointDepartureDateValueHistory(BCcCarValueHistoryEO aPlannedTransshipPointDepartureDateValueHistory) {
		plannedTransshipPointDepartureDateValueHistory = aPlannedTransshipPointDepartureDateValueHistory;
	}

	/**
	 * Gets calculated transship point departure date.
	 *
	 * @return the calculated transship point departure date
	 */
	public Date getCalculatedTransshipPointDepartureDate() {
		return calculatedTransshipPointDepartureDate;
	}

	/**
	 * Sets calculated transship point departure date.
	 *
	 * @param aCalculatedTransshipPointDepartureDate the calculated transship point departure date
	 */
	public void setCalculatedTransshipPointDepartureDate(Date aCalculatedTransshipPointDepartureDate) {
		calculatedTransshipPointDepartureDate = aCalculatedTransshipPointDepartureDate;
	}

	/**
	 * Gets actual transship point departure date.
	 *
	 * @return the actual transship point departure date
	 */
	public Date getActualTransshipPointDepartureDate() {
		return actualTransshipPointDepartureDate;
	}

	/**
	 * Sets actual transship point departure date.
	 *
	 * @param aActualTransshipPointDepartureDate the actual transship point departure date
	 */
	public void setActualTransshipPointDepartureDate(Date aActualTransshipPointDepartureDate) {
		actualTransshipPointDepartureDate = aActualTransshipPointDepartureDate;
	}

	/**
	 * Gets corrected actual transship point departure date.
	 *
	 * @return the corrected actual transship point departure date
	 */
	public Date getCorrectedActualTransshipPointDepartureDate() {
		return correctedActualTransshipPointDepartureDate;
	}

	/**
	 * Sets corrected actual transship point departure date.
	 *
	 * @param aCorrectedActualTransshipPointDepartureDate the corrected actual transship point departure date
	 */
	public void setCorrectedActualTransshipPointDepartureDate(Date aCorrectedActualTransshipPointDepartureDate) {
		correctedActualTransshipPointDepartureDate = aCorrectedActualTransshipPointDepartureDate;
	}

	/**
	 * Gets corrected actual transship point departure date value history.
	 *
	 * @return the corrected actual transship point departure date value history
	 */
	public BCcCarValueHistoryEO getCorrectedActualTransshipPointDepartureDateValueHistory() {
		return correctedActualTransshipPointDepartureDateValueHistory;
	}

	/**
	 * Sets corrected actual transship point departure date value history.
	 *
	 * @param aCorrectedActualTransshipPointDepartureDateValueHistory the corrected actual transship point departure date value history
	 */
	public void setCorrectedActualTransshipPointDepartureDateValueHistory(BCcCarValueHistoryEO aCorrectedActualTransshipPointDepartureDateValueHistory) {
		correctedActualTransshipPointDepartureDateValueHistory = aCorrectedActualTransshipPointDepartureDateValueHistory;
	}

	/**
	 * @return the effectiveActualTransshipPointDepartureDate
	 */
	public Date getEffectiveActualTransshipPointDepartureDate() {
		return effectiveActualTransshipPointDepartureDate;
	}

	/**
	 * @param aEffectiveActualTransshipPointDepartureDate the effectiveActualTransshipPointDepartureDate
	 */
	public void setEffectiveActualTransshipPointDepartureDate(Date aEffectiveActualTransshipPointDepartureDate) {
		effectiveActualTransshipPointDepartureDate = aEffectiveActualTransshipPointDepartureDate;
	}

	/**
	 * Gets current transship point departure date.
	 *
	 * @return the current transship point departure date
	 */
	public Date getCurrentTransshipPointDepartureDate() {
		return currentTransshipPointDepartureDate;
	}

	/**
	 * Sets current transship point departure date.
	 *
	 * @param aCurrentTransshipPointDepartureDate the current transship point departure date
	 */
	public void setCurrentTransshipPointDepartureDate(Date aCurrentTransshipPointDepartureDate) {
		currentTransshipPointDepartureDate = aCurrentTransshipPointDepartureDate;
	}

	/**
	 * Gets planned stock arrival date.
	 *
	 * @return the planned stock arrival date
	 */
	public Date getPlannedStockArrivalDate() {
		return plannedStockArrivalDate;
	}

	/**
	 * Sets planned stock arrival date.
	 *
	 * @param aPlannedStockArrivalDate the planned stock arrival date
	 */
	public void setPlannedStockArrivalDate(Date aPlannedStockArrivalDate) {
		plannedStockArrivalDate = aPlannedStockArrivalDate;
	}

	/**
	 * Gets planned stock arrival date value history.
	 *
	 * @return the planned stock arrival date value history
	 */
	public BCcCarValueHistoryEO getPlannedStockArrivalDateValueHistory() {
		return plannedStockArrivalDateValueHistory;
	}

	/**
	 * Sets planned stock arrival date value history.
	 *
	 * @param aPlannedStockArrivalDateValueHistory the planned stock arrival date value history
	 */
	public void setPlannedStockArrivalDateValueHistory(BCcCarValueHistoryEO aPlannedStockArrivalDateValueHistory) {
		plannedStockArrivalDateValueHistory = aPlannedStockArrivalDateValueHistory;
	}

	/**
	 * Gets calculated stock arrival date.
	 *
	 * @return the calculated stock arrival date
	 */
	public Date getCalculatedStockArrivalDate() {
		return calculatedStockArrivalDate;
	}

	/**
	 * Sets calculated stock arrival date.
	 *
	 * @param aCalculatedStockArrivalDate the calculated stock arrival date
	 */
	public void setCalculatedStockArrivalDate(Date aCalculatedStockArrivalDate) {
		calculatedStockArrivalDate = aCalculatedStockArrivalDate;
	}

	/**
	 * Gets actual stock arrival date.
	 *
	 * @return the actual stock arrival date
	 */
	public Date getActualStockArrivalDate() {
		return actualStockArrivalDate;
	}

	/**
	 * Sets actual stock arrival date.
	 *
	 * @param aActualStockArrivalDate the actual stock arrival date
	 */
	public void setActualStockArrivalDate(Date aActualStockArrivalDate) {
		actualStockArrivalDate = aActualStockArrivalDate;
	}

	/**
	 * Gets corrected actual stock arrival date.
	 *
	 * @return the corrected actual stock arrival date
	 */
	public Date getCorrectedActualStockArrivalDate() {
		return correctedActualStockArrivalDate;
	}

	/**
	 * Sets corrected actual stock arrival date.
	 *
	 * @param aCorrectedActualStockArrivalDate the corrected actual stock arrival date
	 */
	public void setCorrectedActualStockArrivalDate(Date aCorrectedActualStockArrivalDate) {
		correctedActualStockArrivalDate = aCorrectedActualStockArrivalDate;
	}

	/**
	 * Gets corrected actual stock arrival date value history.
	 *
	 * @return the corrected actual stock arrival date value history
	 */
	public BCcCarValueHistoryEO getCorrectedActualStockArrivalDateValueHistory() {
		return correctedActualStockArrivalDateValueHistory;
	}

	/**
	 * Sets corrected actual stock arrival date value history.
	 *
	 * @param aCorrectedActualStockArrivalDateValueHistory the corrected actual stock arrival date value history
	 */
	public void setCorrectedActualStockArrivalDateValueHistory(BCcCarValueHistoryEO aCorrectedActualStockArrivalDateValueHistory) {
		correctedActualStockArrivalDateValueHistory = aCorrectedActualStockArrivalDateValueHistory;
	}

	/**
	 * @return the effectiveStockArrivalDate
	 */
	public Date getEffectiveStockArrivalDate() {
		return effectiveStockArrivalDate;
	}

	/**
	 * @param aEffectiveStockArrivalDate the effectiveStockArrivalDate
	 */
	public void setEffectiveStockArrivalDate(Date aEffectiveStockArrivalDate) {
		effectiveStockArrivalDate = aEffectiveStockArrivalDate;
	}

	/**
	 * Gets current stock arrival date.
	 *
	 * @return the current stock arrival date
	 */
	public Date getCurrentStockArrivalDate() {
		return currentStockArrivalDate;
	}

	/**
	 * Sets current stock arrival date.
	 *
	 * @param aCurrentStockArrivalDate the current stock arrival date
	 */
	public void setCurrentStockArrivalDate(Date aCurrentStockArrivalDate) {
		currentStockArrivalDate = aCurrentStockArrivalDate;
	}

	/**
	 * Gets planned customer delivery date.
	 *
	 * @return the planned customer delivery date
	 */
	public Date getPlannedCustomerDeliveryDate() {
		return plannedCustomerDeliveryDate;
	}

	/**
	 * Sets planned customer delivery date.
	 *
	 * @param aPlannedCustomerDeliveryDate the planned customer delivery date
	 */
	public void setPlannedCustomerDeliveryDate(Date aPlannedCustomerDeliveryDate) {
		plannedCustomerDeliveryDate = aPlannedCustomerDeliveryDate;
	}

	/**
	 * Gets planned customer delivery date value history.
	 *
	 * @return the planned customer delivery date value history
	 */
	public BCcCarValueHistoryEO getPlannedCustomerDeliveryDateValueHistory() {
		return plannedCustomerDeliveryDateValueHistory;
	}

	/**
	 * Sets planned customer delivery date value history.
	 *
	 * @param aPlannedCustomerDeliveryDateValueHistory the planned customer delivery date value history
	 */
	public void setPlannedCustomerDeliveryDateValueHistory(BCcCarValueHistoryEO aPlannedCustomerDeliveryDateValueHistory) {
		plannedCustomerDeliveryDateValueHistory = aPlannedCustomerDeliveryDateValueHistory;
	}

	/**
	 * Gets calculated customer delivery date.
	 *
	 * @return the calculated customer delivery date
	 */
	public Date getCalculatedCustomerDeliveryDate() {
		return calculatedCustomerDeliveryDate;
	}

	/**
	 * Sets calculated customer delivery date.
	 *
	 * @param aCalculatedCustomerDeliveryDate the calculated customer delivery date
	 */
	public void setCalculatedCustomerDeliveryDate(Date aCalculatedCustomerDeliveryDate) {
		calculatedCustomerDeliveryDate = aCalculatedCustomerDeliveryDate;
	}

	/**
	 * Gets expected customer delivery date.
	 *
	 * @return the expected customer delivery date
	 */
	public Date getExpectedCustomerDeliveryDate() {
		return expectedCustomerDeliveryDate;
	}

	/**
	 * Sets expected customer delivery date.
	 *
	 * @param aExpectedCustomerDeliveryDate the expected customer delivery date
	 */
	public void setExpectedCustomerDeliveryDate(Date aExpectedCustomerDeliveryDate) {
		expectedCustomerDeliveryDate = aExpectedCustomerDeliveryDate;
	}

	/**
	 * Gets reported customer delivery date.
	 *
	 * @return the reported customer delivery date
	 */
	public Date getReportedCustomerDeliveryDate() {
		return reportedCustomerDeliveryDate;
	}

	/**
	 * Sets reported customer delivery date.
	 *
	 * @param aReportedCustomerDeliveryDate the reported customer delivery date
	 */
	public void setReportedCustomerDeliveryDate(Date aReportedCustomerDeliveryDate) {
		reportedCustomerDeliveryDate = aReportedCustomerDeliveryDate;
	}

	/**
	 * Gets actual customer delivery date.
	 *
	 * @return the actual customer delivery date
	 */
	public Date getActualCustomerDeliveryDate() {
		return actualCustomerDeliveryDate;
	}

	/**
	 * Sets actual customer delivery date.
	 *
	 * @param aActualCustomerDeliveryDate the actual customer delivery date
	 */
	public void setActualCustomerDeliveryDate(Date aActualCustomerDeliveryDate) {
		actualCustomerDeliveryDate = aActualCustomerDeliveryDate;
	}

	/**
	 * @return the effectiveActualCustomerDeliveryDate
	 */
	public Date getEffectiveActualCustomerDeliveryDate() {
		return effectiveActualCustomerDeliveryDate;
	}

	/**
	 * @param aEffectiveActualCustomerDeliveryDate the effectiveActualCustomerDeliveryDate
	 */
	public void setEffectiveActualCustomerDeliveryDate(Date aEffectiveActualCustomerDeliveryDate) {
		effectiveActualCustomerDeliveryDate = aEffectiveActualCustomerDeliveryDate;
	}

	/**
	 * Gets current customer delivery date.
	 *
	 * @return the current customer delivery date
	 */
	public Date getCurrentCustomerDeliveryDate() {
		return currentCustomerDeliveryDate;
	}

	/**
	 * Sets current customer delivery date.
	 *
	 * @param aCurrentCustomerDeliveryDate the current customer delivery date
	 */
	public void setCurrentCustomerDeliveryDate(Date aCurrentCustomerDeliveryDate) {
		currentCustomerDeliveryDate = aCurrentCustomerDeliveryDate;
	}

	/**
	 * Gets current dealer.
	 *
	 * @return the currentDealer
	 */
	public BCcDealerEO getCurrentDealer() {
		return currentDealer;
	}

	/**
	 * Sets current dealer.
	 *
	 * @param aCurrentDealer the currentDealer to set
	 */
	public void setCurrentDealer(BCcDealerEO aCurrentDealer) {
		currentDealer = aCurrentDealer;
	}

	/**
	 * Gets current dealer id.
	 *
	 * @return the identifier of the current dealer
	 */
	public BCcDataId getCurrentDealerId() {
		if (currentDealer == null) {
			return null;
		}
		else {
			return currentDealer.getDealerId();
		}
	}

	/**
	 * Gets inconsistency count.
	 *
	 * @return the inconsistencyCount
	 */
	public Integer getInconsistencyCount() {
		return inconsistencyCount;
	}

	/**
	 * Sets inconsistency count.
	 *
	 * @param aInconsistencyCount the inconsistencyCount to set
	 */
	public void setInconsistencyCount(Integer aInconsistencyCount) {
		inconsistencyCount = aInconsistencyCount;
	}

	/**
	 * Gets car equipment collection.
	 *
	 * @return the carEquipmentCollection
	 */
	public Collection<BCcCarEquipmentEO> getCarEquipmentCollection() {
		return carEquipmentCollection;
	}

	/**
	 * Gets car nadin action collection.
	 *
	 * @return the carNadinActionCollection
	 */
	public Collection<BCcCarNadinActionEO> getCarNadinActionCollection() {
		return carNadinActionCollection;
	}

	/**
	 * @return the carPlanningParameterCollection
	 */
	public Collection<BCcCarPlanningParameterEO> getCarPlanningParameterCollection() {
		return carPlanningParameterCollection;
	}

	/**
	 * Gets external car collection.
	 *
	 * @return the externalCarList
	 */
	public Collection<BCcExternalCarEO> getExternalCarCollection() {
		return externalCarCollection;
	}
}
