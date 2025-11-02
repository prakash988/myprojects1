package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeForGridEO}
 * </p>
 * <p>
 * Description: Payment term lead time for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.03.2023 15:34
 */
@Entity
@Table(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcPaymentTermLeadTimeForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_FIELD_NAME, unique = true)
	private BCcDataId paymentTermLeadTimeId;

	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String paymentTermLeadTimeCode;

	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.LEAD_TIME_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer leadTimeInDays;

	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.MARKET_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String marketCodes;

	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PAYMENT_TERM_LEAD_TIME_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcPaymentTermLeadTimeForGridEO}
	 */
	public BCcPaymentTermLeadTimeForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermLeadTimeId();
	}

	/**
	 * @return the paymentTermLeadTimeId
	 */
	public BCcDataId getPaymentTermLeadTimeId() {
		return paymentTermLeadTimeId;
	}

	/**
	 * @return the paymentTermLeadTimeCode
	 */
	public String getPaymentTermLeadTimeCode() {
		return paymentTermLeadTimeCode;
	}

	/**
	 * @return the leadTimeInDays
	 */
	public Integer getLeadTimeInDays() {
		return leadTimeInDays;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the marketCodes
	 */
	public String getMarketCodes() {
		return marketCodes;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
