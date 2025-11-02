package com.bcpraha.prj.psafs.dal.eo.customer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionMemberEO}
 * </p>
 * <p>
 * Description: Customer selection member EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 13.8.2014 23:08:58
 * @version $Rev: 1321 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerSelectionMemberEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_MEMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_MEMBER_ID_NULLABLE, unique = true)
	private BCcDataId customerSelectionMemberId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_SELECTION_ID_NULLABLE)
	private BCcCustomerSelectionEO customerSelection;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;
	
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.IS_PREFERRED_CUSTOMER_PERSON_ADDRESS_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.IS_PREFERRED_CUSTOMER_PERSON_ADDRESS_NULLABLE)
	private boolean isPreferredCustomerPersonAddress;

	@Column(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.IS_PREFERRED_CUSTOMER_PERSON_INTEREST_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_MEMBER_ENTITY.IS_PREFERRED_CUSTOMER_PERSON_INTEREST_NULLABLE)
	private boolean isPreferredCustomerPersonInterest;
	
	/**
	 * Constructs {@link BCcCustomerSelectionMemberEO}
	 */
	public BCcCustomerSelectionMemberEO() {
		super();
	}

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
	 * @return the customerSelection
	 */
	public BCcCustomerSelectionEO getCustomerSelection() {
		return customerSelection;
	}

	/**
	 * @param aCustomerSelection the customerSelection to set
	 */
	public void setCustomerSelection(BCcCustomerSelectionEO aCustomerSelection) {
		customerSelection = aCustomerSelection;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the customerPerson
	 */
	public BCcCustomerPersonEO getCustomerPerson() {
		return customerPerson;
	}

	/**
	 * @param aCustomerPerson the customerPerson to set
	 */
	public void setCustomerPerson(BCcCustomerPersonEO aCustomerPerson) {
		customerPerson = aCustomerPerson;
	}

	/**
	 * @return the isPreferredCustomerPersonAddress
	 */
	public boolean isPreferredCustomerPersonAddress() {
		return isPreferredCustomerPersonAddress;
	}

	/**
	 * @param aIsPreferredCustomerPersonAddress the isPreferredCustomerPersonAddress to set
	 */
	public void setPreferredCustomerPersonAddress(boolean aIsPreferredCustomerPersonAddress) {
		isPreferredCustomerPersonAddress = aIsPreferredCustomerPersonAddress;
	}

	/**
	 * @return the isPreferredCustomerPersonInterest
	 */
	public boolean isPreferredCustomerPersonInterest() {
		return isPreferredCustomerPersonInterest;
	}

	/**
	 * @param aIsPreferredCustomerPersonInterest the isPreferredCustomerPersonInterest to set
	 */
	public void setPreferredCustomerPersonInterest(boolean aIsPreferredCustomerPersonInterest) {
		isPreferredCustomerPersonInterest = aIsPreferredCustomerPersonInterest;
	}

}
