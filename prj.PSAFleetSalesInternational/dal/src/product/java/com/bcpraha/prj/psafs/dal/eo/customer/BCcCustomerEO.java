package com.bcpraha.prj.psafs.dal.eo.customer;

import java.math.BigDecimal;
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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerBuyPhaseStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerLeaserTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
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
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE, unique = true)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	private BCcKamDistrictEO kamDistrict;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_DISTRICT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_DISTRICT_ID_NULLABLE)
	private BCcKamDistrictEO preferredKamDistrict;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_LENGTH)
	private String customerCode;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	private String customerNationalIdent;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_LENGTH)
	private String customerVatIdent;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	private String customerLegalName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_LENGTH)
	private String customerCommercialName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_LENGTH)
	private String dunsNumber;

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

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_LENGTH)
	private String province;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.COUNTRY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.COUNTRY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.COUNTRY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.COUNTRY_ID_NULLABLE)
	private BCcCountryEO country;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_LENGTH)
	private String customerAddress1;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_LENGTH)
	private String customerAddress2;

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

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_CURRENCY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_CURRENCY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_CURRENCY_ID_NULLABLE)
	private BCcCurrencyEO preferredCurrency;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	private BCcLanguageEO preferredLanguage;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE)
	@Type(type = BCcCustomerTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_LENGTH)
	private BCnCustomerType customerType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_LEASER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_LEASER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_LEASER_NULLABLE)
	private boolean isLeaser;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.LEASER_TYPE_NULLABLE)
	@Type(type = BCcCustomerLeaserTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.LEASER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.LEASER_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.LEASER_TYPE_LENGTH)
	private BCnCustomerLeaserType leaserType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_LENGTH)
	private String tcoCode;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_LENGTH)
	private String ccbCode;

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

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_RELATION_TYPE_NULLABLE)
	@Type(type = BCcCustomerRelationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_RELATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_RELATION_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_RELATION_TYPE_LENGTH)
	private BCnCustomerRelationType customerRelationType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	private BCcCustomerOriginEO customerOrigin;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	private BCcCustomerBranchEO customerBranch;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ACTIVITY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ACTIVITY_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ACTIVITY_CODE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ACTIVITY_CODE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ACTIVITY_CODE_LENGTH)
	private String customerActivityCode;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	private BCcCustomerBusinessTypeEO customerBusinessType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE)
	private BCcCustomerBusinessClassificationEO customerBusinessClassification;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_LENGTH)
	private String customerBranchExperience;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_COMMENT_NULLABLE)
	private String customerBranchExperienceComment;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE)
	private BCcCustomerTrafficLightEO customerTrafficLight;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_COMMENT_NULLABLE)
	private String customerTrafficLightComment;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PUBLIC_COMPANY_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PUBLIC_COMPANY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PUBLIC_COMPANY_NULLABLE)
	private boolean isPublicCompany;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PSA_SUPPLIER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PSA_SUPPLIER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PSA_SUPPLIER_NULLABLE)
	private boolean isPsaSupplier;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_NULLABLE)
	@Numeric(precision = BCcgMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_PRECISION, scale = BCcgMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_SCALE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_NULLABLE)
	private BigDecimal nationalTurnover;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_NULLABLE)
	@Numeric(precision = BCcgMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_PRECISION, scale = BCcgMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_SCALE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_NULLABLE)
	private BigDecimal supplierTurnover;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.FIRST_CONTACT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.FIRST_CONTACT_DATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.FIRST_CONTACT_DATE_NULLABLE)
	private Date firstContactDate;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE)
	private Integer employeeCount;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.MASTER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO masterCustomer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO externalSlaveCustomerDocument;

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

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_DATA_RECALCULATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_DATA_RECALCULATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_DATA_RECALCULATED_AT_NULLABLE)
	private Date customerDataRecalculatedAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.NEXT_EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.NEXT_EMPLOYEE_CERTIFICATE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.NEXT_EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE)
	private Integer nextEmployeeCertificateNumber;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.MAIN_CUSTOMER_PERSON_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.MAIN_CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.MAIN_CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.MAIN_CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO mainCustomerPerson;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.CURRENT_CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.CURRENT_CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.CURRENT_CUSTOMER_PAYMENT_TERM_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CURRENT_CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	private BCcCustomerPaymentTermEO currentCustomerPaymentTerm;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_REQUEST_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_REQUEST_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_REQUEST_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_REQUEST_SOLICITATION_ID_NULLABLE)
	private BCcProtocolRequestSolicitationEO scoringReferenceProtocolRequestSolicitation;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO scoringReferenceProtocolSolicitation;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_EO.MASTER_CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerEO> slaveCustomerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_NAME + ", " + BCcgEntityMetadata.CUSTOMER_PERSON_EO.FIRST_NAME)
	private final Collection<BCcCustomerPersonEO> customerPersonCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_SALES_AREA_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerSalesAreaEO> customerSalesAreaCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.SORT_ORDER)
	private final Collection<BCcCustomerDocumentEO> customerDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_REPORT_DOCUMENT_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerReportDocumentEO> customerReportDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_LEASER_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerLeaserEO> customerLeaserCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_LEASER_EO.LEASER_CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerLeaserEO> leaserCustomerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_EO.VALID_SINCE + " DESC, " + BCcgEntityMetadata.PROTOCOL_EO.CREATE_DATE + " DESC")
	private final Collection<BCcProtocolEO> protocolCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PROTOCOL_STATISTICS_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerProtocolStatisticsEO> customerProtocolStatisticsCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CAR_POOL_PROFILE_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerCarPoolProfileEO> customerCarPoolProfileCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CUSTOMER_INTEREST_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerCustomerInterestEO> customerCustomerInterestCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_RRDI_NUMBER_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerRrdiNumberEO> customerRrdiNumberCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CUSTOMER_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCustomerEO> externalCustomerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_DVLA_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerDvlaEO> customerDvlaCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PAYMENT_TERM_EO.CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerPaymentTermEO> customerPaymentTermCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerEO}
	 */
	public BCcCustomerEO() {
		super();
	}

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

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the kamDistrict
	 */
	public BCcKamDistrictEO getKamDistrict() {
		return kamDistrict;
	}

	/**
	 * @param aKamDistrict the kamDistrict
	 */
	public void setKamDistrict(BCcKamDistrictEO aKamDistrict) {
		kamDistrict = aKamDistrict;
	}

	/**
	 * @return the preferredKamDistrict
	 */
	public BCcKamDistrictEO getPreferredKamDistrict() {
		return preferredKamDistrict;
	}

	/**
	 * @param aPreferredKamDistrict the preferredKamDistrict
	 */
	public void setPreferredKamDistrict(BCcKamDistrictEO aPreferredKamDistrict) {
		preferredKamDistrict = aPreferredKamDistrict;
	}

	/**
	 * @return the final KAM sales area
	 */
	public BCcKamDistrictEO getFinalKamDistrict() {
		if (preferredKamDistrict != null) {
			return preferredKamDistrict;
		}
		else {
			return kamDistrict;
		}
	}

	/**
	 * @return the identifier of the final KAM sales area
	 */
	public BCcDataId getFinalKamDistrictId() {
		BCcKamDistrictEO kamDistrictEO = getFinalKamDistrict();
		if (kamDistrictEO == null) {
			return null;
		}
		else {
			return kamDistrictEO.getKamDistrictId();
		}
	}

	/**
	 * @return the customerCode
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customerCode
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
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
	 * @return customer vat ident
	 */
	public String getCustomerVatIdent() {
		return customerVatIdent;
	}

	/**
	 * @param aCustomerVatIdent customer vat ident
	 */
	public void setCustomerVatIdent(String aCustomerVatIdent) {
		customerVatIdent = aCustomerVatIdent;
	}

	/**
	 * @return the customerLegalName
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
	}

	/**
	 * @param aCustomerLegalName the customerLegalName
	 */
	public void setCustomerLegalName(String aCustomerLegalName) {
		customerLegalName = aCustomerLegalName;
	}

	/**
	 * @return the customerCommercialName
	 */
	public String getCustomerCommercialName() {
		return customerCommercialName;
	}

	/**
	 * @param aCustomerCommercialName the customerCommercialName
	 */
	public void setCustomerCommercialName(String aCustomerCommercialName) {
		customerCommercialName = aCustomerCommercialName;
	}

	/**
	 * @return the dunsNumber
	 */
	public String getDunsNumber() {
		return dunsNumber;
	}

	/**
	 * @param aDunsNumber the dunsNumber
	 */
	public void setDunsNumber(String aDunsNumber) {
		dunsNumber = aDunsNumber;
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
	 * @return the province
	 */
	public String getProvince() {
		return province;
	}

	/**
	 * @param aProvince the province
	 */
	public void setProvince(String aProvince) {
		province = aProvince;
	}

	/**
	 * @return the country
	 */
	public BCcCountryEO getCountry() {
		return country;
	}

	/**
	 * @param aCountry the country
	 */
	public void setCountry(BCcCountryEO aCountry) {
		country = aCountry;
	}

	/**
	 * @return the customerAddress1
	 */
	public String getCustomerAddress1() {
		return customerAddress1;
	}

	/**
	 * @param aCustomerAddress1 the customerAddress1
	 */
	public void setCustomerAddress1(String aCustomerAddress1) {
		customerAddress1 = aCustomerAddress1;
	}

	/**
	 * @return the customerAddress2
	 */
	public String getCustomerAddress2() {
		return customerAddress2;
	}

	/**
	 * @param aCustomerAddress2 the customerAddress2
	 */
	public void setCustomerAddress2(String aCustomerAddress2) {
		customerAddress2 = aCustomerAddress2;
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
	 * @return the emailChangedBy
	 */
	public BCcUserEO getEmailChangedBy() {
		return emailChangedBy;
	}

	/**
	 * @param aEmailChangedBy the emailChangedBy to set
	 */
	public void setEmailChangedBy(BCcUserEO aEmailChangedBy) {
		emailChangedBy = aEmailChangedBy;
	}

	/**
	 * @return the emailChangedAt
	 */
	public Date getEmailChangedAt() {
		return emailChangedAt;
	}

	/**
	 * @param aEmailChangedAt the emailChangedAt to set
	 */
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
	 * @return preferred currency
	 */
	public BCcCurrencyEO getPreferredCurrency() {
		return preferredCurrency;
	}

	/**
	 * @param aPreferredCurrency preferred currency
	 */
	public void setPreferredCurrency(BCcCurrencyEO aPreferredCurrency) {
		preferredCurrency = aPreferredCurrency;
	}

	/**
	 * @return preferred language
	 */
	public BCcLanguageEO getPreferredLanguage() {
		return preferredLanguage;
	}

	/**
	 * @param aPreferredLanguage preferred language
	 */
	public void setPreferredLanguage(BCcLanguageEO aPreferredLanguage) {
		preferredLanguage = aPreferredLanguage;
	}

	/**
	 * @return effective language
	 */
	public BCcLanguageEO getEffectiveLanguage() {
		BCcLanguageEO preferredLanguageEO = getPreferredLanguage();
		if (preferredLanguageEO != null) {
			return preferredLanguageEO;
		}

		return getMarket().getPreferredLanguage();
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
	 * @return the leaser
	 */
	public boolean isLeaser() {
		return isLeaser;
	}

	/**
	 * @param aLeaser the leaser
	 */
	public void setLeaser(boolean aLeaser) {
		isLeaser = aLeaser;
	}

	/**
	 * @return the leaserType
	 */
	public BCnCustomerLeaserType getLeaserType() {
		return leaserType;
	}

	/**
	 * @param aLeaserType the leaserType
	 */
	public void setLeaserType(BCnCustomerLeaserType aLeaserType) {
		leaserType = aLeaserType;
	}

	/**
	 * @return the tcoCode
	 */
	public String getTcoCode() {
		return tcoCode;
	}

	/**
	 * @param aTcoCode the tcoCode
	 */
	public void setTcoCode(String aTcoCode) {
		tcoCode = aTcoCode;
	}

	/**
	 * @return the ccbCode
	 */
	public String getCcbCode() {
		return ccbCode;
	}

	/**
	 * @param aCcbCode the ccbCode
	 */
	public void setCcbCode(String aCcbCode) {
		ccbCode = aCcbCode;
	}

	/**
	 * @return the customerBuyPhaseState
	 */
	public BCnCustomerBuyPhaseState getCustomerBuyPhaseState() {
		return customerBuyPhaseState;
	}

	/**
	 * @param aCustomerBuyPhaseState the customerBuyPhaseState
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
		return customerRelationType;
	}

	/**
	 * @param aCustomerRelationType the customerRelationType
	 */
	public void setCustomerRelationType(BCnCustomerRelationType aCustomerRelationType) {
		customerRelationType = aCustomerRelationType;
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
	 * @return the customerActivityCode
	 */
	public String getCustomerActivityCode() {
		return customerActivityCode;
	}

	/**
	 * @param aCustomerActivityCode the customerActivityCode
	 */
	public void setCustomerActivityCode(String aCustomerActivityCode) {
		customerActivityCode = aCustomerActivityCode;
	}

	/**
	 * @return the customerBusinessType
	 */
	public BCcCustomerBusinessTypeEO getCustomerBusinessType() {
		return customerBusinessType;
	}

	/**
	 * @param aCustomerBusinessType the customerBusinessType
	 */
	public void setCustomerBusinessType(BCcCustomerBusinessTypeEO aCustomerBusinessType) {
		customerBusinessType = aCustomerBusinessType;
	}

	/**
	 * @return the customerBusinessClassification
	 */
	public BCcCustomerBusinessClassificationEO getCustomerBusinessClassification() {
		return customerBusinessClassification;
	}

	/**
	 * @param aCustomerBusinessClassification the customerBusinessClassification
	 */
	public void setCustomerBusinessClassification(BCcCustomerBusinessClassificationEO aCustomerBusinessClassification) {
		customerBusinessClassification = aCustomerBusinessClassification;
	}

	/**
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @param aCustomerCategory the customerCategory
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * @return the customerBranchExperience
	 */
	public String getCustomerBranchExperience() {
		return customerBranchExperience;
	}

	/**
	 * @param aCustomerBranchExperience the customerBranchExperience
	 */
	public void setCustomerBranchExperience(String aCustomerBranchExperience) {
		customerBranchExperience = aCustomerBranchExperience;
	}

	/**
	 * @return the customerBranchExperienceComment
	 */
	public String getCustomerBranchExperienceComment() {
		return customerBranchExperienceComment;
	}

	/**
	 * @param aCustomerBranchExperienceComment the customerBranchExperienceComment
	 */
	public void setCustomerBranchExperienceComment(String aCustomerBranchExperienceComment) {
		customerBranchExperienceComment = aCustomerBranchExperienceComment;
	}

	/**
	 * @return the customerTrafficLight
	 */
	public BCcCustomerTrafficLightEO getCustomerTrafficLight() {
		return customerTrafficLight;
	}

	/**
	 * @param aCustomerTrafficLight the customerTrafficLight
	 */
	public void setCustomerTrafficLight(BCcCustomerTrafficLightEO aCustomerTrafficLight) {
		customerTrafficLight = aCustomerTrafficLight;
	}

	/**
	 * @return the customerTrafficLightComment
	 */
	public String getCustomerTrafficLightComment() {
		return customerTrafficLightComment;
	}

	/**
	 * @param aCustomerTrafficLightComment the customerTrafficLightComment
	 */
	public void setCustomerTrafficLightComment(String aCustomerTrafficLightComment) {
		customerTrafficLightComment = aCustomerTrafficLightComment;
	}

	/**
	 * @return the publicCompany
	 */
	public boolean isPublicCompany() {
		return isPublicCompany;
	}

	/**
	 * @param aPublicCompany the publicCompany
	 */
	public void setPublicCompany(boolean aPublicCompany) {
		isPublicCompany = aPublicCompany;
	}

	/**
	 * @return the psaSupplier
	 */
	public boolean isPsaSupplier() {
		return isPsaSupplier;
	}

	/**
	 * @param aPsaSupplier the psaSupplier
	 */
	public void setPsaSupplier(boolean aPsaSupplier) {
		isPsaSupplier = aPsaSupplier;
	}

	/**
	 * @return the nationalTurnover
	 */
	public BigDecimal getNationalTurnover() {
		return nationalTurnover;
	}

	/**
	 * @param aNationalTurnover the nationalTurnover
	 */
	public void setNationalTurnover(BigDecimal aNationalTurnover) {
		nationalTurnover = aNationalTurnover;
	}

	/**
	 * @return the supplierTurnover
	 */
	public BigDecimal getSupplierTurnover() {
		return supplierTurnover;
	}

	/**
	 * @param aSupplierTurnover the supplierTurnover
	 */
	public void setSupplierTurnover(BigDecimal aSupplierTurnover) {
		supplierTurnover = aSupplierTurnover;
	}

	/**
	 * @return the firstContactDate
	 */
	public Date getFirstContactDate() {
		return firstContactDate;
	}

	/**
	 * @param aFirstContactDate the firstContactDate
	 */
	public void setFirstContactDate(Date aFirstContactDate) {
		firstContactDate = aFirstContactDate;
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
	 * @return recalculated at
	 */
	public Date getCustomerDataRecalculatedAt() {
		return customerDataRecalculatedAt;
	}

	/**
	 * @param aDataRecalculatedAt recalculated at
	 */
	public void setCustomerDataRecalculatedAt(Date aDataRecalculatedAt) {
		customerDataRecalculatedAt = aDataRecalculatedAt;
	}

	/**
	 * @return the mainCustomerPerson
	 */
	public BCcCustomerPersonEO getMainCustomerPerson() {
		return mainCustomerPerson;
	}

	/**
	 * @param aMainCustomerPerson the mainCustomerPerson
	 */
	public void setMainCustomerPerson(BCcCustomerPersonEO aMainCustomerPerson) {
		mainCustomerPerson = aMainCustomerPerson;
	}

	/**
	 * @return payment term
	 */
	public BCcCustomerPaymentTermEO getCurrentCustomerPaymentTerm() {
		return currentCustomerPaymentTerm;
	}

	/**
	 * @param aCurrentCustomerPaymentTerm payment term
	 */
	public void setCurrentCustomerPaymentTerm(BCcCustomerPaymentTermEO aCurrentCustomerPaymentTerm) {
		currentCustomerPaymentTerm = aCurrentCustomerPaymentTerm;
	}

	/**
	 * @return scoring reference protocol request solicitation
	 */
	public BCcProtocolRequestSolicitationEO getScoringReferenceProtocolRequestSolicitation() {
		return scoringReferenceProtocolRequestSolicitation;
	}

	/**
	 * @param aScoringReferenceProtocolRequestSolicitation scoring reference protocol request solicitation
	 */
	public void setScoringReferenceProtocolRequestSolicitation(BCcProtocolRequestSolicitationEO aScoringReferenceProtocolRequestSolicitation) {
		scoringReferenceProtocolRequestSolicitation = aScoringReferenceProtocolRequestSolicitation;
	}

	/**
	 * @return the scoringReferenceProtocolSolicitation
	 */
	@Deprecated
	public BCcProtocolSolicitationEO getScoringReferenceProtocolSolicitation() {
		return scoringReferenceProtocolSolicitation;
	}

	/**
	 * @param aScoringReferenceProtocolSolicitation the scoringReferenceProtocolSolicitation
	 */
	@Deprecated
	public void setScoringReferenceProtocolSolicitation(BCcProtocolSolicitationEO aScoringReferenceProtocolSolicitation) {
		scoringReferenceProtocolSolicitation = aScoringReferenceProtocolSolicitation;
	}

	/**
	 * @return the slaveCustomerCollection
	 */
	public Collection<BCcCustomerEO> getSlaveCustomerCollection() {
		return slaveCustomerCollection;
	}

	/**
	 * @return the customerPersonCollection
	 */
	public Collection<BCcCustomerPersonEO> getCustomerPersonCollection() {
		return customerPersonCollection;
	}

	/**
	 * @return the customerSalesAreaCollection
	 */
	public Collection<BCcCustomerSalesAreaEO> getCustomerSalesAreaCollection() {
		return customerSalesAreaCollection;
	}

	/**
	 * @return the customerDocumentCollection
	 */
	public Collection<BCcCustomerDocumentEO> getCustomerDocumentCollection() {
		return customerDocumentCollection;
	}

	/**
	 * @return the customerReportDocumentCollection
	 */
	public Collection<BCcCustomerReportDocumentEO> getCustomerReportDocumentCollection() {
		return customerReportDocumentCollection;
	}

	/**
	 * @return the customerLeaserCollection
	 */
	public Collection<BCcCustomerLeaserEO> getCustomerLeaserCollection() {
		return customerLeaserCollection;
	}

	/**
	 * @return the leaserCustomerCollection
	 */
	public Collection<BCcCustomerLeaserEO> getLeaserCustomerCollection() {
		return leaserCustomerCollection;
	}

	/**
	 * @return the protocolCollection
	 */
	public Collection<BCcProtocolEO> getProtocolCollection() {
		return protocolCollection;
	}

	/**
	 * @return the customerProtocolStatisticsCollection
	 */
	public Collection<BCcCustomerProtocolStatisticsEO> getCustomerProtocolStatisticsCollection() {
		return customerProtocolStatisticsCollection;
	}

	/**
	 * @return the customerCarPoolProfileCollection
	 */
	public Collection<BCcCustomerCarPoolProfileEO> getCustomerCarPoolProfileCollection() {
		return customerCarPoolProfileCollection;
	}

	/**
	 * @return the customerCustomerInterestCollection
	 */
	public Collection<BCcCustomerCustomerInterestEO> getCustomerCustomerInterestCollection() {
		return customerCustomerInterestCollection;
	}

	/**
	 * @return the customerRrdiNumberCollection
	 */
	public Collection<BCcCustomerRrdiNumberEO> getCustomerRrdiNumberCollection() {
		return customerRrdiNumberCollection;
	}

	/**
	 * @return the externalCustomerCollection
	 */
	public Collection<BCcExternalCustomerEO> getExternalCustomerCollection() {
		return externalCustomerCollection;
	}

	/**
	 * @return the customerDvlaCollection
	 */
	public Collection<BCcCustomerDvlaEO> getCustomerDvlaCollection() {
		return customerDvlaCollection;
	}

	/**
	 * @return customer payment term collection
	 */
	public Collection<BCcCustomerPaymentTermEO> getCustomerPaymentTermCollection() {
		return customerPaymentTermCollection;
	}
}
