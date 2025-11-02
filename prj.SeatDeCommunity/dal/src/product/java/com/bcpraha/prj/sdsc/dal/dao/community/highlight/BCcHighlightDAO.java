package com.bcpraha.prj.sdsc.dal.dao.community.highlight;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.highlight.BCiHighlightItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightEO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightForGridEO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcgHighlightEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcHighlightDAO}
 * </p>
 * <p>
 * Description: The highlight DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1527 $
 * @date 28.2.2019 21:35:21
 */
@Repository
public class BCcHighlightDAO extends BCcCommonDAO implements BCiHighlightDAO {

	@Override
	public BCcHighlightEO getHighlight(BCcDataId aHighlightId, LockMode aLockMode) {
		BCcHighlightEO highlightEO = resolveData(BCcHighlightEO.class, aHighlightId, aLockMode);
		return highlightEO;
	}

	@Override
	public BCcHighlightForGridEO getHighlightForGrid(BCcDataId aHighlightId, LockMode aLockMode) {
		BCcHighlightForGridEO highlightForGridEO = resolveData(BCcHighlightForGridEO.class, aHighlightId, aLockMode);
		return highlightForGridEO;
	}

	@Override
	public List<BCcHighlightEO> getHighlightList(BCcDataId aDepartmentId, Boolean aActive) {
		BCcgHighlightEOMetadata highlightMetadata = BCcgHighlightEOMetadata.highlight;
		HibernateQuery<BCcHighlightEO> query = createDetachedQueryFrom(highlightMetadata);

		if (aDepartmentId != null) {
			query.where(highlightMetadata.department.departmentId.eq(aDepartmentId));
		}
		if (aActive != null) {
			query.where(highlightMetadata.active.eq(aActive));
		}

		List<BCcHighlightEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiHighlightItemOTO> getHighlightItemList(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter) {
		BCcHighlightForGridQueryBuilder queryBuilder = new BCcHighlightForGridQueryBuilder(aDepartmentId);
		HibernateQuery<BCiHighlightItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiHighlightItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getHighlightCount(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter) {
		BCcHighlightForGridQueryBuilder queryBuilder = new BCcHighlightForGridQueryBuilder(aDepartmentId);
		HibernateQuery<BCiHighlightItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcHighlightEO insertHighlight(BCcHighlightEO aHighlightEO) {
		BCcHighlightEO highlightEO = insertData(aHighlightEO, true);
		return highlightEO;
	}

	@Override
	public void deleteHighlight(BCcHighlightEO aHighlightEO) {
		deleteData(aHighlightEO);
	}

}
