package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcUserRoleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcUserRoleForGridEO}</p>
 * <p>Description: The user role  for grid EO</p>
 * <p>Copyright: Copyright (c) 2022 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev: 658 $
 * @date 23.08.2022 18:52:58
 */

@Entity
@Table(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcUserRoleForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.USER_ROLE_ID_FIELD_NAME, unique = true)
	private BCcDataId userRoleId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, unique = true)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId userId;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String userIdent;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.USERNAME_FIELD_NAME, insertable = false, updatable = false)
	private String username;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole userRole;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.MANDANT_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String mandantNames;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String phone;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.VISIBLE_FIELD_NAME, insertable = false, updatable = false)
	private boolean visible;

	@Column(name = BCcgMetadata.V_USER_ROLE_FOR_GRID_ENTITY.IS_CONFIDENTIAL_DATA_ACCESSIBLE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isConfidentialDataAccessible;

	/**
	 * Constructs {@link BCcUserRoleForGridEO}
	 */
	public BCcUserRoleForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserRoleId();
	}

	/**
	 * @return the userRoleId
	 */
	public BCcDataId getUserRoleId() {
		return userRoleId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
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
	 * @return the userRole
	 */
	public BCnUserRole getUserRole() {
		return userRole;
	}

	/**
	 * @return the mandantNames
	 */
	public String getMandantNames() {
		return mandantNames;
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
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @return the confidentialDataAccessible
	 */
	public boolean isConfidentialDataAccessible() {
		return isConfidentialDataAccessible;
	}
}
