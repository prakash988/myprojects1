package com.bcpraha.prj.psafs.dal.eo.contact;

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

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.contact.BCcContactStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.contact.BCcContactTrafficLightEnumUserType;
import com.bcpraha.prj.psafs.dal.common.contact.BCcContactTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcContactEO}</p>
 * <p>Description: User EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DCO_CONTACT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCO_CONTACT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCO_CONTACT_ENTITY.SEQUENCE_NAME)
})
public class BCcContactEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCO_CONTACT_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_NULLABLE, unique = true)
	private BCcDataId contactId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;
	
	@Type(type=BCcContactStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_STATE_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_STATE_NULLABLE, length = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_STATE_LENGTH)
	private BCnContactState contactState;

	@Type(type=BCcContactTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_TYPE_NULLABLE, length = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_TYPE_LENGTH)
	private BCnContactType contactType;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_START_DATE_NULLABLE)
	private Date contactStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_END_DATE_NULLABLE)
	private Date contactEndDate;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	private BCcUserEO responsibleUser;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CREATED_BY_NULLABLE)
	private BCcUserEO contactCreatedBy;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CREATED_AT_NULLABLE)
	private Date contactCreatedAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_CATEGORY_ID_NULLABLE)
	private BCcContactCategoryEO contactCategory;

	@Column(name = BCcgMetadata.DCO_CONTACT_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	private boolean confidential;
	
	/*
	 * There is the type Object because of error in the
	 * org.hibernate.cfg.annotations.SimpleValueBinder.setType(XProperty, XClass).
	 * 
	 * https://hibernate.onjira.com/browse/HHH-6347
	 */
	@Type(type = BCcContactTrafficLightEnumUserType.PATH)
	@Formula("(select dbo.resolveContactTrafficLight(" + BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_STATE_FIELD_NAME + ", "
			+ BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_START_DATE_FIELD_NAME + "))")
	private Object contactTrafficLight; 
	
	@OneToMany(mappedBy = BCcgEntityMetadata.CONTACT_PARTICIPANT_EO.CONTACT, fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	private final Collection<BCcContactParticipantEO> contactParticipantCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CONTACT_PROTOCOL_EO.CONTACT, fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.CONTACT_PROTOCOL_EO.SORT_ORDER)
	private final Collection<BCcContactProtocolEO> contactProtocolCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CONTACT_DOCUMENT_EO.CONTACT, fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.CONTACT_DOCUMENT_EO.SORT_ORDER)
	private final Collection<BCcContactDocumentEO> contactDocumentCollection = new ArrayList<>();

	
	/**
	 * Constructs {@link BCcContactEO}
	 */
	public BCcContactEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getContactId();
	}


	/**
	 * @return the contactId
	 */
	public BCcDataId getContactId() {
		return contactId;
	}

	/**
	 * @return contact target type
	 */
	public BCnContactTargetType getContactTargetType() {
		if (dealer != null) {
			return BCnContactTargetType.DEALER;
		}
		else if (customer != null) {
			return BCnContactTargetType.CUSTOMER;
		}
		else {
			return null;
		}
	}
	
	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the identifier of the dealer
	 */
	public BCcDataId getDealerId() {
		if (dealer == null) {
			return null;
		}
		else {
			return dealer.getDealerId();
		}
	}
	
	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}
	
	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return the identifier of the customer
	 */
	public BCcDataId getCustomerId() {
		if (customer == null) {
			return null;
		}
		else {
			return customer.getCustomerId();
		}
	}
	
	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	
	@Override
	public BCcMandantEO getMandant() {
		if (dealer != null) {
			return dealer.getMandant();
		}
		else if (customer != null) {
			return customer.getMandant();
		}
		else  {
			return null;
		}
	}

	@Override
	public BCcDataId getMandantId() {
		BCcMandantEO mandantEO = getMandant();
		if (mandantEO == null) {
			return null;
		}
		else {
			return mandantEO.getMandantId();
		}
	}

	/**
	 * @return the contactState
	 */
	public BCnContactState getContactState() {
		return contactState;
	}
	
	/**
	 * @param aContactState the contactState to set
	 */
	public void setContactState(BCnContactState aContactState) {
		contactState = aContactState;
	}

	
	/**
	 * @return the contactType
	 */
	public BCnContactType getContactType() {
		return contactType;
	}
	
	/**
	 * @param aContactType the contactType to set
	 */
	public void setContactType(BCnContactType aContactType) {
		contactType = aContactType;
	}
	
	
	/**
	 * @return the contactStartDate
	 */
	public Date getContactStartDate() {
		return contactStartDate;
	}
	
	/**
	 * @param aContactStartDate the contactStartDate to set
	 */
	public void setContactStartDate(Date aContactStartDate) {
		contactStartDate = aContactStartDate;
	}

	
	/**
	 * @return the contactEndDate
	 */
	public Date getContactEndDate() {
		return contactEndDate;
	}
	
	/**
	 * @param aContactEndDate the contactEndDate to set
	 */
	public void setContactEndDate(Date aContactEndDate) {
		contactEndDate = aContactEndDate;
	}
	
	/**
	 * @return the responsibleUser
	 */
	public BCcUserEO getResponsibleUser() {
		return responsibleUser;
	}
	
	/**
	 * @param aResponsibleUser the responsibleUser to set
	 */
	public void setResponsibleUser(BCcUserEO aResponsibleUser) {
		responsibleUser = aResponsibleUser;
	}

	/**
	 * @return the contactCreatedBy
	 */
	public BCcUserEO getContactCreatedBy() {
		return contactCreatedBy;
	}
	
	/**
	 * @param aContactCreatedBy the contactCreatedBy to set
	 */
	public void setContactCreatedBy(BCcUserEO aContactCreatedBy) {
		contactCreatedBy = aContactCreatedBy;
	}

	
	/**
	 * @return the contactCreatedAt
	 */
	public Date getContactCreatedAt() {
		return contactCreatedAt;
	}
	
	/**
	 * @param aContactCreatedAt the contactCreatedAt to set
	 */
	public void setContactCreatedAt(Date aContactCreatedAt) {
		contactCreatedAt = aContactCreatedAt;
	}

	
	/**
	 * @return the contactCategory
	 */
	public BCcContactCategoryEO getContactCategory() {
		return contactCategory;
	}

	
	/**
	 * @param aContactCategory the contactCategory to set
	 */
	public void setContactCategory(BCcContactCategoryEO aContactCategory) {
		contactCategory = aContactCategory;
	}
	
	/**
	 * @return the confidential
	 */
	public boolean isConfidential() {
		return confidential;
	}
	
	/**
	 * @param aConfidential the confidential to set
	 */
	public void setConfidential(boolean aConfidential) {
		confidential = aConfidential;
	}
	
	/**
	 * @return the contactTrafficLight
	 */
	public BCnContactTrafficLight getContactTrafficLight() {
		return (BCnContactTrafficLight) contactTrafficLight;
	}

	/**
	 * @return the contactParticipantCollection
	 */
	public Collection<BCcContactParticipantEO> getContactParticipantCollection() {
		return contactParticipantCollection;
	}
	
	/**
	 * @return the contactProtocolCollection
	 */
	public Collection<BCcContactProtocolEO> getContactProtocolCollection() {
		return contactProtocolCollection;
	}
	
	/**
	 * @return the contactDocumentCollection
	 */
	public Collection<BCcContactDocumentEO> getContactDocumentCollection() {
		return contactDocumentCollection;
	}
	
}
