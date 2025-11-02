package com.bcpraha.prj.sdbp.dal.eo.car;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalVkfCarEO}
 * </p>
 * <p>
 * Description: External VKF car EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 11:45
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.ENTITY_NAME)
public class BCcExternalVkfCarEO extends BCcCommonEO {

	@Id
	private BCcExternalVkfCarPrimaryKeyEO primaryKey;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.CAR_BRAND_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBrand carBrand;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.AK_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date akDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.AE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date aeDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.INVOICE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date invoiceDate;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal upe;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_VKF_CAR_NADIN_ACTION_EO.EXTERNAL_VKF_CAR, fetch = FetchType.LAZY)
	@Immutable
	private final Collection<BCcExternalVkfCarNadinActionEO> externalVkfCarNadinActionCollection = new ArrayList<>();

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
	 * @return the carBrand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the akDate
	 */
	public Date getAkDate() {
		return akDate;
	}

	/**
	 * @return the aeDate
	 */
	public Date getAeDate() {
		return aeDate;
	}

	/**
	 * @return the invoiceDate
	 */
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @return the externalVkfCarNadinActionCollection
	 */
	public Collection<BCcExternalVkfCarNadinActionEO> getExternalVkfCarNadinActionCollection() {
		return externalVkfCarNadinActionCollection;
	}
}
