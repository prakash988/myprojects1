package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisDataZoneManagerSalesAreaQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Solicitation Analysis Data Zone Manager Sales Area Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.12.2023 14:18
 */
public class BCcProtocolSolicitationAnalysisDataZoneManagerSalesAreaQueryBuilder extends BCcProtocolSolicitationAnalysisDataQueryBuilder {

	private final BCcDataId carModelId;
	private final Collection<BCcDataId> zoneManagerSalesAreaIdCollection;

	/**
	 * @param aCarModelId identifier of the car model
	 * @param aZoneManagerSalesAreaIdCollection collection of zone manager sales area identifiers
	 * @param aScoringGroupProtocolBaseConditionIdCollection collection of scoring group protocol base condition identifiers
	 * @param aProtocolSolicitationAnalysisKpiIdCollection collection of protocol solicitation analysis kpi identifiers
	 */
	public BCcProtocolSolicitationAnalysisDataZoneManagerSalesAreaQueryBuilder(
			BCcDataId aCarModelId,
			Collection<BCcDataId> aZoneManagerSalesAreaIdCollection,
			Collection<BCcDataId> aScoringGroupProtocolBaseConditionIdCollection,
			Collection<BCcDataId> aProtocolSolicitationAnalysisKpiIdCollection) {
		super(aScoringGroupProtocolBaseConditionIdCollection, aProtocolSolicitationAnalysisKpiIdCollection);
		carModelId = aCarModelId;
		zoneManagerSalesAreaIdCollection = aZoneManagerSalesAreaIdCollection;
	}

	@Override
	protected void addConditions(
			HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery,
			BCcgProtocolSolicitationAnalysisCarModelEOMetadata aProtocolSolicitationAnalysisCarModelMetadata) {

		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.isNotNull());

		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.isNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealer.isNull());
		aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.dealerPerson.isNull());

		if (carModelId != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.eq(carModelId));
		}

		if (zoneManagerSalesAreaIdCollection != null) {
			aQuery.where(aProtocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.salesAreaId.in(
					zoneManagerSalesAreaIdCollection,
					false));
		}
	}
}
