package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelVersionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol car model version for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.11.2021 16:50
 */
public class BCcProtocolCarModelVersionForGridQueryBuilder extends
		BCcCommonCarModelVersionAssignmentQueryBuilder<BCcgProtocolCarModelVersionForGridEOMetadata, BCcgProtocolCarModelVersionTransactionEOMetadata> {

	private final BCcDataId protocolCarModelId;

	/**
	 * @param aProtocolCarModelId protocol car model id
	 * @param aCarModelIdent car model ident
	 */
	public BCcProtocolCarModelVersionForGridQueryBuilder(
			BCcDataId aProtocolCarModelId, BCiCarModelIdent aCarModelIdent) {
		super(
				aCarModelIdent != null ? aCarModelIdent.getCarModelId() : null,
				aCarModelIdent != null ? aCarModelIdent.getCarModelTransactionId() : null);
		protocolCarModelId = aProtocolCarModelId;
	}

	@Override
	protected BCcgProtocolCarModelVersionForGridEOMetadata initAssignmentMetadata(HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> aQuery) {
		if (protocolCarModelId == null) {
			return null;
		}

		BCcgCarModelVersionForGridEOMetadata carModelVersionForGridMetadata = getCarModelVersionForGridMetadata();

		BCcgProtocolCarModelVersionForGridEOMetadata protocolCarModelVersionForGridMetadata = new BCcgProtocolCarModelVersionForGridEOMetadata(
				"pcmofg");
		aQuery.leftJoin(protocolCarModelVersionForGridMetadata).on(
				protocolCarModelVersionForGridMetadata.protocolCarModelId.eq(protocolCarModelId)
						.and(protocolCarModelVersionForGridMetadata.carModelVersionId.eq(carModelVersionForGridMetadata.carModelVersionId)));
		return protocolCarModelVersionForGridMetadata;
	}

	@Override
	protected BCcgProtocolCarModelVersionTransactionEOMetadata initAssignmentTransactionMetadata(
			HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> aQuery,
			BCcDataId aTransactionId, BCcgProtocolCarModelVersionForGridEOMetadata aAssignmentMetadata) {

		if (aTransactionId == null) {
			return null;
		}

		BCcgCarModelVersionForGridEOMetadata carModelVersionForGridMetadata = getCarModelVersionForGridMetadata();

		BCcgProtocolCarModelVersionTransactionEOMetadata protocolCarModelVersionTransactionMetadata = new BCcgProtocolCarModelVersionTransactionEOMetadata(
				"pcmot");

		if (aAssignmentMetadata != null) {
			aQuery.leftJoin(protocolCarModelVersionTransactionMetadata)
					.on(protocolCarModelVersionTransactionMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelVersionForGridMetadata.carModelVersionId.eq(protocolCarModelVersionTransactionMetadata.carModelVersion.carModelVersionId)
									.or(protocolCarModelVersionTransactionMetadata.protocolCarModelVersion.protocolCarModelVersionId.eq(aAssignmentMetadata.protocolCarModelVersionId))));
		}
		else {
			aQuery.leftJoin(protocolCarModelVersionTransactionMetadata)
					.on(protocolCarModelVersionTransactionMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelVersionForGridMetadata.carModelVersionId.eq(protocolCarModelVersionTransactionMetadata.carModelVersion.carModelVersionId)));
		}

		return protocolCarModelVersionTransactionMetadata;
	}

	@Override
	protected Expression<Integer> resolveAssignmentCarCountExpression(BCcgProtocolCarModelVersionForGridEOMetadata aProtocolCarModelVersionEOMetadata) {
		return aProtocolCarModelVersionEOMetadata.carCount;
	}

	@Override
	protected Expression<Integer> resolveAssignmentTransactionCarCountExpression(BCcgProtocolCarModelVersionTransactionEOMetadata aProtocolCarModelVersionTransactionEOMetadata) {
		return aProtocolCarModelVersionTransactionEOMetadata.carCount;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentSelectionExpression(BCcgProtocolCarModelVersionForGridEOMetadata aProtocolCarModelVersionEOMetadata) {
		return aProtocolCarModelVersionEOMetadata.isSelected;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentTransactionSelectionExpression(BCcgProtocolCarModelVersionTransactionEOMetadata aProtocolCarModelVersionTransactionEOMetadata) {
		return aProtocolCarModelVersionTransactionEOMetadata.isSelected;
	}

	@Override
	protected Expression<Date> resolveAssignmentChangeDateExpression(BCcgProtocolCarModelVersionForGridEOMetadata aProtocolCarModelVersionEOMetadata) {
		return aProtocolCarModelVersionEOMetadata.protocolCarModelVersionChangeDate;
	}

	@Override
	protected Expression<Date> resolveAssignmentTransactionChangeDateExpression(BCcgProtocolCarModelVersionTransactionEOMetadata aProtocolCarModelVersionTransactionEOMetadata) {
		return aProtocolCarModelVersionTransactionEOMetadata.changeDate;
	}

	@Override
	protected Expression<Integer> resolveProfitabilityStudyOptionCountExpression(BCcgProtocolCarModelVersionForGridEOMetadata aProtocolCarModelVersionEOMetadata) {
		return aProtocolCarModelVersionEOMetadata.profitabilityStudyOptionCount;
	}

	@Override
	protected Expression<String> resolveProfitabilityStudyOptionCodesExpression(BCcgProtocolCarModelVersionForGridEOMetadata aProtocolCarModelVersionEOMetadata) {
		return aProtocolCarModelVersionEOMetadata.profitabilityStudyOptionCodes;
	}
}
