package com.bcpraha.prj.sdsc.dal.eo.dealer;

import java.util.Collection;
import java.util.HashSet;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDealerPartnershipEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerEO}
 * </p>
 * <p>
 * Description: Dealer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 705 $
 * @date 2.6.2016 21:57:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_DEALER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_NULLABLE, unique = true)
	private BCcDataId dealerId;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	private String dealerName;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_SHORT_NAME_LENGTH)
	private String dealerShortName;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.STREET_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.STREET_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.STREET_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.STREET_LENGTH)
	private String street;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.CITY_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.ZIP_LENGTH)
	private String zip;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.DISTRICT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DISTRICT_ID_NULLABLE)
	private BCcDistrictEO district;

	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.IS_A_DEALER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.IS_A_DEALER_NULLABLE)
	private Boolean isADealer;

	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.IS_SERVICE_DEALER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.IS_SERVICE_DEALER_NULLABLE)
	private Boolean isServiceDealer;

	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.IS_MAJOR_CUSTOMER_DEALER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.IS_MAJOR_CUSTOMER_DEALER_NULLABLE)
	private Boolean isMajorCustomerDealer;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.PARENT_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_ENTITY.PARENT_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.PARENT_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.PARENT_DEALER_ID_NULLABLE)
	private BCcDealerEO parentDealer;

	@OneToOne(fetch = FetchType.EAGER, optional = BCcgMetadata.DSY_DEALER_ENTITY.EXTERNAL_DEALER_ID_NULLABLE)
	@NotFound(action = NotFoundAction.IGNORE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_ENTITY.EXTERNAL_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.EXTERNAL_DEALER_ID_NULLABLE)
	private BCcExternalGsDealerEO externalDealer;

	@ManyToMany(fetch = FetchType.LAZY, targetEntity = BCcDealerPartnershipEO.class, cascade = {
			CascadeType.PERSIST, CascadeType.MERGE
	})
	@JoinTable(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_REL_ENTITY.ENTITY_NAME, joinColumns = @JoinColumn(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_REL_ENTITY.DEALER_ID_FIELD_NAME), inverseJoinColumns = @JoinColumn(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_REL_ENTITY.DEALER_PARTNERSHIP_ID_FIELD_NAME))
	private final Collection<BCcDealerPartnershipEO> dealerPartnershipCollection = new HashSet<>();

	/**
	 * Constructs {@link BCcDealerEO}
	 */
	public BCcDealerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerId();
	}

	/**
	 * @return the userId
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
	 * @return the dealerShortName
	 */
	public String getDealerShortName() {
		return dealerShortName;
	}

	/**
	 * @param aDealerShortName the dealerShortName to set
	 */
	public void setDealerShortName(String aDealerShortName) {
		dealerShortName = aDealerShortName;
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
	 * @return the district
	 */
	public BCcDistrictEO getDistrict() {
		return district;
	}

	/**
	 * @param aDistrict the district to set
	 */
	public void setDistrict(BCcDistrictEO aDistrict) {
		district = aDistrict;
	}

	/**
	 * Gets identifier of the district
	 *
	 * @return identifier of the district
	 */
	public BCcDataId getDistrictId() {
		if (district == null) {
			return null;
		}
		else {
			return district.getDistrictId();
		}
	}

	/**
	 * @return the A-Dealer flag
	 */
	public Boolean getIsADealer() {
		return isADealer;
	}

	/**
	 * @param aIsADealer the A-Dealer flag
	 */
	public void setIsADealer(Boolean aIsADealer) {
		isADealer = aIsADealer;
	}

	/**
	 * @return the isServiceDealer
	 */
	public Boolean getIsServiceDealer() {
		return isServiceDealer;
	}

	/**
	 * @param aServiceDealer the isServiceDealer to set
	 */
	public void setIsServiceDealer(Boolean aServiceDealer) {
		isServiceDealer = aServiceDealer;
	}

	/**
	 * @return is major customer dealer
	 */
	public Boolean getIsMajorCustomerDealer() {
		return isMajorCustomerDealer;
	}

	/**
	 * @param aIsMajorCustomerDealer is major customer dealer
	 */
	public void setIsMajorCustomerDealer(Boolean aIsMajorCustomerDealer) {
		isMajorCustomerDealer = aIsMajorCustomerDealer;
	}

	/**
	 * @return the parentDealer
	 */
	public BCcDealerEO getParentDealer() {
		return parentDealer;
	}

	/**
	 * @param aParentDealer the parentDealer to set
	 */
	public void setParentDealer(BCcDealerEO aParentDealer) {
		parentDealer = aParentDealer;
	}

	/**
	 * @return the identifier of the parent dealer
	 */
	public BCcDataId getParentDealerId() {
		if (parentDealer == null) {
			return null;
		}
		else {
			return parentDealer.getParentDealerId();
		}
	}

	/**
	 * @return the externalDealer
	 */
	public BCcExternalGsDealerEO getExternalDealer() {
		return externalDealer;
	}

	/**
	 * @param aExternalDealer the externalDealer to set
	 */
	public void setExternalDealer(BCcExternalGsDealerEO aExternalDealer) {
		externalDealer = aExternalDealer;
	}

	/**
	 * @return the dealerPartnershipCollection
	 */
	public Collection<BCcDealerPartnershipEO> getDealerPartnershipCollection() {
		return dealerPartnershipCollection;
	}
}
