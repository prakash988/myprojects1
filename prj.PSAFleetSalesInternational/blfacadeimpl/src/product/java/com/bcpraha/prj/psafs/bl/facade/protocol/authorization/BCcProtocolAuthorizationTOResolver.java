package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionItemITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationTOResolver}
 * </p>
 * <p>
 * Description: protocol authorization TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/25/2021 6:22 PM
 */
@Service
public class BCcProtocolAuthorizationTOResolver extends BCcCommonTOResolver implements BCiProtocolAuthorizationTOResolver {

	@Autowired
	private BCiProtocolAuthorizationParser protocolAuthorizationParser;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	public void updateProtocolAuthorizationData(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.getProtocolAuthorization(
				aProtocolAuthorizationId,
				LockMode.PESSIMISTIC_WRITE);

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);
		BCiProtocolAuthorizationDataITO protocolAuthorizationDataITO = protocolAuthorizationParser.parse(is);

		if (!protocolAuthorizationEO.getProtocolAuthorizationLevel().equals(protocolAuthorizationDataITO.getProtocolAuthorizationLevel())
				|| !protocolAuthorizationEO.getProtocolBehavior().equals(protocolAuthorizationDataITO.getProtocolBehavior())
				|| !protocolAuthorizationEO.getMandant().getMandant().equals(protocolAuthorizationDataITO.getMandant())
				|| !protocolAuthorizationEO.getMarket().getMarketCode().equals(protocolAuthorizationDataITO.getMarketCode())) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLAUTHORIZATION_RESOLVER_WRONGIDENTIFICATIONDA),
					BCnMessageType.ERROR);
		}

		updateProtocolAuthorizationCarModels(aSessionUser, protocolAuthorizationEO, protocolAuthorizationDataITO, aProcessTask);
	}

	private void updateProtocolAuthorizationCarModels(
			BCiSessionUser aSessionUser,
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCiProtocolAuthorizationDataITO aProtocolAuthorizationDataITO,
			BCcProcessTask<Void> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiProgressHolder progressHolder;
		if (aProcessTask != null) {
			int size = aProtocolAuthorizationDataITO.getProtocolAuthorizationCarModelItemList().size();
			progressHolder = new BCcProgressHolder(aProcessTask, size);
		}
		else {
			progressHolder = null;
		}

		for (BCiProtocolAuthorizationCarModelItemITO protocolAuthorizationCarModelItemITO : aProtocolAuthorizationDataITO.getProtocolAuthorizationCarModelItemList()) {

			BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = protocolDAO.getProtocolAuthorizationCarModel(
					protocolAuthorizationCarModelItemITO.getProtocolAuthorizationCarModelId(),
					LockMode.NONE);
			if (protocolAuthorizationCarModelEO == null) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.FACADE_PROTOCOLAUTHORIZATION_RESOLVER_UNKNOWNCARMODEL,
								protocolAuthorizationCarModelItemITO.getCarModelIdentification()),
						BCnMessageType.ERROR);
			}

			Map<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>, BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionMap = protocolAuthorizationCarModelEO.getProtocolAuthorizationRestrictionCollection().stream()
					.collect(Collectors.toMap(
							protocolAuthorizationRestriction -> Pair.of(
									protocolAuthorizationRestriction.getPromoCode().getPromoCodeId(),
									protocolAuthorizationRestriction.getRestrictionValueType()),
							protocolAuthorizationRestriction -> protocolAuthorizationRestriction
					));

			updateProtocolAuthorizationRestrictions(
					aSessionUser,
					protocolAuthorizationCarModelEO,
					protocolAuthorizationCarModelItemITO,
					protocolAuthorizationRestrictionMap
			);

			protocolDAO.flush();
			protocolDAO.clear();

			if (progressHolder != null) {
				progressHolder.update();
			}

		}
	}

	private void updateProtocolAuthorizationRestrictions(
			BCiSessionUser aSessionUser,
			BCcProtocolAuthorizationCarModelEO aProtocolAuthorizationCarModelEO,
			BCiProtocolAuthorizationCarModelItemITO aProtocolAuthorizationCarModelItemITO,
			Map<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>, BCcProtocolAuthorizationRestrictionEO> aProtocolAuthorizationRestrictionMap) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCiProtocolAuthorizationRestrictionItemITO> restrictionValueList = aProtocolAuthorizationCarModelItemITO.getRestrictionValueList();

		for (BCiProtocolAuthorizationRestrictionItemITO protocolAuthorizationRestrictionItemITO : restrictionValueList) {
			BCnProtocolAuthorizationRestrictionValueType restrictionValueType = protocolAuthorizationRestrictionItemITO.getRestrictionValueType();

			BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = aProtocolAuthorizationRestrictionMap.get(
					Pair.of(
							protocolAuthorizationRestrictionItemITO.getPromoCodeId(),
							restrictionValueType));

			if (protocolAuthorizationRestrictionEO != null
					&& !restrictionValueType.equals(protocolAuthorizationRestrictionEO.getRestrictionValueType())) {
				throw new IllegalArgumentException("The restrictionValueType inconsistency!");
			}

			boolean importError = false;
			BigDecimal restrictionValue = protocolAuthorizationRestrictionItemITO.getRestrictionValue();
			if (restrictionValue != null) {
				BCnProtocolAuthorizationType protocolAuthorizationType = aProtocolAuthorizationCarModelEO.getProtocolAuthorization().getProtocolAuthorizationType();

				BigDecimal minimalRestrictionValue = resolveMinimalRestrictionValue(protocolAuthorizationType, restrictionValueType);
				BigDecimal maximalRestrictionValue = resolveMaximalRestrictionValue(protocolAuthorizationType, restrictionValueType);
				if ((minimalRestrictionValue != null && restrictionValue.compareTo(minimalRestrictionValue) < 0)
						|| (maximalRestrictionValue != null && restrictionValue.compareTo(maximalRestrictionValue) > 0)) {
					importError = true;
				}
			}

			boolean isImportError = importError;
			boolean changed = false;
			BCcProtocolAuthorizationRestrictionEO result;
			if (protocolAuthorizationRestrictionEO == null) {
				if (restrictionValue != null) {
					BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(protocolAuthorizationRestrictionItemITO.getPromoCodeId(), LockMode.NONE);
					if (promoCodeEO == null) {
						throw new IllegalStateException(
								"Promo code [" + protocolAuthorizationRestrictionItemITO.getPromoCodeId() + "] not found in expected map!");
					}
					protocolAuthorizationRestrictionEO = new BCcProtocolAuthorizationRestrictionEO();
					protocolAuthorizationRestrictionEO.setProtocolAuthorizationCarModel(aProtocolAuthorizationCarModelEO);
					protocolAuthorizationRestrictionEO.setPromoCode(promoCodeEO);
					protocolAuthorizationRestrictionEO.setRestrictionValueType(restrictionValueType);
					protocolAuthorizationRestrictionEO.setRestrictionValue(restrictionValue);
					protocolAuthorizationRestrictionEO.setConflict(false);
					protocolAuthorizationRestrictionEO.setImportError(isImportError);
					result = protocolDAO.insertProtocolAuthorizationRestriction(protocolAuthorizationRestrictionEO);
					changed = true;
				}
				else {
					result = null;
				}
			}
			else {
				result = protocolAuthorizationRestrictionEO;
				changed = BCsCommonUtils.updateValue(restrictionValue, result.getRestrictionValue(), aBigDecimal -> {
					result.setRestrictionValue(aBigDecimal);
					result.setImportError(isImportError);
				}, false);
			}

			if (changed) {
				protocolCoreService.generateProtocolAuthorizationRestrictionHistory(
						aSessionUser,
						result.getProtocolAuthorizationRestrictionId());
				protocolCoreService.updateProtocolAuthorizationRestrictionConflicts(result.getProtocolAuthorizationRestrictionId());
			}
		}
	}

	@Override
	public BigDecimal resolveMinimalRestrictionValue(
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {
		return BigDecimal.ZERO;
	}

	@Override
	public BigDecimal resolveMaximalRestrictionValue(
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {

		if (BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE.equals(aRestrictionValueType)) {

			switch (aProtocolAuthorizationType) {
			case DISCOUNT:
				return new BigDecimal("99.99");
			case MARGIN:
				return new BigDecimal(999999);
			default:
				throw new IllegalStateException("Unexpected value: " + aProtocolAuthorizationType);
			}
		}
		else if (BCnProtocolAuthorizationRestrictionValueType.AMOUNT.equals(aRestrictionValueType)) {
			return null;
		}
		else {
			throw new IllegalStateException("Unsupported restriction type [" + aRestrictionValueType + "]!");
		}
	}
}