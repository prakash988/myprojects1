package com.bcpraha.prj.hdsm.dal.dao.vbmonitor;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVBdMonitorVolumenbonusEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbBonusDefinitionEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbErreichungStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbJahrEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbJvzStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbPeriodeEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVbMonitorDAO}
 * </p>
 * <p>
 * Description: VB-Monitor DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 3:03 PM
 */
@Repository
public class BCcVbMonitorDAO extends BCcCommonDAO implements BCiVbMonitorDAO {

	@Override
	public List<BCiVbMonitorBrowseItemOTO> getVbMonitorBrowseItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcVbMonitorForGridCriteriaBuilder criteriaBuilder = new BCcVbMonitorForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdVbMonitorBrowseItemOTO.class));
		return findByCriteria(criteria, aDataFilter);
	}

	@Override
	public Long getVbMonitorBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter) {
		BCcVbMonitorForGridCriteriaBuilder criteriaBuilder = new BCcVbMonitorForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		return this.getCount(criteria);
	}

	@Override
	public BCcVBdMonitorVolumenbonusEO getVbMonitorBrowseUniqueItem(Long aIdHandler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVBdMonitorVolumenbonusEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.ID_HANDLER, aIdHandler));
		return findUniqueByCriteria(BCcVBdMonitorVolumenbonusEO.class, true, criteria);
	}

	@Override
	public List<BCcVbBonusDefinitionEO> getVbBonusDefinitionList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVbBonusDefinitionEO.class);
		return findAll(criteria);
	}

	@Override
	public List<BCcVbJvzStufeEO> getVbJvzStufeList(Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVbJvzStufeEO.class, "jvzStufe");
		criteria.createAlias(resolvePropertyName("jvzStufe", BCcgEOMetadata.VB_JVZ_STUFE_EO.VB_JAHR), "jahr");
		criteria.add(Restrictions.eq(resolvePropertyName("jahr", BCcgEOMetadata.VB_JAHR_EO.JAHR), aJahr));
		criteria.addOrder(Order.asc(BCcgEOMetadata.VB_JVZ_STUFE_EO.SORTIERUNG_INDEX));
		return findAll(criteria);
	}

	@Override
	public List<BCcVbErreichungStufeEO> getVbErreichungStufeList(Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVbErreichungStufeEO.class, "es");
		criteria.createAlias(resolvePropertyName("es", BCcgEOMetadata.VB_ERREICHUNG_STUFE_EO.VB_JAHR), "jahr");
		criteria.add(Restrictions.eq(resolvePropertyName("jahr", BCcgEOMetadata.VB_JAHR_EO.JAHR), aJahr));
		criteria.addOrder(Order.asc(BCcgEOMetadata.VB_ERREICHUNG_STUFE_EO.SORTIERUNG_INDEX));
		return findAll(criteria);
	}

	@Override
	public List<BCcVbPeriodeEO> getVbPeriodeList(Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVbPeriodeEO.class, "vbPeriode");
		criteria.createAlias(resolvePropertyName("vbPeriode", BCcgEOMetadata.VB_PERIODE_EO.VB_JAHR), "jahr");
		criteria.add(Restrictions.eq(resolvePropertyName("jahr", BCcgEOMetadata.VB_JAHR_EO.JAHR), aJahr));
		criteria.addOrder(Order.asc(BCcgEOMetadata.VB_PERIODE_EO.SORTIERUNG_INDEX));
		return findAll(criteria);
	}

	@Override
	public List<BCcVbJahrEO> getVbJahreList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVbJahrEO.class);
		return findAll(criteria);
	}
}
