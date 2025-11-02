package com.bcpraha.prj.hdsm.dal.dao.meinefzg;

import java.util.List;

import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.meinefzg.BCcVBdMeineFahrzeugeEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcMeineFzgDAO}
 * </p>
 * <p>
 * Description: DAO for Meine fahrzeuge
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 04.12.2019 16:44:44
 */
@Repository
public class BCcMeineFzgDAO extends BCcCommonDAO implements BCiMeineFzgDAO {

	@Override
	public List<BCiMeineFzgBrowseItemOTO> getBrowseItemList(BCiDataFilterITO<?> aDataFilter, List<Long> aIdHaendlerListForCriteria, boolean  aForExport) {
		BCcMeineFzgForGridCriteriaBuilder criteriaBuilder = new BCcMeineFzgForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdMeineFzgBrowseItemOTO.class));

		addHaendlerRestriction(criteria, aIdHaendlerListForCriteria);
		if (aForExport)
			return findAll(criteria);
		else
			return findByCriteria(criteria, aDataFilter);
	}

	@Override
	public Long getBrowseTotalCountOfItems(BCiDataFilterITO<?> aDataFilter, List<Long> aIdHaendlerListForCriteria) {
		BCcMeineFzgForGridCriteriaBuilder criteriaBuilder = new BCcMeineFzgForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		addHaendlerRestriction(criteria, aIdHaendlerListForCriteria);

		return this.getCount(criteria);
	}

	@Override
	public List<String> getPossibleValuesFor(String aColumnName) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVBdMeineFahrzeugeEO.class);
		criteria.add(Restrictions.isNotNull(aColumnName));
		criteria.setProjection(
				Projections.distinct(Projections.projectionList().add(Projections.property(aColumnName))));
		criteria.addOrder(Order.asc(aColumnName));
		return findAll(criteria);
	}

	private void addHaendlerRestriction(final DetachedCriteria aCriteria, List<Long> idHaendlerListForCriteria) {
		if (idHaendlerListForCriteria != null && idHaendlerListForCriteria.size() > 0) {
			Criterion aktuellRestriction = Restrictions.in(
					BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ID_HAENDLER,
					idHaendlerListForCriteria);

			aCriteria.add(aktuellRestriction);
		}
	}

}
