package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelOptionAssignableEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelOptionAssignableTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCiCarModelOptionAssignmentTOResolver}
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
 * @date 26.11.2021 12:23
 */
public interface BCiCarModelOptionAssignmentTOResolver {

	/**
	 * @param aTransactionCreator transaction creator
	 * @param aCarModelEO car mode
	 * @param aExternalCarLineEO external car line
	 * @param aDiscountType discount type
	 * @param aDiscount discount
	 * @param aDiscountAmount discount amount
	 * @param aCurrencySymbol currency symbol
	 * @param aCarModelOptionCount option count
	 * @param aCarModelOptionWithDiscountCount option count with discount
	 * @param aCarModelOptionAssignmentDataViewingPermissionLevel permission
	 * @param aCarModelOptionAssignmentModificationPermissionLevel permission
	 * @return detail
	 */
	BCiCarModelOptionAssignmentDetailOTO getCarModelOptionAssignmentDetail(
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
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel);

	/**
	 * Resolves car model option assignment browse view
	 *
	 * @param aCarModelOptionAssignmentList assignment list
	 * @param aCarModelOptionAssignmentCount count
	 * @param aCarModelOptionAssignmentModificationPermissionLevel modification permission level
	 * @param aCarModelOptionListExportPermissionLevel export permission level
	 * @return car model option assignment browse view
	 */
	BCiCarModelOptionAssignmentBrowseViewOTO resolveCarModelOptionAssignmentBrowseView(
			List<BCiCarModelOptionAssignmentFlatItemOTO> aCarModelOptionAssignmentList,
			Long aCarModelOptionAssignmentCount,
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aCarModelOptionListExportPermissionLevel);

	/**
	 * @param aCarModelOptionAssignmentFlatItemOTO car model option assignment flat item OTO
	 * @param aProtocolCarModelOptionCount protocol car model option count
	 * @param aIsSuccess is success
	 * @param aMessageOTO message
	 * @param aCarModelOptionAssignmentModificationPermissionLevel permission level
	 * @return car model option assignment modification result
	 */
	BCiCarModelOptionAssignmentModificationResultOTO resolveCarModelOptionAssignmentModificationResult(
			BCiCarModelOptionAssignmentFlatItemOTO aCarModelOptionAssignmentFlatItemOTO,
			Integer aProtocolCarModelOptionCount,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel
	);

	/**
	 * @param aCarModelOptionItemCountFunction computing car model option count with given filter
	 * @return car model option count
	 */
	Integer resolveCarModelOptionCount(Function<BCigdDataFilterITO<?>, Long> aCarModelOptionItemCountFunction);

	/**
	 * Modifies car model option count
	 *
	 * @param <T> car model option assignable type
	 * @param <S> car model option assignable transaction type
	 * @param aSessionUser session user
	 * @param aCarModelOptionId car model option id
	 * @param aTransactionEO transaction EO
	 * @param aDefaultDiscount the default discount
	 * @param aDefaultDiscountAmount the default discount amount
	 * @param aIsSelected the selected flag
	 * @param aDiscount discount
	 * @param aDiscountAmount discount amount
	 * @param aChangeTimestamp change timestamp
	 * @param aCarModelOptionAssignableEO car model option assignable EO
	 * @param aCarModelOptionAssignableTransactionEO car model option assignable transaction EO
	 * @param aCarModelOptionAssignableTransactionCreateStrategy creation strategy
	 * @param aDeleteFunction delete function
	 */
	<T extends BCiCarModelOptionAssignableEO, S extends BCiCarModelOptionAssignableTransactionEO<T>> void modifyCarModelOptionDiscount(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelOptionId,
			BCcTransactionEO aTransactionEO,
			BigDecimal aDefaultDiscount,
			BigDecimal aDefaultDiscountAmount,
			Boolean aIsSelected, BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp,
			T aCarModelOptionAssignableEO,
			S aCarModelOptionAssignableTransactionEO,
			BCiCarModelOptionAssignableTransactionCreateStrategy<S> aCarModelOptionAssignableTransactionCreateStrategy,
			Consumer<S> aDeleteFunction);

	/**
	 * @param <T> car model option assignable type
	 * @param <S> car model option assignable transaction type
	 * @param aCarModelOptionAssignableEO car model option assignable EO
	 * @param aCarModelOptionId car model option id
	 * @param aTransactionEO transaction EO
	 * @param aIsSelected the selected flag
	 * @param aDiscount discount
	 * @param aDiscountAmount discount amount
	 * @param aIsDeleted is deleted
	 * @param aCarModelOptionAssignableTransactionCreateStrategy creation strategy
	 * @return transaction
	 */
	<T extends BCiCarModelOptionAssignableEO, S extends BCiCarModelOptionAssignableTransactionEO<T>> S createCarModelOptionAssignableTransaction(
			T aCarModelOptionAssignableEO,
			BCcDataId aCarModelOptionId,
			BCcTransactionEO aTransactionEO,
			Boolean aIsSelected, BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			boolean aIsDeleted,
			BCiCarModelOptionAssignableTransactionCreateStrategy<S> aCarModelOptionAssignableTransactionCreateStrategy);

	interface BCiCarModelOptionAssignableTransactionCreateStrategy<T extends BCiCarModelOptionAssignableTransactionEO<?>> {

		/**
		 * @return create new instance
		 */
		T getNewCarModelOptionAssignableTransaction();

		/**
		 * Fill context
		 *
		 * @param aCarModelOptionAssignableTransactionEO transaction EO
		 * @param aIsContextSupported if false context should be null
		 */
		void fillContext(T aCarModelOptionAssignableTransactionEO, boolean aIsContextSupported);

		/**
		 * Insert
		 *
		 * @param aCarModelOptionAssignableTransactionEO car model option assignable transaction EO
		 * @return inserted EO
		 */
		T insertCarModelOptionAssignableTransaction(T aCarModelOptionAssignableTransactionEO);

	}

}
