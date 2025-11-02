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
 * <p>Title: {@link BCcUserRoleEO}</p>
 * <p>Description: User role EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_USER_ROLE_ENTITY.SEQUENCE_NAME)
})
public class BCcUserRoleEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_USER_ROLE_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_NULLABLE, unique = true)
	private BCcDataId userRoleId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	
	/**
	 * Constructs {@link BCcUserRoleEO}
	 */
	public BCcUserRoleEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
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
	 * @return the userRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}
	
	/**
	 * @param aUserRoleDefinition the userRoleDefinition to set
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}
	
	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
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
	
	
}
