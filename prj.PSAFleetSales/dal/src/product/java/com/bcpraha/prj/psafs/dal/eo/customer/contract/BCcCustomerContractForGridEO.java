package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractExtensionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcUserRoleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractForGridEO}
 * </p>
 * <p>
 * Description: Customer contract for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 3.2.2013 20:08:58
 */

@Entity
@Table(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerContractForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CONTRACT_ID_FIELD_NAME, unique = true)
	private BCcDataId customerContractId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaKamUserName;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaB2bUserName;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.KAM_SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String kamSalesAreaName;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salesAreaName;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contractTypeName;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CONTRACT_USAGE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String contractUsageType;

	@Type(type = BCcCustomerContractStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CONTRACT_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerContractState contractState;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CONTRACT_STATE_CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contractStateChangedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CONTRACT_STATE_CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date contractStateChangedAt;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcCustomerContractExtensionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CONTRACT_EXTENSION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerContractExtensionType contractExtensionType;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.RESPONSIBLE_USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole responsibleUserRole;

	@Column(name = BCcgMetadata.V_CONTRACT_FOR_GRID_ENTITY.CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carCount;

	/**
	 * Constructs {@link BCcCustomerContractForGridEO}
	 */
	public BCcCustomerContractForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractId();
	}

	/**
	 * @return the customerContractId
	 */
	public BCcDataId getCustomerContractId() {
		return customerContractId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return identifier of the dealer
	 */
	public BCcDataId getDealerId() {
		return dealerId;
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
	 * @return the businessCustomerNumber
	 */
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * @return the responsibleSalesAreaKamUserName
	 */
	public String getResponsibleSalesAreaKamUserName() {
		return responsibleSalesAreaKamUserName;
	}

	/**
	 * @return the responsibleSalesAreaB2bUserName
	 */
	public String getResponsibleSalesAreaB2bUserName() {
		return responsibleSalesAreaB2bUserName;
	}

	/**
	 * @return the kamSalesAreaName
	 */
	public String getKamSalesAreaName() {
		return kamSalesAreaName;
	}

	/**
	 * @return the salesAreaName
	 */
	public String getSalesAreaName() {
		return salesAreaName;
	}

	/**
	 * @return the contractTypeName
	 */
	public String getContractTypeName() {
		return contractTypeName;
	}

	/**
	 * @return the contractUsageType
	 */
	public String getContractUsageType() {
		return contractUsageType;
	}

	/**
	 * @return the contractState
	 */
	public BCnCustomerContractState getContractState() {
		return contractState;
	}

	/**
	 * @return the contractStateChangedByUserName
	 */
	public String getContractStateChangedByUserName() {
		return contractStateChangedByUserName;
	}

	/**
	 * @return the contractStateChangedAt
	 */
	public Date getContractStateChangedAt() {
		return contractStateChangedAt;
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
	 * @return the contractExtensionType
	 */
	public BCnCustomerContractExtensionType getContractExtensionType() {
		return contractExtensionType;
	}

	/**
	 * @return the responsibleUserRole
	 */
	public BCnUserRole getResponsibleUserRole() {
		return responsibleUserRole;
	}

	/**
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

}
