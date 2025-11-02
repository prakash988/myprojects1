package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerContractConditionCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLcdvCodeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcExternalDialogImportService}
 * </p>
 * <p>
 * Description: The external DIALOG support service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.06.2019 21:12
 */
@Service
public class BCcExternalDialogImportService implements BCiExternalDialogImportService {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiCustomerContractConditionCoreService customerContractConditionCoreService;

	@Override
	public BCiCustomerContractCarModelBonusesDuplicationSettings getCustomerContractCarModelBonusesDuplicationSettings(BCcDataId aMandantId) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMandantId);

		Date startChangeDate = systemConfigurationEO.getLastDialogImportAt();
		Date endChangeDate = BCsDateTimeUtils.createCurrentDate();

		systemConfigurationEO.setLastDialogImportAt(endChangeDate);

		Date contractPeriodValidSinceStartDate = systemConfigurationEO.getProfleetsApplicationExportSince();

		BCiCustomerContractCarModelBonusesDuplicationSettings customerContractCarModelBonusesDuplicationSettings = new BCcCustomerContractCarModelBonusesDuplicationSettings(
				contractPeriodValidSinceStartDate,
				null,
				startChangeDate,
				endChangeDate);

		return customerContractCarModelBonusesDuplicationSettings;
	}

	@Override
	public Map<String, Map<BCcDataId, List<BCcDataId>>> updateExternalCarModelVersionLcdvCodes(
			BCcDataId aMandantId,
			Date aStartChangeDate,
			Date aEndChangeDate,
			List<String> aMessageList) {

		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandantId);

		Map<String, List<String>> lcdvCodeMap = carDAO.getExternalCarModelVersionMap(aMandantId, aStartChangeDate, aEndChangeDate);

		Map<String, Map<BCcDataId, List<BCcDataId>>> externalCarModelVersionCarModelIdMap = new HashMap<>();
		for (Map.Entry<String, List<String>> lcdvCodeEntry : lcdvCodeMap.entrySet()) {
			String carModelVersionName = lcdvCodeEntry.getKey();

			boolean newLcdvCodeAdded = false;
			for (String lcdvCode : lcdvCodeEntry.getValue()) {
				List<BCcExternalCarLcdvCodeEO> externalCarLcdvCodeList = carDAO.getExternalCarLcdvCodeList(
						aMandantId,
						carModelVersionName,
						lcdvCode);

				if (externalCarLcdvCodeList.size() > 1) {
					throw new IllegalStateException(
							"More than one BCcExternalCarLcdvCodeEO exist for mandant[" + aMandantId + "], carModelVersionName[" + carModelVersionName
									+ "] and lcdvCode[" + lcdvCode + "]!");
				}

				if (externalCarLcdvCodeList.isEmpty()) {
					BCcExternalCarLcdvCodeEO externalCarLcdvCodeEO = new BCcExternalCarLcdvCodeEO();
					externalCarLcdvCodeEO.setMandant(mandantEO);
					externalCarLcdvCodeEO.setCarModelVersionName(carModelVersionName);
					externalCarLcdvCodeEO.setLcdvCode(lcdvCode);

					carDAO.insertExternalCarLcdvCode(externalCarLcdvCodeEO);
					newLcdvCodeAdded = true;
				}
			}

			if (newLcdvCodeAdded) {
				carDAO.flush();
				List<BCcExternalCarLcdvCodeEO> externalCarLcdvCodeList = carDAO.getExternalCarLcdvCodeList(aMandantId, carModelVersionName, null);

				if (externalCarLcdvCodeList.size() > 1) {
					Set<String> similarLcdvCodeSet = externalCarLcdvCodeList.stream().map(BCcExternalCarLcdvCodeEO::getLcdvCode).collect(Collectors.toSet());
					List<BCcCarModelEO> similarCarModelList = carDAO.getCarModelList(aMandantId, BCnCarModelType.IMPORT, similarLcdvCodeSet);
					if (similarCarModelList.size() > 1) {

						Map<BCcDataId, List<BCcDataId>> carModelSetMap = similarCarModelList.stream()
								.map(BCcCarModelEO::getCarModelSetItemCollection)
								.flatMap(Collection::stream)
								.collect(Collectors.groupingBy(
										aCarModelSetItemEO -> aCarModelSetItemEO.getCarModelSet().getCarModelSetId(),
										Collectors.mapping(aCarModelSetItemEO -> aCarModelSetItemEO.getCarModel().getCarModelId(), Collectors.toList())));

						externalCarModelVersionCarModelIdMap.put(carModelVersionName, carModelSetMap);
					}
				}
			}
		}

		return externalCarModelVersionCarModelIdMap;
	}

	@Override
	public Map<String, Set<BCcDataId>> duplicateCustomerContractCarModelBonusesByExternalCarModelVersionChanges(
			BCcDataId aMandantId,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			Map<String, Map<BCcDataId, List<BCcDataId>>> aExternalCarModelVersionCarModelIdMap,
			List<String> aMessageList) {

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Map<String, Set<BCcDataId>> processedCustomerContractPeriodMap = new HashMap<>();

		for (Map.Entry<String, Map<BCcDataId, List<BCcDataId>>> carModelIdMapEntry : aExternalCarModelVersionCarModelIdMap.entrySet()) {
			Map<BCcDataId, List<BCcDataId>> similarCarModelMap = carModelIdMapEntry.getValue();

			Set<BCcDataId> customerContractPeriodSet = new HashSet<>();
			for (Map.Entry<BCcDataId, List<BCcDataId>> carModelIdListEntry : similarCarModelMap.entrySet()) {
				BCcDataId carModelSetId = carModelIdListEntry.getKey();
				List<BCcDataId> carModelIdList = carModelIdListEntry.getValue();
				if (carModelIdList.size() < 2) {
					continue;
				}

				List<BCcCustomerContractPeriodEO> customerContractPeriodList = customerDAO.getCustomerContractPeriodList(
						carModelSetId,
						carModelIdList,
						aContractPeriodValidSinceStartDate,
						aContractPeriodValidSinceEndDate,
						BCnCustomerContractState.ACTIVE,
						BCnCustomerContractState.EXPIRED);

				for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodList) {
					customerContractPeriodSet.add(customerContractPeriodEO.getCustomerContractPeriodId());

					List<String> messageList = customerContractConditionCoreService.duplicateCustomerContractCarModelBonuses(
							customerContractPeriodEO.getCustomerContractPeriodId(),
							carModelIdList);
					if (!messageList.isEmpty()) {
						aMessageList.addAll(messageList);
					}
				}
			}

			if (!customerContractPeriodSet.isEmpty()) {
				processedCustomerContractPeriodMap.put(carModelIdMapEntry.getKey(), customerContractPeriodSet);
			}
		}

		return processedCustomerContractPeriodMap;
	}

	@Override
	public void duplicateCustomerContractCarModelBonusesByCustomerContractPeriodChanges(
			BCcDataId aMandantId,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			Date aStartChangeDate,
			Date aEndChangeDate,
			Map<String, Set<BCcDataId>> aProcessedCustomerContractPeriodIdMap,
			List<String> aMessageList) {

		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCarModelEO> carModelListInSimilarCollection = carDAO.getCarModelListInSimilarCollection(aMandantId, 2);

		AtomicInteger counter = new AtomicInteger();
		Collection<List<BCcDataId>> carModelIdGroupCollection = carModelListInSimilarCollection.stream()
				.map(BCcCarModelEO::getCarModelId)
				.collect(Collectors.groupingBy(e -> counter.getAndIncrement() / 500))
				.values();

		Set<BCcCustomerContractPeriodEO> customerContractPeriodSet = carModelIdGroupCollection.stream()
				.flatMap(e -> customerDAO.getCustomerContractPeriodList(
						aMandantId,
						BCnCarModelType.IMPORT,
						aContractPeriodValidSinceStartDate,
						aContractPeriodValidSinceEndDate,
						aStartChangeDate,
						aEndChangeDate,
						e,
						BCnCustomerContractState.ACTIVE,
						BCnCustomerContractState.EXPIRED).stream())
				.collect(Collectors.toSet());

		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodSet) {

			BCcCarModelSetEO carModelSetEO = customerContractPeriodEO.getCustomerContractCondition().getCarModelSet();
			BCcDataId carModelSetId = carModelSetEO.getCarModelSetId();

			Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = new ArrayList<>(customerContractPeriodEO.getCustomerContractCarModelBonusCollection());

			for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {

				BCcCarModelEO carModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel();
				if (!carModelEO.isSpecificCarModel()) {
					continue;
				}
				String lcdvCode = carModelEO.getLcdvCode();
				List<BCcExternalCarLcdvCodeEO> externalCarLcdvCodeList = carDAO.getExternalCarLcdvCodeList(aMandantId, null, lcdvCode);

				if (!externalCarLcdvCodeList.isEmpty()) {
					BCcExternalCarLcdvCodeEO externalCarLcdvCodeEO = externalCarLcdvCodeList.get(0);
					String carModelVersionName = externalCarLcdvCodeEO.getCarModelVersionName();

					if (externalCarLcdvCodeList.size() > 1) {

						Map<String, List<BCcCarModelEO>> carModelMap = externalCarLcdvCodeList.stream()
								.collect(Collectors.toMap(BCcExternalCarLcdvCodeEO::getCarModelVersionName, aExternalCarLcdvCodeEO -> {

									String carModelVersionName1 = aExternalCarLcdvCodeEO.getCarModelVersionName();

									List<BCcExternalCarLcdvCodeEO> similarExternalCarLcdvCodeList = carDAO.getExternalCarLcdvCodeList(
											aMandantId,
											carModelVersionName1,
											null);

									Set<String> similarLcdvCodeSet = similarExternalCarLcdvCodeList.stream()
											.map(BCcExternalCarLcdvCodeEO::getLcdvCode)
											.collect(Collectors.toSet());

									return carDAO.getCarModelList(carModelSetId, similarLcdvCodeSet);
								}));

						List<BCcCarModelEO> theBiggestCarModelList = Collections.emptyList();
						boolean isSubGroup = true;
						for (Map.Entry<String, List<BCcCarModelEO>> carModelListEntry : carModelMap.entrySet()) {

							List<BCcCarModelEO> carModelList = carModelListEntry.getValue();
							if (theBiggestCarModelList.size() < carModelList.size()) {
								carModelVersionName = carModelListEntry.getKey();
								List<BCcCarModelEO> helpingList = theBiggestCarModelList;
								theBiggestCarModelList = carModelList;
								carModelList = helpingList;
							}
							isSubGroup = theBiggestCarModelList.containsAll(carModelList);
							if (!isSubGroup) {
								aMessageList.add("The LCDV code [" + lcdvCode + "] for mandant [" + aMandantId
										+ "] exists in more incompatible groups (BCcExternalCarLcdvCodeEO)!");
								break;
							}
						}
						if (!isSubGroup) {
							continue;
						}
					}

					Set<BCcDataId> updatedCustomerContractPeriodIdList = aProcessedCustomerContractPeriodIdMap.getOrDefault(
							carModelVersionName,
							Collections.emptySet());
					if (updatedCustomerContractPeriodIdList.contains(customerContractPeriodEO.getCustomerContractPeriodId())) {
						continue;
					}

					List<BCcExternalCarLcdvCodeEO> similarExternalCarLcdvCodeList = carDAO.getExternalCarLcdvCodeList(
							aMandantId,
							carModelVersionName,
							null);

					Set<String> similarLcdvCodeSet = similarExternalCarLcdvCodeList.stream()
							.map(BCcExternalCarLcdvCodeEO::getLcdvCode)
							.collect(Collectors.toSet());
					List<BCcCarModelEO> similarCarModelList = carDAO.getCarModelList(carModelSetId, similarLcdvCodeSet);
					if (similarCarModelList.size() > 1) {

						List<BCcDataId> carModelIdList = similarCarModelList.stream().map(BCcCarModelEO::getCarModelId).collect(Collectors.toList());
						List<String> messageList = customerContractConditionCoreService.duplicateCustomerContractCarModelBonuses(
								customerContractPeriodEO.getCustomerContractPeriodId(),
								carModelIdList);
						if (!messageList.isEmpty()) {
							aMessageList.addAll(messageList);
						}
					}
				}
			}
		}
	}

	public static class BCcCustomerContractCarModelBonusesDuplicationSettings
			implements BCiCustomerContractCarModelBonusesDuplicationSettings {

		private final Date contractPeriodValidSinceStartDate;
		private final Date contractPeriodValidSinceEndDate;
		private final Date startChangeDate;
		private final Date endChangeDate;

		/**
		 * @param aContractPeriodValidSinceStartDate ContractPeriodValidSinceStartDate
		 * @param aContractPeriodValidSinceEndDate ContractPeriodValidSinceEndDate
		 * @param aStartChangeDate StartChangeDate
		 * @param aEndChangeDate EndChangeDate
		 */
		public BCcCustomerContractCarModelBonusesDuplicationSettings(
				Date aContractPeriodValidSinceStartDate,
				Date aContractPeriodValidSinceEndDate,
				Date aStartChangeDate,
				Date aEndChangeDate) {

			contractPeriodValidSinceStartDate = aContractPeriodValidSinceStartDate;
			contractPeriodValidSinceEndDate = aContractPeriodValidSinceEndDate;
			startChangeDate = aStartChangeDate;
			endChangeDate = aEndChangeDate;
		}

		@Override
		public Date getContractPeriodValidSinceStartDate() {
			return contractPeriodValidSinceStartDate;
		}

		@Override
		public Date getContractPeriodValidSinceEndDate() {
			return contractPeriodValidSinceEndDate;
		}

		@Override
		public Date getStartChangeDate() {
			return startChangeDate;
		}

		@Override
		public Date getEndChangeDate() {
			return endChangeDate;
		}
	}

}
