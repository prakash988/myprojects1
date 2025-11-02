package com.bcpraha.prj.hdsm.dal.eo.system;

import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;

/**
 * <p>
 * Title: {@link BCcSystemMessageUserRoleEO}
 * </p>
 * <p>
 * Description: System message user role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 22 $
 * @date 21.12.2015 13:51:58
 */

//@Entity
//@Table(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.ENTITY_NAME)
//@GenericGenerator(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
//		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SEQUENCE_NAME)
//})
public class BCcSystemMessageUserRoleEO extends BCcCommonPersistentEO {

	//	@Id
//	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SEQUENCE_NAME)
//	@Type(type = BCcCommonDataIdBenutzerType.PATH, parameters = @Parameter(name = BCcCommonDataIdBenutzerType.ROOT_FIELD, value = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SYSTEM_MESSAGE_USER_ROLE_ID_ROOT_PRIMARY_KEY))
//	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SYSTEM_MESSAGE_USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SYSTEM_MESSAGE_USER_ROLE_ID_NULLABLE, unique = true)
	private Long systemMessageRoleId;

	//	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
//	@JoinColumn(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE)
	private BCcSystemMessageEO systenMessage;

	//	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
//	@JoinColumn(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcRolleEO userRoleDefinition;

	/**
	 * Constructs {@link BCcSystemMessageUserRoleEO}
	 */
	public BCcSystemMessageUserRoleEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSystemMessageUserRoleId();
	}

	/**
	 * @return the systemMessageUserRoleId
	 */
	public Long getSystemMessageUserRoleId() {
		return systemMessageRoleId;
	}

	/**
	 * @return the systenMessage
	 */
	public BCcSystemMessageEO getSystenMessage() {
		return systenMessage;
	}

	/**
	 * @param aSystenMessage the systenMessage to set
	 */
	public void setSystenMessage(BCcSystemMessageEO aSystenMessage) {
		systenMessage = aSystenMessage;
	}

	/**
	 * @return the userRoleDefinition
	 */
	public BCcRolleEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * @param aUserRoleDefinition the userRoleDefinition to set
	 */
	public void setUserRoleDefinition(BCcRolleEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}

}
