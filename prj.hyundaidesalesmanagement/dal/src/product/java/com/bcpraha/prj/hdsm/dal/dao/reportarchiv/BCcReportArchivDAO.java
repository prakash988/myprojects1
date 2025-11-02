package com.bcpraha.prj.hdsm.dal.dao.reportarchiv;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCcgdReportArchivItemOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportArchivEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportTypEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcReportArchivDAO}
 * </p>
 * <p>
 * Description: Report Archiv DAO implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 8:10 AM
 */
@Repository
public class BCcReportArchivDAO extends BCcCommonDAO implements BCiReportArchivDAO {

	@Override
	public List<BCiReportArchivItemOTO> getReportArchivList(BCiDataFilterITO<?> aDataFilter) {
		BCcReportArchivCriteriaBuilder criteriaBuilder = createReportArchivCriteriaBuilder();

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdReportArchivItemOTO.class));
		return findByCriteria(criteria, aDataFilter);
	}

	@Override
	public Long getReportArchivItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcReportArchivCriteriaBuilder criteriaBuilder = createReportArchivCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		return this.getCount(criteria);
	}

	@Override
	public List<BCcReportTypEO> getReportTypList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcReportTypEO.class);
		criteria.addOrder(Order.asc(BCcgEOMetadata.REPORT_TYP_EO.BEZEICHNUNG));
		return findAll(criteria);
	}

	@Override
	public BCcReportTypEO getReportTyp(BCnReportTyp aReportTyp) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcReportTypEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.REPORT_TYP_EO.REPORT_TYP, aReportTyp));
		return findUniqueResult(criteria, false);
	}


	@Override
	public BCcReportArchivEO getReportArchivById(Long aIdReportArchiv) {
		return findUniqueByCriteria(
				BCcReportArchivEO.class,
				true,
				Restrictions.eq(BCcgEOMetadata.REPORT_ARCHIV_EO.ID_REPORT_ARCHIV, aIdReportArchiv));
	}

	@Override
	public BCcReportArchivEO getLastReportArchiveForSpecificReportType(BCnReportTyp aReportTyp) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcReportArchivEO.class, "r");
		criteria.createAlias(resolvePropertyName("r", BCcgEOMetadata.REPORT_ARCHIV_EO.REPORT_TYP), "typ");
		criteria.addOrder(Order.desc(BCcgEOMetadata.REPORT_ARCHIV_EO.ID_REPORT_ARCHIV));
		criteria.add(Restrictions.eq(resolvePropertyName("typ", BCcgEOMetadata.REPORT_TYP_EO.REPORT_TYP), aReportTyp));
		List<BCcReportArchivEO> reportArhivList = findByCriteria(criteria, 0, 1);
		return !reportArhivList.isEmpty() ? reportArhivList.get(0) : null;
	}

	@Override
	public BCcReportArchivEO insertReportArchiv(BCcReportArchivEO aReportArchivEO) {
		return insertData(aReportArchivEO, true);
	}

	@Override
	public List<BCcReportArchivEO> getReportArchivListForUpdateCreator() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcReportArchivEO.class, "r");
		List<BCcReportArchivEO> reportArchivList = findAll(criteria);

		return reportArchivList;
	}

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Internal routines
	/////////////////////////////////////////////////////////////////////////////////////////////////

	private BCcReportArchivCriteriaBuilder createReportArchivCriteriaBuilder() {
		return new BCcReportArchivCriteriaBuilder();
	}
}
