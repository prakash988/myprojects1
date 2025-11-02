package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisDataCarModelQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Solicitation Analysis Data Car Model Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.12.2023 14:04
 */
public class BCcProtocolSolicitationAnalysisDataCarModelQueryBuilder extends BCcProtocolSolicitationAnalysisDataQueryBuilder {

	private final Collection<BCcDataId> carModelIdCollection;

	/**
	 * @param aCarModelIdCollection collection of car model identifiers
	 * @param aScoringGroupProtocolBaseConditionIdCollection collection of scoring group protocol base condition identifiers
	 * @param aProtocolSolicitationAnalysisKpiIdCollection collection of protocol solicitation analysis kpi identifiers
	 */
	public BCcProtocolSolicitationAnalysisDataCarModelQueryBuilder(
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aScoringGroupProtocolBaseConditionIdCollection,
			Collection<BCcDataId> aProtocolSolicitationAnalysisKpiIdCollection) {
		super(aScoringGroupProtocolBaseConditionIdCollection, aProtocolSolicitationAnalysisKpiIdCollection);
		carModelIdCollection = aCarModelIdCollection;
	}

	@Override
	protected void addConditions(
			HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery,
			BCcgProtocolSolicitationAnalysisCarModelEOMetadata aProtocolSolicitationAnalysisCarModelMetadata) {
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.isNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.isNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealer.isNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerPerson.isNull());

		if (carModelIdCollection != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.in(
					carModelIdCollection,
					false));
		}
	}
}
