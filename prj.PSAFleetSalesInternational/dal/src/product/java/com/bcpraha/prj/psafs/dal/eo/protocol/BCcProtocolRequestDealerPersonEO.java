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
 * Title: {@link BCcProtocolRequestDealerPersonEO}
 * </p>
 * <p>
 * Description: Protocol request dealer person EO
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestDealerPersonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PROTOCOL_REQUEST_DEALER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PROTOCOL_REQUEST_DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PROTOCOL_REQUEST_DEALER_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestDealerPersonId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.DEALER_PERSON_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.DEALER_PERSON_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.DEALER_PERSON_IDENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.DEALER_PERSON_IDENT_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.DEALER_PERSON_IDENT_LENGTH)
	private String dealerPersonIdent;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.PHONE_LENGTH)
	private String phone;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY.EMAIL_LENGTH)
	private String email;

	/**
	 * Constructs {@link BCcProtocolRequestDealerPersonEO}
	 */
	public BCcProtocolRequestDealerPersonEO() {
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
	 * @return the dealerPersonIdent
	 */
	public String getDealerPersonIdent() {
		return dealerPersonIdent;
	}

	/**
	 * @param aDealerPersonIdent the dealerPersonIdent
	 */
	public void setDealerPersonIdent(String aDealerPersonIdent) {
		dealerPersonIdent = aDealerPersonIdent;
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
}
