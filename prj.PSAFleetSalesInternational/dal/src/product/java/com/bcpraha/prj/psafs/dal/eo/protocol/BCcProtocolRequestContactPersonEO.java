package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestContactPersonEO}
 * </p>
 * <p>
 * Description: Protocol request contact person EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.12.2020 21:46:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestContactPersonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PROTOCOL_REQUEST_CONTACT_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PROTOCOL_REQUEST_CONTACT_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PROTOCOL_REQUEST_CONTACT_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestDealerPersonId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SALUTATION_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SALUTATION_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SALUTATION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SALUTATION_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SALUTATION_LENGTH)
	private String salutation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.JOB_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.JOB_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.JOB_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.JOB_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.JOB_NAME_LENGTH)
	private String jobName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.PHONE_LENGTH)
	private String phone;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.MOBILE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.MOBILE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.MOBILE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.MOBILE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.MOBILE_LENGTH)
	private String mobile;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcProtocolRequestContactPersonEO}
	 */
	public BCcProtocolRequestContactPersonEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestDealerPersonId();
	}

	/**
	 * @return protocol request dealer person ID
	 */
	public BCcDataId getProtocolRequestDealerPersonId() {
		return protocolRequestDealerPersonId;
	}

	/**
	 * @return protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * @param aProtocolRequest protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * @return the salutation
	 */
	public String getSalutation() {
		return salutation;
	}

	/**
	 * @param aSalutation the salutation
	 */
	public void setSalutation(String aSalutation) {
		salutation = aSalutation;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the firstName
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
	 * @param aLastName the lastName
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
	 * @param aJobName the jobName
	 */
	public void setJobName(String aJobName) {
		jobName = aJobName;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @param aPhone the phone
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
	 * @param aMobile the mobile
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
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
