package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelVersionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelVersionTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol request car model version for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/15/2021 12:55 PM
 */
public class BCcProtocolRequestCarModelVersionForGridQueryBuilder extends
		BCcCommonCarModelVersionAssignmentQueryBuilder<BCcgProtocolRequestCarModelVersionForGridEOMetadata, BCcgProtocolRequestCarModelVersionTransactionEOMetadata> {

	private final BCcDataId protocolRequestCarModelId;

	/**
	 * @param aProtocolRequestCarModelId the protocol request car model id
	 * @param aCarModelId the car model id
	 */
	public BCcProtocolRequestCarModelVersionForGridQueryBuilder(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId) {
		super(aCarModelId, null);
		protocolRequestCarModelId = aProtocolRequestCarModelId;
	}

	@Override
	protected BCcgProtocolRequestCarModelVersionForGridEOMetadata initAssignmentMetadata(HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> aQuery) {
		if (protocolRequestCarModelId == null) {
			return null;
		}

		BCcgCarModelVersionForGridEOMetadata carModelVersionForGridMetadata = getCarModelVersionForGridMetadata();
		BCcgProtocolRequestCarModelVersionForGridEOMetadata protocolRequestCarModelVersionEOMetadata = new BCcgProtocolRequestCarModelVersionForGridEOMetadata(
				"prcmv");
		aQuery.leftJoin(protocolRequestCarModelVersionEOMetadata).
				on(protocolRequestCarModelVersionEOMetadata.protocolRequestCarModelId.eq(protocolRequestCarModelId)
						.and(protocolRequestCarModelVersionEOMetadata.carModelVersionId.eq(carModelVersionForGridMetadata.carModelVersionId)));

		return protocolRequestCarModelVersionEOMetadata;
	}

	@Override
	protected BCcgProtocolRequestCarModelVersionTransactionEOMetadata initAssignmentTransactionMetadata(
			HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> aQuery,
			BCcDataId aTransactionId,
			BCcgProtocolRequestCarModelVersionForGridEOMetadata aAssignmentMetadata) {

		if (aTransactionId == null) {
			return null;
		}

		BCcgCarModelVersionForGridEOMetadata carModelVersionForGridMetadata = getCarModelVersionForGridMetadata();
		BCcgProtocolRequestCarModelVersionTransactionEOMetadata protocolRequestCarModelVersionTransactionEOMetadata = new BCcgProtocolRequestCarModelVersionTransactionEOMetadata(
				"prcmvt");

		if (aAssignmentMetadata != null) {
			aQuery.leftJoin(protocolRequestCarModelVersionTransactionEOMetadata)
					.on(protocolRequestCarModelVersionTransactionEOMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelVersionForGridMetadata.carModelVersionId.eq(protocolRequestCarModelVersionTransactionEOMetadata.carModelVersion.carModelVersionId)
									.or(protocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersion.protocolRequestCarModelVersionId.eq(
											aAssignmentMetadata.protocolRequestCarModelVersionId))));
		}
		else {
			aQuery.leftJoin(protocolRequestCarModelVersionTransactionEOMetadata)
					.on(protocolRequestCarModelVersionTransactionEOMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelVersionForGridMetadata.carModelVersionId.eq(protocolRequestCarModelVersionTransactionEOMetadata.carModelVersion.carModelVersionId)));
		}

		return protocolRequestCarModelVersionTransactionEOMetadata;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentSelectionExpression(BCcgProtocolRequestCarModelVersionForGridEOMetadata aProtocolRequestCarModelVersionForGridEOMetadata) {
		return aProtocolRequestCarModelVersionForGridEOMetadata.isSelected;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentTransactionSelectionExpression(BCcgProtocolRequestCarModelVersionTransactionEOMetadata aProtocolRequestCarModelVersionTransactionEOMetadata) {
		return aProtocolRequestCarModelVersionTransactionEOMetadata.isSelected;
	}

	@Override
	protected Expression<Integer> resolveAssignmentCarCountExpression(BCcgProtocolRequestCarModelVersionForGridEOMetadata aProtocolRequestCarModelVersionForGridEOMetadata) {
		return aProtocolRequestCarModelVersionForGridEOMetadata.carCount;
	}

	@Override
	protected Expression<Integer> resolveAssignmentTransactionCarCountExpression(
			BCcgProtocolRequestCarModelVersionTransactionEOMetadata aProtocolRequestCarModelVersionTransactionEOMetadata) {
		return aProtocolRequestCarModelVersionTransactionEOMetadata.carCount;
	}

	@Override
	protected Expression<Date> resolveAssignmentChangeDateExpression(BCcgProtocolRequestCarModelVersionForGridEOMetadata aProtocolRequestCarModelVersionForGridEOMetadata) {
		return aProtocolRequestCarModelVersionForGridEOMetadata.protocolCarModelVersionChangeDate;
	}

	@Override
	protected Expression<Date> resolveAssignmentTransactionChangeDateExpression(BCcgProtocolRequestCarModelVersionTransactionEOMetadata aProtocolRequestCarModelVersionTransactionEOMetadata) {
		return aProtocolRequestCarModelVersionTransactionEOMetadata.changeDate;
	}

	@Override
	protected Expression<Integer> resolveProfitabilityStudyOptionCountExpression(BCcgProtocolRequestCarModelVersionForGridEOMetadata aProtocolRequestCarModelVersionForGridEOMetadata) {
		return aProtocolRequestCarModelVersionForGridEOMetadata.profitabilityStudyOptionCount;
	}

	@Override
	protected Expression<String> resolveProfitabilityStudyOptionCodesExpression(BCcgProtocolRequestCarModelVersionForGridEOMetadata aProtocolRequestCarModelVersionForGridEOMetadata) {
		return aProtocolRequestCarModelVersionForGridEOMetadata.profitabilityStudyOptionCodes;
	}
}
