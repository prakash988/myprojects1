package com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalIncentiveActionState;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalIncentiveActionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalVkfIncentiveActionEO}
 * </p>
 * <p>
 * Description: External VKF incentive action EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 13:58
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.ENTITY_NAME)
public class BCcExternalVkfIncentiveActionEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.VKF_INCENTIVE_ACTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long vkfIncentiveActionIdent;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcPromoteActionEO promoteAction;

	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.ACTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String actionCode;

	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.ACTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String actionName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcExternalIncentiveActionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.ACTION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnExternalIncentiveActionState actionState;

	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.ACCOUNT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String accountName;

	@Column(name = BCcgMetadata.V_ESR_VKF_INCENTIVE_ACTION_ENTITY.BUDGET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String budgetName;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_VKF_APPLICATION_EO.EXTERNAL_VKF_INCENTIVE_ACTION, fetch = FetchType.LAZY)
	@Immutable
	private final Collection<BCcExternalVkfApplicationEO> externalVkfApplicationCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getVkfIncentiveActionIdent();
	}

	/**
	 * @return the vkfIncentiveActionIdent
	 */
	public Long getVkfIncentiveActionIdent() {
		return vkfIncentiveActionIdent;
	}

	/**
	 * @return the promoteAction
	 */
	public BCcPromoteActionEO getPromoteAction() {
		return promoteAction;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the actionCode
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * @return the actionName
	 */
	public String getActionName() {
		return actionName;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the actionState
	 */
	public BCnExternalIncentiveActionState getActionState() {
		return actionState;
	}

	/**
	 * @return the accountName
	 */
	public String getAccountName() {
		return accountName;
	}

	/**
	 * @return the budgetName
	 */
	public String getBudgetName() {
		return budgetName;
	}

	/**
	 * @return the externalVkfApplicationCollection
	 */
	public Collection<BCcExternalVkfApplicationEO> getExternalVkfApplicationCollection() {
		return externalVkfApplicationCollection;
	}
}
