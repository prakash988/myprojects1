package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCcgdFbcVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCiFbcVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlanerBrowseDAO}
 * </p>
 * <p>
 * Description: BCcFbcPlanerBrowseDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 14.10.2021 11:20
 */
@Repository
public class BCcFbcVfwPlanerBrowseDAO extends BCcCommonDAO implements BCiFbcVfwPlanerBrowseDAO {

	@Override
	public List<BCiFbcVfwPlanerBrowseViewItemOTO> getFbcPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcFbcVfwPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcFbcVfwPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdFbcVfwPlanerBrowseViewItemOTO.class));
		return findByCriteria(criteria, aDataFilter);
	}

	@Override
	public Long getFbcPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter) {
		BCcFbcVfwPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcFbcVfwPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		return this.getCount(criteria);
	}
}
