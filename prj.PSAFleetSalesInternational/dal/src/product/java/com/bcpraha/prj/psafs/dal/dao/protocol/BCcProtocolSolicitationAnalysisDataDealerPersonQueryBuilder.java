package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisDataDealerPersonQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Solicitation Analysis Data Dealer Person Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.12.2023 15:00
 */
public class BCcProtocolSolicitationAnalysisDataDealerPersonQueryBuilder extends BCcProtocolSolicitationAnalysisDataQueryBuilder {

	private final BCcDataId carModelId;
	private final BCcDataId dealerId;
	private final Collection<BCcDataId> dealerPersonIdCollection;

	/**
	 * @param aCarModelId identifier of the car model
	 * @param aDealerId identifier of the dealer
	 * @param aDealerPersonIdCollection collection of dealer person identifiers
	 * @param aScoringGroupProtocolBaseConditionIdCollection collection of scoring group protocol base condition identifiers
	 * @param aProtocolSolicitationAnalysisKpiIdCollection collection of protocol solicitation analysis kpi identifiers
	 */
	public BCcProtocolSolicitationAnalysisDataDealerPersonQueryBuilder(
			BCcDataId aCarModelId,
			BCcDataId aDealerId,
			Collection<BCcDataId> aDealerPersonIdCollection,
			Collection<BCcDataId> aScoringGroupProtocolBaseConditionIdCollection,
			Collection<BCcDataId> aProtocolSolicitationAnalysisKpiIdCollection) {
		super(aScoringGroupProtocolBaseConditionIdCollection, aProtocolSolicitationAnalysisKpiIdCollection);
		carModelId = aCarModelId;
		dealerId = aDealerId;
		dealerPersonIdCollection = aDealerPersonIdCollection;
	}

	@Override
	protected void addConditions(
			HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery,
			BCcgProtocolSolicitationAnalysisCarModelEOMetadata aProtocolSolicitationAnalysisCarModelMetadata) {

		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.isNotNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.isNotNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealer.isNotNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerPerson.isNotNull());

		if (carModelId != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.eq(carModelId));
		}
		if (dealerId != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealer.dealerId.eq(dealerId));
		}

		if (dealerPersonIdCollection != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerPerson.dealerPersonId.in(
					dealerPersonIdCollection,
					false));
		}
	}
}
