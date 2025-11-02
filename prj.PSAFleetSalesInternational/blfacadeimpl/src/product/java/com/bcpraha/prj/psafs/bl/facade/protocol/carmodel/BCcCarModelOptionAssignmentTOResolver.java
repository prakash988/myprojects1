package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelOptionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelOptionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelOptionAssignableEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelOptionAssignableTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcCarModelOptionAssignmentTOResolver}
 * </p>
 * <p>
 * Description: Car model option assignment TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.11.2021 12:30
 */
@Service
public class BCcCarModelOptionAssignmentTOResolver extends BCcCommonTOResolver implements BCiCarModelOptionAssignmentTOResolver {

	@Autowired
	private BCcCarModelOptionAssignmentTOHelper carModelOptionAssignmentTOHelper;

	@Override
	public BCiCarModelOptionAssignmentDetailOTO getCarModelOptionAssignmentDetail(
			Supplier<BCcTransactionEO> aTransactionCreator,
			BCiCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCnDiscountType aDiscountType,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			String aCurrencySymbol,
			Integer aCarModelOptionCount,
			Integer aCarModelOptionWithDiscountCount,
			BCnPermissionLevel aCarModelOptionAssignmentDataViewingPermissionLevel,
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel) {

		BCcTransactionEO transactionEO = null;
		if (BCnPermissionLevel.ENABLED.equals(aCarModelOptionAssignmentModificationPermissionLevel)) {
			transactionEO = aTransactionCreator.get();
		}

		BCiCarModelOptionAssignmentSummaryDataOTO carModelOptionAssignmentSummaryDataOTO = carModelOptionAssignmentTOHelper.fillCarModelOptionAssignmentSummaryDataOTO(
				new BCcgdCarModelOptionAssignmentSummaryDataOTO(),
				aCarModelOptionWithDiscountCount);
		BCiCarModelOptionAssignmentDetailOTO carModelOptionAssignmentDetailOTO = carModelOptionAssignmentTOHelper.fillCarModelOptionAssignmentDetailOTO(
				new BCcgdCarModelOptionAssignmentDetailOTO(),
				transactionEO != null ? transactionEO.getTransactionId() : null,
				aCarModelEO,
				aExternalCarLineEO,
				aDiscountType,
				BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS.equals(aDiscountType)
						? BigDecimal.ZERO
						: aDiscount,
				aDiscountAmount,
				aCurrencySymbol,
				aCarModelOptionCount,
				carModelOptionAssignmentSummaryDataOTO,
				aCarModelOptionAssignmentModificationPermissionLevel,
				aCarModelOptionAssignmentModificationPermissionLevel);

		return carModelOptionAssignmentDetailOTO;
	}

	@Override
	public BCiCarModelOptionAssignmentBrowseViewOTO resolveCarModelOptionAssignmentBrowseView(
			List<BCiCarModelOptionAssignmentFlatItemOTO> aCarModelOptionAssignmentList,
			Long aCarModelOptionAssignmentCount,
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aCarModelOptionListExportPermissionLevel) {

		List<BCiCarModelOptionAssignmentItemOTO> carModelOptionAssignmentItemList = aCarModelOptionAssignmentList.stream()
				.map(carModelOptionAssignmentFlatItemOTO -> convertCarModelOptionAssignmentItem(
						carModelOptionAssignmentFlatItemOTO,
						aCarModelOptionAssignmentModificationPermissionLevel))
				.collect(Collectors.toList());

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = carModelOptionAssignmentTOHelper.fillCarModelOptionAssignmentBrowseViewOTO(
				new BCcgdCarModelOptionAssignmentBrowseViewOTO(),
				carModelOptionAssignmentItemList,
				aCarModelOptionAssignmentCount,
				aCarModelOptionListExportPermissionLevel);

		return carModelOptionAssignmentBrowseViewOTO;
	}

	@Override
	public BCiCarModelOptionAssignmentModificationResultOTO resolveCarModelOptionAssignmentModificationResult(
			BCiCarModelOptionAssignmentFlatItemOTO aCarModelOptionAssignmentFlatItemOTO,
			Integer aProtocolCarModelOptionCount,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel) {

		BCiCarModelOptionAssignmentItemOTO carModelOptionAssignmentItemOTO = convertCarModelOptionAssignmentItem(
				aCarModelOptionAssignmentFlatItemOTO,
				aCarModelOptionAssignmentModificationPermissionLevel);

		BCiCarModelOptionAssignmentSummaryDataOTO carModelOptionAssignmentSummaryDataOTO = carModelOptionAssignmentTOHelper.fillCarModelOptionAssignmentSummaryDataOTO(
				new BCcgdCarModelOptionAssignmentSummaryDataOTO(),
				aProtocolCarModelOptionCount);

		BCigdCarModelOptionAssignmentModificationResultOTO carModelOptionAssignmentModificationResultOTO = carModelOptionAssignmentTOHelper.fillCarModelOptionAssignmentModificationResultOTO(
				new BCcgdCarModelOptionAssignmentModificationResultOTO(),
				aIsSuccess,
				aMessageOTO,
				carModelOptionAssignmentItemOTO,
				carModelOptionAssignmentSummaryDataOTO);
		return carModelOptionAssignmentModificationResultOTO;
	}

	private BCiCarModelOptionAssignmentItemOTO convertCarModelOptionAssignmentItem(
			BCiCarModelOptionAssignmentFlatItemOTO aCarModelOptionAssignmentFlatItemOTO,
			BCnPermissionLevel aProtocolCarModelOptionAssignmentModificationPermissionLevel) {

		BCiBooleanCellValueOTO isSelectedOTO = (BCigdBooleanCellValueOTO) carModelOptionAssignmentTOHelper.fillCellValueOTO(
				new BCcgdBooleanCellValueOTO(),
				aCarModelOptionAssignmentFlatItemOTO.getIsSelected(),
				null,
				BCsObjectUtils.objectsEqual(
						aCarModelOptionAssignmentFlatItemOTO.getOriginalIsSelected(),
						aCarModelOptionAssignmentFlatItemOTO.getModifiedIsSelected()),
				aCarModelOptionAssignmentFlatItemOTO.getIsSelectedChangeDate(),
				aProtocolCarModelOptionAssignmentModificationPermissionLevel);

		BCiBigDecimalCellValueOTO discountOTO = carModelOptionAssignmentTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aCarModelOptionAssignmentFlatItemOTO.getDiscount(),
				null,
				!BCsCommonUtils.bigDecimalsEqual(
						aCarModelOptionAssignmentFlatItemOTO.getOriginalDiscount(),
						aCarModelOptionAssignmentFlatItemOTO.getModifiedDiscount()),
				BCsCommonConsts.MINIMAL_DECIMAL_CAR_MODEL_OPTION_ASSIGNMENT_DISCOUNT,
				BCsCommonConsts.MAXIMAL_DECIMAL_CAR_MODEL_OPTION_ASSIGNMENT_DISCOUNT,
				aCarModelOptionAssignmentFlatItemOTO.getDiscountChangeDate(),
				aProtocolCarModelOptionAssignmentModificationPermissionLevel);

		BCiBigDecimalCellValueOTO discountAmountOTO = carModelOptionAssignmentTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aCarModelOptionAssignmentFlatItemOTO.getDiscountAmount(),
				null,
				!BCsCommonUtils.bigDecimalsEqual(
						aCarModelOptionAssignmentFlatItemOTO.getOriginalDiscountAmount(),
						aCarModelOptionAssignmentFlatItemOTO.getModifiedDiscountAmount()),
				BCsCommonConsts.MINIMAL_DECIMAL_CAR_MODEL_OPTION_ASSIGNMENT_DISCOUNT_AMOUNT,
				null,
				aCarModelOptionAssignmentFlatItemOTO.getDiscountAmountChangeDate(),
				aProtocolCarModelOptionAssignmentModificationPermissionLevel);

		BCiCarModelOptionAssignmentItemOTO carModelOptionAssignmentItemOTO = carModelOptionAssignmentTOHelper.fillCarModelOptionAssignmentItemOTO(
				new BCcgdCarModelOptionAssignmentItemOTO(),
				aCarModelOptionAssignmentFlatItemOTO,
				isSelectedOTO,
				discountOTO,
				discountAmountOTO);

		return carModelOptionAssignmentItemOTO;
	}

	@Override
	public Integer resolveCarModelOptionCount(Function<BCigdDataFilterITO<?>, Long> aCarModelOptionItemCountFunction) {

		BCcFilterBinaryCondition<Boolean> condition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED,
				BCnComparisonOperator.EQUALS,
				true);
		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter(condition);

		Long count = aCarModelOptionItemCountFunction.apply(filter);

		return BCsCommonUtils.coalesce(count, 0L).intValue();
	}

	@Override
	public <T extends BCiCarModelOptionAssignableEO, S extends BCiCarModelOptionAssignableTransactionEO<T>> void modifyCarModelOptionDiscount(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelOptionId,
			BCcTransactionEO aTransactionEO,
			BigDecimal aDefaultDiscount,
			BigDecimal aDefaultDiscountAmount,
			Boolean aIsSelected,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp,
			T aCarModelOptionAssignableEO,
			S aCarModelOptionAssignableTransactionEO,
			BCiCarModelOptionAssignableTransactionCreateStrategy<S> aCarModelOptionAssignableTransactionCreateStrategy,
			Consumer<S> aDeleteFunction) {

		boolean isDeleted = false;
		Boolean selected;
		BigDecimal discount;
		BigDecimal discountAmount;
		if (aIsSelected != null) {
			if (aIsSelected) {
				selected = true;
				if (aDiscount != null || aDiscountAmount != null) {
					discount = aDiscount;
					discountAmount = aDiscountAmount;
				}
				else {
					if (aDefaultDiscount != null) {
						discount = aDefaultDiscount;
						discountAmount = null;
					}
					else if (aDefaultDiscountAmount != null) {
						discount = null;
						discountAmount = aDefaultDiscountAmount;
					}
					else {
						discount = BigDecimal.ZERO;
						discountAmount = null;
					}
				}
			}
			else {
				selected = null;
				discount = null;
				discountAmount = null;
				isDeleted = true;
			}
		}
		else {
			if (aDiscount == null && aDiscountAmount == null) {
				isDeleted = true;
				selected = null;
				discount = null;
				discountAmount = null;
			}
			else {
				selected = true;
				discount = aDiscount;
				discountAmount = aDiscountAmount;
			}
		}

		if (aCarModelOptionAssignableTransactionEO == null) {
			createCarModelOptionAssignableTransaction(
					aCarModelOptionAssignableEO,
					aCarModelOptionId,
					aTransactionEO,
					selected,
					discount,
					discountAmount,
					isDeleted,
					aCarModelOptionAssignableTransactionCreateStrategy);

		}
		else {
			if (isDeleted && aCarModelOptionAssignableTransactionEO.getCarModelOptionAssignableEntity() == null) {
				aDeleteFunction.accept(aCarModelOptionAssignableTransactionEO);
			}
			else {
				aCarModelOptionAssignableTransactionEO.setOriginalChangeTimestamp(aChangeTimestamp);
				aCarModelOptionAssignableTransactionEO.setSelected(selected);
				aCarModelOptionAssignableTransactionEO.setDiscount(discount);
				aCarModelOptionAssignableTransactionEO.setDiscountAmount(discountAmount);
				aCarModelOptionAssignableTransactionEO.setDeleted(isDeleted);
			}
		}

	}

	@Override
	public <T extends BCiCarModelOptionAssignableEO, S extends BCiCarModelOptionAssignableTransactionEO<T>> S createCarModelOptionAssignableTransaction(
			T aCarModelOptionAssignableEO,
			BCcDataId aCarModelOptionId,
			BCcTransactionEO aTransactionEO,
			Boolean aIsSelected, BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			boolean aIsDeleted,
			BCiCarModelOptionAssignableTransactionCreateStrategy<S> aCarModelOptionAssignableTransactionCreateStrategy) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		if (aIsDeleted && aCarModelOptionAssignableEO == null) {
			return null;
		}

		BCcCarModelOptionEO carModelOptionEO =
				aCarModelOptionAssignableEO == null ? carModelDAO.getCarModelOption(aCarModelOptionId, LockMode.NONE) : null;

		S carModelOptionAssignableTransactionEO = aCarModelOptionAssignableTransactionCreateStrategy.getNewCarModelOptionAssignableTransaction();

		carModelOptionAssignableTransactionEO.setCarModelOptionAssignableEntity(aCarModelOptionAssignableEO);
		carModelOptionAssignableTransactionEO.setCarModelOption(carModelOptionEO);
		carModelOptionAssignableTransactionEO.setTransaction(aTransactionEO);
		carModelOptionAssignableTransactionEO.setSelected(aIsSelected);
		carModelOptionAssignableTransactionEO.setDiscount(aDiscount);
		carModelOptionAssignableTransactionEO.setDiscountAmount(aDiscountAmount);
		carModelOptionAssignableTransactionEO.setDeleted(aIsDeleted);
		carModelOptionAssignableTransactionEO.setOriginalChangeDate(
				aCarModelOptionAssignableEO != null ? aCarModelOptionAssignableEO.getChangeDate() : null);

		aCarModelOptionAssignableTransactionCreateStrategy.fillContext(
				carModelOptionAssignableTransactionEO,
				aCarModelOptionAssignableEO == null);

		aCarModelOptionAssignableTransactionCreateStrategy.insertCarModelOptionAssignableTransaction(carModelOptionAssignableTransactionEO);
		carModelDAO.flush();

		return carModelOptionAssignableTransactionEO;
	}
}
