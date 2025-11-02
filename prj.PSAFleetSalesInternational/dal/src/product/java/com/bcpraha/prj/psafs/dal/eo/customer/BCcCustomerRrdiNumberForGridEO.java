package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerRrdiNumberForGridEO}
 * </p>
 * <p>
 * Description: the customer RRDI number for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.10.2020 21:01:00
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerRrdiNumberForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_RRDI_NUMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.CUSTOMER_RRDI_NUMBER_ID_FIELD_NAME, unique = true)
	private BCcDataId customerRrdiNumberId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isActive;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.RRDI_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String rrdiNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.IS_RRDI_NUMBER_SHARED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isRrdiNumberShared;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.COMMERCIAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String commercialName;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.COMPANY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String companyName;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.SHORT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String shortName;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.LOCATION_FIELD_NAME, insertable = false, updatable = false)
	private String location;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.PROVINCE_FIELD_NAME, insertable = false, updatable = false)
	private String province;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.COUNTRY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String countryCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.COUNTRY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String countryName;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String phone;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.FAX_FIELD_NAME, insertable = false, updatable = false)
	private String fax;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.ACTOR_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String actorTypeCode;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.RRDI_CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date rrdiCreatedAt;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.RRDI_TERMINATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date rrdiTerminatedAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.DEACTIVATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String deactivatedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.DEACTIVATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date deactivatedAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.NEW_CARS_ACTIVITIES_FIELD_NAME, insertable = false, updatable = false)
	private Boolean newCarsActivities;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.NEW_CARS_ACTIVITIES_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date newCarsActivitiesValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.NEW_CARS_ACTIVITIES_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date newCarsActivitiesValidUntil;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.NEW_CARS_ACTIVITIES_TERMINATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date newCarsActivitiesTerminatedAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.LANGUAGE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String languageCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.CONTACT_PERSON_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactPersonName;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.FISCAL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String fiscalCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.SIREN_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String sirenCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_RRDI_NUMBER_FOR_GRID_ENTITY.TAX_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String taxCode;

	/**
	 * Constructs {@link BCcCustomerRrdiNumberForGridEO}
	 */
	public BCcCustomerRrdiNumberForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerRrdiNumberId();
	}

	/**
	 * @return the customer RRDI number id
	 */
	public BCcDataId getCustomerRrdiNumberId() {
		return customerRrdiNumberId;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return isActive;
	}

	/**
	 * @return the rrdiNumber
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * @return the rrdiNumberShared
	 */
	public boolean isRrdiNumberShared() {
		return isRrdiNumberShared;
	}

	/**
	 * @return the commercialName
	 */
	public String getCommercialName() {
		return commercialName;
	}

	/**
	 * @return the companyName
	 */
	public String getCompanyName() {
		return companyName;
	}

	/**
	 * @return the shortName
	 */
	public String getShortName() {
		return shortName;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @return the location
	 */
	public String getLocation() {
		return location;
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
	 * @return province
	 */
	public String getProvince() {
		return province;
	}

	/**
	 * @return the countryCode
	 */
	public String getCountryCode() {
		return countryCode;
	}

	/**
	 * @return the countryName
	 */
	public String getCountryName() {
		return countryName;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}

	/**
	 * @return the actorTypeCode
	 */
	public String getActorTypeCode() {
		return actorTypeCode;
	}

	/**
	 * @return the rrdiCreatedAt
	 */
	public Date getRrdiCreatedAt() {
		return rrdiCreatedAt;
	}

	/**
	 * @return the rrdiTerminatedAt
	 */
	public Date getRrdiTerminatedAt() {
		return rrdiTerminatedAt;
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
	 * @return the deactivatedByUserName
	 */
	public String getDeactivatedByUserName() {
		return deactivatedByUserName;
	}

	/**
	 * @return the deactivatedAt
	 */
	public Date getDeactivatedAt() {
		return deactivatedAt;
	}

	/**
	 * @return the newCarsActivities
	 */
	public Boolean isNewCarsActivities() {
		return newCarsActivities;
	}

	/**
	 * @return the newCarsActivitiesValidSince
	 */
	public Date getNewCarsActivitiesValidSince() {
		return newCarsActivitiesValidSince;
	}

	/**
	 * @return the newCarsActivitiesValidUntil
	 */
	public Date getNewCarsActivitiesValidUntil() {
		return newCarsActivitiesValidUntil;
	}

	/**
	 * @return the newCarsActivitiesTerminatedAt
	 */
	public Date getNewCarsActivitiesTerminatedAt() {
		return newCarsActivitiesTerminatedAt;
	}

	/**
	 * @return the languageCode
	 */
	public String getLanguageCode() {
		return languageCode;
	}

	/**
	 * @return the contactPersonName
	 */
	public String getContactPersonName() {
		return contactPersonName;
	}

	/**
	 * @return the fiscalCode
	 */
	public String getFiscalCode() {
		return fiscalCode;
	}

	/**
	 * @return the sirenCode
	 */
	public String getSirenCode() {
		return sirenCode;
	}

	/**
	 * @return the taxCode
	 */
	public String getTaxCode() {
		return taxCode;
	}
}
