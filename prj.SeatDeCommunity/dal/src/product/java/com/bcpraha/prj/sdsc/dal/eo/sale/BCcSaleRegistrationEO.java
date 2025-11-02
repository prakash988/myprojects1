package com.bcpraha.prj.sdsc.dal.eo.sale;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarFuelType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcCarFuelTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcCarTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleRegistrationStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleRegistrationTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationEO}
 * </p>
 * <p>
 * Description: Sale registration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2790 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSaleRegistrationEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_REGISTRATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_REGISTRATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_REGISTRATION_ID_NULLABLE, unique = true)
	private BCcDataId saleRegistrationId;

	@ManyToOne(optional = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.DEPARTMENT_ID_NULLABLE, fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@ManyToOne(optional = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALESMAN_ID_NULLABLE, fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_NUMBER_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_NUMBER_LENGTH)
	private String commissionNumber;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_YEAR_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_YEAR_NULLABLE)
	private Integer commissionYear;

	@Type(type = BCcSaleRegistrationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_TYPE_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_TYPE_LENGTH)
	private BCnSaleRegistrationType registrationType;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_DATE_NULLABLE)
	private Date registrationDate;

	@Type(type = BCcSaleRegistrationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_STATE_NULLABLE)
	private BCnSaleRegistrationState registrationState;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_STATE_CHANGED_AT_NULLABLE)
	private Date registrationStateChangedAt;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_INDEX_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.REGISTRATION_INDEX_NULLABLE)
	private Integer registrationIndex;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_NAME1_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_NAME1_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_NAME1_LENGTH)
	private String customerName1;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_NAME2_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_NAME2_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_NAME2_LENGTH)
	private String customerName2;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_CATEGORY_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUSTOMER_CATEGORY_LENGTH)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.WHOLESALE_CONTRACT_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.WHOLESALE_CONTRACT_NUMBER_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.WHOLESALE_CONTRACT_NUMBER_LENGTH)
	private String wholesaleContractNumber;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.VIN_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.VIN_LENGTH)
	private String vin;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_BRAND_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_BRAND_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_BRAND_LENGTH)
	private BCnCarBrand carBrand;

	@ManyToOne(optional = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_DEALER_ID_NULLABLE, fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_DEALER_ID_NULLABLE)
	private BCcDealerEO saleDealer;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALESMAN_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALESMAN_NUMBER_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALESMAN_NUMBER_LENGTH)
	private String salesmanNumber;

	@Type(type = BCcCarTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_TYPE_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_TYPE_LENGTH)
	private BCnCarType carType;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_CODE_LENGTH)
	private String carModelCode;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_NAME_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_NAME_LENGTH)
	private String carModelName;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_LINE_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_LINE_NAME_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_LINE_NAME_LENGTH)
	private String carLineName;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_EQUIPMENT_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_EQUIPMENT_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_MODEL_EQUIPMENT_LENGTH)
	private String carModelEquipment;

	@Type(type = BCcCarFuelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_FUEL_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_FUEL_TYPE_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_FUEL_TYPE_LENGTH)
	private BCnCarFuelType carFuelType;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_PR_CODES_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_PR_CODES_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_PR_CODES_LENGTH)
	private String carPrCodes;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_ACTION_CODES_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_ACTION_CODES_NULLABLE, length = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_ACTION_CODES_LENGTH)
	private String carActionCodes;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.IS_CAR_DELIVERED_DIRECTLY_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.IS_CAR_DELIVERED_DIRECTLY_NULLABLE)
	private Boolean carDeliveredDirectly;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SELLING_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SELLING_DATE_NULLABLE)
	private Date sellingDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUST_SALE_REPORTING_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CUST_SALE_REPORTING_DATE_NULLABLE)
	private Date customerSaleReportingDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_REPORTING_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_REPORTING_DATE_NULLABLE)
	private Date saleReportingDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.FIRST_REGISTRATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.FIRST_REGISTRATION_DATE_NULLABLE)
	private Date firstRegistrationDate;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.INVOICE_UPE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.INVOICE_UPE_NULLABLE)
	private BigDecimal invoiceUpe;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CATALOG_UPE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CATALOG_UPE_NULLABLE)
	private BigDecimal catalogUpe;

	@Formula("coalesce(" + BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.INVOICE_UPE_FIELD_NAME + ", "
			+ BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CATALOG_UPE_FIELD_NAME + ")")
	private BigDecimal upe;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CANCELED_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CANCELED_NULLABLE)
	private boolean canceled;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CANCEL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CANCEL_DESCRIPTION_NULLABLE)
	private String cancelDescription;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.UPDATE_ENABLED_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.UPDATE_ENABLED_NULLABLE)
	private boolean updateEnabled;

	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_BONUS_APPLICATION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.CAR_BONUS_APPLICATION_NUMBER_NULLABLE)
	private Long carBonusApplicationNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.EXTERNAL_CAR_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.EXTERNAL_CAR_CHANGED_AT_NULLABLE)
	private Date externalCarChangedAt;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumns({
			@JoinColumn(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_GS_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_NUMBER_NULLABLE, insertable = false, updatable = false),
			@JoinColumn(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_YEAR_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_GS_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_YEAR_NULLABLE, insertable = false, updatable = false)
	})
	private BCcExternalGsCarEO externalGsCar;

	/**
	 * Constructs {@link BCcSaleRegistrationEO}
	 */
	public BCcSaleRegistrationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSaleRegistrationId();
	}

	/**
	 * @return the saleRegistrationId
	 */
	public BCcDataId getSaleRegistrationId() {
		return saleRegistrationId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @param aDepartment the department
	 */
	public void setDepartment(BCcDepartmentEO aDepartment) {
		department = aDepartment;
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		if (salesman == null) {
			return null;
		}
		else {
			return salesman.getSalesmanId();
		}
	}

	/**
	 * @return the commissionNumber
	 */
	public String getCommissionNumber() {
		return commissionNumber;
	}

	/**
	 * @param aCommissionNumber the commissionNumber to set
	 */
	public void setCommissionNumber(String aCommissionNumber) {
		commissionNumber = aCommissionNumber;
	}

	/**
	 * @return the commissionYear
	 */
	public Integer getCommissionYear() {
		return commissionYear;
	}

	/**
	 * @param aCommissionYear the commissionYear to set
	 */
	public void setCommissionYear(Integer aCommissionYear) {
		commissionYear = aCommissionYear;
	}

	/**
	 * @return the registrationType
	 */
	public BCnSaleRegistrationType getRegistrationType() {
		return registrationType;
	}

	/**
	 * @param aRegistrationType the registrationType to set
	 */
	public void setRegistrationType(BCnSaleRegistrationType aRegistrationType) {
		registrationType = aRegistrationType;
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
	 * @return the registrationState
	 */
	public BCnSaleRegistrationState getRegistrationState() {
		return registrationState;
	}

	/**
	 * @param aRegistrationState the registrationState
	 */
	public void setRegistrationState(BCnSaleRegistrationState aRegistrationState) {
		registrationState = aRegistrationState;
	}

	/**
	 * @return the registrationStateChangedAt
	 */
	public Date getRegistrationStateChangedAt() {
		return registrationStateChangedAt;
	}

	/**
	 * @param aRegistrationStateChangedAt the registrationStateChangedAt
	 */
	public void setRegistrationStateChangedAt(Date aRegistrationStateChangedAt) {
		registrationStateChangedAt = aRegistrationStateChangedAt;
	}

	/**
	 * @return the registrationIndex
	 */
	public Integer getRegistrationIndex() {
		return registrationIndex;
	}

	/**
	 * @param aRegistrationIndex the registrationIndex
	 */
	public void setRegistrationIndex(Integer aRegistrationIndex) {
		registrationIndex = aRegistrationIndex;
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
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @param aCustomerCategoryCode the customerCategoryCode to set
	 */
	public void setCustomerCategoryCode(String aCustomerCategoryCode) {
		customerCategoryCode = aCustomerCategoryCode;
	}

	/**
	 * @return the wholesaleContractNumber
	 */
	public String getWholesaleContractNumber() {
		return wholesaleContractNumber;
	}

	/**
	 * @param aWholesaleContractNumber the wholesaleContractNumber to set
	 */
	public void setWholesaleContractNumber(String aWholesaleContractNumber) {
		wholesaleContractNumber = aWholesaleContractNumber;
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
	 * @return the saleDealer
	 */
	public BCcDealerEO getSaleDealer() {
		return saleDealer;
	}

	/**
	 * @param aSaleDealer the saleDealer to set
	 */
	public void setSaleDealer(BCcDealerEO aSaleDealer) {
		saleDealer = aSaleDealer;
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
	 * @return the carType
	 */
	public BCnCarType getCarType() {
		return carType;
	}

	/**
	 * @param aCarType the carType to set
	 */
	public void setCarType(BCnCarType aCarType) {
		carType = aCarType;
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		if (carModelCode == null) {
			return null;
		}
		else {
			return carModelCode.length() >= 3 ? carModelCode.substring(0, 3) : null;
		}
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @param aCarModelCode the carModelCode to set
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @param aCarModelName the carModelName to set
	 */
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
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
	 * @return the carModelEquipment
	 */
	public String getCarModelEquipment() {
		return carModelEquipment;
	}

	/**
	 * @param aCarModelEquipment the carModelEquipment to set
	 */
	public void setCarModelEquipment(String aCarModelEquipment) {
		carModelEquipment = aCarModelEquipment;
	}

	/**
	 * @return the car fuel type
	 */
	public BCnCarFuelType getCarFuelType() {
		return carFuelType;
	}

	/**
	 * @param aCarFuelType the car fuel type
	 */
	public void setCarFuelType(BCnCarFuelType aCarFuelType) {
		carFuelType = aCarFuelType;
	}

	/**
	 * @return the carPrCodes
	 */
	public String getCarPrCodes() {
		return carPrCodes;
	}

	/**
	 * @return the list of car PR codes
	 */
	public String[] getCarPrCodeList() {

		String[] list = StringUtils.split(carPrCodes, ";");
		return list;
	}

	/**
	 * @param aCarPrCodes the carPrCodes to set
	 */
	public void setCarPrCodes(String aCarPrCodes) {
		carPrCodes = aCarPrCodes;
	}

	/**
	 * @return the carActionCodes
	 */
	public String getCarActionCodes() {
		return carActionCodes;
	}

	/**
	 * @return the list of car action codes
	 */
	public String[] getCarActionCodeList() {

		String[] list = StringUtils.split(carActionCodes, ";");
		return list;
	}

	/**
	 * @param aCarActionCodes the carActionCodes to set
	 */
	public void setCarActionCodes(String aCarActionCodes) {
		carActionCodes = aCarActionCodes;
	}

	/**
	 * @return the carDeliveredDirectly
	 */
	public Boolean getCarDeliveredDirectly() {
		return carDeliveredDirectly;
	}

	/**
	 * @param aCarDeliveredDirectly the carDeliveredDirectly to set
	 */
	public void setCarDeliveredDirectly(Boolean aCarDeliveredDirectly) {
		carDeliveredDirectly = aCarDeliveredDirectly;
	}

	/**
	 * @return the sellingDate
	 */
	public Date getSellingDate() {
		return sellingDate;
	}

	/**
	 * @param aSellingDate the sellingDate to set
	 */
	public void setSellingDate(Date aSellingDate) {
		sellingDate = aSellingDate;
	}

	/**
	 * @return the customerSaleReportingDate
	 */
	public Date getCustomerSaleReportingDate() {
		return customerSaleReportingDate;
	}

	/**
	 * @param aCustomerSaleReportingDate the customerSaleReportingDate to set
	 */
	public void setCustomerSaleReportingDate(Date aCustomerSaleReportingDate) {
		customerSaleReportingDate = aCustomerSaleReportingDate;
	}

	/**
	 * @return the saleReportingDate
	 */
	public Date getSaleReportingDate() {
		return saleReportingDate;
	}

	/**
	 * @param aSaleReportingDate the saleReportingDate to set
	 */
	public void setSaleReportingDate(Date aSaleReportingDate) {
		saleReportingDate = aSaleReportingDate;
	}

	/**
	 * @return the firstRegistrationDate
	 */
	public Date getFirstRegistrationDate() {
		return firstRegistrationDate;
	}

	/**
	 * @param aFirstRegistrationDate the firstRegistrationDate
	 */
	public void setFirstRegistrationDate(Date aFirstRegistrationDate) {
		firstRegistrationDate = aFirstRegistrationDate;
	}

	/**
	 * @return the invoiceUpe
	 */
	public BigDecimal getInvoiceUpe() {
		return invoiceUpe;
	}

	/**
	 * @param aInvoiceUpe the invoiceUpe to set
	 */
	public void setInvoiceUpe(BigDecimal aInvoiceUpe) {
		invoiceUpe = aInvoiceUpe;
		upe = invoiceUpe != null ? invoiceUpe : catalogUpe;
	}

	/**
	 * @return the catalogUpe
	 */
	public BigDecimal getCatalogUpe() {
		return catalogUpe;
	}

	/**
	 * @param aCatalogUpe the catalogUpe to set
	 */
	public void setCatalogUpe(BigDecimal aCatalogUpe) {
		catalogUpe = aCatalogUpe;
		upe = invoiceUpe != null ? invoiceUpe : catalogUpe;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @return the canceled
	 */
	public boolean isCanceled() {
		return canceled;
	}

	/**
	 * @param aCanceled the canceled to set
	 */
	public void setCanceled(boolean aCanceled) {
		canceled = aCanceled;
	}

	/**
	 * @return the cancelDescription
	 */
	public String getCancelDescription() {
		return cancelDescription;
	}

	/**
	 * @param aCancelDescription the cancelDescription to set
	 */
	public void setCancelDescription(String aCancelDescription) {
		cancelDescription = aCancelDescription;
	}

	/**
	 * @return the updateEnabled
	 */
	public boolean isUpdateEnabled() {
		return updateEnabled;
	}

	/**
	 * @param aUpdateEnabled the updateEnabled to set
	 */
	public void setUpdateEnabled(boolean aUpdateEnabled) {
		updateEnabled = aUpdateEnabled;
	}

	/**
	 * @return the carBonusApplicationNumber
	 */
	public Long getCarBonusApplicationNumber() {
		return carBonusApplicationNumber;
	}

	/**
	 * @param aCarBonusApplicationNumber the carBonusApplicationNumber to set
	 */
	public void setCarBonusApplicationNumber(Long aCarBonusApplicationNumber) {
		carBonusApplicationNumber = aCarBonusApplicationNumber;
	}

	/**
	 * @return the externalCarChangedAt
	 */
	public Date getExternalCarChangedAt() {
		return externalCarChangedAt;
	}

	/**
	 * @param aExternalCarChangedAt the externalCarChangedAt
	 */
	public void setExternalCarChangedAt(Date aExternalCarChangedAt) {
		externalCarChangedAt = aExternalCarChangedAt;
	}

	/**
	 * @return the externalGsCar
	 */
	public BCcExternalGsCarEO getExternalGsCar() {
		return externalGsCar;
	}
}
