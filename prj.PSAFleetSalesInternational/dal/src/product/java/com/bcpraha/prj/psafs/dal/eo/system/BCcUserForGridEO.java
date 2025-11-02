package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcUserForGridEO}</p>
 * <p>Description: The user for grid EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 658 $
 * @date 3.2.2013 20:08:58
 */

@Entity
@Table(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcUserForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.USER_ID_FIELD_NAME, unique = true)
	private BCcDataId userId;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String userIdent;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.USERNAME_FIELD_NAME, insertable = false, updatable = false)
	private String username;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.EXTERNAL_USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String externalUserIdent;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String phone;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.VISIBLE_FIELD_NAME, insertable = false, updatable = false)
	private boolean visible;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.IS_CONFIDENTIAL_DATA_ACCESSIBLE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isConfidentialDataAccessible;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.USER_ROLES_FIELD_NAME, insertable = false, updatable = false)
	private String userRoles;

	/**
	 * Constructs {@link BCcUserForGridEO}
	 */
	public BCcUserForGridEO() {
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
	 * @return the userIdent
	 */
	public String getUserIdent() {
		return userIdent;
	}

	/**
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @return the externalUserIdent
	 */
	public String getExternalUserIdent() {
		return externalUserIdent;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the confidentialDataAccessible
	 */
	public boolean isConfidentialDataAccessible() {
		return isConfidentialDataAccessible;
	}

	/**
	 * @return the userRoles
	 */
	public String getUserRoles() {
		return userRoles;
	}
}
