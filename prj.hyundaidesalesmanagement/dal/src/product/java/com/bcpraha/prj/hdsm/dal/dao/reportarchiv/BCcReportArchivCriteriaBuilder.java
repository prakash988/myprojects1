package com.bcpraha.prj.hdsm.dal.dao.reportarchiv;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcVBdReportArchivEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcReportArchivCriteriaBuilder}
 * </p>
 * <p>
 * Description: Report archiv criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 7:30 AM
 */
public class BCcReportArchivCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String reportarchivAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		reportarchivAlias = resolveEntityAlias("rra", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		return BCcDetachedCriteria.forClass(BCcVBdReportArchivEO.class, reportarchivAlias);
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.ID_REPORT_ARCHIV), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.ID_REPORT_ARCHIV)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.ID);
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.AUSGEFUEHRT_AM)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.AUSGEFUHRT_AM);
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.AUSGEFUEHRT_DURCH)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.AUSGEFUHRT_DURCH);
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.PARAMETER)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.PARAMETER);
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.PARAMETER_BESCHREIBUNG)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.PARAMETER_BESCHREIBUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.DATENSTAND_DATUM)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.DATENSTAND);
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.REPORT_TYP_BEZEICHNUNG)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.REPORT_TYP);
		projectionList.add(
				Projections.property(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.ROLLE_BEZEICHNUNG)),
				BCcgTOMetadata.REPORTARCHIV_REPORT_ARCHIV_ITEM_OTO.ROLLE_BEZEICHNUNG);
		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(reportarchivAlias, BCcgEOMetadata.V_BD_REPORT_ARCHIV_EO.ID_REPORT_ARCHIV)), true);
	}
}
