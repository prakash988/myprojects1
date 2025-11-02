package com.bcpraha.prj.sdsc.dal.eo.sale;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarFuelType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcCarFuelTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalGsCarEO}
 * </p>
 * <p>
 * Description: External GS car EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2790 $
 * @date 15.1.2011 13:58:18
 */

@Entity
@Table(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.ENTITY_NAME)
public class BCcExternalGsCarEO extends BCcCommonEO implements BCiExternalGsCarEO {

	@Id
	private BCcExternalGsCarPrimaryKeyEO primaryKey;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_BRAND_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBrand carBrand;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_MODEL_EQUIPMENT_FIELD_NAME, insertable = false, updatable = false)
	private String carModelEquipment;

	@Type(type = BCcCarFuelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_FUEL_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarFuelType carFuelType;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_PR_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String carPrCodes;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CAR_ACTION_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String carActionCodes;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.IS_CAR_DELIVERED_DIRECTLY_FIELD_NAME, insertable = false, updatable = false)
	private Boolean carDeliveredDirectly;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CUSTOMER_NAME1_FIELD_NAME, insertable = false, updatable = false)
	private String customerName1;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CUSTOMER_NAME2_FIELD_NAME, insertable = false, updatable = false)
	private String customerName2;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CUSTOMER_CATEGORY_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.WHOLESALE_CONTRACT_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String wholesaleContractNumber;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.SALESMAN_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.SELLING_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date sellingDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CUST_SALE_REPORTING_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date customerSaleReportingDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.SALE_REPORTING_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date saleReportingDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.FIRST_REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date firstRegistrationDate;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.INVOICE_UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal invoiceUpe;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CATALOG_UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal catalogUpe;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.IS_USED_CAR_FIELD_NAME, insertable = false, updatable = false)
	private Boolean usedCar;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
	}

	@Override
	public String getCommissionNumber() {
		return commissionNumber;
	}

	@Override
	public Integer getCommissionYear() {
		return commissionYear;
	}

	@Override
	public String getVin() {
		return vin;
	}

	@Override
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	@Override
	public String getCarModelCode() {
		return carModelCode;
	}

	@Override
	public String getCarModelName() {
		return carModelName;
	}

	@Override
	public String getCarLineName() {
		return carLineName;
	}

	@Override
	public String getCarModelEquipment() {
		return carModelEquipment;
	}

	@Override
	public BCnCarFuelType getCarFuelType() {
		return carFuelType;
	}

	@Override
	public String getCarPrCodes() {
		return carPrCodes;
	}

	@Override
	public String getCarActionCodes() {
		return carActionCodes;
	}

	@Override
	public Boolean getCarDeliveredDirectly() {
		return carDeliveredDirectly;
	}

	@Override
	public String getCustomerName1() {
		return customerName1;
	}

	@Override
	public String getCustomerName2() {
		return customerName2;
	}

	@Override
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	@Override
	public String getWholesaleContractNumber() {
		return wholesaleContractNumber;
	}

	@Override
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the salesmanNumber
	 */
	public String getSalesmanNumber() {
		return salesmanNumber;
	}

	@Override
	public Date getSellingDate() {
		return sellingDate;
	}

	@Override
	public Date getCustomerSaleReportingDate() {
		return customerSaleReportingDate;
	}

	@Override
	public Date getSaleReportingDate() {
		return saleReportingDate;
	}

	@Override
	public Date getFirstRegistrationDate() {
		return firstRegistrationDate;
	}

	@Override
	public BigDecimal getInvoiceUpe() {
		return invoiceUpe;
	}

	@Override
	public BigDecimal getCatalogUpe() {
		return catalogUpe;
	}

	@Override
	public Boolean getUsedCar() {
		return usedCar;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
