package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcRegionRankingForGridPrimaryKeyEO}
 * </p>
 * <p>
 * Description: Region ranking for grid EO (primary key)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 15.12.2018 17:58:58
 */
@Embeddable
public class BCcRegionRankingForGridPrimaryKeyEO implements Serializable {

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME))
	@Column(name = BCcgMetadata.V_REGION_RANKING_FOR_GRID_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanGroupDefinitionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_REGION_ENTITY.REGION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_REGION_RANKING_FOR_GRID_ENTITY.REGION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId regionId;

	/**
	 * Construct {@link BCcRegionRankingForGridPrimaryKeyEO}
	 */
	public BCcRegionRankingForGridPrimaryKeyEO() {
		super();
	}

	/**
	 * @return the salesmanGroupDefinitionId
	 */
	public BCcDataId getSalesmanGroupDefinitionId() {
		return salesmanGroupDefinitionId;
	}

	/**
	 * @return the regionId
	 */
	public BCcDataId getRegionId() {
		return regionId;
	}

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject) {
			return true;
		}
		if (aObject == null) {
			return false;
		}
		if (!(this.getClass().equals(aObject.getClass()))) {
			return false;
		}
		BCcRegionRankingForGridPrimaryKeyEO other = (BCcRegionRankingForGridPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(salesmanGroupDefinitionId, other.getSalesmanGroupDefinitionId())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(regionId, other.getRegionId())) {
			return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
		builder.append(salesmanGroupDefinitionId);
		builder.append(regionId);

		return builder.toHashCode();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;
}
