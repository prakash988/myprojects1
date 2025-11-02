package com.bcpraha.prj.psafs.dal.eo.car.extsys;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarEO}
 * </p>
 * <p>
 * Description: External car EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 27.2.2014 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_NULLABLE, unique = true)
	private BCcDataId externalCarId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_LENGTH)
	private String orderNumber;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_DATE_NULLABLE)
	private Date orderDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PRODUCTION_ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PRODUCTION_ORDER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PRODUCTION_ORDER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PRODUCTION_ORDER_NUMBER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PRODUCTION_ORDER_NUMBER_LENGTH)
	private String productionOrderNumber;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_NUMBER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_NUMBER_LENGTH)
	private String salesContractNumber;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_DATE_NULLABLE)
	private Date salesContractDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGISTRATION_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGISTRATION_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGISTRATION_DATE_NULLABLE)
	private Date registrationDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_LENGTH)
	private String vin;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_CODE_LENGTH)
	private String carLineCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LINE_NAME_LENGTH)
	private String carLineName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_BODY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_BODY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_BODY_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_BODY_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_BODY_CODE_LENGTH)
	private String carBodyCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_DESIGN_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_DESIGN_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_DESIGN_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_DESIGN_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_DESIGN_CODE_LENGTH)
	private String carDesignCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ENGINE_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ENGINE_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ENGINE_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ENGINE_TYPE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_ENGINE_TYPE_LENGTH)
	private String carEngineType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_GEAR_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_GEAR_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_GEAR_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_GEAR_TYPE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_GEAR_TYPE_LENGTH)
	private String carGearType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_COUNTRY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_COUNTRY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_COUNTRY_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_COUNTRY_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_COUNTRY_CODE_LENGTH)
	private String carCountryCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_CUSTOMER_SEGMENT_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_CUSTOMER_SEGMENT_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_CUSTOMER_SEGMENT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_CUSTOMER_SEGMENT_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_CUSTOMER_SEGMENT_LENGTH)
	private String carCustomerSegment;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_LENGTH)
	private String carModelYear;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_VERSION_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_VERSION_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_VERSION_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_VERSION_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_YEAR_VERSION_LENGTH)
	private String carModelYearVersion;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_VERSION_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_VERSION_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_VERSION_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_VERSION_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_VERSION_LENGTH)
	private String carModelVersion;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_LENGTH)
	private String carExternalEquipment;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_EQUIPMENT_NAME_LENGTH)
	private String carExternalEquipmentName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_CODE_LENGTH)
	private String carExternalColourCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_EXTERNAL_COLOUR_NAME_LENGTH)
	private String carExternalColourName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_LENGTH)
	private String carInternalEquipment;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_EQUIPMENT_NAME_LENGTH)
	private String carInternalEquipmentName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_CODE_LENGTH)
	private String carInternalColourCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_INTERNAL_COLOUR_NAME_LENGTH)
	private String carInternalColourName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LICENCE_PLATE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LICENCE_PLATE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LICENCE_PLATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LICENCE_PLATE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LICENCE_PLATE_LENGTH)
	private String carLicencePlate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH)
	private String customerContractUsageType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CARE_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	private Integer customerCareType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_SALUTATION_TYPE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_SALUTATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_SALUTATION_TYPE_NULLABLE)
	private Integer customerSalutationType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_1_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_1_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_1_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_1_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_1_LENGTH)
	private String customerName1;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_2_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_2_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_2_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_2_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_NAME_2_LENGTH)
	private String customerName2;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_LENGTH)
	private String streetAndNumber;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_2_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_2_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_2_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_2_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.STREET_AND_NUMBER_2_LENGTH)
	private String streetAndNumber2;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CITY_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ZIP_LENGTH)
	private String zip;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGION_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGION_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGION_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGION_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.REGION_LENGTH)
	private String region;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.COUNTRY_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.COUNTRY_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.COUNTRY_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.COUNTRY_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.COUNTRY_LENGTH)
	private String country;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.PHONE_LENGTH)
	private String phone;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.BIRTHDAY_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.BIRTHDAY_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.BIRTHDAY_NULLABLE)
	private Date birthday;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_SUBSIDIARY_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_SUBSIDIARY_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_SUBSIDIARY_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_SUBSIDIARY_NUMBER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.DEALER_SUBSIDIARY_NUMBER_LENGTH)
	private String dealerSubsidiaryNumber;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.IGNORE_DEALER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.IGNORE_DEALER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.IGNORE_DEALER_NULLABLE)
	private boolean ignoreDealer;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALESMAN_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALESMAN_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALESMAN_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALESMAN_NUMBER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.SALESMAN_NUMBER_LENGTH)
	private String salesmanNumber;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXPORT_DATE_NULLABLE)
	private Date exportDate;

	/**
	 * Constructs {@link BCcExternalCarEO}
	 */
	public BCcExternalCarEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarId();
	}

	/**
	 * @return the externalCarId
	 */
	public BCcDataId getExternalCarId() {
		return externalCarId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @param aOrderNumber the orderNumber to set
	 */
	public void setOrderNumber(String aOrderNumber) {
		orderNumber = aOrderNumber;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @param aOrderDate the orderDate to set
	 */
	public void setOrderDate(Date aOrderDate) {
		orderDate = aOrderDate;
	}

	/**
	 * @return the productionOrderNumber
	 */
	public String getProductionOrderNumber() {
		return productionOrderNumber;
	}

	/**
	 * @param aProductionOrderNumber the productionOrderNumber to set
	 */
	public void setProductionOrderNumber(String aProductionOrderNumber) {
		productionOrderNumber = aProductionOrderNumber;
	}

	/**
	 * @return the salesContractNumber
	 */
	public String getSalesContractNumber() {
		return salesContractNumber;
	}

	/**
	 * @param aSalesContractNumber the salesContractNumber to set
	 */
	public void setSalesContractNumber(String aSalesContractNumber) {
		salesContractNumber = aSalesContractNumber;
	}

	/**
	 * @return the salesContractDate
	 */
	public Date getSalesContractDate() {
		return salesContractDate;
	}

	/**
	 * @param aSalesContractDate the salesContractDate to set
	 */
	public void setSalesContractDate(Date aSalesContractDate) {
		salesContractDate = aSalesContractDate;
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @param aRegistrationDate the registrationDate to set
	 */
	public void setRegistrationDate(Date aRegistrationDate) {
		registrationDate = aRegistrationDate;
	}

	/**
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @param aVin the vin to set
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @return lcdv code
	 */
	public String getLcdvCode() {

		String sb = this.getCarLineCode()
				+ this.getCarBodyCode()
				+ this.getCarDesignCode()
				+ this.getCarEngineType()
				+ this.getCarGearType()
				+ this.getCarCountryCode()
				+ this.getCarCustomerSegment()
				+ this.getCarModelYear()
				+ this.getCarModelYearVersion();
		return sb;
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * @param aCarLineCode the carLineCode to set
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	/**
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @param aCarLineName the carLineName to set
	 */
	public void setCarLineName(String aCarLineName) {
		carLineName = aCarLineName;
	}

	/**
	 * @return the carBodyCode
	 */
	public String getCarBodyCode() {
		return carBodyCode;
	}

	/**
	 * @param aCarBodyCode the carBodyCode to set
	 */
	public void setCarBodyCode(String aCarBodyCode) {
		carBodyCode = aCarBodyCode;
	}

	/**
	 * @return the carDesignCode
	 */
	public String getCarDesignCode() {
		return carDesignCode;
	}

	/**
	 * @param aCarDesignCode the carDesignCode to set
	 */
	public void setCarDesignCode(String aCarDesignCode) {
		carDesignCode = aCarDesignCode;
	}

	/**
	 * @return the carEngineType
	 */
	public String getCarEngineType() {
		return carEngineType;
	}

	/**
	 * @param aCarEngineType the carEngineType to set
	 */
	public void setCarEngineType(String aCarEngineType) {
		carEngineType = aCarEngineType;
	}

	/**
	 * @return the carGearType
	 */
	public String getCarGearType() {
		return carGearType;
	}

	/**
	 * @param aCarGearType the carGearType to set
	 */
	public void setCarGearType(String aCarGearType) {
		carGearType = aCarGearType;
	}

	/**
	 * @return the carCountryCode
	 */
	public String getCarCountryCode() {
		return carCountryCode;
	}

	/**
	 * @param aCarCountryCode the carCountryCode to set
	 */
	public void setCarCountryCode(String aCarCountryCode) {
		carCountryCode = aCarCountryCode;
	}

	/**
	 * @return the carCustomerSegment
	 */
	public String getCarCustomerSegment() {
		return carCustomerSegment;
	}

	/**
	 * @param aCarCustomerSegment the carCustomerSegment to set
	 */
	public void setCarCustomerSegment(String aCarCustomerSegment) {
		carCustomerSegment = aCarCustomerSegment;
	}

	/**
	 * @return the carModelYear
	 */
	public String getCarModelYear() {
		return carModelYear;
	}

	/**
	 * @param aCarModelYear the carModelYear to set
	 */
	public void setCarModelYear(String aCarModelYear) {
		carModelYear = aCarModelYear;
	}

	/**
	 * @return the carModelYearVersion
	 */
	public String getCarModelYearVersion() {
		return carModelYearVersion;
	}

	/**
	 * @param aCarModelYearVersion the carModelYearVersion to set
	 */
	public void setCarModelYearVersion(String aCarModelYearVersion) {
		carModelYearVersion = aCarModelYearVersion;
	}

	/**
	 * @return the carModelVersion
	 */
	public String getCarModelVersion() {
		return carModelVersion;
	}

	/**
	 * @param aCarModelVersion the carModelVersion to set
	 */
	public void setCarModelVersion(String aCarModelVersion) {
		carModelVersion = aCarModelVersion;
	}

	/**
	 * @return the carExternalEquipment
	 */
	public String getCarExternalEquipment() {
		return carExternalEquipment;
	}

	/**
	 * @param aCarExternalEquipment the carExternalEquipment to set
	 */
	public void setCarExternalEquipment(String aCarExternalEquipment) {
		carExternalEquipment = aCarExternalEquipment;
	}

	/**
	 * @return the carExternalEquipmentName
	 */
	public String getCarExternalEquipmentName() {
		return carExternalEquipmentName;
	}

	/**
	 * @param aCarExternalEquipmentName the carExternalEquipmentName to set
	 */
	public void setCarExternalEquipmentName(String aCarExternalEquipmentName) {
		carExternalEquipmentName = aCarExternalEquipmentName;
	}

	/**
	 * @return the carExternalColourCode
	 */
	public String getCarExternalColourCode() {
		return carExternalColourCode;
	}

	/**
	 * @param aCarExternalColourCode the carExternalColourCode to set
	 */
	public void setCarExternalColourCode(String aCarExternalColourCode) {
		carExternalColourCode = aCarExternalColourCode;
	}

	/**
	 * @return the carExternalColourName
	 */
	public String getCarExternalColourName() {
		return carExternalColourName;
	}

	/**
	 * @param aCarExternalColourName the carExternalColourName to set
	 */
	public void setCarExternalColourName(String aCarExternalColourName) {
		carExternalColourName = aCarExternalColourName;
	}

	/**
	 * @return the carInternalEquipment
	 */
	public String getCarInternalEquipment() {
		return carInternalEquipment;
	}

	/**
	 * @param aCarInternalEquipment the carInternalEquipment to set
	 */
	public void setCarInternalEquipment(String aCarInternalEquipment) {
		carInternalEquipment = aCarInternalEquipment;
	}

	/**
	 * @return the carInternalEquipmentName
	 */
	public String getCarInternalEquipmentName() {
		return carInternalEquipmentName;
	}

	/**
	 * @param aCarInternalEquipmentName the carInternalEquipmentName to set
	 */
	public void setCarInternalEquipmentName(String aCarInternalEquipmentName) {
		carInternalEquipmentName = aCarInternalEquipmentName;
	}

	/**
	 * @return the carInternalColourCode
	 */
	public String getCarInternalColourCode() {
		return carInternalColourCode;
	}

	/**
	 * @param aCarInternalColourCode the carInternalColourCode to set
	 */
	public void setCarInternalColourCode(String aCarInternalColourCode) {
		carInternalColourCode = aCarInternalColourCode;
	}

	/**
	 * @return the carInternalColourName
	 */
	public String getCarInternalColourName() {
		return carInternalColourName;
	}

	/**
	 * @param aCarInternalColourName the carInternalColourName to set
	 */
	public void setCarInternalColourName(String aCarInternalColourName) {
		carInternalColourName = aCarInternalColourName;
	}

	/**
	 * @return the carLicencePlate
	 */
	public String getCarLicencePlate() {
		return carLicencePlate;
	}

	/**
	 * @param aCarLicencePlate the carLicencePlate to set
	 */
	public void setCarLicencePlate(String aCarLicencePlate) {
		carLicencePlate = aCarLicencePlate;
	}

	/**
	 * @return the customerContractUsageType
	 */
	public String getCustomerContractUsageType() {
		return customerContractUsageType;
	}

	/**
	 * @param aCustomerContractUsageType the customerContractUsageType to set
	 */
	public void setCustomerContractUsageType(String aCustomerContractUsageType) {
		customerContractUsageType = aCustomerContractUsageType;
	}

	/**
	 * @return the customerCareType
	 */
	public Integer getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * @param aCustomerCareType the customerCareType to set
	 */
	public void setCustomerCareType(Integer aCustomerCareType) {
		customerCareType = aCustomerCareType;
	}

	/**
	 * @return the customerSalutationType
	 */
	public Integer getCustomerSalutationType() {
		return customerSalutationType;
	}

	/**
	 * @param aCustomerSalutationType the customerSalutationType to set
	 */
	public void setCustomerSalutationType(Integer aCustomerSalutationType) {
		customerSalutationType = aCustomerSalutationType;
	}

	/**
	 * @return the customerName1
	 */
	public String getCustomerName1() {
		return customerName1;
	}

	/**
	 * @param aCustomerName1 the customerName1 to set
	 */
	public void setCustomerName1(String aCustomerName1) {
		customerName1 = aCustomerName1;
	}

	/**
	 * @return the customerName2
	 */
	public String getCustomerName2() {
		return customerName2;
	}

	/**
	 * @param aCustomerName2 the customerName2 to set
	 */
	public void setCustomerName2(String aCustomerName2) {
		customerName2 = aCustomerName2;
	}

	/**
	 * @return the streetAndNumber
	 */
	public String getStreetAndNumber() {
		return streetAndNumber;
	}

	/**
	 * @param aStreetAndNumber the streetAndNumber to set
	 */
	public void setStreetAndNumber(String aStreetAndNumber) {
		streetAndNumber = aStreetAndNumber;
	}

	/**
	 * @return the streetAndNumber2
	 */
	public String getStreetAndNumber2() {
		return streetAndNumber2;
	}

	/**
	 * @param aStreetAndNumber2 the streetAndNumber2 to set
	 */
	public void setStreetAndNumber2(String aStreetAndNumber2) {
		streetAndNumber2 = aStreetAndNumber2;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param aCity the city to set
	 */
	public void setCity(String aCity) {
		city = aCity;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @param aZip the zip to set
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	/**
	 * @return the region
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @param aRegion the region to set
	 */
	public void setRegion(String aRegion) {
		region = aRegion;
	}

	/**
	 * @return the country
	 */
	public String getCountry() {
		return country;
	}

	/**
	 * @param aCountry the country to set
	 */
	public void setCountry(String aCountry) {
		country = aCountry;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @param aPhone the phone to set
	 */
	public void setPhone(String aPhone) {
		phone = aPhone;
	}

	/**
	 * @return the birthday
	 */
	public Date getBirthday() {
		return birthday;
	}

	/**
	 * @param aBirthday the birthday to set
	 */
	public void setBirthday(Date aBirthday) {
		birthday = aBirthday;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber to set
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the dealerSubsidiaryNumber
	 */
	public String getDealerSubsidiaryNumber() {
		return dealerSubsidiaryNumber;
	}

	/**
	 * @param aDealerSubsidiaryNumber the dealerSubsidiaryNumber to set
	 */
	public void setDealerSubsidiaryNumber(String aDealerSubsidiaryNumber) {
		dealerSubsidiaryNumber = aDealerSubsidiaryNumber;
	}

	/**
	 * @return the ignoreDealer
	 */
	public boolean isIgnoreDealer() {
		return ignoreDealer;
	}

	/**
	 * @param aIgnoreDealer the ignoreDealer to set
	 */
	public void setIgnoreDealer(boolean aIgnoreDealer) {
		ignoreDealer = aIgnoreDealer;
	}

	/**
	 * @return the salesmanNumber
	 */
	public String getSalesmanNumber() {
		return salesmanNumber;
	}

	/**
	 * @param aSalesmanNumber the salesmanNumber to set
	 */
	public void setSalesmanNumber(String aSalesmanNumber) {
		salesmanNumber = aSalesmanNumber;
	}

	/**
	 * @return the exportDate
	 */
	public Date getExportDate() {
		return exportDate;
	}

	/**
	 * @param aExportDate the exportDate to set
	 */
	public void setExportDate(Date aExportDate) {
		exportDate = aExportDate;
	}

}
