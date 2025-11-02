package com.bcpraha.prj.psafs.dal.eo.dealer;

import java.util.ArrayList;
import java.util.Collection;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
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
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_NULLABLE, unique = true)
	private BCcDataId dealerId;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.RRDI_NUMBER_LENGTH)
	private String rrdiNumber;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO preferredSalesArea;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.KAM_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.KAM_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.KAM_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO kamSalesArea;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO preferredKamSalesArea;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	private String dealerName;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.STREET_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.STREET_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.STREET_LENGTH)
	private String street;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NUMBER_LENGTH)
	private String streetNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.CITY_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_LENGTH)
	private String zip;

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

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_STATUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_STATUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_STATUS_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_STATUS_ID_NULLABLE)
	private BCcDealerStatusEO dealerStatus;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.USED_CAR_DEALER_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.USED_CAR_DEALER_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.USED_CAR_DEALER_TYPE_ID_NULLABLE)
	private BCcUsedCarDealerTypeEO usedCarDealerType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.MAIN_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.MAIN_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.MAIN_DEALER_ID_NULLABLE)
	private BCcDealerEO mainDealer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.BROKER_FOR_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.BROKER_FOR_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.BROKER_FOR_DEALER_ID_NULLABLE)
	private BCcDealerEO brokerForDealer;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.IS_MANDANT_DEALER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.IS_MANDANT_DEALER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.IS_MANDANT_DEALER_NULLABLE)
	private boolean isMandantDealer;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.IS_OWNED_BY_MANDANT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.IS_OWNED_BY_MANDANT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.IS_OWNED_BY_MANDANT_NULLABLE)
	private boolean isOwnedByMandant;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SALES_CONTRACT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SALES_CONTRACT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SALES_CONTRACT_NULLABLE)
	private boolean salesContract;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SERVICE_CONTRACT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SERVICE_CONTRACT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SERVICE_CONTRACT_NULLABLE)
	private boolean serviceContract;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_SALES_CONTRACT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_SALES_CONTRACT_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.SPARE_PARTS_SALES_CONTRACT_NULLABLE)
	private boolean sparePartsSalesContract;

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_EO.MAIN_DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcDealerEO> dealerSubsidiaryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcDealerEO> dealerBrokerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_PERSON_EO.DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.DEALER_PERSON_EO.LAST_NAME + ", " + BCcgEntityMetadata.DEALER_PERSON_EO.FIRST_NAME)
	private final Collection<BCcDealerPersonEO> dealerPersonCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.DEALER_DOCUMENT_EO.DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.DEALER_DOCUMENT_EO.SORT_ORDER)
	private final Collection<BCcDealerDocumentEO> dealerDocumentCollection = new ArrayList<>();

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
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber to set
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the rrdiNumber
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * @param aRrdiNumber the rrdiNumber to set
	 */
	public void setRrdiNumber(String aRrdiNumber) {
		rrdiNumber = aRrdiNumber;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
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
	 * @return the salesArea
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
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
	 * @param aSalesArea the salesArea to set
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * @return the preferredSalesArea
	 */
	public BCcSalesAreaEO getPreferredSalesArea() {
		return preferredSalesArea;
	}

	/**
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
	 * @param aPreferredSalesArea the preferredSalesArea to set
	 */
	public void setPreferredSalesArea(BCcSalesAreaEO aPreferredSalesArea) {
		preferredSalesArea = aPreferredSalesArea;
	}

	/**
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
	 * @return the identifier of the final "dealer" sales area
	 */
	public BCcDataId getFinalSalesAreaId() {
		BCcSalesAreaEO finalSalesAreaEO = getFinalSalesArea();
		return finalSalesAreaEO == null ? null : finalSalesAreaEO.getSalesAreaId();
	}

	/**
	 * @return the kamSalesArea
	 */
	public BCcSalesAreaEO getKamSalesArea() {
		return kamSalesArea;
	}

	/**
	 * @return the identifier of the KAM sales area
	 */
	public BCcDataId getKamSalesAreaId() {
		if (kamSalesArea == null) {
			return null;
		}
		else {
			return kamSalesArea.getSalesAreaId();
		}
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
		BCcSalesAreaEO finalKamSalesAreaEO = getFinalKamSalesArea();
		return finalKamSalesAreaEO == null ? null : finalKamSalesAreaEO.getSalesAreaId();
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * @param aDealerName the dealerName to set
	 */
	public void setDealerName(String aDealerName) {
		dealerName = aDealerName;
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
	 * @return the mobile
	 */
	public String getMobile() {
		return mobile;
	}

	/**
	 * @param aMobile the mobile to set
	 */
	public void setMobile(String aMobile) {
		mobile = aMobile;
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
	 * @return the active
	 */
	public boolean isActive() {
		return BCsCommonDaoUtils.resolveDealerActivity(this);
	}

	/**
	 * @return the dealerStatus
	 */
	public BCcDealerStatusEO getDealerStatus() {
		return dealerStatus;
	}

	/**
	 * @param aDealerStatus the dealerStatus to set
	 */
	public void setDealerStatus(BCcDealerStatusEO aDealerStatus) {
		dealerStatus = aDealerStatus;
	}

	/**
	 * @return the usedCarDealerType
	 */
	public BCcUsedCarDealerTypeEO getUsedCarDealerType() {
		return usedCarDealerType;
	}

	/**
	 * @param aUsedCarDealerType the usedCarDealerType to set
	 */
	public void setUsedCarDealerType(BCcUsedCarDealerTypeEO aUsedCarDealerType) {
		usedCarDealerType = aUsedCarDealerType;
	}

	/**
	 * @return the mainDealer
	 */
	public BCcDealerEO getMainDealer() {
		return mainDealer;
	}

	/**
	 * @param aMainDealer the mainDealer to set
	 */
	public void setMainDealer(BCcDealerEO aMainDealer) {
		mainDealer = aMainDealer;
	}

	/**
	 * @return the brokerForDealer
	 */
	public BCcDealerEO getBrokerForDealer() {
		return brokerForDealer;
	}

	/**
	 * @param aBrokerForDealer the brokerForDealer to set
	 */
	public void setBrokerForDealer(BCcDealerEO aBrokerForDealer) {
		brokerForDealer = aBrokerForDealer;
	}

	/**
	 * @return the isMandantDealer
	 */
	public boolean isMandantDealer() {
		return isMandantDealer;
	}

	/**
	 * @param aIsMandantDealer the isMandantDealer to set
	 */
	public void setMandantDealer(boolean aIsMandantDealer) {
		isMandantDealer = aIsMandantDealer;
	}

	/**
	 * @return the isOwnedByMandant
	 */
	public boolean isOwnedByMandant() {
		return isOwnedByMandant;
	}

	/**
	 * @param aIsOwnedByMandant the isOwnByMandant to set
	 */
	public void setOwnedByMandant(boolean aIsOwnedByMandant) {
		isOwnedByMandant = aIsOwnedByMandant;
	}

	/**
	 * @return the salesContract
	 */
	public boolean isSalesContract() {
		return salesContract;
	}

	/**
	 * @param aSalesContract the salesContract to set
	 */
	public void setSalesContract(boolean aSalesContract) {
		salesContract = aSalesContract;
	}

	/**
	 * @return the serviceContract
	 */
	public boolean isServiceContract() {
		return serviceContract;
	}

	/**
	 * @param aServiceContract the serviceContract to set
	 */
	public void setServiceContract(boolean aServiceContract) {
		serviceContract = aServiceContract;
	}

	/**
	 * @return the sparePartsSalesContract
	 */
	public boolean isSparePartsSalesContract() {
		return sparePartsSalesContract;
	}

	/**
	 * @param aSparePartsSalesContract the sparePartsSalesContract to set
	 */
	public void setSparePartsSalesContract(boolean aSparePartsSalesContract) {
		sparePartsSalesContract = aSparePartsSalesContract;
	}

	/**
	 * @return the dealerSubsidiaryCollection
	 */
	public Collection<BCcDealerEO> getDealerSubsidiaryCollection() {
		return dealerSubsidiaryCollection;
	}

	/**
	 * @return the dealerBrokerCollection
	 */
	public Collection<BCcDealerEO> getDealerBrokerCollection() {
		return dealerBrokerCollection;
	}

	/**
	 * @return the dealerPersonCollection
	 */
	public Collection<BCcDealerPersonEO> getDealerPersonCollection() {
		return dealerPersonCollection;
	}

	/**
	 * @return the dealerDocumentCollection
	 */
	public Collection<BCcDealerDocumentEO> getDealerDocumentCollection() {
		return dealerDocumentCollection;
	}

}
