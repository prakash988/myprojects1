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
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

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
 * Title: {@link BCcPromoteActionTypeGroupEO}
 * </p>
 * <p>
 * Description: Promote action - car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2019 2:03 PM
 */

@Entity
@Table(name = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionTypeGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionTypeGroupId;

	@Nullable(BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_CODE_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_CODE_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_CODE_NULLABLE, length = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_CODE_LENGTH)
	private String promoteActionTypeGroupCode;

	@Nullable(BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_NAME_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_NAME_NULLABLE, length = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.PA_TYPE_GROUP_NAME_LENGTH)
	private String promoteActionTypeGroupName;

	@Nullable(BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.IS_CAR_RELATED_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.IS_CAR_RELATED_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.IS_CAR_RELATED_NULLABLE)
	private boolean isCarRelated;

	@Nullable(BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LPA_PA_TYPE_GROUP_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_TYPE_EO.PROMOTE_ACTION_TYPE_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.PROMOTE_ACTION_TYPE_EO.SORT_ORDER)
	private final Collection<BCcPromoteActionTypeEO> promoteActionTypeCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPromoteActionTypeGroupEO}
	 */
	public BCcPromoteActionTypeGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionTypeGroupId();
	}

	/**
	 * @return promote action type group id
	 */
	public BCcDataId getPromoteActionTypeGroupId() {
		return promoteActionTypeGroupId;
	}

	/**
	 * @return the promoteActionTypeGroupCode
	 */
	public String getPromoteActionTypeGroupCode() {
		return promoteActionTypeGroupCode;
	}

	/**
	 * @param aPromoteActionTypeGroupCode the promoteActionTypeGroupCode
	 */
	public void setPromoteActionTypeGroupCode(String aPromoteActionTypeGroupCode) {
		promoteActionTypeGroupCode = aPromoteActionTypeGroupCode;
	}

	/**
	 * @return the promoteActionTypeGroupName
	 */
	public String getPromoteActionTypeGroupName() {
		return promoteActionTypeGroupName;
	}

	/**
	 * @param aPromoteActionTypeGroupName the promoteActionTypeGroupName
	 */
	public void setPromoteActionTypeGroupName(String aPromoteActionTypeGroupName) {
		promoteActionTypeGroupName = aPromoteActionTypeGroupName;
	}

	/**
	 * @return the carRelated
	 */
	public boolean isCarRelated() {
		return isCarRelated;
	}

	/**
	 * @param aCarRelated the carRelated
	 */
	public void setCarRelated(boolean aCarRelated) {
		isCarRelated = aCarRelated;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the promoteActionTypeCollection
	 */
	public Collection<BCcPromoteActionTypeEO> getPromoteActionTypeCollection() {
		return promoteActionTypeCollection;
	}
}
