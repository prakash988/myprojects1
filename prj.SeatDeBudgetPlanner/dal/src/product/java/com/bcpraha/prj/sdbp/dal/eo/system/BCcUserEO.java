package com.bcpraha.prj.sdbp.dal.eo.system;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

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
 * @version $Rev: 705 $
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

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.PORTAL_USER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.PORTAL_USER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.PORTAL_USER_IDENT_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.PORTAL_USER_IDENT_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.PORTAL_USER_IDENT_LENGTH)
	private String portalUserIdent;

	@Nullable(BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_NULLABLE, length = BCcgMetadata.DSY_USER_ENTITY.LOGIN_NAME_LENGTH)
	private String loginName;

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
	 * @return the portalUserIdent
	 */
	public String getPortalUserIdent() {
		return portalUserIdent;
	}

	/**
	 * @param aPortalUserIdent the portalUserIdent
	 */
	public void setPortalUserIdent(String aPortalUserIdent) {
		portalUserIdent = aPortalUserIdent;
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
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the userRoleCollection
	 */
	public Collection<BCcUserRoleEO> getUserRoleCollection() {
		return userRoleCollection;
	}

}
