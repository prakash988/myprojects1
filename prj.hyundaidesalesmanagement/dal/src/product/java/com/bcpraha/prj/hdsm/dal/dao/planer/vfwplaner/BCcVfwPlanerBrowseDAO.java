package com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCcgdVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;

/**
 * <p>
 * Title: {@link BCcVfwPlanerBrowseDAO}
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
 * @date 02.05.2020 1:01
 */
@Repository
public class BCcVfwPlanerBrowseDAO extends BCcCommonDAO implements BCiVfwPlanerBrowseDAO {

	@Override
	public List<BCiVfwPlanerBrowseViewItemOTO> getVfwPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcVfwPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcVfwPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdVfwPlanerBrowseViewItemOTO.class));
		return findByCriteria(criteria, aDataFilter);

	}

	@Override
	public Long getVfwPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter) {
		BCcVfwPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcVfwPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		return this.getCount(criteria);
	}

}
