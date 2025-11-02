package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionParameterEO}
 * </p>
 * <p>
 * Description: Promote action parameter EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.03.2020 21:05
 */
@Entity
@Table(name = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionParameterEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_PARAMETER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_PARAMETER_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_PARAMETER_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionParameterId;

	@Nullable(BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE)
	private BCcPromoteActionTypeGroupEO promoteActionTypeGroup;

	@Nullable(BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	private BCcPromoteActionTypeEO promoteActionType;

	@Nullable(BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_SECTION_TYPE_NULLABLE)
	@Type(type = BCcPromoteActionSectionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_SECTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_SECTION_TYPE_NULLABLE, length = BCcgMetadata.LPA_PA_PARAMETER_ENTITY.PROMOTE_ACTION_SECTION_TYPE_LENGTH)
	private BCnPromoteActionSectionType promoteActionSectionType;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_PARAMETER_APPROVAL_USER_ROLE_EO.PROMOTE_ACTION_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionParameterApprovalUserRoleEO> promoteActionParameterApprovalUserRoleCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPromoteActionParameterEO}
	 */
	public BCcPromoteActionParameterEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionParameterId();
	}

	/**
	 * Gets promoteActionParameterId
	 *
	 * @return promoteActionParameterId
	 */
	public BCcDataId getPromoteActionParameterId() {
		return promoteActionParameterId;
	}

	/**
	 * @return the promoteActionTypeGroup
	 */
	public BCcPromoteActionTypeGroupEO getPromoteActionTypeGroup() {
		return promoteActionTypeGroup;
	}

	/**
	 * @param aPromoteActionTypeGroup the promoteActionTypeGroup
	 */
	public void setPromoteActionTypeGroup(BCcPromoteActionTypeGroupEO aPromoteActionTypeGroup) {
		promoteActionTypeGroup = aPromoteActionTypeGroup;
	}

	/**
	 * @return the promoteActionType
	 */
	public BCcPromoteActionTypeEO getPromoteActionType() {
		return promoteActionType;
	}

	/**
	 * @param aPromoteActionType the promoteActionType
	 */
	public void setPromoteActionType(BCcPromoteActionTypeEO aPromoteActionType) {
		promoteActionType = aPromoteActionType;
	}

	/**
	 * @return the promoteActionSectionType
	 */
	public BCnPromoteActionSectionType getPromoteActionSectionType() {
		return promoteActionSectionType;
	}

	/**
	 * @param aPromoteActionSectionType the promoteActionSectionType
	 */
	public void setPromoteActionSectionType(BCnPromoteActionSectionType aPromoteActionSectionType) {
		promoteActionSectionType = aPromoteActionSectionType;
	}

	/**
	 * @return the promoteActionParameterApprovalUserRoleCollection
	 */
	public Collection<BCcPromoteActionParameterApprovalUserRoleEO> getPromoteActionParameterApprovalUserRoleCollection() {
		return promoteActionParameterApprovalUserRoleCollection;
	}
}
