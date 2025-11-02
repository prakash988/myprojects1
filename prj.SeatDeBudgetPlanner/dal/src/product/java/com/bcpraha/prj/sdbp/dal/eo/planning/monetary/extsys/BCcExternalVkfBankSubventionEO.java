package com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalVkfCarEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalVkfBankSubventionEO}
 * </p>
 * <p>
 * Description: External VKF bank subvention
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 14:51
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.ENTITY_NAME)
public class BCcExternalVkfBankSubventionEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.VKF_BANK_SUBVENTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long vkfBankSubventionIdent;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.VKF_BANK_ACTION_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcExternalVkfBankActionGroupEO externalVkfBankActionGroup;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal amount;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumns({
			@JoinColumn(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false),
			@JoinColumn(name = BCcgMetadata.V_ESR_VKF_BANK_SUBVENTION_ENTITY.COMMISSION_YEAR_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	})
	private BCcExternalVkfCarEO externalVkfCar;

	@Override
	protected Object getBusinessKey() {
		return getVkfBankSubventionIdent();
	}

	/**
	 * @return the vkfBankSubventionIdent
	 */
	public Long getVkfBankSubventionIdent() {
		return vkfBankSubventionIdent;
	}

	/**
	 * @return the externalVkfBankActionGroup
	 */
	public BCcExternalVkfBankActionGroupEO getExternalVkfBankActionGroup() {
		return externalVkfBankActionGroup;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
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
	 * @return the externalVkfCar
	 */
	public BCcExternalVkfCarEO getExternalVkfCar() {
		return externalVkfCar;
	}
}
