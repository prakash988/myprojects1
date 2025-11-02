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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcPasswordEncryptionTypeEnumUserType;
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
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME)
})
public class BCcUserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_USER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.USER_ID_NULLABLE, unique = true)
	private BCcDataId userId;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_LENGTH)
	private String loginName;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PASSWORD_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.PASSWORD_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PASSWORD_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PASSWORD_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.PASSWORD_LENGTH)
	private String password;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PASSWORD_ENCRYPTION_TYPE_NULLABLE)
	@Type(type = BCcPasswordEncryptionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PASSWORD_ENCRYPTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PASSWORD_ENCRYPTION_TYPE_NULLABLE)
	private BCnPasswordEncryptionType passwordEncryptionType;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.PHONE_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PHONE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PHONE_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.PHONE_LENGTH)
	private String phone;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.VISIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.CONTACT_DOCUMENTATION_MAX_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.CONTACT_DOCUMENTATION_MAX_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.CONTACT_DOCUMENTATION_MAX_DAYS_NULLABLE)
	private Integer contactDocumentationMaxDays;

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_ROLE_EO.USER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserRoleEO> userRoleCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_SALES_AREA_EO.USER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserSalesAreaEO> userSalesAreaCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcUserEO}
	 */
	public BCcUserEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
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
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @param aLoginName the loginName to set
	 */
	public void setLoginName(String aLoginName) {
		loginName = aLoginName;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param aPassword the password to set
	 */
	public void setPassword(String aPassword) {
		password = aPassword;
	}

	/**
	 * @return the passwordEncryptionType
	 */
	public BCnPasswordEncryptionType getPasswordEncryptionType() {
		return passwordEncryptionType;
	}

	/**
	 * @param aPasswordEncryptionType the passwordEncryptionType
	 */
	public void setPasswordEncryptionType(BCnPasswordEncryptionType aPasswordEncryptionType) {
		passwordEncryptionType = aPasswordEncryptionType;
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
	 * @return the contactDocumentationMaxDays
	 */
	public Integer getContactDocumentationMaxDays() {
		return contactDocumentationMaxDays;
	}

	/**
	 * @param aContactDocumentationMaxDays the contactDocumentationMaxDays to set
	 */
	public void setContactDocumentationMaxDays(Integer aContactDocumentationMaxDays) {
		contactDocumentationMaxDays = aContactDocumentationMaxDays;
	}

	/**
	 * @return the userRoleCollection
	 */
	public Collection<BCcUserRoleEO> getUserRoleCollection() {
		return userRoleCollection;
	}

	/**
	 * @return the userSalesAreaCollection
	 */
	public Collection<BCcUserSalesAreaEO> getUserSalesAreaCollection() {
		return userSalesAreaCollection;
	}

}
