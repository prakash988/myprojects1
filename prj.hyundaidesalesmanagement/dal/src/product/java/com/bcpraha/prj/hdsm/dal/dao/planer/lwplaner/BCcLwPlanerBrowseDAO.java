package com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCcgdLwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;

/**
 * <p>
 * Title: {@link BCcLwPlanerBrowseDAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 01.05.2020 23:20
 */
@Repository
public class BCcLwPlanerBrowseDAO extends BCcCommonDAO implements BCiLwPlanerBrowseDAO {

	@Override
	public List<BCiLwPlanerBrowseViewItemOTO> getLwPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcLwPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcLwPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdLwPlanerBrowseViewItemOTO.class));
		return findByCriteria(criteria, aDataFilter);
	}

	@Override
	public Long getLwPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter) {
		BCcLwPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcLwPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		return this.getCount(criteria);
	}

}
