package com.bcpraha.prj.sdsc.dal.eo.system;

import java.util.Collection;
import java.util.HashSet;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalGsDealerEO}
 * </p>
 * <p>
 * Description: External GS dealer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 9:15 AM
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.ENTITY_NAME)
public class BCcExternalGsDealerEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.DEALER_ID_FIELD_NAME, unique = true, insertable = false, updatable = false)
	private Long dealerIdent;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.DEALER_SHORT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerShortName;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.PARENT_DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long parentDealerIdent;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.REGION_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long regionIdent;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.REGION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String regionCode;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.REGION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String regionName;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.DISTRICT_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long districtIdent;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.DISTRICT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String districtCode;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.DISTRICT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String districtName;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.IS_A_DEALER_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isADealer;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.IS_SERVICE_DEALER_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isServiceDealer;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_ENTITY.IS_MAJOR_CUSTOMER_DEALER_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isMajorCustomerDealer;

	@OrderBy(value = BCcgEntityMetadata.EXTERNAL_GS_DEALER_GROUP_EO.YEAR + " DESC")
	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_GS_DEALER_GROUP_EO.DEALER, fetch = FetchType.LAZY)
	private final Collection<BCcExternalGsDealerGroupEO> dealerGroupCollection = new HashSet<>();

	@OrderBy(value = BCcgEntityMetadata.EXTERNAL_GS_DEALER_SALES_TARGET_EO.YEAR + " DESC")
	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_GS_DEALER_SALES_TARGET_EO.DEALER, fetch = FetchType.LAZY)
	private final Collection<BCcExternalGsDealerSalesTargetEO> dealerSalesTargetCollection = new HashSet<>();

	/**
	 * Construct {@link BCcExternalGsDealerEO}
	 */
	public BCcExternalGsDealerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerIdent();
	}

	/**
	 * @return the userIdent
	 */
	public Long getDealerIdent() {
		return dealerIdent;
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
	 * @return the dealerShortName
	 */
	public String getDealerShortName() {
		return dealerShortName;
	}

	/**
	 * @return the parentDealerIdent
	 */
	public Long getParentDealerIdent() {
		return parentDealerIdent;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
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
	 * @return the regionIdent
	 */
	public Long getRegionIdent() {
		return regionIdent;
	}

	/**
	 * @return the regionCode
	 */
	public String getRegionCode() {
		return regionCode;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @return the districtIdent
	 */
	public Long getDistrictIdent() {
		return districtIdent;
	}

	/**
	 * @return the districtCode
	 */
	public String getDistrictCode() {
		return districtCode;
	}

	/**
	 * @return the districtName
	 */
	public String getDistrictName() {
		return districtName;
	}

	/**
	 * @return the isADealer
	 */
	public Boolean getIsADealer() {
		return isADealer;
	}

	/**
	 * @return the isServiceDealer
	 */
	public Boolean getIsServiceDealer() {
		return isServiceDealer;
	}

	/**
	 * @return the isMajorCustomerDealer
	 */
	public Boolean getIsMajorCustomerDealer() {
		return isMajorCustomerDealer;
	}

	/**
	 * @return the dealerGroupCollection
	 */
	public Collection<BCcExternalGsDealerGroupEO> getDealerGroupCollection() {
		return dealerGroupCollection;
	}

	/**
	 * @return the dealerSalesTargetCollection
	 */
	public Collection<BCcExternalGsDealerSalesTargetEO> getDealerSalesTargetCollection() {
		return dealerSalesTargetCollection;
	}
}
