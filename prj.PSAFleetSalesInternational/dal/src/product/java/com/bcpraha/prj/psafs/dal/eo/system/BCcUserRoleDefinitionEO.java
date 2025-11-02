package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcUserRoleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcUserRoleDefinitionEO}</p>
 * <p>Description: User role definition EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 15:58:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.ENTITY_NAME)
public class BCcUserRoleDefinitionEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiPsaSsoUserRole {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_DEF_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId userRoleDefinitionId;

	@Column(name = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_CODE_NULLABLE, length = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_CODE_LENGTH, insertable = false, updatable = false)
	private String userRoleCode;

	@Column(name = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_NAME_NULLABLE, length = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_NAME_LENGTH, insertable = false, updatable = false)
	private String userRoleName;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_CODE_NULLABLE, length = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.USER_ROLE_CODE_LENGTH, insertable = false, updatable = false)
	private BCnUserRole userRole;

	@Column(name = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.EXTERNAL_USER_ROLE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.EXTERNAL_USER_ROLE_CODE_NULLABLE, length = BCcgMetadata.LSY_USER_ROLE_DEF_ENTITY.EXTERNAL_USER_ROLE_CODE_LENGTH, insertable = false, updatable = false)
	private String externalUserRoleCode;

	/**
	 * Constructs {@link BCcUserRoleDefinitionEO}
	 */
	public BCcUserRoleDefinitionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserRoleDefinitionId();
	}

	/**
	 * @return the userRoleDefinitionId
	 */
	public BCcDataId getUserRoleDefinitionId() {
		return userRoleDefinitionId;
	}

	@Override
	public BCcDataId getItemId() {
		return getUserRoleDefinitionId();
	}

	/**
	 * @return the userRoleCode
	 */
	public String getUserRoleCode() {
		return userRoleCode;
	}

	@Override
	public String getItemCode() {
		return getUserRoleCode();
	}

	/**
	 * @return the userRoleName
	 */
	public String getUserRoleName() {
		return userRoleName;
	}

	@Override
	public String getItemName() {
		return getUserRoleName();
	}

	/**
	 * @return the userRole
	 */
	public BCnUserRole getUserRole() {
		return userRole;
	}

	/**
	 * @return the externalUserRoleCode
	 */
	public String getExternalUserRoleCode() {
		return externalUserRoleCode;
	}

	@Override
	public String getSsoUserRoleCode() {
		return getExternalUserRoleCode();
	}
}
