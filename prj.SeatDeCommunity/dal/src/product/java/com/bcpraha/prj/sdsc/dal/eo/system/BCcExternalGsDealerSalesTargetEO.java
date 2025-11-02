package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleBrand;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleBrandTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalGsDealerSalesTargetEO}
 * </p>
 * <p>
 * Description: External GS dealer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 10:52 AM
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_GS_DEALER_SALES_TARGET_ENTITY.ENTITY_NAME)
public class BCcExternalGsDealerSalesTargetEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_SALES_TARGET_ENTITY.DEALER_SALES_TARGET_ID_FIELD_NAME, unique = true, insertable = false, updatable = false)
	private Long dealerSalesTargetIdent;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ESR_GS_DEALER_SALES_TARGET_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcExternalGsDealerEO dealer;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_SALES_TARGET_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Type(type = BCcSaleBrandTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_SALES_TARGET_ENTITY.SALE_BRAND_FIELD_NAME, insertable = false, updatable = false)
	private BCnSaleBrand saleBrand;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_SALES_TARGET_ENTITY.ANNUAL_SALES_TARGET_FIELD_NAME, insertable = false, updatable = false)
	private Integer annualSalesTarget;

	/**
	 * Construct {@link BCcExternalGsDealerSalesTargetEO}
	 */
	public BCcExternalGsDealerSalesTargetEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerSalesTargetIdent();
	}

	/**
	 * @return the dealerSalesTargetIdent
	 */
	public Long getDealerSalesTargetIdent() {
		return dealerSalesTargetIdent;
	}

	/**
	 * @return the dealer
	 */
	public BCcExternalGsDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return sales brand
	 */
	public BCnSaleBrand getSaleBrand() {
		return saleBrand;
	}

	/**
	 * @return the annualSalesTarget
	 */
	public Integer getAnnualSalesTarget() {
		return annualSalesTarget;
	}
}
