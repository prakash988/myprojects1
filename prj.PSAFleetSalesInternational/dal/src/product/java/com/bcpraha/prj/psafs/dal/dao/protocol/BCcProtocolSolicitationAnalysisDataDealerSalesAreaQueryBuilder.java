package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisDataDealerSalesAreaQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Solicitation Analysis Data Dealer Sales Area Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.12.2023 14:47
 */
public class BCcProtocolSolicitationAnalysisDataDealerSalesAreaQueryBuilder extends BCcProtocolSolicitationAnalysisDataQueryBuilder {

	private final BCcDataId carModelId;
	private final BCcDataId zoneManagerSalesAreaId;
	private final Collection<BCcDataId> dealerSalesAreaIdCollection;

	/**
	 * @param aCarModelId identifier of the car model
	 * @param aZoneManagerSalesAreaId identifier of the zone manager sales area
	 * @param aDealerSalesAreaIdCollection collection of dealer sales area identifiers
	 * @param aScoringGroupProtocolBaseConditionIdCollection collection of scoring group protocol base condition identifiers
	 * @param aProtocolSolicitationAnalysisKpiIdCollection collection of protocol solicitation analysis kpi identifiers
	 */
	public BCcProtocolSolicitationAnalysisDataDealerSalesAreaQueryBuilder(
			BCcDataId aCarModelId,
			BCcDataId aZoneManagerSalesAreaId,
			Collection<BCcDataId> aDealerSalesAreaIdCollection,
			Collection<BCcDataId> aScoringGroupProtocolBaseConditionIdCollection,
			Collection<BCcDataId> aProtocolSolicitationAnalysisKpiIdCollection) {
		super(aScoringGroupProtocolBaseConditionIdCollection, aProtocolSolicitationAnalysisKpiIdCollection);
		carModelId = aCarModelId;
		zoneManagerSalesAreaId = aZoneManagerSalesAreaId;
		dealerSalesAreaIdCollection = aDealerSalesAreaIdCollection;
	}

	@Override
	protected void addConditions(
			HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery,
			BCcgProtocolSolicitationAnalysisCarModelEOMetadata aProtocolSolicitationAnalysisCarModelMetadata) {

		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.isNotNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.isNotNull());

		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealer.isNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerPerson.isNull());

		if (carModelId != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.eq(carModelId));
		}
		if (zoneManagerSalesAreaId != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.salesAreaId.eq(zoneManagerSalesAreaId));
		}

		if (dealerSalesAreaIdCollection != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.salesAreaId.in(
					dealerSalesAreaIdCollection,
					false));
		}
	}
}
