package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelVersionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCcgdCarModelVersionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelVersionAssignableEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelVersionAssignableTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcCarModelVersionAssignmentTOResolver}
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
 * @date 12/3/2021 12:28 AM
 */
@Service
public class BCcCarModelVersionAssignmentTOResolver extends BCcCommonTOResolver implements BCiCarModelVersionAssignmentTOResolver {

	@Autowired
	private BCcCarModelVersionAssignmentTOHelper carModelVersionAssignmentTOHelper;

	@Override
	public BCiCarModelVersionAssignmentDetailOTO getProtocolRequestCarModelVersionAssignmentDetail(
			Supplier<BCcTransactionEO> aTransactionCreator,
			BCiCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			Integer aCarModelVersionCount,
			Integer aCarModelCount,
			Integer aSelectedCarModelVersionCount,
			BCnPermissionLevel aCarModelVersionAssignmentDataViewingPermissionLevel,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel) {

		BCcTransactionEO transactionEO = null;
		if (BCnPermissionLevel.ENABLED.equals(aCarModelVersionAssignmentModificationPermissionLevel)) {
			transactionEO = aTransactionCreator.get();
		}

		BCiCarModelVersionAssignmentSummaryDataOTO carModelVersionAssignmentSummaryDataOTO = carModelVersionAssignmentTOHelper.fillCarModelVersionAssignmentSummaryDataOTO(
				new BCcgdCarModelVersionAssignmentSummaryDataOTO(),
				aSelectedCarModelVersionCount);

		BCiCarModelVersionAssignmentDetailOTO carModelVersionAssignmentDetailOTO = carModelVersionAssignmentTOHelper.fillCarModelVersionAssignmentDetailOTO(
				new BCcgdCarModelVersionAssignmentDetailOTO(),
				transactionEO != null ? transactionEO.getTransactionId() : null,
				aCarModelEO,
				aCarModelVersionCount,
				aCarModelCount,
				aExternalCarLineEO,
				carModelVersionAssignmentSummaryDataOTO,
				aCarModelVersionAssignmentModificationPermissionLevel,
				aCarModelVersionAssignmentModificationPermissionLevel);

		return carModelVersionAssignmentDetailOTO;
	}

	@Override
	public BCiCarModelVersionAssignmentBrowseViewOTO resolveCarModelVersionAssignmentBrowseView(
			List<BCiCarModelVersionAssignmentFlatItemOTO> aCarModelVersionAssignmentList,
			Long aCarModelVersionAssignmentCount,
			BCiCarModelVersionAssignmentFlatItemOTO aProtocolCarModelVersionAssignmentSummaryItemOTO,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aCarModelVersionListExportPermissionLevel) {

		List<BCiCarModelVersionAssignmentItemOTO> carModelVersionAssignmentItemList = aCarModelVersionAssignmentList.stream()
				.map(carModelVersionAssignmentFlatItemOTO -> convertCarModelVersionAssignmentItem(
						false,
						carModelVersionAssignmentFlatItemOTO,
						aCarModelVersionAssignmentModificationPermissionLevel))
				.collect(Collectors.toList());

		BCiCarModelVersionAssignmentItemOTO summaryCarModelVersionAssignmentItemOTO = convertCarModelVersionAssignmentItem(
				true,
				aProtocolCarModelVersionAssignmentSummaryItemOTO,
				BCnPermissionLevel.HIDDEN);

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = carModelVersionAssignmentTOHelper.fillCarModelVersionAssignmentBrowseViewOTO(
				new BCcgdCarModelVersionAssignmentBrowseViewOTO(),
				carModelVersionAssignmentItemList,
				summaryCarModelVersionAssignmentItemOTO,
				aCarModelVersionAssignmentCount,
				aCarModelVersionListExportPermissionLevel);

		return carModelVersionAssignmentBrowseViewOTO;
	}

	@Override
	public void modifyDefaultCarModelVersionAssignmentFilter(
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfigurationOTO.getSimpleCriteria();

		BCcFilterBinaryCondition<BCnCarModelAttributeState> condition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.STATE,
				BCnComparisonOperator.EQUALS,
				BCnCarModelAttributeState.CLOSED);
		condition.setNegation(true);
		logicalNode.getChildList().add(condition);
	}

	@Override
	public Set<String> createCarModelVersionAssignmentGridExcludedFieldNameSet(BCiCarModelEO aCarModelEO) {

		Set<String> excludedFieldNameSet = new HashSet<>();
		if (BCnCarModelDefinitionType.FCA.equals(aCarModelEO.getCarModelDefinitionType())) {
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_DESIGN_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COUNTRY_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CUSTOMER_SEGMENT_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_YEAR_CODE);
		}
		else if (BCnCarModelDefinitionType.PSA.equals(aCarModelEO.getCarModelDefinitionType())) {
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_SERIE_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE);
		}
		return excludedFieldNameSet;
	}

	@Override
	public BCiCarModelVersionAssignmentModificationResultOTO resolveCarModelVersionAssignmentModificationResult(
			BCiCarModelVersionAssignmentFlatItemOTO aCarModelVersionAssignmentFlatItemOTO,
			BCiCarModelVersionAssignmentFlatItemOTO aProtocolCarModelVersionAssignmentSummaryItemOTO,
			Integer aProtocolCarModelVersionCount,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel) {

		BCiCarModelVersionAssignmentItemOTO carModelVersionAssignmentItemOTO = convertCarModelVersionAssignmentItem(
				false,
				aCarModelVersionAssignmentFlatItemOTO,
				aCarModelVersionAssignmentModificationPermissionLevel);

		BCiCarModelVersionAssignmentSummaryDataOTO carModelVersionAssignmentSummaryDataOTO = carModelVersionAssignmentTOHelper.fillCarModelVersionAssignmentSummaryDataOTO(
				new BCcgdCarModelVersionAssignmentSummaryDataOTO(),
				aProtocolCarModelVersionCount);

		BCiCarModelVersionAssignmentItemOTO summaryCarModelVersionAssignmentItemOTO = convertCarModelVersionAssignmentItem(
				true,
				aProtocolCarModelVersionAssignmentSummaryItemOTO,
				BCnPermissionLevel.HIDDEN);

		BCiCarModelVersionAssignmentModificationResultOTO carModelVersionAssignmentModificationResultOTO = carModelVersionAssignmentTOHelper.fillCarModelVersionAssignmentModificationResultOTO(
				new BCcgdCarModelVersionAssignmentModificationResultOTO(),
				aIsSuccess,
				aMessageOTO,
				carModelVersionAssignmentItemOTO,
				carModelVersionAssignmentSummaryDataOTO,
				summaryCarModelVersionAssignmentItemOTO);
		return carModelVersionAssignmentModificationResultOTO;
	}

	private BCiCarModelVersionAssignmentItemOTO convertCarModelVersionAssignmentItem(
			boolean aIsSummaryItem,
			BCiCarModelVersionAssignmentFlatItemOTO aCarModelVersionAssignmentFlatItemOTO,
			BCnPermissionLevel aProtocolCarModelVersionAssignmentModificationPermissionLevel) {

		if (aCarModelVersionAssignmentFlatItemOTO == null) {
			return null;
		}

		Boolean isSelected = aCarModelVersionAssignmentFlatItemOTO.getIsSelected();
		BCiBooleanCellValueOTO isSelectedOTO = (BCigdBooleanCellValueOTO) carModelVersionAssignmentTOHelper.fillCellValueOTO(
				new BCcgdBooleanCellValueOTO(),
				isSelected,
				null,
				!aIsSummaryItem && BCsObjectUtils.objectsEqual(
						aCarModelVersionAssignmentFlatItemOTO.getOriginalIsSelected(),
						aCarModelVersionAssignmentFlatItemOTO.getModifiedIsSelected()),
				aCarModelVersionAssignmentFlatItemOTO.getIsSelectedChangeDate(),
				aProtocolCarModelVersionAssignmentModificationPermissionLevel);

		BCnPermissionLevel carCountModificationPermission = aProtocolCarModelVersionAssignmentModificationPermissionLevel;
		if (BCnPermissionLevel.ENABLED.equals(aProtocolCarModelVersionAssignmentModificationPermissionLevel)
				&& !Boolean.TRUE.equals(isSelected)) {
			carCountModificationPermission = BCnPermissionLevel.DISABLED;
		}

		BCiIntegerCellValueOTO carCountOTO = carModelVersionAssignmentTOHelper.fillIntegerCellValueOTO(
				new BCcgdIntegerCellValueOTO(),
				aCarModelVersionAssignmentFlatItemOTO.getCarCount(),
				null,
				!aIsSummaryItem && BCsObjectUtils.objectsEqual(
						aCarModelVersionAssignmentFlatItemOTO.getOriginalCarCount(),
						aCarModelVersionAssignmentFlatItemOTO.getModifiedCarCount()),
				BCsCommonConsts.MINIMAL_CAR_MODEL_VERSION_ASSIGNMENT_CAR_COUNT,
				null,
				aCarModelVersionAssignmentFlatItemOTO.getCarCountChangeDate(),
				carCountModificationPermission);

		BCiCarModelVersionAssignmentItemOTO carModelVersionAssignmentItemOTO = carModelVersionAssignmentTOHelper.fillCarModelVersionAssignmentItemOTO(
				new BCcgdCarModelVersionAssignmentItemOTO(),
				aCarModelVersionAssignmentFlatItemOTO,
				isSelectedOTO,
				carCountOTO);

		return carModelVersionAssignmentItemOTO;
	}

	@Override
	public Integer resolveCarModelVersionCount(Function<BCigdDataFilterITO<?>, Long> aCarModelVersionItemCountFunction) {

		BCcFilterBinaryCondition<Boolean> condition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED,
				BCnComparisonOperator.EQUALS,
				true);
		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter(condition);

		Long count = aCarModelVersionItemCountFunction.apply(filter);

		return BCsCommonUtils.coalesce(count, 0L).intValue();
	}

	@Override
	public <T extends BCiCarModelVersionAssignableEO, S extends BCiCarModelVersionAssignableTransactionEO<T>> void modifyCarModelVersionCount(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelVersionId,
			BCcTransactionEO aTransactionEO,
			Boolean aIsSelected,
			Integer aCarCount,
			Long aChangeTimestamp,
			T aCarModelVersionAssignableEO,
			S aCarModelVersionAssignableTransactionEO,
			BCiCarModelVersionAssignableTransactionCreateStrategy<S> aCarModelVersionAssignableTransactionCreateStrategy,
			Consumer<S> aDeleteFunction) {

		Boolean isSelected;
		Integer carCount;
		boolean isDeleted = false;
		if (aIsSelected != null) {
			isSelected = aIsSelected;
			if (isSelected) {
				carCount = 0;
			}
			else {
				carCount = null;
				isSelected = null;
				isDeleted = true;
			}
		}
		else if (aCarCount != null) {
			carCount = aCarCount;
			isSelected = true;

			if ((aCarModelVersionAssignableTransactionEO != null && !aCarModelVersionAssignableTransactionEO.getSelected())
					|| (aCarModelVersionAssignableTransactionEO == null && aCarModelVersionAssignableEO != null
					&& !aCarModelVersionAssignableEO.getSelected())
					|| (aCarModelVersionAssignableTransactionEO == null && aCarModelVersionAssignableEO == null)) {
				throw new IllegalStateException("Car count can not be modified if selected is false!");
			}
		}
		else {
			carCount = null;
			isSelected = null;
			isDeleted = true;
		}

		if (aCarModelVersionAssignableTransactionEO == null) {
			createCarModelVersionAssignableTransaction(
					aCarModelVersionAssignableEO,
					aCarModelVersionId,
					aTransactionEO,
					isSelected,
					carCount,
					isDeleted,
					aCarModelVersionAssignableTransactionCreateStrategy);
		}
		else {
			if (isDeleted && aCarModelVersionAssignableTransactionEO.getCarModelVersionAssignableEntity() == null) {
				aDeleteFunction.accept(aCarModelVersionAssignableTransactionEO);
			}
			else {
				aCarModelVersionAssignableTransactionEO.setOriginalChangeTimestamp(aChangeTimestamp);
				aCarModelVersionAssignableTransactionEO.setSelected(isSelected);
				aCarModelVersionAssignableTransactionEO.setCarCount(carCount);
				aCarModelVersionAssignableTransactionEO.setDeleted(isDeleted);
			}
		}
	}

	@Override
	public <T extends BCiCarModelVersionAssignableEO, S extends BCiCarModelVersionAssignableTransactionEO<T>> S createCarModelVersionAssignableTransaction(
			T aCarModelVersionAssignableEO,
			BCcDataId aCarModelVersionId,
			BCcTransactionEO aTransactionEO,
			Boolean aIsSelected,
			Integer aCarCount,
			boolean aIsDeleted,
			BCiCarModelVersionAssignableTransactionCreateStrategy<S> aCarModelVersionAssignableTransactionCreateStrategy) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		if (aIsDeleted && aCarModelVersionAssignableEO == null) {
			return null;
		}

		BCcCarModelVersionEO carModelVersionEO =
				aCarModelVersionAssignableEO == null ? carModelDAO.getCarModelVersion(aCarModelVersionId, LockMode.NONE) : null;

		S carModelVersionAssignableTransactionEO = aCarModelVersionAssignableTransactionCreateStrategy.getNewCarModelVersionAssignableTransaction();

		carModelVersionAssignableTransactionEO.setCarModelVersion(carModelVersionEO);
		carModelVersionAssignableTransactionEO.setCarModelVersionAssignableEntity(aCarModelVersionAssignableEO);
		carModelVersionAssignableTransactionEO.setTransaction(aTransactionEO);
		carModelVersionAssignableTransactionEO.setSelected(aIsSelected);
		carModelVersionAssignableTransactionEO.setCarCount(aCarCount);
		carModelVersionAssignableTransactionEO.setDeleted(aIsDeleted);
		carModelVersionAssignableTransactionEO.setOriginalChangeDate(
				aCarModelVersionAssignableEO != null ? aCarModelVersionAssignableEO.getChangeDate() : null);

		aCarModelVersionAssignableTransactionCreateStrategy.fillContext(
				carModelVersionAssignableTransactionEO,
				aCarModelVersionAssignableEO == null);

		aCarModelVersionAssignableTransactionCreateStrategy.insertCarModelVersionAssignableTransaction(carModelVersionAssignableTransactionEO);
		carModelDAO.flush();

		return carModelVersionAssignableTransactionEO;

	}

	@Override
	public <T extends BCiOutputDataObject, S extends BCigdCarModelVersionAssignmentCommitResultOTO<T>, R extends BCiCarModelVersionEffectiveData> S executeCarModelVersionAssignmentAfterCommit(
			BCiSessionUser aSessionUser,
			T aModificationResultOTO,
			S aCarModelVersionAssignmentResultOTO,
			BCiCarModelEO aCarModelEO,
			boolean aIsCarCountRequired,
			Integer aCarModelCarCount,
			Collection<R> aCarModelVersionEffectiveDataList,
			BiConsumer<T, Integer> aCarModelCarCountUpdater,
			BiConsumer<R, Integer> aCarModelVersionCarCountUpdater,
			boolean aForceUpdate) {

		int totalCarCount = 0;
		boolean anyFilledCarCount = false;
		boolean anyUnfilledCarCount = false;
		for (R carModelVersionEffectiveData : aCarModelVersionEffectiveDataList) {
			totalCarCount = BCsCommonUtils.sumIntegers(totalCarCount, carModelVersionEffectiveData.getCarCount());
			if (Boolean.TRUE.equals(carModelVersionEffectiveData.isSelected())) {
				anyFilledCarCount = true;
			}
			else {
				anyUnfilledCarCount = true;
			}
		}

		boolean isSuccess = true;
		boolean isForceUpdatePossible = false;
		BCiMessageOTO messageOTO = null;

		if (totalCarCount != 0 && aIsCarCountRequired) {
			if (anyUnfilledCarCount) {
				isSuccess = false;
				isForceUpdatePossible = false;
				messageOTO = carModelVersionAssignmentTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.ERROR,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLDISCOUNT_FACADE_UNFILLEDCARCOUNTFORSELECTEDVERSIONS));
			}
		}
		if (messageOTO == null) {

			if (!aForceUpdate) {
				if (totalCarCount == 0 && anyFilledCarCount) {
					isSuccess = false;
					isForceUpdatePossible = true;
					messageOTO = carModelVersionAssignmentTOHelper.fillMessageOTO(
							new BCcgdMessageOTO(),
							BCnMessageType.WARNING,
							BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLDISCOUNT_FACADE_UNFILLEDVERSIONVOLUMEMANUALLY));
				}

				if (messageOTO == null
						&& (aCarModelCarCount == null || totalCarCount != aCarModelCarCount)) {

					isSuccess = false;
					isForceUpdatePossible = true;
					messageOTO = carModelVersionAssignmentTOHelper.fillMessageOTO(
							new BCcgdMessageOTO(),
							BCnMessageType.WARNING,
							BCsLocalizator.getText(
									BCrgPSAFSBundle.PROTOCOLDISCOUNT_FACADE_CARCOUNTNOTMATCH,
									aCarModelEO.getCarModelName()));
				}
			}
			else {
				if (totalCarCount == 0 && anyFilledCarCount) {
					updateCarModelVersionsCarCount(
							aCarModelCarCount,
							false,
							aCarModelVersionEffectiveDataList,
							null,
							aCarModelVersionCarCountUpdater);
				}
				else if (aCarModelCarCount == null || totalCarCount != aCarModelCarCount) {
					aCarModelCarCountUpdater.accept(aModificationResultOTO, totalCarCount);
				}
			}
		}

		return carModelVersionAssignmentTOHelper.fillCarModelVersionAssignmentCommitResultOTO(
				aCarModelVersionAssignmentResultOTO,
				isSuccess,
				isForceUpdatePossible,
				messageOTO,
				aModificationResultOTO);
	}

	@Override
	public <T extends BCiCarModelVersionEffectiveData> void updateCarModelVersionsCarCount(
			Integer aCarModelCarCount,
			boolean aForceUpdate,
			Collection<T> aCarModelVersionEffectiveDataCollection,
			Supplier<T> aDefaultCarModelVersionEffectiveDataSupplier,
			BiConsumer<T, Integer> aCarCountUpdater) {

		Integer totalCarCount = 0;
		boolean selectedVersionExist = false;

		for (T carModelVersionEffectiveData : aCarModelVersionEffectiveDataCollection) {
			if (Boolean.TRUE.equals(carModelVersionEffectiveData.getDeleted())
					|| !Boolean.TRUE.equals(carModelVersionEffectiveData.isSelected())) {
				continue;
			}
			totalCarCount = BCsCommonUtils.sumIntegers(totalCarCount, carModelVersionEffectiveData.getCarCount());
			selectedVersionExist = true;
		}

		if (!aForceUpdate && Objects.equals(totalCarCount, aCarModelCarCount)) {
			return;
		}

		List<T> sortedProtocolCarModelVersionEffectiveDataList;
		if (!selectedVersionExist) {
			if (aDefaultCarModelVersionEffectiveDataSupplier == null) {
				return;
			}
			T defaultCarModelVersionEffectiveData = aDefaultCarModelVersionEffectiveDataSupplier.get();
			if (defaultCarModelVersionEffectiveData == null) {
				return;
			}

			sortedProtocolCarModelVersionEffectiveDataList = List.of(defaultCarModelVersionEffectiveData);
		}
		else {
			sortedProtocolCarModelVersionEffectiveDataList = aCarModelVersionEffectiveDataCollection.stream()
					.filter(pair -> pair.isSelected() != null && pair.isSelected() && !pair.getDeleted())
					.sorted(Comparator.comparing(
							BCiCarModelVersionEffectiveData::getCreateDate,
							Comparator.nullsLast(Comparator.naturalOrder())))
					.collect(Collectors.toList());
		}

		List<Integer> carCountList = sortedProtocolCarModelVersionEffectiveDataList.stream()
				.map(BCiCarModelVersionEffectiveData::getCarCount)
				.collect(Collectors.toList());

		List<Integer> balancedCarCountList = BCsCommonUtils.balanceDistributedValues(aCarModelCarCount, carCountList);

		for (int i = 0; i < sortedProtocolCarModelVersionEffectiveDataList.size(); i++) {
			Integer newCarCount = balancedCarCountList.get(i);
			T protocolCarModelVersionEffectiveData = sortedProtocolCarModelVersionEffectiveDataList.get(i);

			aCarCountUpdater.accept(protocolCarModelVersionEffectiveData, newCarCount);
		}
	}

}