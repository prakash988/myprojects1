package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcEmailSupportTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcNoEmailReasonEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerBuyPhaseStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerDealerAccessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInCapableEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerEO}
 * </p>
 * <p>
 * Description: Customer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiOptInCapableEO<BCcCustomerEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE, unique = true)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.RESPONSIBLE_DEALER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.RESPONSIBLE_DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.RESPONSIBLE_DEALER_PERSON_ID_NULLABLE)
	private BCcDealerPersonEO responsibleDealerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.KAM_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.KAM_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.KAM_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO kamSalesArea;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO preferredKamSalesArea;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	private String businessCustomerNumber;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	private String customerNationalIdent;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_LENGTH)
	private String customerName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH)
	private String street;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH)
	private String streetNumber;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CITY_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.ZIP_LENGTH)
	private String zip;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.PHONE_LENGTH)
	private String phone;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.FAX_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.FAX_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.FAX_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.FAX_LENGTH)
	private String fax;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.NO_EMAIL_REASON_NULLABLE)
	@Type(type = BCcNoEmailReasonEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.NO_EMAIL_REASON_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.NO_EMAIL_REASON_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.NO_EMAIL_REASON_LENGTH)
	private BCnNoEmailReason noEmailReason;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE)
	@Type(type = BCcEmailSupportTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_SUPPORT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_SUPPORT_TYPE_LENGTH)
	private BCnEmailSupportType emailSupportType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_CHANGED_BY_NULLABLE)
	private BCcUserEO emailChangedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_CHANGED_AT_NULLABLE)
	private Date emailChangedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.WWW_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.WWW_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.WWW_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.WWW_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.WWW_LENGTH)
	private String www;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_NEW_CUSTOMER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_NEW_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_NEW_CUSTOMER_NULLABLE)
	private boolean isNewCustomer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BROKER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BROKER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BROKER_IDENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BROKER_IDENT_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BROKER_IDENT_LENGTH)
	private String customerBrokerIdent;
	
	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE)
	@Type(type = BCcCustomerTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_LENGTH)
	private BCnCustomerType customerType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUY_PHASE_STATE_NULLABLE)
	@Type(type = BCcCustomerBuyPhaseStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUY_PHASE_STATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUY_PHASE_STATE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUY_PHASE_STATE_LENGTH)
	private BCnCustomerBuyPhaseState customerBuyPhaseState;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_LENGTH)
	private BCnCustomerCareType customerCareType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	private BCcCustomerClassificationEO customerClassification;

	/*
	 * There is the type Object because of error in the
	 * org.hibernate.cfg.annotations.SimpleValueBinder.setType(XProperty, XClass).
	 * https://hibernate.onjira.com/browse/HHH-6347
	 */
	@Type(type = BCcCustomerRelationTypeEnumUserType.PATH)
	@Formula("(select dbo.resolveCustomerRelationType(" + BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_FIELD_NAME + "))")
	private Object customerRelationType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	private BCcCustomerOriginEO customerOrigin;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	private BCcCustomerBranchEO customerBranch;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE)
	private Integer employeeCount;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.MASTER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO masterCustomer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO externalSlaveCustomerDocument;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_DEALER_ACCESS_TYPE_NULLABLE)
	@Type(type = BCcCustomerDealerAccessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_DEALER_ACCESS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_DEALER_ACCESS_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_DEALER_ACCESS_TYPE_LENGTH)
	private BCnCustomerDealerAccessType customerDealerAccessType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.PRIVATE_VEHICLE_LIFETIME_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.PRIVATE_VEHICLE_LIFETIME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.PRIVATE_VEHICLE_LIFETIME_NULLABLE)
	private Integer privateVehicleLifetime;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_PRIVATE_VEHICLE_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_PRIVATE_VEHICLE_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_PRIVATE_VEHICLE_MILEAGE_NULLABLE)
	private Integer annualPrivateVehicleMileage;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.COMMERCIAL_VEHICLE_LIFETIME_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.COMMERCIAL_VEHICLE_LIFETIME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.COMMERCIAL_VEHICLE_LIFETIME_NULLABLE)
	private Integer commercialVehicleLifetime;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE_NULLABLE)
	private Integer annualCommercialVehicleMileage;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_NULLABLE)
	private Integer vehicleAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_NULLABLE)
	private Integer vehicleAnnualDemandForMandant;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	private BCcFinancingTypeEO financingType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	private BCcFinancingProviderEO financingProvider;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_NAME_LENGTH)
	private String financingProviderName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_CHANGED_BY_NULLABLE)
	private BCcUserEO customerAddressChangedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_CHANGED_AT_NULLABLE)
	private Date customerAddressChangedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_PROFILE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_PROFILE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_PROFILE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_PROFILE_CHANGED_BY_NULLABLE)
	private BCcUserEO customerProfileChangedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_PROFILE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_PROFILE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_PROFILE_CHANGED_AT_NULLABLE)
	private Date customerProfileChangedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_PROFILE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_PROFILE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_PROFILE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_PROFILE_CHANGED_BY_NULLABLE)
	private BCcUserEO vehicleProfileChangedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_PROFILE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_PROFILE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_PROFILE_CHANGED_AT_NULLABLE)
	private Date vehicleProfileChangedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.LAST_CONTRACT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.LAST_CONTRACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.LAST_CONTRACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.LAST_CONTRACT_ID_NULLABLE)
	private BCcCustomerContractEO lastCustomerContract;
	
	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.MAX_CUSTOMER_USERS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.MAX_CUSTOMER_USERS_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.MAX_CUSTOMER_USERS_NULLABLE)
	private Integer maxCustomerUsers;
	
	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.NEXT_EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.NEXT_EMPLOYEE_CERTIFICATE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.NEXT_EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE)
	private Integer nextEmployeeCertificateNumber;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_EO.MASTER_CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerEO> slaveCustomerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_OPT_IN_EMAIL_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_OPT_IN_EMAIL_EO.SENT_AT + " DESC")
	private final Collection<BCcCustomerOptInEmailEO> customerOptInEmailCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_NAME + ", " + BCcgEntityMetadata.CUSTOMER_PERSON_EO.FIRST_NAME)
	private final Collection<BCcCustomerPersonEO> customerPersonCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_USER_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_USER_EO.CUSTOMER_USER_ID)
	private final Collection<BCcCustomerUserEO> customerUserCollection = new ArrayList<>();
	
	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.SORT_ORDER)
	private final Collection<BCcCustomerDocumentEO> customerDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE + " DESC, " + BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CREATE_DATE + " DESC")
	private final List<BCcCustomerContractEO> customerContractCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_VEHICLE_SEGMENT_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerVehicleSegmentEO> customerVehicleSegmentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CUSTOMER_INTEREST_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerCustomerInterestEO> customerCustomerInterestCollection = new ArrayList<>();
	
	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_DEALER_ACCESS_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerDealerAccessEO> customerDealerAccessCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerSalesTargetEO> customerSalesTargetCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CUSTOMER_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCustomerEO> externalCustomerCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerEO}
	 */
	public BCcCustomerEO() {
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
	 * @return the dealerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getDataId() {
		return customerId;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the responsibleDealerPerson
	 */
	public BCcDealerPersonEO getResponsibleDealerPerson() {
		return responsibleDealerPerson;
	}

	@Override
	public BCcMandantEO getMandant() {
		if (dealer == null) {
			return null;
		}
		else {
			return dealer.getMandant();
		}
	}

	@Override
	public BCcDataId getMandantId() {
		if (dealer == null) {
			return null;
		}
		else {
			return dealer.getMandantId();
		}
	}

	/**
	 * @param aResponsibleDealerPerson the responsibleDealerPerson to set
	 */
	public void setResponsibleDealerPerson(BCcDealerPersonEO aResponsibleDealerPerson) {
		responsibleDealerPerson = aResponsibleDealerPerson;
	}

	/**
	 * @return the kamSalesArea
	 */
	public BCcSalesAreaEO getKamSalesArea() {
		return kamSalesArea;
	}

	/**
	 * @param aKamSalesArea the kamSalesArea to set
	 */
	public void setKamSalesArea(BCcSalesAreaEO aKamSalesArea) {
		kamSalesArea = aKamSalesArea;
	}

	/**
	 * @return the preferredKamSalesArea
	 */
	public BCcSalesAreaEO getPreferredKamSalesArea() {
		return preferredKamSalesArea;
	}

	/**
	 * @param aPreferredKamSalesArea the preferredKamSalesArea to set
	 */
	public void setPreferredKamSalesArea(BCcSalesAreaEO aPreferredKamSalesArea) {
		preferredKamSalesArea = aPreferredKamSalesArea;
	}

	/**
	 * @return the final KAM sales area
	 */
	public BCcSalesAreaEO getFinalKamSalesArea() {
		if (preferredKamSalesArea != null) {
			return preferredKamSalesArea;
		}
		else {
			return kamSalesArea;
		}
	}

	/**
	 * @return the identifier of the final KAM sales area
	 */
	public BCcDataId getFinalKamSalesAreaId() {
		BCcSalesAreaEO salesAreaEO = getFinalKamSalesArea();
		if (salesAreaEO == null) {
			return null;
		}
		else {
			return salesAreaEO.getSalesAreaId();
		}
	}

	/**
	 * @return the dealer sales area
	 */
	public BCcSalesAreaEO getDealerSalesArea() {
		if (dealer != null) {
			return dealer.getFinalSalesArea();
		}
		else {
			return null;
		}
	}

	/**
	 * @return the identifier of the dealer sales area
	 */
	public BCcDataId getDealerSalesAreaId() {
		BCcSalesAreaEO salesAreaEO = getDealerSalesArea();
		if (salesAreaEO == null) {
			return null;
		}
		else {
			return salesAreaEO.getSalesAreaId();
		}
	}
	
	
	/**
	 * @return the businessCustomerNumber
	 */
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @param aBusinessCustomerNumber the businessCustomerNumber to set
	 */
	public void setBusinessCustomerNumber(String aBusinessCustomerNumber) {
		businessCustomerNumber = aBusinessCustomerNumber;
	}

	/**
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @param aCustomerNationalIdent the customerNationalIdent
	 */
	public void setCustomerNationalIdent(String aCustomerNationalIdent) {
		customerNationalIdent = aCustomerNationalIdent;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @param aCustomerName the customerName to set
	 */
	public void setCustomerName(String aCustomerName) {
		customerName = aCustomerName;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @param aStreet the street to set
	 */
	public void setStreet(String aStreet) {
		street = aStreet;
	}

	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @param aStreetNumber the streetNumber to set
	 */
	public void setStreetNumber(String aStreetNumber) {
		streetNumber = aStreetNumber;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param aCity the city to set
	 */
	public void setCity(String aCity) {
		city = aCity;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @param aZip the zip to set
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @param aPhone the phone to set
	 */
	public void setPhone(String aPhone) {
		phone = aPhone;
	}

	/**
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}

	/**
	 * @param aFax the fax to set
	 */
	public void setFax(String aFax) {
		fax = aFax;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email to set
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the noEmailReason
	 */
	@Override
	public BCnNoEmailReason getNoEmailReason() {
		return noEmailReason;
	}

	/**
	 * @param aNoEmailReason the noEmailReason to set
	 */
	@Override
	public void setNoEmailReason(BCnNoEmailReason aNoEmailReason) {
		noEmailReason = aNoEmailReason;
	}

	/**
	 * @return the emailSupportType
	 */
	@Override
	public BCnEmailSupportType getEmailSupportType() {
		return emailSupportType;
	}

	/**
	 * @param aEmailSupportType the emailSupportType to set
	 */
	@Override
	public void setEmailSupportType(BCnEmailSupportType aEmailSupportType) {
		emailSupportType = aEmailSupportType;
	}

	/**
	 * @return the emailChangedBy
	 */
	@Override
	public BCcUserEO getEmailChangedBy() {
		return emailChangedBy;
	}

	/**
	 * @param aEmailChangedBy the emailChangedBy to set
	 */
	@Override
	public void setEmailChangedBy(BCcUserEO aEmailChangedBy) {
		emailChangedBy = aEmailChangedBy;
	}

	/**
	 * @return the emailChangedAt
	 */
	@Override
	public Date getEmailChangedAt() {
		return emailChangedAt;
	}

	/**
	 * @param aEmailChangedAt the emailChangedAt to set
	 */
	@Override
	public void setEmailChangedAt(Date aEmailChangedAt) {
		emailChangedAt = aEmailChangedAt;
	}

	/**
	 * @return the www
	 */
	public String getWww() {
		return www;
	}

	/**
	 * @param aWww the www to set
	 */
	public void setWww(String aWww) {
		www = aWww;
	}

	/**
	 * @return the isNewCustomer
	 */
	public boolean isNewCustomer() {
		return isNewCustomer;
	}

	/**
	 * @param aIsNewCustomer the isNewCustomer to set
	 */
	public void setNewCustomer(boolean aIsNewCustomer) {
		isNewCustomer = aIsNewCustomer;
	}

	/**
	 * @return the customerBrokerIdent
	 */
	public String getCustomerBrokerIdent() {
		return customerBrokerIdent;
	}

	/**
	 * @param aCustomerBrokerIdent the customerBrokerIdent
	 */
	public void setCustomerBrokerIdent(String aCustomerBrokerIdent) {
		customerBrokerIdent = aCustomerBrokerIdent;
	}

	/**
	 * @return the customerType
	 */
	public BCnCustomerType getCustomerType() {
		return customerType;
	}

	/**
	 * @param aCustomerType the customerType to set
	 */
	public void setCustomerType(BCnCustomerType aCustomerType) {
		customerType = aCustomerType;
	}

	/**
	 * @return the customerBuyPhaseState
	 */
	public BCnCustomerBuyPhaseState getCustomerBuyPhaseState() {
		return customerBuyPhaseState;
	}

	/**
	 * @param aCustomerBuyPhaseState the customerBuyPhaseState to set
	 */
	public void setCustomerBuyPhaseState(BCnCustomerBuyPhaseState aCustomerBuyPhaseState) {
		customerBuyPhaseState = aCustomerBuyPhaseState;
	}

	/**
	 * @return the customerCareType
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * @param aCustomerCareType the customerCareType to set
	 */
	public void setCustomerCareType(BCnCustomerCareType aCustomerCareType) {
		customerCareType = aCustomerCareType;
	}

	/**
	 * @return the customerClassification
	 */
	public BCcCustomerClassificationEO getCustomerClassification() {
		return customerClassification;
	}

	/**
	 * @param aCustomerClassification the customerClassification to set
	 */
	public void setCustomerClassification(BCcCustomerClassificationEO aCustomerClassification) {
		customerClassification = aCustomerClassification;
	}

	/**
	 * @return the customerRelationType
	 */
	public BCnCustomerRelationType getCustomerRelationType() {
		return (BCnCustomerRelationType) customerRelationType;
	}

	/**
	 * @return the customerOrigin
	 */
	public BCcCustomerOriginEO getCustomerOrigin() {
		return customerOrigin;
	}

	/**
	 * @param aCustomerOrigin the customerOrigin to set
	 */
	public void setCustomerOrigin(BCcCustomerOriginEO aCustomerOrigin) {
		customerOrigin = aCustomerOrigin;
	}

	/**
	 * @return the customerBranch
	 */
	public BCcCustomerBranchEO getCustomerBranch() {
		return customerBranch;
	}

	/**
	 * @param aCustomerBranch the customerBranch to set
	 */
	public void setCustomerBranch(BCcCustomerBranchEO aCustomerBranch) {
		customerBranch = aCustomerBranch;
	}

	/**
	 * @return the employeeCount
	 */
	public Integer getEmployeeCount() {
		return employeeCount;
	}

	/**
	 * @param aEmployeeCount the employeeCount to set
	 */
	public void setEmployeeCount(Integer aEmployeeCount) {
		employeeCount = aEmployeeCount;
	}

	/**
	 * @return the masterCustomer
	 */
	public BCcCustomerEO getMasterCustomer() {
		return masterCustomer;
	}

	/**
	 * @param aMasterCustomer the masterCustomer to set
	 */
	public void setMasterCustomer(BCcCustomerEO aMasterCustomer) {
		masterCustomer = aMasterCustomer;
	}

	/**
	 * @return the externalSlaveCustomerDocument
	 */
	public BCcDocumentEO getExternalSlaveCustomerDocument() {
		return externalSlaveCustomerDocument;
	}

	/**
	 * @param aExternalSlaveCustomerDocument the externalSlaveCustomerDocument to set
	 */
	public void setExternalSlaveCustomerDocument(BCcDocumentEO aExternalSlaveCustomerDocument) {
		externalSlaveCustomerDocument = aExternalSlaveCustomerDocument;
	}

	/**
	 * @return the customerDealerAccessType
	 */
	public BCnCustomerDealerAccessType getCustomerDealerAccessType() {
		return customerDealerAccessType;
	}

	/**
	 * @param aCustomerDealerAccessType the customerDealerAccessType to set
	 */
	public void setCustomerDealerAccessType(BCnCustomerDealerAccessType aCustomerDealerAccessType) {
		customerDealerAccessType = aCustomerDealerAccessType;
	}

	/**
	 * @return the privateVehicleLifetime
	 */
	public Integer getPrivateVehicleLifetime() {
		return privateVehicleLifetime;
	}

	/**
	 * @param aPrivateVehicleLifetime the privateVehicleLifetime to set
	 */
	public void setPrivateVehicleLifetime(Integer aPrivateVehicleLifetime) {
		privateVehicleLifetime = aPrivateVehicleLifetime;
	}

	/**
	 * @return the annualPrivateVehicleMileage
	 */
	public Integer getAnnualPrivateVehicleMileage() {
		return annualPrivateVehicleMileage;
	}

	/**
	 * @param aAnnualPrivateVehicleMileage the annualPrivateVehicleMileage to set
	 */
	public void setAnnualPrivateVehicleMileage(Integer aAnnualPrivateVehicleMileage) {
		annualPrivateVehicleMileage = aAnnualPrivateVehicleMileage;
	}

	/**
	 * @return the commercialVehicleLifetime
	 */
	public Integer getCommercialVehicleLifetime() {
		return commercialVehicleLifetime;
	}

	/**
	 * @param aCommercialVehicleLifetime the commercialVehicleLifetime to set
	 */
	public void setCommercialVehicleLifetime(Integer aCommercialVehicleLifetime) {
		commercialVehicleLifetime = aCommercialVehicleLifetime;
	}

	/**
	 * @return the annualCommercialVehicleMileage
	 */
	public Integer getAnnualCommercialVehicleMileage() {
		return annualCommercialVehicleMileage;
	}

	/**
	 * @param aAnnualCommercialVehicleMileage the annualCommercialVehicleMileage to set
	 */
	public void setAnnualCommercialVehicleMileage(Integer aAnnualCommercialVehicleMileage) {
		annualCommercialVehicleMileage = aAnnualCommercialVehicleMileage;
	}

	/**
	 * @return the vehicleAnnualDemand
	 */
	public Integer getVehicleAnnualDemand() {
		return vehicleAnnualDemand;
	}

	/**
	 * @param aVehicleAnnualDemand the vehicleAnnualDemand to set
	 */
	public void setVehicleAnnualDemand(Integer aVehicleAnnualDemand) {
		vehicleAnnualDemand = aVehicleAnnualDemand;
	}

	/**
	 * @return the vehicleAnnualDemandForMandant
	 */
	public Integer getVehicleAnnualDemandForMandant() {
		return vehicleAnnualDemandForMandant;
	}

	/**
	 * @param aVehicleAnnualDemandForMandant the vehicleAnnualDemandForMandant to set
	 */
	public void setVehicleAnnualDemandForMandant(Integer aVehicleAnnualDemandForMandant) {
		vehicleAnnualDemandForMandant = aVehicleAnnualDemandForMandant;
	}

	/**
	 * @return the financingType
	 */
	public BCcFinancingTypeEO getFinancingType() {
		return financingType;
	}

	/**
	 * @param aFinancingType the financingType to set
	 */
	public void setFinancingType(BCcFinancingTypeEO aFinancingType) {
		financingType = aFinancingType;
	}

	/**
	 * @return the financingProvider
	 */
	public BCcFinancingProviderEO getFinancingProvider() {
		return financingProvider;
	}

	/**
	 * @param aFinancingProvider the financingProvider to set
	 */
	public void setFinancingProvider(BCcFinancingProviderEO aFinancingProvider) {
		financingProvider = aFinancingProvider;
	}

	/**
	 * @return the financingProviderName
	 */
	public String getFinancingProviderName() {
		return financingProviderName;
	}

	/**
	 * @param aFinancingProviderName the financingProviderName to set
	 */
	public void setFinancingProviderName(String aFinancingProviderName) {
		financingProviderName = aFinancingProviderName;
	}

	/**
	 * @return the customerAddressChangedBy
	 */
	public BCcUserEO getCustomerAddressChangedBy() {
		return customerAddressChangedBy;
	}

	/**
	 * @param aCustomerAddressChangedBy the customerAddressChangedBy to set
	 */
	public void setCustomerAddressChangedBy(BCcUserEO aCustomerAddressChangedBy) {
		customerAddressChangedBy = aCustomerAddressChangedBy;
	}

	/**
	 * @return the customerAddressChangedAt
	 */
	public Date getCustomerAddressChangedAt() {
		return customerAddressChangedAt;
	}

	/**
	 * @param aCustomerAddressChangedAt the customerAddressChangedAt to set
	 */
	public void setCustomerAddressChangedAt(Date aCustomerAddressChangedAt) {
		customerAddressChangedAt = aCustomerAddressChangedAt;
	}

	/**
	 * @return the customerProfileChangedBy
	 */
	public BCcUserEO getCustomerProfileChangedBy() {
		return customerProfileChangedBy;
	}

	/**
	 * @param aCustomerProfileChangedBy the customerProfileChangedBy to set
	 */
	public void setCustomerProfileChangedBy(BCcUserEO aCustomerProfileChangedBy) {
		customerProfileChangedBy = aCustomerProfileChangedBy;
	}

	/**
	 * @return the customerProfileChangedAt
	 */
	public Date getCustomerProfileChangedAt() {
		return customerProfileChangedAt;
	}

	/**
	 * @param aCustomerProfileChangedAt the customerProfileChangedAt to set
	 */
	public void setCustomerProfileChangedAt(Date aCustomerProfileChangedAt) {
		customerProfileChangedAt = aCustomerProfileChangedAt;
	}

	/**
	 * @return the vehicleProfileChangedBy
	 */
	public BCcUserEO getVehicleProfileChangedBy() {
		return vehicleProfileChangedBy;
	}

	/**
	 * @param aVehicleProfileChangedBy the vehicleProfileChangedBy to set
	 */
	public void setVehicleProfileChangedBy(BCcUserEO aVehicleProfileChangedBy) {
		vehicleProfileChangedBy = aVehicleProfileChangedBy;
	}

	/**
	 * @return the vehicleProfileChangedAt
	 */
	public Date getVehicleProfileChangedAt() {
		return vehicleProfileChangedAt;
	}

	/**
	 * @param aVehicleProfileChangedAt the vehicleProfileChangedAt to set
	 */
	public void setVehicleProfileChangedAt(Date aVehicleProfileChangedAt) {
		vehicleProfileChangedAt = aVehicleProfileChangedAt;
	}

	/**
	 * @return the last customer contract
	 */
	public BCcCustomerContractEO getLastCustomerContract() {
		return lastCustomerContract;
	}

	/**
	 * @param aLastCustomerContract the lastCustomerContract to set
	 */
	public void setLastCustomerContract(BCcCustomerContractEO aLastCustomerContract) {
		lastCustomerContract = aLastCustomerContract;
	}

	/**
	 * @return the maxCustomerUsers
	 */
	public Integer getMaxCustomerUsers() {
		return maxCustomerUsers;
	}

	/**
	 * @param aMaxCustomerUsers the maxCustomerUsers to set
	 */
	public void setMaxCustomerUsers(Integer aMaxCustomerUsers) {
		maxCustomerUsers = aMaxCustomerUsers;
	}

	/**
	 * @return the nextEmployeeCertificateNumber
	 */
	public Integer getNextEmployeeCertificateNumber() {
		return nextEmployeeCertificateNumber;
	}

	/**
	 * @param aNextEmployeeCertificateNumber the nextEmployeeCertificateNumber to set
	 */
	public void setNextEmployeeCertificateNumber(Integer aNextEmployeeCertificateNumber) {
		nextEmployeeCertificateNumber = aNextEmployeeCertificateNumber;
	}

	/**
	 * @return the slaveCustomerCollection
	 */
	public Collection<BCcCustomerEO> getSlaveCustomerCollection() {
		return slaveCustomerCollection;
	}

	/**
	 * @return the customerOptInEmailCollection
	 */
	public Collection<BCcCustomerOptInEmailEO> getCustomerOptInEmailCollection() {
		return customerOptInEmailCollection;
	}

	@Override
	public Collection<BCiOptInEmailEO<BCcCustomerEO>> getOptInEmailCollection() {
		List<BCiOptInEmailEO<BCcCustomerEO>> result = new LinkedList<>(customerOptInEmailCollection);
		return Collections.unmodifiableList(result);
	}

	/**
	 * @return the customerPersonCollection
	 */
	public Collection<BCcCustomerPersonEO> getCustomerPersonCollection() {
		return customerPersonCollection;
	}

	/**
	 * @return the customerUserCollection
	 */
	public Collection<BCcCustomerUserEO> getCustomerUserCollection() {
		return customerUserCollection;
	}

	/**
	 * @return the customerDocumentCollection
	 */
	public Collection<BCcCustomerDocumentEO> getCustomerDocumentCollection() {
		return customerDocumentCollection;
	}

	/**
	 * @return the customerContractCollection
	 */
	public Collection<BCcCustomerContractEO> getCustomerContractCollection() {
		return customerContractCollection;
	}

	/**
	 * @return the customerVehicleSegmentCollection
	 */
	public Collection<BCcCustomerVehicleSegmentEO> getCustomerVehicleSegmentCollection() {
		return customerVehicleSegmentCollection;
	}

	/**
	 * @return the customerCustomerInterestCollection
	 */
	public Collection<BCcCustomerCustomerInterestEO> getCustomerCustomerInterestCollection() {
		return customerCustomerInterestCollection;
	}

	/**
	 * @return the customerDealerAccessCollection
	 */
	public Collection<BCcCustomerDealerAccessEO> getCustomerDealerAccessCollection() {
		return customerDealerAccessCollection;
	}

	/**
	 * @return the customerSalesTargetCollection
	 */
	public Collection<BCcCustomerSalesTargetEO> getCustomerSalesTargetCollection() {
		return customerSalesTargetCollection;
	}

	/**
	 * @return the externalCustomerCollection
	 */
	public Collection<BCcExternalCustomerEO> getExternalCustomerCollection() {
		return externalCustomerCollection;
	}

}
