package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemContactPersonEO}
 * </p>
 * <p>
 * Description: System contact person EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.12.2015 12:45:58
 * @version $Rev: 1978 $
 */

@Entity
@Table(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemContactPersonEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.SYSTEM_CONTACT_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.SYSTEM_CONTACT_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.SYSTEM_CONTACT_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId systemContactPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.JOB_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.JOB_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.JOB_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.JOB_NAME_NULLABLE, length = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.JOB_NAME_LENGTH)
	private String jobName;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHONE_LENGTH)
	private String businessPhone;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FAX_LENGTH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FAX_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FAX_NULLABLE, length = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.FAX_LENGTH)
	private String fax;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHOTO_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHOTO_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHOTO_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONTACT_PERSON_ENTITY.PHOTO_ID_NULLABLE)
	private BCcDocumentEO photo;

	/**
	 * Constructs {@link BCcSystemContactPersonEO}
	 */
	public BCcSystemContactPersonEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSystemContactPersonId();
	}

	/**
	 * @return the systemContactPersonId
	 */
	public BCcDataId getSystemContactPersonId() {
		return systemContactPersonId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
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
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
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
	 * @return the jobName
	 */
	public String getJobName() {
		return jobName;
	}

	/**
	 * @param aJobName the jobName to set
	 */
	public void setJobName(String aJobName) {
		jobName = aJobName;
	}

	/**
	 * @return the businessPhone
	 */
	public String getBusinessPhone() {
		return businessPhone;
	}

	/**
	 * @param aBusinessPhone the businessPhone to set
	 */
	public void setBusinessPhone(String aBusinessPhone) {
		businessPhone = aBusinessPhone;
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
	 * @return the photo
	 */
	public BCcDocumentEO getPhoto() {
		return photo;
	}

	/**
	 * @param aPhoto the photo to set
	 */
	public void setPhoto(BCcDocumentEO aPhoto) {
		photo = aPhoto;
	}

}
