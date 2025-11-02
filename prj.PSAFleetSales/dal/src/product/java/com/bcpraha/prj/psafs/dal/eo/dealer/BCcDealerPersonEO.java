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
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerPersonEO}
 * </p>
 * <p>
 * Description: User role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerPersonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId dealerPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SSO_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SSO_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SSO_USER_ID_NULLABLE)
	private BCcExternalSsoUserEO externalSsoUser;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SALUTATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	private BCcSalutationEO salutation;

	@Nullable(BCcgMetadata.DSY_DEALER_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DSY_DEALER_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DSY_DEALER_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DSY_DEALER_PERSON_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.PHONE_LENGTH)
	private String phone;
	
	@Nullable(BCcgMetadata.DSY_DEALER_PERSON_ENTITY.MOBILE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.MOBILE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.MOBILE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.MOBILE_NULLABLE, length = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.MOBILE_LENGTH)
	private String mobile;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.JOB_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.JOB_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.JOB_ID_NULLABLE)
	private BCcJobEO job;
	
	@Nullable(BCcgMetadata.DSY_DEALER_PERSON_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PERSON_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_DEALER_PERSON_EO.DEALER_PERSON, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalDealerPersonEO> externalDealerPersonCollection = new ArrayList<>();
	
	/**
	 * Constructs {@link BCcDealerPersonEO}
	 */
	public BCcDealerPersonEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getDealerPersonId();
	}

	/**
	 * @return the dealerPersonId
	 */
	public BCcDataId getDealerPersonId() {
		return dealerPersonId;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	
	/**
	 * @return the externalSsoUser
	 */
	public BCcExternalSsoUserEO getExternalSsoUser() {
		return externalSsoUser;
	}

	/**
	 * @param aExternalSsoUser the externalSsoUser to set
	 */
	public void setExternalSsoUser(BCcExternalSsoUserEO aExternalSsoUser) {
		externalSsoUser = aExternalSsoUser;
	}

	
	/**
	 * @return the salutation
	 */
	public BCcSalutationEO getSalutation() {
		return salutation;
	}
	
	/**
	 * @param aSalutation the salutation to set
	 */
	public void setSalutation(BCcSalutationEO aSalutation) {
		salutation = aSalutation;
	}

	
	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}
	
	/**
	 * @param aFirstName the firstName to set
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	
	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}
	
	/**
	 * @param aLastName the lastName to set
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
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
	 * @return the job
	 */
	public BCcJobEO getJob() {
		return job;
	}
	
	/**
	 * @param aJob the job to set
	 */
	public void setJob(BCcJobEO aJob) {
		job = aJob;
	}

	
	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}
	
	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the externalDealerPersonCollection
	 */
	public Collection<BCcExternalDealerPersonEO> getExternalDealerPersonCollection() {
		return externalDealerPersonCollection;
	}

}
