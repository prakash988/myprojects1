package com.bcpraha.prj.sdbp.dal.eo.planning;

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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcValueContextTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcValueContextEO}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2009 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.0$
 */

@Entity
@Table(name = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcValueContextEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_CONTEXT_ID_NULLABLE, unique = true)
	private BCcDataId valueContextId;

	@Nullable(BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_LEVEL_ID_NULLABLE)
	private BCcValueLevelEO valueLevel;

	@Nullable(BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_CONTEXT_TYPE_NULLABLE)
	@Type(type = BCcValueContextTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_CONTEXT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_CONTEXT_TYPE_NULLABLE, length = BCcgMetadata.LPL_VALUE_CONTEXT_ENTITY.VALUE_CONTEXT_TYPE_LENGTH)
	private BCnValueContextType valueContextType;

	/**
	 * Constructs {@link BCcValueContextEO}
	 */
	public BCcValueContextEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getValueContextId();
	}

	/**
	 * @return the valueContextId
	 */
	public BCcDataId getValueContextId() {
		return valueContextId;
	}

	/**
	 * @return the valueLevel
	 */
	public BCcValueLevelEO getValueLevel() {
		return valueLevel;
	}

	/**
	 * @return the identifier of the value level
	 */
	public BCcDataId getValueLevelId() {
		return valueLevel == null ? null : valueLevel.getValueLevelId();
	}

	/**
	 * @param aValueLevel the valueLevel
	 */
	public void setValueLevel(BCcValueLevelEO aValueLevel) {
		valueLevel = aValueLevel;
	}

	/**
	 * @return the valueContextType
	 */
	public BCnValueContextType getValueContextType() {
		return valueContextType;
	}

	/**
	 * @param aValueContextType the valueContextType
	 */
	public void setValueContextType(BCnValueContextType aValueContextType) {
		valueContextType = aValueContextType;
	}
}
