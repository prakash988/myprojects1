package com.bcpraha.prj.psafs.dal.eo.dealer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDealerBusinessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerEO}
 * </p>
 * <p>
 * Description: User EO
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
 * @date 1.2.2013 19:29:58
 */
@Entity
@Table(name = BCcgMetadata.DSY_DEALER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_NULLABLE, unique = true)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_LENGTH)
	private String rrdiNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.FRR_BRS_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.FRR_BRS_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.FRR_BRS_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.FRR_BRS_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.FRR_BRS_NUMBER_LENGTH)
	private String frrBrsNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_NUMBER_LENGTH)
	private String webDacNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_OIC_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_OIC_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_OIC_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_OIC_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.WEBDAC_OIC_LENGTH)
	private String webDacOic;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO preferredSalesArea;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	private String dealerName;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_LENGTH)
	private String dealerShortName;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.COMPANY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.COMPANY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.COMPANY_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.COMPANY_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.COMPANY_NAME_LENGTH)
	private String companyName;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SIREN_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.SIREN_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SIREN_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SIREN_CODE_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.SIREN_CODE_LENGTH)
	private String sirenCode;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.FISCAL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.FISCAL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.FISCAL_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.FISCAL_CODE_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.FISCAL_CODE_LENGTH)
	private String fiscalCode;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.TAX_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.TAX_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.TAX_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.TAX_CODE_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.TAX_CODE_LENGTH)
	private String taxCode;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.STREET_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.STREET_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.STREET_LENGTH)
	private String street;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_LENGTH)
	private String streetNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.LOCATION_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.LOCATION_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.LOCATION_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.LOCATION_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.LOCATION_LENGTH)
	private String location;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.CITY_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_LENGTH)
	private String zip;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.PROVINCE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.PROVINCE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.PROVINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.PROVINCE_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.PROVINCE_LENGTH)
	private String province;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.COUNTRY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.COUNTRY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.COUNTRY_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.COUNTRY_ID_NULLABLE)
	private BCcCountryEO country;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.LANGUAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.LANGUAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.LANGUAGE_ID_NULLABLE)
	private BCcLanguageEO language;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.PHONE_LENGTH)
	private String phone;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.FAX_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.FAX_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.FAX_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.FAX_LENGTH)
	private String fax;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.MOBILE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.MOBILE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.MOBILE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.MOBILE_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.MOBILE_LENGTH)
	private String mobile;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.WWW_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.WWW_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.WWW_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.WWW_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.WWW_LENGTH)
	private String www;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.MAIN_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.MAIN_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.MAIN_DEALER_ID_NULLABLE)
	private BCcDealerEO mainDealer;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.USED_BUSINESS_TYPE_NULLABLE)
	@Type(type = BCcDealerBusinessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.USED_BUSINESS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.USED_BUSINESS_TYPE_NULLABLE)
	private BCnDealerBusinessType usedBusinessType;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_NULLABLE)
	private boolean newCarsActivities;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_VALID_SINCE_NULLABLE)
	private Date newCarsActivitiesValidSince;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	private Date newCarsActivitiesValidUntil;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_TERMINATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.NEW_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	private Date newCarsActivitiesTerminatedAt;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_NULLABLE)
	private boolean usedCarsActivities;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_VALID_SINCE_NULLABLE)
	private Date usedCarsActivitiesValidSince;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	private Date usedCarsActivitiesValidUntil;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_TERMINATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.USED_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	private Date usedCarsActivitiesTerminatedAt;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_NULLABLE)
	private boolean afterSalesActivities;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_VALID_SINCE_NULLABLE)
	private Date afterSalesActivitiesValidSince;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_VALID_UNTIL_NULLABLE)
	private Date afterSalesActivitiesValidUntil;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_TERMINATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_TERMINATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.AFTER_SALES_ACTIVITIES_TERMINATED_AT_NULLABLE)
	private Date afterSalesActivitiesTerminatedAt;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_NULLABLE)
	private boolean sparePartsActivities;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_VALID_SINCE_NULLABLE)
	private Date sparePartsActivitiesValidSince;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	private Date sparePartsActivitiesValidUntil;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_TERMINATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	private Date sparePartsActivitiesTerminatedAt;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_NULLABLE)
	private boolean commercialCarsActivities;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_VALID_SINCE_NULLABLE)
	private Date commercialCarsActivitiesValidSince;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE)
	private Date commercialCarsActivitiesValidUntil;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_TERMINATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.COMMERCIAL_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE)
	private Date commercialCarsActivitiesTerminatedAt;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.ARCAD_CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.ARCAD_CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.ARCAD_CREATED_AT_NULLABLE)
	private Date arcadCreatedAt;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.ARCAD_TERMINATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.ARCAD_TERMINATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.ARCAD_TERMINATED_AT_NULLABLE)
	private Date arcadTerminatedAt;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.IS_SCORING_TOOL_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.IS_SCORING_TOOL_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.IS_SCORING_TOOL_SUPPORTED_NULLABLE)
	private boolean isScoringToolSupported;

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_EO.MAIN_DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcDealerEO> dealerSubsidiaryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_PERSON_EO.DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.DEALER_PERSON_EO.LAST_NAME + ", " + BCcgEntityMetadata.DEALER_PERSON_EO.FIRST_NAME)
	private final Collection<BCcDealerPersonEO> dealerPersonCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_DOCUMENT_EO.DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.DEALER_DOCUMENT_EO.SORT_ORDER)
	private final Collection<BCcDealerDocumentEO> dealerDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_SALES_AREA_EO.DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcDealerSalesAreaEO> dealerSalesAreaCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_DEALER_EO.DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalDealerEO> externalDealerCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcDealerEO}
	 */
	public BCcDealerEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getDealerId();
	}

	/**
	 * Gets dealer id.
	 *
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the marketMandantEO
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandantEO the marketMandantEO
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandantEO) {
		marketMandant = aMarketMandantEO;
	}

	/**
	 * Gets dealer number.
	 *
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * Sets dealer number.
	 *
	 * @param aDealerNumber the dealerNumber to set
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * Gets rrdi number.
	 *
	 * @return the rrdiNumber
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * Sets rrdi number.
	 *
	 * @param aRrdiNumber the rrdiNumber to set
	 */
	public void setRrdiNumber(String aRrdiNumber) {
		rrdiNumber = aRrdiNumber;
	}

	/**
	 * Gets frr brs number.
	 *
	 * @return the frrBrsNumber
	 */
	public String getFrrBrsNumber() {
		return frrBrsNumber;
	}

	/**
	 * Sets frr brs number.
	 *
	 * @param aFrrBrsNumber the frrBrsNumber
	 */
	public void setFrrBrsNumber(String aFrrBrsNumber) {
		frrBrsNumber = aFrrBrsNumber;
	}

	/**
	 * Gets web dac number.
	 *
	 * @return the webDacNumber
	 */
	public String getWebDacNumber() {
		return webDacNumber;
	}

	/**
	 * Sets web dac number.
	 *
	 * @param aWebDacNumber the webDacNumber
	 */
	public void setWebDacNumber(String aWebDacNumber) {
		webDacNumber = aWebDacNumber;
	}

	/**
	 * Gets web dac oic.
	 *
	 * @return the webDacOic
	 */
	public String getWebDacOic() {
		return webDacOic;
	}

	/**
	 * Sets web dac oic.
	 *
	 * @param aWebDacOic the webDacOic
	 */
	public void setWebDacOic(String aWebDacOic) {
		webDacOic = aWebDacOic;
	}

	/**
	 * Gets sales area.
	 *
	 * @return the salesArea
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
	 * Gets sales area id.
	 *
	 * @return the identifier of the sales area
	 */
	public BCcDataId getSalesAreaId() {
		if (salesArea == null) {
			return null;
		}
		else {
			return salesArea.getSalesAreaId();
		}
	}

	/**
	 * Sets sales area.
	 *
	 * @param aSalesArea the salesArea to set
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * Gets preferred sales area.
	 *
	 * @return the preferredSalesArea
	 */
	public BCcSalesAreaEO getPreferredSalesArea() {
		return preferredSalesArea;
	}

	/**
	 * Gets preferred sales area id.
	 *
	 * @return the identifier of the sales area
	 */
	public BCcDataId getPreferredSalesAreaId() {
		if (preferredSalesArea == null) {
			return null;
		}
		else {
			return preferredSalesArea.getSalesAreaId();
		}
	}

	/**
	 * Sets preferred sales area.
	 *
	 * @param aPreferredSalesArea the preferredSalesArea to set
	 */
	public void setPreferredSalesArea(BCcSalesAreaEO aPreferredSalesArea) {
		preferredSalesArea = aPreferredSalesArea;
	}

	/**
	 * Gets final sales area.
	 *
	 * @return the final "dealer" sales area
	 */
	public BCcSalesAreaEO getFinalSalesArea() {
		if (preferredSalesArea != null) {
			return preferredSalesArea;
		}
		else {
			return salesArea;
		}
	}

	/**
	 * Gets final sales area id.
	 *
	 * @return the identifier of the final "dealer" sales area
	 */
	public BCcDataId getFinalSalesAreaId() {
		BCcSalesAreaEO finalSalesAreaEO = getFinalSalesArea();
		return finalSalesAreaEO == null ? null : finalSalesAreaEO.getSalesAreaId();
	}

	/**
	 * Gets dealer name.
	 *
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * Sets dealer name.
	 *
	 * @param aDealerName the dealerName to set
	 */
	public void setDealerName(String aDealerName) {
		dealerName = aDealerName;
	}

	/**
	 * Gets dealer short name.
	 *
	 * @return the dealerShortName
	 */
	public String getDealerShortName() {
		return dealerShortName;
	}

	/**
	 * Sets dealer short name.
	 *
	 * @param aDealerShortName the dealerShortName
	 */
	public void setDealerShortName(String aDealerShortName) {
		dealerShortName = aDealerShortName;
	}

	/**
	 * Gets company name.
	 *
	 * @return the companyName
	 */
	public String getCompanyName() {
		return companyName;
	}

	/**
	 * Sets company name.
	 *
	 * @param aCompanyName the companyName
	 */
	public void setCompanyName(String aCompanyName) {
		companyName = aCompanyName;
	}

	/**
	 * Gets siren code.
	 *
	 * @return the sirenCode
	 */
	public String getSirenCode() {
		return sirenCode;
	}

	/**
	 * Sets siren code.
	 *
	 * @param aSirenCode the sirenCode
	 */
	public void setSirenCode(String aSirenCode) {
		sirenCode = aSirenCode;
	}

	/**
	 * Gets fiscal code.
	 *
	 * @return the fiscalCode
	 */
	public String getFiscalCode() {
		return fiscalCode;
	}

	/**
	 * Sets fiscal code.
	 *
	 * @param aFiscalCode the fiscalCode
	 */
	public void setFiscalCode(String aFiscalCode) {
		fiscalCode = aFiscalCode;
	}

	/**
	 * Gets tax code.
	 *
	 * @return the taxCode
	 */
	public String getTaxCode() {
		return taxCode;
	}

	/**
	 * Sets tax code.
	 *
	 * @param aTaxCode the taxCode
	 */
	public void setTaxCode(String aTaxCode) {
		taxCode = aTaxCode;
	}

	/**
	 * Gets street.
	 *
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * Sets street.
	 *
	 * @param aStreet the street
	 */
	public void setStreet(String aStreet) {
		street = aStreet;
	}

	/**
	 * Gets street number.
	 *
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * Sets street number.
	 *
	 * @param aStreetNumber the streetNumber
	 */
	public void setStreetNumber(String aStreetNumber) {
		streetNumber = aStreetNumber;
	}

	/**
	 * Gets location.
	 *
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * Sets location.
	 *
	 * @param aLocation the location
	 */
	public void setLocation(String aLocation) {
		location = aLocation;
	}

	/**
	 * Gets city.
	 *
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * Sets city.
	 *
	 * @param aCity the city
	 */
	public void setCity(String aCity) {
		city = aCity;
	}

	/**
	 * Gets zip.
	 *
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * Sets zip.
	 *
	 * @param aZip the zip
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	/**
	 * Gets province.
	 *
	 * @return the province
	 */
	public String getProvince() {
		return province;
	}

	/**
	 * Sets province.
	 *
	 * @param aProvince the province
	 */
	public void setProvince(String aProvince) {
		province = aProvince;
	}

	/**
	 * Gets country.
	 *
	 * @return the country
	 */
	public BCcCountryEO getCountry() {
		return country;
	}

	/**
	 * Sets country.
	 *
	 * @param aCountry the country
	 */
	public void setCountry(BCcCountryEO aCountry) {
		country = aCountry;
	}

	/**
	 * Gets language.
	 *
	 * @return the language
	 */
	public BCcLanguageEO getLanguage() {
		return language;
	}

	/**
	 * Sets language.
	 *
	 * @param aLanguage the language
	 */
	public void setLanguage(BCcLanguageEO aLanguage) {
		language = aLanguage;
	}

	/**
	 * Gets phone.
	 *
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * Sets phone.
	 *
	 * @param aPhone the phone
	 */
	public void setPhone(String aPhone) {
		phone = aPhone;
	}

	/**
	 * Gets fax.
	 *
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}

	/**
	 * Sets fax.
	 *
	 * @param aFax the fax
	 */
	public void setFax(String aFax) {
		fax = aFax;
	}

	/**
	 * Gets mobile.
	 *
	 * @return the mobile
	 */
	public String getMobile() {
		return mobile;
	}

	/**
	 * Sets mobile.
	 *
	 * @param aMobile the mobile
	 */
	public void setMobile(String aMobile) {
		mobile = aMobile;
	}

	/**
	 * Gets email.
	 *
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Sets email.
	 *
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * Gets www.
	 *
	 * @return the www
	 */
	public String getWww() {
		return www;
	}

	/**
	 * Sets www.
	 *
	 * @param aWww the www
	 */
	public void setWww(String aWww) {
		www = aWww;
	}

	/**
	 * Gets main dealer.
	 *
	 * @return the mainDealer
	 */
	public BCcDealerEO getMainDealer() {
		return mainDealer;
	}

	/**
	 * Sets main dealer.
	 *
	 * @param aMainDealer the mainDealer
	 */
	public void setMainDealer(BCcDealerEO aMainDealer) {
		mainDealer = aMainDealer;
	}

	/**
	 * Gets used business type.
	 *
	 * @return the usedBusinessType
	 */
	public BCnDealerBusinessType getUsedBusinessType() {
		return usedBusinessType;
	}

	/**
	 * Sets used business type.
	 *
	 * @param aUsedBusinessType the usedBusinessType
	 */
	public void setUsedBusinessType(BCnDealerBusinessType aUsedBusinessType) {
		usedBusinessType = aUsedBusinessType;
	}

	/**
	 * Is active boolean.
	 *
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * Is new cars activities boolean.
	 *
	 * @return the newCarsActivities
	 */
	public boolean isNewCarsActivities() {
		return newCarsActivities;
	}

	/**
	 * Sets new cars activities.
	 *
	 * @param aNewCarsActivities the newCarsActivities
	 */
	public void setNewCarsActivities(boolean aNewCarsActivities) {
		newCarsActivities = aNewCarsActivities;
	}

	/**
	 * Gets new cars activities valid since.
	 *
	 * @return the newCarsActivitiesValidSince
	 */
	public Date getNewCarsActivitiesValidSince() {
		return newCarsActivitiesValidSince;
	}

	/**
	 * Sets new cars activities valid since.
	 *
	 * @param aNewCarsActivitiesValidSince the newCarsActivitiesValidSince
	 */
	public void setNewCarsActivitiesValidSince(Date aNewCarsActivitiesValidSince) {
		newCarsActivitiesValidSince = aNewCarsActivitiesValidSince;
	}

	/**
	 * Gets new cars activities valid until.
	 *
	 * @return the newCarsActivitiesValidUntil
	 */
	public Date getNewCarsActivitiesValidUntil() {
		return newCarsActivitiesValidUntil;
	}

	/**
	 * Sets new cars activities valid until.
	 *
	 * @param aNewCarsActivitiesValidUntil the newCarsActivitiesValidUntil
	 */
	public void setNewCarsActivitiesValidUntil(Date aNewCarsActivitiesValidUntil) {
		newCarsActivitiesValidUntil = aNewCarsActivitiesValidUntil;
	}

	/**
	 * Gets new cars activities terminated at.
	 *
	 * @return the newCarsActivitiesTerminatedAt
	 */
	public Date getNewCarsActivitiesTerminatedAt() {
		return newCarsActivitiesTerminatedAt;
	}

	/**
	 * Sets new cars activities terminated at.
	 *
	 * @param aNewCarsActivitiesTerminatedAt the newCarsActivitiesTerminatedAt
	 */
	public void setNewCarsActivitiesTerminatedAt(Date aNewCarsActivitiesTerminatedAt) {
		newCarsActivitiesTerminatedAt = aNewCarsActivitiesTerminatedAt;
	}

	/**
	 * Is used cars activities boolean.
	 *
	 * @return the usedCarsActivities
	 */
	public boolean isUsedCarsActivities() {
		return usedCarsActivities;
	}

	/**
	 * Sets used cars activities.
	 *
	 * @param aUsedCarsActivities the usedCarsActivities
	 */
	public void setUsedCarsActivities(boolean aUsedCarsActivities) {
		usedCarsActivities = aUsedCarsActivities;
	}

	/**
	 * Gets used cars activities valid since.
	 *
	 * @return the usedCarsActivitiesValidSince
	 */
	public Date getUsedCarsActivitiesValidSince() {
		return usedCarsActivitiesValidSince;
	}

	/**
	 * Sets used cars activities valid since.
	 *
	 * @param aUsedCarsActivitiesValidSince the usedCarsActivitiesValidSince
	 */
	public void setUsedCarsActivitiesValidSince(Date aUsedCarsActivitiesValidSince) {
		usedCarsActivitiesValidSince = aUsedCarsActivitiesValidSince;
	}

	/**
	 * Gets used cars activities valid until.
	 *
	 * @return the usedCarsActivitiesValidUntil
	 */
	public Date getUsedCarsActivitiesValidUntil() {
		return usedCarsActivitiesValidUntil;
	}

	/**
	 * Sets used cars activities valid until.
	 *
	 * @param aUsedCarsActivitiesValidUntil the usedCarsActivitiesValidUntil
	 */
	public void setUsedCarsActivitiesValidUntil(Date aUsedCarsActivitiesValidUntil) {
		usedCarsActivitiesValidUntil = aUsedCarsActivitiesValidUntil;
	}

	/**
	 * Gets used cars activities terminated at.
	 *
	 * @return the usedCarsActivitiesTerminatedAt
	 */
	public Date getUsedCarsActivitiesTerminatedAt() {
		return usedCarsActivitiesTerminatedAt;
	}

	/**
	 * Sets used cars activities terminated at.
	 *
	 * @param aUsedCarsActivitiesTerminatedAt the usedCarsActivitiesTerminatedAt
	 */
	public void setUsedCarsActivitiesTerminatedAt(Date aUsedCarsActivitiesTerminatedAt) {
		usedCarsActivitiesTerminatedAt = aUsedCarsActivitiesTerminatedAt;
	}

	/**
	 * Is after sales activities boolean.
	 *
	 * @return thefterSalesActivities
	 */
	public boolean isAfterSalesActivities() {
		return afterSalesActivities;
	}

	/**
	 * Sets after sales activities.
	 *
	 * @param aAfterSalesActivities thefterSalesActivities
	 */
	public void setAfterSalesActivities(boolean aAfterSalesActivities) {
		afterSalesActivities = aAfterSalesActivities;
	}

	/**
	 * Gets after sales activities valid since.
	 *
	 * @return thefterSalesActivitiesValidSince after sales activities valid since
	 */
	public Date getAfterSalesActivitiesValidSince() {
		return afterSalesActivitiesValidSince;
	}

	/**
	 * Sets after sales activities valid since.
	 *
	 * @param aAfterSalesActivitiesValidSince thefterSalesActivitiesValidSince
	 */
	public void setAfterSalesActivitiesValidSince(Date aAfterSalesActivitiesValidSince) {
		afterSalesActivitiesValidSince = aAfterSalesActivitiesValidSince;
	}

	/**
	 * Gets after sales activities valid until.
	 *
	 * @return thefterSalesActivitiesValidUntil after sales activities valid until
	 */
	public Date getAfterSalesActivitiesValidUntil() {
		return afterSalesActivitiesValidUntil;
	}

	/**
	 * Sets after sales activities valid until.
	 *
	 * @param aAfterSalesActivitiesValidUntil thefterSalesActivitiesValidUntil
	 */
	public void setAfterSalesActivitiesValidUntil(Date aAfterSalesActivitiesValidUntil) {
		afterSalesActivitiesValidUntil = aAfterSalesActivitiesValidUntil;
	}

	/**
	 * Gets after sales activities terminated at.
	 *
	 * @return thefterSalesActivitiesTerminatedAt after sales activities terminated at
	 */
	public Date getAfterSalesActivitiesTerminatedAt() {
		return afterSalesActivitiesTerminatedAt;
	}

	/**
	 * Sets after sales activities terminated at.
	 *
	 * @param aAfterSalesActivitiesTerminatedAt thefterSalesActivitiesTerminatedAt
	 */
	public void setAfterSalesActivitiesTerminatedAt(Date aAfterSalesActivitiesTerminatedAt) {
		afterSalesActivitiesTerminatedAt = aAfterSalesActivitiesTerminatedAt;
	}

	/**
	 * Is spare parts activities boolean.
	 *
	 * @return the sparePartsActivities
	 */
	public boolean isSparePartsActivities() {
		return sparePartsActivities;
	}

	/**
	 * Sets spare parts activities.
	 *
	 * @param aSparePartsActivities the sparePartsActivities
	 */
	public void setSparePartsActivities(boolean aSparePartsActivities) {
		sparePartsActivities = aSparePartsActivities;
	}

	/**
	 * Gets spare parts activities valid since.
	 *
	 * @return the sparePartsActivitiesValidSince
	 */
	public Date getSparePartsActivitiesValidSince() {
		return sparePartsActivitiesValidSince;
	}

	/**
	 * Sets spare parts activities valid since.
	 *
	 * @param aSparePartsActivitiesValidSince the sparePartsActivitiesValidSince
	 */
	public void setSparePartsActivitiesValidSince(Date aSparePartsActivitiesValidSince) {
		sparePartsActivitiesValidSince = aSparePartsActivitiesValidSince;
	}

	/**
	 * Gets spare parts activities valid until.
	 *
	 * @return the sparePartsActivitiesValidUntil
	 */
	public Date getSparePartsActivitiesValidUntil() {
		return sparePartsActivitiesValidUntil;
	}

	/**
	 * Sets spare parts activities valid until.
	 *
	 * @param aSparePartsActivitiesValidUntil the sparePartsActivitiesValidUntil
	 */
	public void setSparePartsActivitiesValidUntil(Date aSparePartsActivitiesValidUntil) {
		sparePartsActivitiesValidUntil = aSparePartsActivitiesValidUntil;
	}

	/**
	 * Gets spare parts activities terminated at.
	 *
	 * @return the sparePartsActivitiesTerminatedAt
	 */
	public Date getSparePartsActivitiesTerminatedAt() {
		return sparePartsActivitiesTerminatedAt;
	}

	/**
	 * Sets spare parts activities terminated at.
	 *
	 * @param aSparePartsActivitiesTerminatedAt the sparePartsActivitiesTerminatedAt
	 */
	public void setSparePartsActivitiesTerminatedAt(Date aSparePartsActivitiesTerminatedAt) {
		sparePartsActivitiesTerminatedAt = aSparePartsActivitiesTerminatedAt;
	}

	/**
	 * Is commercial cars activities boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCommercialCarsActivities() {
		return commercialCarsActivities;
	}

	/**
	 * Sets commercial cars activities.
	 *
	 * @param aCommercialCarsActivities the commercial cars activities
	 */
	public void setCommercialCarsActivities(boolean aCommercialCarsActivities) {
		commercialCarsActivities = aCommercialCarsActivities;
	}

	/**
	 * Gets commercial cars activities valid since.
	 *
	 * @return the commercial cars activities valid since
	 */
	public Date getCommercialCarsActivitiesValidSince() {
		return commercialCarsActivitiesValidSince;
	}

	/**
	 * Sets commercial cars activities valid since.
	 *
	 * @param aCommercialCarsActivitiesValidSince the commercial cars activities valid since
	 */
	public void setCommercialCarsActivitiesValidSince(Date aCommercialCarsActivitiesValidSince) {
		commercialCarsActivitiesValidSince = aCommercialCarsActivitiesValidSince;
	}

	/**
	 * Gets commercial cars activities valid until.
	 *
	 * @return the commercial cars activities valid until
	 */
	public Date getCommercialCarsActivitiesValidUntil() {
		return commercialCarsActivitiesValidUntil;
	}

	/**
	 * Sets commercial cars activities valid until.
	 *
	 * @param aCommercialCarsActivitiesValidUntil the commercial cars activities valid until
	 */
	public void setCommercialCarsActivitiesValidUntil(Date aCommercialCarsActivitiesValidUntil) {
		commercialCarsActivitiesValidUntil = aCommercialCarsActivitiesValidUntil;
	}

	/**
	 * Gets commercial cars activities terminated at.
	 *
	 * @return the commercial cars activities terminated at
	 */
	public Date getCommercialCarsActivitiesTerminatedAt() {
		return commercialCarsActivitiesTerminatedAt;
	}

	/**
	 * Sets commercial cars activities terminated at.
	 *
	 * @param aCommercialCarsActivitiesTerminatedAt the commercial cars activities terminated at
	 */
	public void setCommercialCarsActivitiesTerminatedAt(Date aCommercialCarsActivitiesTerminatedAt) {
		commercialCarsActivitiesTerminatedAt = aCommercialCarsActivitiesTerminatedAt;
	}

	/**
	 * Gets arcad created at.
	 *
	 * @return thercadCreatedAt arcad created at
	 */
	public Date getArcadCreatedAt() {
		return arcadCreatedAt;
	}

	/**
	 * Sets arcad created at.
	 *
	 * @param aArcadCreatedAt thercadCreatedAt
	 */
	public void setArcadCreatedAt(Date aArcadCreatedAt) {
		arcadCreatedAt = aArcadCreatedAt;
	}

	/**
	 * Gets arcad terminated at.
	 *
	 * @return thercadTerminatedAt arcad terminated at
	 */
	public Date getArcadTerminatedAt() {
		return arcadTerminatedAt;
	}

	/**
	 * Sets arcad terminated at.
	 *
	 * @param aArcadTerminatedAt thercadTerminatedAt
	 */
	public void setArcadTerminatedAt(Date aArcadTerminatedAt) {
		arcadTerminatedAt = aArcadTerminatedAt;
	}

	/**
	 * Is scoring tool supported boolean.
	 *
	 * @return scoring tool supported
	 */
	public boolean isScoringToolSupported() {
		return isScoringToolSupported;
	}

	/**
	 * Sets scoring tool supported.
	 *
	 * @param aScoringToolSupported scoring tool supported
	 */
	public void setScoringToolSupported(boolean aScoringToolSupported) {
		isScoringToolSupported = aScoringToolSupported;
	}

	/**
	 * Gets dealer subsidiary collection.
	 *
	 * @return the dealerSubsidiaryCollection
	 */
	public Collection<BCcDealerEO> getDealerSubsidiaryCollection() {
		return dealerSubsidiaryCollection;
	}

	/**
	 * Gets dealer person collection.
	 *
	 * @return the dealerPersonCollection
	 */
	public Collection<BCcDealerPersonEO> getDealerPersonCollection() {
		return dealerPersonCollection;
	}

	/**
	 * Gets dealer document collection.
	 *
	 * @return the dealerDocumentCollection
	 */
	public Collection<BCcDealerDocumentEO> getDealerDocumentCollection() {
		return dealerDocumentCollection;
	}

	/**
	 * Gets dealer sales area collection.
	 *
	 * @return the dealer sales area collection
	 */
	public Collection<BCcDealerSalesAreaEO> getDealerSalesAreaCollection() {
		return dealerSalesAreaCollection;
	}

	/**
	 * Gets external dealer collection.
	 *
	 * @return the externalDealerCollection
	 */
	public Collection<BCcExternalDealerEO> getExternalDealerCollection() {
		return externalDealerCollection;
	}
}
