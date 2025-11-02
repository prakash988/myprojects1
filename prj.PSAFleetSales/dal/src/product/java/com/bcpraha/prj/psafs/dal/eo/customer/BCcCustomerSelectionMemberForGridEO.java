package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCustomerSelectionMemberForGridEO}</p>
 * <p>Description: Customer selection member for grid EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 13.8.2014 22:25:58
 * @version $Rev: 1521 $
 *
 */

@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerSelectionMemberForGridEO extends BCcCommonEO {

	@Id
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_MEMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_SELECTION_MEMBER_ID_FIELD_NAME, unique = true)
	private BCcDataId customerSelectionMemberId;

	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_SELECTION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId customerSelectionId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_SELECTION_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerSelectionEO customerSelection;
	
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId customerId;
	
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId customerPersonId;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_PERSON_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerPersonName;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.STREET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String streetNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String phone;
	
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_BRANCH_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerBranchName;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY.CUSTOMER_INTERESTS_FIELD_NAME, insertable = false, updatable = false)
	private String customerInterests;
	
	/**
	 * Constructs {@link BCcCustomerSelectionMemberForGridEO}
	 */
	public BCcCustomerSelectionMemberForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerSelectionMemberId();
	}

	/**
	 * @return the customerSelectionMemberId
	 */
	public BCcDataId getCustomerSelectionMemberId() {
		return customerSelectionMemberId;
	}

	/**
	 * @return the customerSelectionId
	 */
	public BCcDataId getCustomerSelectionId() {
		return customerSelectionId;
	}

	/**
	 * @return the customerSelection
	 */
	public BCcCustomerSelectionEO getCustomerSelection() {
		return customerSelection;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the customerPersonId
	 */
	public BCcDataId getCustomerPersonId() {
		return customerPersonId;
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
	 * @return the customerPersonName
	 */
	public String getCustomerPersonName() {
		return customerPersonName;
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
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the customerBranchName
	 */
	public String getCustomerBranchName() {
		return customerBranchName;
	}

	/**
	 * @return the customerInterests
	 */
	public String getCustomerInterests() {
		return customerInterests;
	}


}
