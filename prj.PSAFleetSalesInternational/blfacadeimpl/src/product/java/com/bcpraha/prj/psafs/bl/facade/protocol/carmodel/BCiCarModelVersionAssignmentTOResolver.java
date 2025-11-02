package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelVersionAssignableEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelVersionAssignableTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignmentTOResolver}
 * </p>
 * <p>
 * Description: car model version assignment TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/3/2021 12:25 AM
 */
public interface BCiCarModelVersionAssignmentTOResolver {

	/**
	 * @param aTransactionCreator transaction creator
	 * @param aCarModelEO car mode
	 * @param aExternalCarLineEO external car line
	 * @param aCarModelVersionCount version count
	 * @param aCarModelCount car model count
	 * @param aSelectedCarModelVersionCount selected car model version count
	 * @param aCarModelVersionAssignmentDataViewingPermissionLevel permission
	 * @param aCarModelVersionAssignmentModificationPermissionLevel permission
	 * @return detail
	 */
	BCiCarModelVersionAssignmentDetailOTO getProtocolRequestCarModelVersionAssignmentDetail(
			Supplier<BCcTransactionEO> aTransactionCreator,
			BCiCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			Integer aCarModelVersionCount,
			Integer aCarModelCount,
			Integer aSelectedCarModelVersionCount,
			BCnPermissionLevel aCarModelVersionAssignmentDataViewingPermissionLevel,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel);

	/**
	 * Modifies default grid filter
	 *
	 * @param aGridConfigurationOTO grid configuration
	 */
	void modifyDefaultCarModelVersionAssignmentFilter(BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Creates excluded car model version assignment name set
	 *
	 * @param aCarModelEO car model
	 * @return excluded grid field names
	 */
	Set<String> createCarModelVersionAssignmentGridExcludedFieldNameSet(BCiCarModelEO aCarModelEO);

	/**
	 * Resolves car model version assignment browse view
	 *
	 * @param aCarModelVersionAssignmentList assignment list
	 * @param aCarModelVersionAssignmentCount count
	 * @param aProtocolCarModelVersionAssignmentSummaryItemOTO protocol car model version assignment summary item OTO
	 * @param aCarModelVersionAssignmentModificationPermissionLevel modification permission level
	 * @param aCarModelVersionListExportPermissionLevel export permission level
	 * @return car model version assignment browse view
	 */
	BCiCarModelVersionAssignmentBrowseViewOTO resolveCarModelVersionAssignmentBrowseView(
			List<BCiCarModelVersionAssignmentFlatItemOTO> aCarModelVersionAssignmentList,
			Long aCarModelVersionAssignmentCount,
			BCiCarModelVersionAssignmentFlatItemOTO aProtocolCarModelVersionAssignmentSummaryItemOTO,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aCarModelVersionListExportPermissionLevel);

	/**
	 * @param aCarModelVersionAssignmentFlatItemOTO car model version assignment flat item OTO
	 * @param aProtocolCarModelVersionAssignmentSummaryItemOTO protocol car model version assignment summary item OTO
	 * @param aProtocolCarModelVersionCount protocol car model version count
	 * @param aIsSuccess is success
	 * @param aMessageOTO message
	 * @param aCarModelVersionAssignmentModificationPermissionLevel permission level
	 * @return car model version assignment modification result
	 */
	BCiCarModelVersionAssignmentModificationResultOTO resolveCarModelVersionAssignmentModificationResult(
			BCiCarModelVersionAssignmentFlatItemOTO aCarModelVersionAssignmentFlatItemOTO,
			BCiCarModelVersionAssignmentFlatItemOTO aProtocolCarModelVersionAssignmentSummaryItemOTO,
			Integer aProtocolCarModelVersionCount,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel
	);

	/**
	 * @param aCarModelVersionItemCountFunction computing car model version count with given filter
	 * @return car model version count
	 */
	Integer resolveCarModelVersionCount(Function<BCigdDataFilterITO<?>, Long> aCarModelVersionItemCountFunction);

	/**
	 * Modifies car model version count
	 *
	 * @param aSessionUser session user
	 * @param aCarModelVersionId car model version id
	 * @param aTransactionEO transaction EO
	 * @param aIsSelected is selected
	 * @param aCarCount car count
	 * @param aChangeTimestamp change timestamp
	 * @param aCarModelVersionAssignableEO car model version assignable EO
	 * @param aCarModelVersionAssignableTransactionEO car model version assignable transaction EO
	 * @param aCarModelVersionAssignableTransactionCreateStrategy creation strategy
	 * @param aDeleteFunction delete function
	 * @param <T> car model version assignable type
	 * @param <S> car model version assignable transaction type
	 */
	<T extends BCiCarModelVersionAssignableEO, S extends BCiCarModelVersionAssignableTransactionEO<T>> void modifyCarModelVersionCount(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelVersionId,
			BCcTransactionEO aTransactionEO,
			Boolean aIsSelected,
			Integer aCarCount,
			Long aChangeTimestamp,
			T aCarModelVersionAssignableEO,
			S aCarModelVersionAssignableTransactionEO,
			BCiCarModelVersionAssignableTransactionCreateStrategy<S> aCarModelVersionAssignableTransactionCreateStrategy,
			Consumer<S> aDeleteFunction);

	/**
	 * @param aCarModelVersionAssignableEO car model version assignable EO
	 * @param aCarModelVersionId car model version id
	 * @param aTransactionEO transaction EO
	 * @param aIsSelected is selected
	 * @param aCarCount car count
	 * @param aIsDeleted is deleted
	 * @param aCarModelVersionAssignableTransactionCreateStrategy creation strategy
	 * @param <T> car model version assignable type
	 * @param <S> car model version assignable transaction type
	 * @return transaction
	 */
	<T extends BCiCarModelVersionAssignableEO, S extends BCiCarModelVersionAssignableTransactionEO<T>> S createCarModelVersionAssignableTransaction(
			T aCarModelVersionAssignableEO,
			BCcDataId aCarModelVersionId,
			BCcTransactionEO aTransactionEO,
			Boolean aIsSelected,
			Integer aCarCount,
			boolean aIsDeleted,
			BCiCarModelVersionAssignableTransactionCreateStrategy<S> aCarModelVersionAssignableTransactionCreateStrategy);

	/**
	 * @param <T> modification result type
	 * @param <S> commit result type
	 * @param <R> car model version effective data type
	 * @param aSessionUser session user
	 * @param aModificationResultOTO modification result
	 * @param aCarModelVersionAssignmentResultOTO result OTO
	 * @param aCarModelEO car model EO
	 * @param aIsCarCountRequired is car count required
	 * @param aCarModelCarCount car modelc ar count
	 * @param aCarModelVersionEffectiveDataList version effective data list
	 * @param aCarModelCarCountUpdater car model car count updater (total)
	 * @param aCarModelVersionCarCountUpdater car model version car count updater
	 * @param aForceUpdate force update
	 * @return commit result
	 */
	<T extends BCiOutputDataObject, S extends BCigdCarModelVersionAssignmentCommitResultOTO<T>, R extends BCiCarModelVersionEffectiveData> S executeCarModelVersionAssignmentAfterCommit(
			BCiSessionUser aSessionUser,
			T aModificationResultOTO,
			S aCarModelVersionAssignmentResultOTO,
			BCiCarModelEO aCarModelEO,
			boolean aIsCarCountRequired,
			Integer aCarModelCarCount,
			Collection<R> aCarModelVersionEffectiveDataList,
			BiConsumer<T, Integer> aCarModelCarCountUpdater,
			BiConsumer<R, Integer> aCarModelVersionCarCountUpdater,
			boolean aForceUpdate);

	/**
	 * Update car model versions car count
	 *
	 * @param <T> car model version effective data type
	 * @param aCarModelCarCount car model car count (total)
	 * @param aForceUpdate force update
	 * @param aCarModelVersionEffectiveDataList version effective data list
	 * @param aDefaultCarModelVersionEffectiveDataSupplier default version supplier
	 * @param aCarCountUpdater car model version car count updater
	 */
	<T extends BCiCarModelVersionEffectiveData> void updateCarModelVersionsCarCount(
			Integer aCarModelCarCount, boolean aForceUpdate, Collection<T> aCarModelVersionEffectiveDataList,
			Supplier<T> aDefaultCarModelVersionEffectiveDataSupplier,
			BiConsumer<T, Integer> aCarCountUpdater);

	interface BCiCarModelVersionAssignableTransactionCreateStrategy<T extends BCiCarModelVersionAssignableTransactionEO<?>> {

		/**
		 * @return create new instance
		 */
		T getNewCarModelVersionAssignableTransaction();

		/**
		 * Fill context
		 *
		 * @param aCarModelVersionAssignableTransactionEO transaction EO
		 * @param aIsContextSupported if false context should be null
		 */
		void fillContext(T aCarModelVersionAssignableTransactionEO, boolean aIsContextSupported);

		/**
		 * Insert
		 *
		 * @param aCarModelVersionAssignableTransactionEO car model version assignable transaction EO
		 * @return inserted EO
		 */
		T insertCarModelVersionAssignableTransaction(T aCarModelVersionAssignableTransactionEO);

	}

	interface BCiCarModelVersionEffectiveData {

		/**
		 * @return is selected
		 */
		Boolean isSelected();

		/**
		 * @return is deleted
		 */
		Boolean getDeleted();

		/**
		 * @return car count
		 */
		Integer getCarCount();

		/**
		 * @return create date
		 */
		Date getCreateDate();
	}

}
