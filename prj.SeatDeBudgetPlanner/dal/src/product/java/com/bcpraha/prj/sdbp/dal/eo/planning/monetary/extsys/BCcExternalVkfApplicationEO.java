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

import org.hibernate.annotations.Type;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalApplicationState;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalApplicationStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalVkfCarEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalVkfApplicationEO}
 * </p>
 * <p>
 * Description: External VKF application
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 14:06
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.ENTITY_NAME)
public class BCcExternalVkfApplicationEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.VKF_APPLICATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long vkfApplicationIdent;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.VKF_INCENTIVE_ACTION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcExternalVkfIncentiveActionEO externalVkfIncentiveAction;

	@Type(type = BCcExternalApplicationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.APPLICATION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnExternalApplicationState applicationState;

	@Column(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal amount;

	@Column(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumns({
			@JoinColumn(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false),
			@JoinColumn(name = BCcgMetadata.V_ESR_VKF_APPLICATION_ENTITY.COMMISSION_YEAR_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	})
	private BCcExternalVkfCarEO externalVkfCar;

	@Override
	protected Object getBusinessKey() {
		return getVkfApplicationIdent();
	}

	/**
	 * @return the vkfApplicationIdent
	 */
	public Long getVkfApplicationIdent() {
		return vkfApplicationIdent;
	}

	/**
	 * @return the externalVkfIncentiveActionEO
	 */
	public BCcExternalVkfIncentiveActionEO getExternalVkfIncentiveAction() {
		return externalVkfIncentiveAction;
	}

	/**
	 * @return the applicationState
	 */
	public BCnExternalApplicationState getApplicationState() {
		return applicationState;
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
