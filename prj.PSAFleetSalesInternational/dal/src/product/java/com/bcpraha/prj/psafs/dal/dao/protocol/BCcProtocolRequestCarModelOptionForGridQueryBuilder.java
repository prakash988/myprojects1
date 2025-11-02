package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelOptionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelOptionTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol request car model option for grid builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.11.2021 10:44
 */
public class BCcProtocolRequestCarModelOptionForGridQueryBuilder extends
		BCcCommonCarModelOptionForGridQueryBuilder<BCcgProtocolRequestCarModelOptionEOMetadata, BCcgProtocolRequestCarModelOptionTransactionEOMetadata> {

	private final BCcDataId protocolRequestCarModelId;

	/**
	 * @param aProtocolRequestCarModelId the protocol request car model id
	 * @param aCarModelId the car model id
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultDiscount default discount
	 */
	public BCcProtocolRequestCarModelOptionForGridQueryBuilder(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultDiscount) {
		super(aCarModelId, null, aCarModelOptionValidityRange, aDefaultDiscount);
		protocolRequestCarModelId = aProtocolRequestCarModelId;
	}

	@Override
	protected BCcgProtocolRequestCarModelOptionEOMetadata initAssignmentMetadata(HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> aQuery) {
		if (protocolRequestCarModelId == null) {
			return null;
		}

		BCcgCarModelOptionForGridEOMetadata carModelOptionForGridMetadata = getCarModelOptionForGridMetadata();
		BCcgProtocolRequestCarModelOptionEOMetadata protocolRequestCarModelOptionEOMetadata = new BCcgProtocolRequestCarModelOptionEOMetadata(
				"prcmo");
		aQuery.leftJoin(protocolRequestCarModelOptionEOMetadata)
				.on(protocolRequestCarModelOptionEOMetadata.protocolRequestCarModel.protocolRequestCarModelId.eq(protocolRequestCarModelId)
						.and(protocolRequestCarModelOptionEOMetadata.carModelOption.carModelOptionId.eq(carModelOptionForGridMetadata.carModelOptionId)));

		return protocolRequestCarModelOptionEOMetadata;
	}

	@Override
	protected BCcgProtocolRequestCarModelOptionTransactionEOMetadata initAssignmentTransactionMetadata(
			HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> aQuery,
			BCcDataId aTransactionId,
			BCcgProtocolRequestCarModelOptionEOMetadata aAssignmentMetadata) {

		if (aTransactionId == null) {
			return null;
		}

		BCcgCarModelOptionForGridEOMetadata carModelOptionForGridMetadata = getCarModelOptionForGridMetadata();
		BCcgProtocolRequestCarModelOptionTransactionEOMetadata protocolRequestCarModelOptionTransactionEOMetadata = new BCcgProtocolRequestCarModelOptionTransactionEOMetadata(
				"prcmot");

		if (aAssignmentMetadata != null) {
			aQuery.leftJoin(protocolRequestCarModelOptionTransactionEOMetadata)
					.on(protocolRequestCarModelOptionTransactionEOMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelOptionForGridMetadata.carModelOptionId.eq(protocolRequestCarModelOptionTransactionEOMetadata.carModelOption.carModelOptionId)
									.or(protocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOption.protocolRequestCarModelOptionId.eq(
											aAssignmentMetadata.protocolRequestCarModelOptionId))));
		}
		else {
			aQuery.leftJoin(protocolRequestCarModelOptionTransactionEOMetadata)
					.on(protocolRequestCarModelOptionTransactionEOMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelOptionForGridMetadata.carModelOptionId.eq(protocolRequestCarModelOptionTransactionEOMetadata.carModelOption.carModelOptionId)));
		}

		return protocolRequestCarModelOptionTransactionEOMetadata;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentSelectionExpression(BCcgProtocolRequestCarModelOptionEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.isSelected;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentTransactionSelectionExpression(BCcgProtocolRequestCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.isSelected;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentDiscountExpression(BCcgProtocolRequestCarModelOptionEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.discount;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentTransactionDiscountExpression(BCcgProtocolRequestCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.discount;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentDiscountAmountExpression(BCcgProtocolRequestCarModelOptionEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.discountAmount;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentTransactionDiscountAmountExpression(
			BCcgProtocolRequestCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.discountAmount;
	}

	@Override
	protected Expression<Date> resolveAssignmentChangeDateExpression(BCcgProtocolRequestCarModelOptionEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.changeDate;
	}

	@Override
	protected Expression<Date> resolveAssignmentTransactionChangeDateExpression(BCcgProtocolRequestCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.changeDate;
	}

}
