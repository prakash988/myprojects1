package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelOptionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelOptionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol car model option for grid query builder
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
public class BCcProtocolCarModelOptionForGridQueryBuilder extends
		BCcCommonCarModelOptionForGridQueryBuilder<BCcgProtocolCarModelOptionForGridEOMetadata, BCcgProtocolCarModelOptionTransactionEOMetadata> {

	private final BCcDataId protocolCarModelId;

	/**
	 * @param aProtocolCarModelId protocol car model id
	 * @param aCarModelIdent car model ident
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultDiscount default discount
	 */
	public BCcProtocolCarModelOptionForGridQueryBuilder(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultDiscount) {
		super(
				aCarModelIdent != null ? aCarModelIdent.getCarModelId() : null,
				aCarModelIdent != null ? aCarModelIdent.getCarModelTransactionId() : null,
				aCarModelOptionValidityRange,
				aDefaultDiscount);
		protocolCarModelId = aProtocolCarModelId;
	}

	@Override
	protected BCcgProtocolCarModelOptionForGridEOMetadata initAssignmentMetadata(HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> aQuery) {
		if (protocolCarModelId == null) {
			return null;
		}

		BCcgCarModelOptionForGridEOMetadata carModelOptionForGridMetadata = getCarModelOptionForGridMetadata();

		BCcgProtocolCarModelOptionForGridEOMetadata protocolCarModelOptionForGridMetadata = new BCcgProtocolCarModelOptionForGridEOMetadata(
				"pcmofg");
		aQuery.leftJoin(protocolCarModelOptionForGridMetadata).on(
				protocolCarModelOptionForGridMetadata.protocolCarModelId.eq(protocolCarModelId)
						.and(protocolCarModelOptionForGridMetadata.carModelOptionId.eq(carModelOptionForGridMetadata.carModelOptionId)));
		return protocolCarModelOptionForGridMetadata;
	}

	@Override
	protected BCcgProtocolCarModelOptionTransactionEOMetadata initAssignmentTransactionMetadata(
			HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> aQuery,
			BCcDataId aTransactionId, BCcgProtocolCarModelOptionForGridEOMetadata aAssignmentMetadata) {

		if (aTransactionId == null) {
			return null;
		}

		BCcgCarModelOptionForGridEOMetadata carModelOptionForGridMetadata = getCarModelOptionForGridMetadata();

		BCcgProtocolCarModelOptionTransactionEOMetadata protocolCarModelOptionTransactionMetadata = new BCcgProtocolCarModelOptionTransactionEOMetadata(
				"pcmot");

		if (aAssignmentMetadata != null) {
			aQuery.leftJoin(protocolCarModelOptionTransactionMetadata)
					.on(protocolCarModelOptionTransactionMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelOptionForGridMetadata.carModelOptionId.eq(protocolCarModelOptionTransactionMetadata.carModelOption.carModelOptionId)
									.or(protocolCarModelOptionTransactionMetadata.protocolCarModelOption.protocolCarModelOptionId.eq(aAssignmentMetadata.protocolCarModelOptionId))));
		}
		else {
			aQuery.leftJoin(protocolCarModelOptionTransactionMetadata)
					.on(protocolCarModelOptionTransactionMetadata.transaction.transactionId.eq(aTransactionId)
							.and(carModelOptionForGridMetadata.carModelOptionId.eq(protocolCarModelOptionTransactionMetadata.carModelOption.carModelOptionId)));
		}

		return protocolCarModelOptionTransactionMetadata;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentSelectionExpression(BCcgProtocolCarModelOptionForGridEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.isSelected;
	}

	@Override
	protected Expression<Boolean> resolveAssignmentTransactionSelectionExpression(BCcgProtocolCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.isSelected;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentDiscountExpression(BCcgProtocolCarModelOptionForGridEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.discount;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentTransactionDiscountExpression(BCcgProtocolCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.discount;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentDiscountAmountExpression(BCcgProtocolCarModelOptionForGridEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.discountAmount;
	}

	@Override
	protected Expression<BigDecimal> resolveAssignmentTransactionDiscountAmountExpression(BCcgProtocolCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.discountAmount;
	}

	@Override
	protected Expression<Date> resolveAssignmentChangeDateExpression(BCcgProtocolCarModelOptionForGridEOMetadata aProtocolCarModelOptionForGridEOMetadata) {
		return aProtocolCarModelOptionForGridEOMetadata.protocolCarModelOptionChangeDate;
	}

	@Override
	protected Expression<Date> resolveAssignmentTransactionChangeDateExpression(BCcgProtocolCarModelOptionTransactionEOMetadata aProtocolCarModelOptionTransactionEOMetadata) {
		return aProtocolCarModelOptionTransactionEOMetadata.changeDate;
	}

}
