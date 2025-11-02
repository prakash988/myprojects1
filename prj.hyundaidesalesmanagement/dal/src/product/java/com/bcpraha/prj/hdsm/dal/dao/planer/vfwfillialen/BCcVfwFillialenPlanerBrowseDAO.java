package com.bcpraha.prj.hdsm.dal.dao.planer.vfwfillialen;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCcgdVfwFillialenPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerBrowseDAO}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Browse DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 17-02-2022 17:28
 */
@Repository
public class BCcVfwFillialenPlanerBrowseDAO extends BCcCommonDAO implements BCiVfwFillialenPlanerBrowseDAO {
	@Override
	public List<BCiVfwFillialenPlanerBrowseViewItemOTO> getVfwFillialenPlanerBrowseItemList(
			BCiDataFilterITO<?> aDataFilter) {
		BCcVfwFillialenPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcVfwFillialenPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdVfwFillialenPlanerBrowseViewItemOTO.class));
		return findByCriteria(criteria, aDataFilter);
	}

	@Override
	public Long getVfwFillialenPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter) {
		BCcVfwFillialenPlanerBrowseCriteriaBuilder criteriaBuilder = new BCcVfwFillialenPlanerBrowseCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		return this.getCount(criteria);
	}
}
