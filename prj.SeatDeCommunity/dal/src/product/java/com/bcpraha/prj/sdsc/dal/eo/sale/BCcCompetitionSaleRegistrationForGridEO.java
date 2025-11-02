package com.bcpraha.prj.sdsc.dal.eo.sale;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcCarTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleRegistrationStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCompetitionSaleRegistrationForGridEO}
 * </p>
 * <p>
 * Description: Competition sale registration for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/31/2019 12:10 PM
 */

@Entity
@Table(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCompetitionSaleRegistrationForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.SALE_EVALUATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId saleEvaluationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.DEPARTMENT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId departmentId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_REGISTRATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.SALE_REGISTRATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId saleRegistrationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.SALESMAN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.COMPETITION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId competitionId;

	@Type(type = BCcCarTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.CAR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarType carType;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.CAR_BRAND_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBrand carBrand;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date registrationDate;

	@Type(type = BCcSaleRegistrationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.REGISTRATION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnSaleRegistrationState registrationState;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategory;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.SELLING_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date sellingDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.SALE_REPORTING_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date saleReportingDate;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal upe;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer points;

	@Column(name = BCcgMetadata.V_COMP_SALE_REGISTR_FOR_GRID_ENTITY.COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer coins;

	/**
	 * Constructs {@link BCcCompetitionSaleRegistrationForGridEO}
	 */
	public BCcCompetitionSaleRegistrationForGridEO() {
		super();
	}

	/**
	 * @return the saleEvaluationId
	 */
	public BCcDataId getSaleEvaluationId() {
		return saleEvaluationId;
	}

	/**
	 * @return the departmentId
	 */
	public BCcDataId getDepartmentId() {
		return departmentId;
	}

	/**
	 * @return the saleRegistrationId
	 */
	public BCcDataId getSaleRegistrationId() {
		return saleRegistrationId;
	}

	@Override
	protected Object getBusinessKey() {
		return saleEvaluationId;
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	/**
	 * @return the competitionId
	 */
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	/**
	 * @return the carType
	 */
	public BCnCarType getCarType() {
		return carType;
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
	 * @return car brand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @return the registrationState
	 */
	public BCnSaleRegistrationState getRegistrationState() {
		return registrationState;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @return the customerCategory
	 */
	public String getCustomerCategory() {
		return customerCategory;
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
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @return the sellingDate
	 */
	public Date getSellingDate() {
		return sellingDate;
	}

	/**
	 * @return the saleReportingDate
	 */
	public Date getSaleReportingDate() {
		return saleReportingDate;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

}
