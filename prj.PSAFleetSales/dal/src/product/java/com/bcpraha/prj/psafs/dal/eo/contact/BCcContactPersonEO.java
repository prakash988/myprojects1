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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcContactPersonEO}
 * </p>
 * <p>
 * Description: Contact person EO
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
 * @version $Rev: 125 $
 */

@Entity
@Table(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcContactPersonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.CONTACT_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.CONTACT_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.CONTACT_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId contactPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.SALUTATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	private BCcSalutationEO salutation;

	@Nullable(BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PERSON_ENTITY.PHONE_LENGTH)
	private String phone;

	/**
	 * Constructs {@link BCcContactPersonEO}
	 */
	public BCcContactPersonEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getContactPersonId();
	}

	/**
	 * @return the contactPersonId
	 */
	public BCcDataId getContactPersonId() {
		return contactPersonId;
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


}
