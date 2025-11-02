package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.bl.common.system.BCnUserOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcUserOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserEO}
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
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME)
})
public class BCcUserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.USER_ID_NULLABLE, unique = true)
	private BCcDataId userId;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.USER_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.USER_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.USER_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.USER_CODE_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.USER_CODE_LENGTH)
	private String userCode;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.USER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.USER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.USER_IDENT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.USER_IDENT_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.USER_IDENT_LENGTH)
	private String userIdent;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_USER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_USER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_USER_IDENT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_USER_IDENT_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_USER_IDENT_LENGTH)
	private String externalUserIdent;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.USERNAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.USERNAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.USERNAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.USERNAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.USERNAME_LENGTH)
	private String username;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.USER_ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcUserOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.USER_ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.USER_ORIGIN_TYPE_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.USER_ORIGIN_TYPE_LENGTH)
	private BCnUserOriginType userOriginType;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PREFERRED_EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_EMAIL_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_EMAIL_LENGTH)
	private String preferredEmail;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.PHONE_LENGTH)
	private String phone;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PREFERRED_PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_PHONE_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_PHONE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_PHONE_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_PHONE_LENGTH)
	private String preferredPhone;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.VISIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	private BCcLanguageEO preferredLanguage;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.LAST_USED_LANGUAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ENTITY.LAST_USED_LANGUAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ENTITY.LAST_USED_LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.LAST_USED_LANGUAGE_ID_NULLABLE)
	private BCcLanguageEO lastUsedLanguage;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.TIME_ZONE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.TIME_ZONE_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.TIME_ZONE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.TIME_ZONE_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.TIME_ZONE_LENGTH)
	private String timeZone;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_INVALID_USER_ROLES_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_INVALID_USER_ROLES_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_INVALID_USER_ROLES_NULLABLE)
	private String externalInvalidUserRoles;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_CORRUPTED_USER_ROLES_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_CORRUPTED_USER_ROLES_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.EXTERNAL_CORRUPTED_USER_ROLES_NULLABLE)
	private String externalCorruptedUserRoles;

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_ROLE_EO.USER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserRoleEO> userRoleCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcUserEO}
	 */
	public BCcUserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserId();
	}

	/**
	 * @return the userId
	 */
	public BCcDataId getUserId() {
		return userId;
	}

	/**
	 * @return the userCode
	 */
	public String getUserCode() {
		return userCode;
	}

	/**
	 * @param aUserCode the userCode
	 */
	public void setUserCode(String aUserCode) {
		userCode = aUserCode;
	}

	/**
	 * @return the userIdent
	 */
	public String getUserIdent() {
		return userIdent;
	}

	/**
	 * @param aUserIdent the userIdent
	 */
	public void setUserIdent(String aUserIdent) {
		userIdent = aUserIdent;
	}

	/**
	 * @return the externalUserIdent
	 */
	public String getExternalUserIdent() {
		return externalUserIdent;
	}

	/**
	 * @param aExternalUserIdent the externalUserIdent
	 */
	public void setExternalUserIdent(String aExternalUserIdent) {
		externalUserIdent = aExternalUserIdent;
	}

	/**
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @param aUsername the username to set
	 */
	public void setUsername(String aUsername) {
		username = aUsername;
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
	 * @return the userOriginType
	 */
	public BCnUserOriginType getUserOriginType() {
		return userOriginType;
	}

	/**
	 * @param aUserOriginType the userOriginType
	 */
	public void setUserOriginType(BCnUserOriginType aUserOriginType) {
		userOriginType = aUserOriginType;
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
	 * @return preferred email
	 */
	public String getPreferredEmail() {
		return preferredEmail;
	}

	/**
	 * @param aPreferredEmail preferred email
	 */
	public void setPreferredEmail(String aPreferredEmail) {
		preferredEmail = aPreferredEmail;
	}

	/**
	 * @return effective email
	 */
	public String getEffectiveEmail() {
		if (preferredEmail != null) {
			return preferredEmail;
		}
		else {
			return email;
		}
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
	 * @return preferred phone
	 */
	public String getPreferredPhone() {
		return preferredPhone;
	}

	/**
	 * @param aPreferredPhone preferred phone
	 */
	public void setPreferredPhone(String aPreferredPhone) {
		preferredPhone = aPreferredPhone;
	}

	/**
	 * @return effective email
	 */
	public String getEffectivePhone() {
		if (preferredPhone != null) {
			return preferredPhone;
		}
		else {
			return phone;
		}
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @param aVisible the visible to set
	 */
	public void setVisible(boolean aVisible) {
		visible = aVisible;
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
	 * @return the preferredLanguage
	 */
	public BCcLanguageEO getPreferredLanguage() {
		return preferredLanguage;
	}

	/**
	 * @param aPreferredLanguage the preferredLanguage
	 */
	public void setPreferredLanguage(BCcLanguageEO aPreferredLanguage) {
		preferredLanguage = aPreferredLanguage;
	}

	/**
	 * @return the lastUsedLanguage
	 */
	public BCcLanguageEO getLastUsedLanguage() {
		return lastUsedLanguage;
	}

	/**
	 * @param aLastUsedLanguage the lastUsedLanguage
	 */
	public void setLastUsedLanguage(BCcLanguageEO aLastUsedLanguage) {
		lastUsedLanguage = aLastUsedLanguage;
	}

	/**
	 * @return the timeZone
	 */
	public String getTimeZone() {
		return timeZone;
	}

	/**
	 * @param aTimeZone the timeZone
	 */
	public void setTimeZone(String aTimeZone) {
		timeZone = aTimeZone;
	}

	/**
	 * @return the externalInvalidUserRoles
	 */
	public String getExternalInvalidUserRoles() {
		return externalInvalidUserRoles;
	}

	/**
	 * @param aExternalInvalidUserRoles the externalInvalidUserRoles
	 */
	public void setExternalInvalidUserRoles(String aExternalInvalidUserRoles) {
		externalInvalidUserRoles = aExternalInvalidUserRoles;
	}

	/**
	 * @return the externalCorruptedUserRoles
	 */
	public String getExternalCorruptedUserRoles() {
		return externalCorruptedUserRoles;
	}

	/**
	 * @param aExternalCorruptedUserRoles the externalCorruptedUserRoles
	 */
	public void setExternalCorruptedUserRoles(String aExternalCorruptedUserRoles) {
		externalCorruptedUserRoles = aExternalCorruptedUserRoles;
	}

	/**
	 * @return the userRoleCollection
	 */
	public Collection<BCcUserRoleEO> getUserRoleCollection() {
		return userRoleCollection;
	}
}
