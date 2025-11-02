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
import com.bcpraha.prj.psafs.bl.common.system.BCnSystemMessageType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcSystemMessageTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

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

@Entity
@Table(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemMessageEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE, unique = true)
	private BCcDataId systemMessageId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_NULLABLE, length = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_LENGTH)
	private String systemMessageCode;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_TYPE_NULLABLE)
	@Type(type = BCcSystemMessageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_TYPE_NULLABLE)
	private BCnSystemMessageType systemMessageType;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@OneToMany(mappedBy = BCcgEntityMetadata.SYSTEM_MESSAGE_USER_ROLE_EO.SYSTEN_MESSAGE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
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
	public BCcDataId getSystemMessageId() {
		return systemMessageId;
	}

	@Override
	public BCcDataId getItemId() {
		return getSystemMessageId();
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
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

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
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
