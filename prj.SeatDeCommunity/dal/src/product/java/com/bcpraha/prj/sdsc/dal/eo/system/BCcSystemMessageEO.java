package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcCompetitionGroupTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemMessageEO}
 * </p>
 * <p>
 * Description: System message EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1106 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemMessageEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_NULLABLE, unique = true)
	private BCcDataId systemMessageId;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_NULLABLE, length = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_LENGTH)
	private String systemMessageCode;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_CODE_NULLABLE)
	@Type(type = BCcCompetitionGroupTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.COMPETITION_GROUP_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.COMPETITION_GROUP_TYPE_NULLABLE, length = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.COMPETITION_GROUP_TYPE_LENGTH)
	private BCnCompetitionGroupType competitionGroupType;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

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

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @return the systemMessageCode
	 */
	public String getSystemMessageCode() {
		return systemMessageCode;
	}

	/**
	 * @return the competitionGroupType
	 */
	public BCnCompetitionGroupType getCompetitionGroupType() {
		return competitionGroupType;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}
}
