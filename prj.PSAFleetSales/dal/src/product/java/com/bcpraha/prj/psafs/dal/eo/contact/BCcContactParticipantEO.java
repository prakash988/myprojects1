package com.bcpraha.prj.psafs.dal.eo.contact;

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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcContactParticipantEO}</p>
 * <p>Description: Contact participant EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:56:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.SEQUENCE_NAME)
})
public class BCcContactParticipantEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_PARTICIPANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_PARTICIPANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_PARTICIPANT_ID_NULLABLE, unique = true)
	private BCcDataId contactParticipantId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_ID_NULLABLE)
	private BCcContactEO contact;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.DEALER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.DEALER_PERSON_ID_NULLABLE)
	private BCcDealerPersonEO dealerPerson;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PARTICIPANT_ENTITY.CONTACT_PERSON_ID_NULLABLE)
	private BCcContactPersonEO contactPerson;
	
	/**
	 * Constructs {@link BCcContactParticipantEO}
	 */
	public BCcContactParticipantEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getContactParticipantId();
	}

	
	/**
	 * @return the contactParticipantId
	 */
	public BCcDataId getContactParticipantId() {
		return contactParticipantId;
	}
	
	
	/**
	 * @return the contact
	 */
	public BCcContactEO getContact() {
		return contact;
	}
	
	/**
	 * @param aContact the contact to set
	 */
	public void setContact(BCcContactEO aContact) {
		contact = aContact;
	}

	
	/**
	 * @return the dealerPerson
	 */
	public BCcDealerPersonEO getDealerPerson() {
		return dealerPerson;
	}

	/**
	 * @return the identifier of the dealer person
	 */
	public BCcDataId getDealerPersonId() {
		if (dealerPerson == null) {
			return null;
		}
		else {
			return dealerPerson.getDealerPersonId();
		}
	}
	
	/**
	 * @param aDealerPerson the dealerPerson to set
	 */
	public void setDealerPerson(BCcDealerPersonEO aDealerPerson) {
		dealerPerson = aDealerPerson;
	}

	
	/**
	 * @return the customerPerson
	 */
	public BCcCustomerPersonEO getCustomerPerson() {
		return customerPerson;
	}

	/**
	 * @return the identifier of the customer person
	 */
	public BCcDataId getCustomerPersonId() {
		if (customerPerson == null) {
			return null;
		}
		else {
			return customerPerson.getCustomerPersonId();
		}
	}
	
	/**
	 * @param aCustomerPerson the customerPerson to set
	 */
	public void setCustomerPerson(BCcCustomerPersonEO aCustomerPerson) {
		customerPerson = aCustomerPerson;
	}

	
	/**
	 * @return the contactPerson
	 */
	public BCcContactPersonEO getContactPerson() {
		return contactPerson;
	}

	/**
	 * @return the identifier of the contact person
	 */
	public BCcDataId getContactPersonId() {
		if (contactPerson == null) {
			return null;
		}
		else {
			return contactPerson.getContactPersonId();
		}
	}
	
	/**
	 * @param aContactPerson the contactPerson to set
	 */
	public void setContactPerson(BCcContactPersonEO aContactPerson) {
		contactPerson = aContactPerson;
	}
	
	
}
