package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerBuyPhaseStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerForGridEO}
 * </p>
 * <p>
 * Description: Customer for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 20:08:58
 */

@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, unique = true)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_BROKER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerBrokerIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.STREET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String streetNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.BROKER_FOR_DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId brokerForDealerId;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.IS_LOCAL_DEALER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isLocalDealer;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.RESPONSIBLE_DEALER_PERSON_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleDealerPersonName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaKamUserName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaB2bUserName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.KAM_SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String kamSalesAreaName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salesAreaName;

	@Type(type = BCcCustomerTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerType customerType;

	@Type(type = BCcCustomerBuyPhaseStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_BUY_PHASE_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerBuyPhaseState customerBuyPhaseState;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.IS_DIRECT_CUSTOMER_CARE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectCustomerCare;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerClassificationName;

	@Type(type = BCcCustomerRelationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_RELATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerRelationType customerRelationType;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.VEHICLE_ANNUAL_DEMAND_FIELD_NAME, insertable = false, updatable = false)
	private Integer vehicleAnnualDemand;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_FIELD_NAME, insertable = false, updatable = false)
	private Integer vehicleAnnualDemandForMandant;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.VEHICLE_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer vehicleCount;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contractTypeName;

	@Type(type = BCcCustomerContractStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CONTRACT_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerContractState contractState;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CONTRACT_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date contractValidUntil;

	/**
	 * Constructs {@link BCcCustomerForGridEO}
	 */
	public BCcCustomerForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerId();
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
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
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return the customerBrokerIdent
	 */
	public String getCustomerBrokerIdent() {
		return customerBrokerIdent;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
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
	 * @return the brokerForDealerId
	 */
	public BCcDataId getBrokerForDealerId() {
		return brokerForDealerId;
	}

	/**
	 * @return the isLocalDealer
	 */
	public boolean isLocalDealer() {
		return isLocalDealer;
	}

	/**
	 * @return the responsibleDealerPersonName
	 */
	public String getResponsibleDealerPersonName() {
		return responsibleDealerPersonName;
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
	 * @return the customerType
	 */
	public BCnCustomerType getCustomerType() {
		return customerType;
	}

	/**
	 * @return the customerBuyPhaseState
	 */
	public BCnCustomerBuyPhaseState getCustomerBuyPhaseState() {
		return customerBuyPhaseState;
	}

	/**
	 * @return the isDirectCustomerCare
	 */
	public boolean isDirectCustomerCare() {
		return isDirectCustomerCare;
	}

	/**
	 * @return the customerClassificationName
	 */
	public String getCustomerClassificationName() {
		return customerClassificationName;
	}

	/**
	 * @return the customerRelationType
	 */
	public BCnCustomerRelationType getCustomerRelationType() {
		return customerRelationType;
	}

	/**
	 * @return the vehicleAnnualDemand
	 */
	public Integer getVehicleAnnualDemand() {
		return vehicleAnnualDemand;
	}

	/**
	 * @return the vehicleAnnualDemandForMandant
	 */
	public Integer getVehicleAnnualDemandForMandant() {
		return vehicleAnnualDemandForMandant;
	}

	/**
	 * @return the vehicleCount
	 */
	public Integer getVehicleCount() {
		return vehicleCount;
	}

	/**
	 * @return the contractTypeName
	 */
	public String getContractTypeName() {
		return contractTypeName;
	}

	/**
	 * @return the contractState
	 */
	public BCnCustomerContractState getContractState() {
		return contractState;
	}

	/**
	 * @return the contractValidUntil
	 */
	public Date getContractValidUntil() {
		return contractValidUntil;
	}

}
