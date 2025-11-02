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
 * Title: {@link BCcDistrictRankingForGridPrimaryKeyEO}
 * </p>
 * <p>
 * Description: District ranking for grid EO (primary key)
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
public class BCcDistrictRankingForGridPrimaryKeyEO implements Serializable {

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanGroupDefinitionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.DISTRICT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId districtId;

	/**
	 * Construct {@link BCcDistrictRankingForGridPrimaryKeyEO}
	 */
	public BCcDistrictRankingForGridPrimaryKeyEO() {
		super();
	}

	/**
	 * @return the salesmanGroupDefinitionId
	 */
	public BCcDataId getSalesmanGroupDefinitionId() {
		return salesmanGroupDefinitionId;
	}

	/**
	 * @return the districtId
	 */
	public BCcDataId getDistrictId() {
		return districtId;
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
		BCcDistrictRankingForGridPrimaryKeyEO other = (BCcDistrictRankingForGridPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(salesmanGroupDefinitionId, other.getSalesmanGroupDefinitionId())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(districtId, other.getDistrictId())) {
			return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
		builder.append(salesmanGroupDefinitionId);
		builder.append(districtId);

		return builder.toHashCode();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;
}
