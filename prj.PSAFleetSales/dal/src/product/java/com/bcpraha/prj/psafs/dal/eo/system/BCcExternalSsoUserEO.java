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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalSsoUserEO}
 * </p>
 * <p>
 * Description: User EO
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
 * @version $Rev: 22 $
 */

@Entity
@Table(name = BCcgMetadata.ESY_SSO_USER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_SSO_USER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ESY_SSO_USER_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSsoUserEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ESY_SSO_USER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_SSO_USER_ENTITY.SSO_USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_SSO_USER_ENTITY.SSO_USER_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.SSO_USER_ID_NULLABLE, unique = true)
	private BCcDataId externalSsoUserId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_SSO_USER_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_SSO_USER_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.ESY_SSO_USER_ENTITY.USER_IDENT_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.USER_IDENT_NULLABLE, length = BCcgMetadata.ESY_SSO_USER_ENTITY.USER_IDENT_LENGTH)
	private String userIdent;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_SSO_USER_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_SSO_USER_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Column(name = BCcgMetadata.ESY_SSO_USER_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.ESY_SSO_USER_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Column(name = BCcgMetadata.ESY_SSO_USER_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.ESY_SSO_USER_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Column(name = BCcgMetadata.ESY_SSO_USER_ENTITY.RRDI_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.RRDI_NUMBER_NULLABLE, length = BCcgMetadata.ESY_SSO_USER_ENTITY.RRDI_NUMBER_LENGTH)
	private String rrdiNumber;

	@Column(name = BCcgMetadata.ESY_SSO_USER_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.ESY_SSO_USER_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	/**
	 * Constructs {@link BCcExternalSsoUserEO}
	 */
	public BCcExternalSsoUserEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getExternalSsoUserId();
	}

	/**
	 * @return the externalSssoUserId
	 */
	public BCcDataId getExternalSsoUserId() {
		return externalSsoUserId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandant.getMandantId();
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the userIdent
	 */
	public String getUserIdent() {
		return userIdent;
	}

	/**
	 * @param aUserIdent the userIdent to set
	 */
	public void setUserIdent(String aUserIdent) {
		userIdent = aUserIdent;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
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
	 * @return the rrdiNumber
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * @param aRrdiNumber the rrdiNumber to set
	 */
	public void setRrdiNumber(String aRrdiNumber) {
		rrdiNumber = aRrdiNumber;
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

}
