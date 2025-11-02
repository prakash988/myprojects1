package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisDataDealerQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Solicitation Analysis Data Dealer Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.12.2023 14:57
 */
public class BCcProtocolSolicitationAnalysisDataDealerQueryBuilder extends BCcProtocolSolicitationAnalysisDataQueryBuilder {

	private final BCcDataId carModelId;
	private final BCcDataId dealerSalesAreaId;
	private final Collection<BCcDataId> dealerIdCollection;

	/**
	 * @param aCarModelId identifier of the car model
	 * @param aDealerSalesAreaId identifier of the dealer sales area
	 * @param aDealerIdCollection collection of dealer identifiers
	 * @param aScoringGroupProtocolBaseConditionIdCollection collection of scoring group protocol base condition identifiers
	 * @param aProtocolSolicitationAnalysisKpiIdCollection collection of protocol solicitation analysis kpi identifiers
	 */
	public BCcProtocolSolicitationAnalysisDataDealerQueryBuilder(
			BCcDataId aCarModelId,
			BCcDataId aDealerSalesAreaId,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCcDataId> aScoringGroupProtocolBaseConditionIdCollection,
			Collection<BCcDataId> aProtocolSolicitationAnalysisKpiIdCollection) {
		super(aScoringGroupProtocolBaseConditionIdCollection, aProtocolSolicitationAnalysisKpiIdCollection);
		carModelId = aCarModelId;
		dealerSalesAreaId = aDealerSalesAreaId;
		dealerIdCollection = aDealerIdCollection;
	}

	@Override
	protected void addConditions(
			HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery,
			BCcgProtocolSolicitationAnalysisCarModelEOMetadata aProtocolSolicitationAnalysisCarModelMetadata) {

		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.isNotNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.isNotNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealer.isNotNull());

		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerPerson.isNull());

		if (carModelId != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.eq(carModelId));
		}
		if (dealerSalesAreaId != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.salesAreaId.eq(dealerSalesAreaId));
		}

		if (dealerIdCollection != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealer.dealerId.in(
					dealerIdCollection,
					false));
		}
	}
}
