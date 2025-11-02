package com.bcpraha.prj.hdsm.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;

import com.bcpraha.prj.hdsm.bl.common.system.BCnSystemMessageType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiLibraryItemEO;

/**
 * <p>
 * Title: {@link BCcSystemMessageEO}
 * </p>
 * <p>
 * Description: System message EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 100 $
 * @date 27.2.2013 19:29:58
 */

// TODO REMOVE

//@Entity
//@Table(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ENTITY_NAME)
public class BCcSystemMessageEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	//	@Id
//	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
//	@Type(type = BCcCommonDataIdBenutzerType.PATH, parameters = @Parameter(name = BCcCommonDataIdBenutzerType.ROOT_FIELD, value = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY))
//	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE, unique = true)
	private Long systemMessageId;

	//	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_NULLABLE)
//	@Size(max = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_LENGTH)
//	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_NULLABLE, length = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_LENGTH)
	private String systemMessageCode;

	//	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_TYPE_NULLABLE)
//	@Type(type = BCcSystemMessageTypeEnumUserType.PATH)
//	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_TYPE_NULLABLE)
	private BCnSystemMessageType systemMessageType;

	//	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_NULLABLE)
//	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	//	@OneToMany(mappedBy = BCcgMetadata.LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSystemMessageUserRoleEO> systemMessageUserRoleCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcSystemMessageEO}
	 */
	public BCcSystemMessageEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSystemMessageId();
	}

	/**
	 * @return the systemMessageId
	 */
	public Long getSystemMessageId() {
		return systemMessageId;
	}

	@Override
	public Long getItemId() {
		return getSystemMessageId();
	}

	/**
	 * @return the systemMessageCode
	 */
	public String getSystemMessageCode() {
		return systemMessageCode;
	}

	@Override
	public String getItemCode() {
		return getSystemMessageCode();
	}

	/**
	 * @param aSystemMessageCode the systemMessageCode to set
	 */
	public void setSystemMessageCode(String aSystemMessageCode) {
		systemMessageCode = aSystemMessageCode;
	}

	@Override
	public String getItemName() {
		return systemMessageCode;
	}

	/**
	 * @return the system message type
	 */
	public BCnSystemMessageType getSystemMessageType() {
		return systemMessageType;
	}

	/**
	 * @param aSystemMessageType the system message type
	 */
	public void setSystemMessageType(BCnSystemMessageType aSystemMessageType) {
		systemMessageType = aSystemMessageType;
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
	 * @return the systemMessageUserRoleCollection
	 */
	public Collection<BCcSystemMessageUserRoleEO> getSystemMessageUserRoleCollection() {
		return systemMessageUserRoleCollection;
	}
}
