package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbBonus;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbBonus;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbBonusExportProvider}
 * </p>
 * <p>
 * Description: external ifdb bonus export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/6/2021 10:01 AM
 */
@Service
public class BCcExternalIfdbBonusExportProvider extends BCcExternalIfdbCommonExportProvider<BCiIfdbBonus, BCcExternalBonusEO>
		implements BCiExternalIfdbBonusExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		List<BCcDataId> bonusIdList = bonusDAO.getExternalBonusIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return bonusIdList;
	}

	@Override
	protected BCcExternalBonusEO loadExportedData(BCcDataId aDataId) {
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcExternalBonusEO externalBonusEO = bonusDAO.getExternalBonus(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalBonusEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalBonusEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiCsvSerializer<BCiIfdbBonus> createCsvSerializer() {
		BCiCsvSerializer<BCiIfdbBonus> serializer = super.createCsvSerializer();

		serializer.registerSerializer(Boolean.class, (aValue, aMetadata) -> {
					if (aValue == null) {
						return StringUtils.EMPTY;
					}
					else {
						return aValue ? "Y" : "N";
					}
				}
		);

		return serializer;
	}

	@Override
	protected BCiIfdbBonus convertRecord(
			BCcExternalBonusEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCcBonusEO bonusEO = aDataEO.getBonus();
		BCnBonusType bonusType = bonusEO.getBonusType();
		BCnBonusCalculationType bonusCalculationType = bonusEO.getBonusCalculationType();
		BCnMandant mandant = bonusEO.getMandant().getMandant();

		BCcProtocolEO protocolEO = resolveBonusReferentProtocol(aDataEO, aExportContextHolder.getExternalSystemLogId());

		LinkedList<BCcBonusLevelEO> bonusLevelLinkedList = bonusEO.getBonusLevelCollection().stream()
				.sorted(Comparator.comparing(BCcBonusLevelEO::getVolumeFrom))
				.collect(Collectors.toCollection(LinkedList::new));

		Map<BCnBonusExclusionConditionType, BCcBonusExclusionEO> bonusExclusionMap = bonusEO.getBonusExclusionCollection().stream()
				.collect(Collectors.toMap(BCcBonusExclusionEO::getBonusExclusionConditionType, e -> e));
		BCcBonusExclusionEO customerSubsidiaryBonusExclusionEO = bonusExclusionMap.get(BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY);
		BCcBonusExclusionEO carModelBonusExclusionEO = bonusExclusionMap.get(BCnBonusExclusionConditionType.CAR_MODEL);

		BCcBonusCarUtilizationExclusionEO utilizationBonusExclusionEO = null;
		if (bonusExclusionMap.containsKey(BCnBonusExclusionConditionType.UTILIZATION)) {
			BCcDataId bonusExclusionId = bonusExclusionMap.get(BCnBonusExclusionConditionType.UTILIZATION).getBonusExclusionId();
			utilizationBonusExclusionEO = bonusDAO.getBonusCarUtilizationExclusion(
					bonusExclusionId,
					LockMode.NONE);
		}

		BCcIfdbBonus ifdbBonus = new BCcIfdbBonus();
		ifdbBonus.setProtocolCode(
				protocolEO != null ? protocolEO.getProtocolCode() : null);
		ifdbBonus.setBonusCode(bonusEO.getBonusCode());
		ifdbBonus.setBonusName(bonusEO.getBonusName());
		ifdbBonus.setBonusShortName(bonusEO.getBonusShortName());
		ifdbBonus.setActive(BCnBonusState.ACTIVE.equals(bonusEO.getBonusState()));
		ifdbBonus.setOrderValidSince(BCnReferenceDateType.ORDER.equals(bonusEO.getReferenceDateType()) ? bonusEO.getValidSince() : null);
		ifdbBonus.setOrderValidUntil(BCnReferenceDateType.ORDER.equals(bonusEO.getReferenceDateType()) ? bonusEO.getValidUntil() : null);
		ifdbBonus.setDeliveryValidSince(BCnReferenceDateType.DELIVERY.equals(bonusEO.getReferenceDateType()) ? bonusEO.getValidSince() : null);
		ifdbBonus.setDeliveryValidUntil(BCnReferenceDateType.DELIVERY.equals(bonusEO.getReferenceDateType()) ? bonusEO.getValidUntil() : null);
		ifdbBonus.setRegistrationValidSince(
				BCnReferenceDateType.REGISTRATION.equals(bonusEO.getReferenceDateType()) ? bonusEO.getValidSince() : null);
		ifdbBonus.setRegistrationValidUntil(
				BCnReferenceDateType.REGISTRATION.equals(bonusEO.getReferenceDateType()) ? bonusEO.getValidUntil() : null);

		ifdbBonus.setBonusType(resolveBonusTypeNumber(bonusType));
		ifdbBonus.setTotalTargetVolume(bonusEO.getTotalTargetVolume());
		ifdbBonus.setPricePerCar(bonusEO.getPricePerCar());
		ifdbBonus.setBonusCalculationType(resolveBonusCalculationTypeNumber(bonusCalculationType));

		setBonusLevelValues(ifdbBonus, BCcIfdbBonus::setVolumeFrom1, BCcIfdbBonus::setBonusValue1, bonusLevelLinkedList);
		setBonusLevelValues(ifdbBonus, BCcIfdbBonus::setVolumeFrom2, BCcIfdbBonus::setBonusValue2, bonusLevelLinkedList);
		setBonusLevelValues(ifdbBonus, BCcIfdbBonus::setVolumeFrom3, BCcIfdbBonus::setBonusValue3, bonusLevelLinkedList);
		setBonusLevelValues(ifdbBonus, BCcIfdbBonus::setVolumeFrom4, BCcIfdbBonus::setBonusValue4, bonusLevelLinkedList);
		setBonusLevelValues(ifdbBonus, BCcIfdbBonus::setVolumeFrom5, BCcIfdbBonus::setBonusValue5, bonusLevelLinkedList);
		setBonusLevelValues(ifdbBonus, BCcIfdbBonus::setVolumeFrom6, BCcIfdbBonus::setBonusValue6, bonusLevelLinkedList);

		setExclusionData(
				ifdbBonus,
				customerSubsidiaryBonusExclusionEO,
				BCcIfdbBonus::setCustomerSubsidiaryExclusionValidSince,
				BCcIfdbBonus::setCustomerSubsidiaryExclusionValidUntil,
				BCcIfdbBonus::setCustomerSubsidiaryExclusionType);
		ifdbBonus.setCarUtilizationType(
				utilizationBonusExclusionEO != null ? resolveCarUtilizationTypeNumber(utilizationBonusExclusionEO.getCarUtilizationType()) : null);
		setExclusionData(
				ifdbBonus,
				utilizationBonusExclusionEO,
				BCcIfdbBonus::setUtilizationExclusionValidSince,
				BCcIfdbBonus::setUtilizationExclusionValidUntil,
				BCcIfdbBonus::setUtilizationExclusionType);
		setExclusionData(
				ifdbBonus,
				carModelBonusExclusionEO,
				BCcIfdbBonus::setCarModelExclusionValidSince,
				BCcIfdbBonus::setCarModelExclusionValidUntil,
				BCcIfdbBonus::setCarModelExclusionType);

		/* HPTASK simon.kohout 11.08.2021 17:15 do we need cit/ds conversion?*/
		ifdbBonus.setMandantNumber(resolveMandantNumber(mandant));

		ifdbBonus.setEventType(resolveEventType(aDataEO));
		ifdbBonus.setMandantCode(resolveMandantCode(aExportContextHolder, bonusEO.getMandant().getMandant()));
		ifdbBonus.setMarketCode(resolveMarketCode(aExportContextHolder, bonusEO.getMarketId()));

		return ifdbBonus;
	}

	private String resolveEventType(BCcExternalBonusEO aExternalBonusEO) {

		BCcBonusEO bonusEO = aExternalBonusEO.getBonus();
		BCnBonusState bonusState = bonusEO.getBonusState();
		if (BCnBonusState.CANCELLED.equals(bonusState)) { /* HPTASK marketa.jarkovska 8/16/2021 10:51 AM CMS/eventType state "S" - Deleted ? */
			return "S";
		}
		else if (aExternalBonusEO.getLastExternalExportLog() == null) {
			return "C";
		}
		return "M";
	}

	private BCcProtocolEO resolveBonusReferentProtocol(BCcExternalBonusEO aExternalBonusEO, BCcDataId aExternalSystemLogId) {
		BCcBonusEO bonusEO = aExternalBonusEO.getBonus();
		List<BCcExternalBonusProtocolEO> externalBonusProtocolList = bonusEO.getBonusProtocolCollection().stream()
				.flatMap(aBonusProtocolEO -> aBonusProtocolEO.getExternalBonusProtocolCollection().stream()
						.filter(aExternalBonusProtocolEO -> BCsObjectUtils.objectsEqual(
								aExternalBonusEO.getExternalSystem(),
								aExternalBonusProtocolEO.getExternalSystem()))
						.filter(aExternalBonusProtocolEO -> BCsObjectUtils.objectsEqual(
								aExternalBonusEO.getMarketMandant(),
								aExternalBonusProtocolEO.getMarketMandant()))
						.filter(e -> {
							if (e.isExportRequired()) {
								return true;
							}
							BCcExternalBonusProtocolLogEO externalBonusProtocolLogEO = e.getLastExternalExportLog();
							if (externalBonusProtocolLogEO == null) {
								return false;
							}

							BCcDataId externalSystemLogId = externalBonusProtocolLogEO.getExternalSystemLog().getExternalSystemLogId();
							return BCsObjectUtils.objectsEqual(externalSystemLogId, aExternalSystemLogId);
						}))
				.collect(Collectors.toList());

		BCcProtocolEO protocolEO = externalBonusProtocolList.stream()
				.filter(e -> !e.isExportRequired())
				.map(e -> e.getBonusProtocol().getProtocol())
				.findAny()
				.orElse(externalBonusProtocolList.stream()
						.map(e -> e.getBonusProtocol().getProtocol())
						.findAny()
						.orElse(null));

		return protocolEO;
	}

	private void setBonusLevelValues(
			BCcIfdbBonus aIfdbBonus,
			BiConsumer<BCcIfdbBonus, Integer> aSetVolumeFrom,
			BiConsumer<BCcIfdbBonus, BigDecimal> aSetBonusValue,
			LinkedList<BCcBonusLevelEO> aBonusLevelLinkedList) {

		BCcBonusLevelEO bonusLevelEO = aBonusLevelLinkedList.poll();
		aSetVolumeFrom.accept(aIfdbBonus, bonusLevelEO != null ? bonusLevelEO.getVolumeFrom() : null);
		aSetBonusValue.accept(aIfdbBonus, bonusLevelEO != null ? bonusLevelEO.getBonusValue() : null);
	}

	private Integer resolveMandantNumber(BCnMandant aMandant) {
		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return 1;
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			return 2;
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return 3;
		}
		else if (BCnMandant.OPEL.equals(aMandant)) {
			return 4;
		}
		else if (BCnMandant.VAUXHALL.equals(aMandant)) {
			return 4;
		}
		else {
			if (aMandant != null) {
				throw new IllegalStateException("Unsupported mandant [" + aMandant + "]!");
			}
			return null;
		}
	}

	private Integer resolveBonusCalculationTypeNumber(BCnBonusCalculationType aBonusCalculationType) {
		if (BCnBonusCalculationType.AMOUNT_PER_CAR.equals(aBonusCalculationType)) {
			return 1;
		}
		else if (BCnBonusCalculationType.AMOUNT_PER_THRESHOLD.equals(aBonusCalculationType)) {
			return 2;
		}
		else if (BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE.equals(aBonusCalculationType)) {
			return 3;
		}
		else if (BCnBonusCalculationType.PRICE_PERCENTAGE.equals(aBonusCalculationType)) {
			return 4;
		}
		else {
			if (aBonusCalculationType != null) {
				throw new IllegalStateException("Unsupported bonus calculation type [" + aBonusCalculationType + "]!");
			}
			return null;
		}
	}

	private Integer resolveBonusTypeNumber(BCnBonusType aBonusType) {
		if (BCnBonusType.VOLUME.equals(aBonusType)) {
			return 1;
		}
		else if (BCnBonusType.RANGE.equals(aBonusType)) {
			return 2;
		}
		else if (BCnBonusType.LUMP.equals(aBonusType)) {
			return 3;
		}
		else {
			if (aBonusType != null) {
				throw new IllegalStateException("Unsupported bonus type [" + aBonusType + "]!");
			}
			return null;
		}
	}

	private Integer resolveExclusionTypeNumber(BCnBonusExclusionType aBonusExclusionType) {
		if (BCnBonusExclusionType.NOT_PAID.equals(aBonusExclusionType)) {
			return 1;
		}
		else if (BCnBonusExclusionType.NOT_COUNTED.equals(aBonusExclusionType)) {
			return 2;
		}
		else {
			if (aBonusExclusionType != null) {
				throw new IllegalStateException("Unsupported bonus exclusion type [" + aBonusExclusionType + "]!");
			}
			return null;
		}
	}

	private Integer resolveCarUtilizationTypeNumber(BCnCarUtilizationType aCarUtilizationType) {
		if (BCnCarUtilizationType.PASSENGER_CAR.equals(aCarUtilizationType)) {
			return 1;
		}
		else if (BCnCarUtilizationType.COMMERCIAL_CAR.equals(aCarUtilizationType)) {
			return 2;
		}
		else {
			if (aCarUtilizationType != null) {
				throw new IllegalStateException("Unsupported car utilization type [" + aCarUtilizationType + "]!");
			}
			return null;
		}
	}

	private void setExclusionData(
			BCcIfdbBonus aIfdbBonus,
			BCcBonusExclusionEO aBonusExclusion,
			BiConsumer<BCcIfdbBonus, Date> aSetValidSince,
			BiConsumer<BCcIfdbBonus, Date> aSetValidUntil,
			BiConsumer<BCcIfdbBonus, Integer> aSetExclusionType) {

		aSetValidSince.accept(aIfdbBonus, aBonusExclusion != null ? aBonusExclusion.getValidSince() : null);
		aSetValidUntil.accept(aIfdbBonus, aBonusExclusion != null ? aBonusExclusion.getValidUntil() : null);
		aSetExclusionType.accept(
				aIfdbBonus,
				aBonusExclusion != null ? resolveExclusionTypeNumber(aBonusExclusion.getBonusExclusionType()) : null);
	}

	@Override
	protected void processExportedEntity(
			BCcExternalBonusEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		aDataEO.setExportRequired(false);

		BCcExternalBonusLogEO externalBonusLogEO = new BCcExternalBonusLogEO();
		externalBonusLogEO.setExternalBonus(aDataEO);
		externalBonusLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalBonusLogEO = bonusDAO.insertExternalBonusLog(externalBonusLogEO);
		aDataEO.setLastExternalExportLog(externalBonusLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalBonusEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getBonusDAO().deleteExternalBonusLog(e));

	}

	@Override
	protected Class<BCiIfdbBonus> getExportDataClass() {
		return BCiIfdbBonus.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.BONUS;
	}

}
