package com.bcpraha.prj.psafs.bl.core.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.util.BCsHtmlMessageUtils;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiCarModelVersionAssignableEO;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyHelper}
 * </p>
 * <p>
 * Description: Profitability study helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.05.2022 13:05
 */
@Component
public class BCcProfitabilityStudyHelper extends BCcCommonHelper {

	/**
	 * @param <S> source type
	 * @param <T> version type
	 * @param aProfitabilityStudyType profitability study type
	 * @param aProtocolEO protocol
	 * @param aSourceDataList source data list
	 * @param aFilterFunction filter function - true if record is relevant
	 * @param aDiscountResolver discount resolver
	 * @param aCarCountResolver car count resolver
	 * @param aCarModelResolver car model resolver
	 * @param aCarModelVersionResolver car model version resolver
	 * @param aWarningList warning list
	 */
	public <S, T extends BCiCarModelVersionAssignableEO> void validateProfitabilityStudyCreationData(
			BCnProfitabilityStudyType aProfitabilityStudyType,
			BCcProtocolEO aProtocolEO, Collection<S> aSourceDataList,
			Function<S, Boolean> aFilterFunction,
			Function<S, BigDecimal> aDiscountResolver,
			Function<S, Integer> aCarCountResolver,
			Function<S, BCiCarModelEO> aCarModelResolver,
			Function<S, Collection<T>> aCarModelVersionResolver,
			List<String> aWarningList) {

		if (BCnProfitabilityStudyType.AUTOMATIC.equals(aProfitabilityStudyType)) {
			BCcProtocolTypeEO protocolType = aProtocolEO.getProtocolBaseCondition().getProtocolType();

			if (BCnProtocolBuybackType.LONG_TERM_LEASER.equals(protocolType.getProtocolBuybackType())
					|| BCnProtocolBuybackType.SHORT_TERM_LEASER.equals(protocolType.getProtocolBuybackType())) {

				boolean studyExist = aProtocolEO.getProfitabilityStudyCollection().stream().anyMatch(e ->
						BCnProfitabilityStudyState.VALIDATED.equals(e.getState()) || BCnProfitabilityStudyState.REJECTED.equals(e.getState()));
				if (!studyExist) {
					throw localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_INVALIDAUTOMATICPROFITABI),
							BCnMessageType.ERROR);
				}
			}
		}

		Map<BCiCarModelEO, List<BCcCarModelVersionEO>> carModelErrorMap = new HashMap<>();
		Map<BCiCarModelEO, List<BCcCarModelVersionEO>> carModelWarningMap = new HashMap<>();
		for (S data : aSourceDataList) {
			Boolean isRelevant = aFilterFunction.apply(data);
			if (!Boolean.TRUE.equals(isRelevant)) {
				continue;
			}

			BigDecimal discount = aDiscountResolver.apply(data);
			if (discount == null) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_PROFITABILITYSTUDYWITHOUT),
						BCnMessageType.ERROR);
			}

			if (BCnProfitabilityStudyType.AUTOMATIC.equals(aProfitabilityStudyType)) {
				Integer carCount = aCarCountResolver.apply(data);
				if (carCount == null || carCount < 1) {
					throw localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_PROFITABILITYSTUDYWITHOUT1),
							BCnMessageType.ERROR);
				}
			}

			Collection<T> carModelVersionAssignableList = aCarModelVersionResolver.apply(data);
			boolean noSelectedCarModelVersion = true;
			for (T carModelVersionAssignableEO : carModelVersionAssignableList) {
				if (!Boolean.TRUE.equals(carModelVersionAssignableEO.getSelected())) {
					continue;
				}
				noSelectedCarModelVersion = false;

				if (BCnProfitabilityStudyType.AUTOMATIC.equals(aProfitabilityStudyType)) {
					Integer carCount = aCarCountResolver.apply(data);
					if (carCount == null || carCount < 1) {
						throw localizableException(
								BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_PROFITABILITYSTUDYWITHOUT1),
								BCnMessageType.ERROR);
					}
				}

				BCiCarModelEO carModelEO = aCarModelResolver.apply(data);

				BCcCarModelVersionEO carModelVersionEO = carModelVersionAssignableEO.getCarModelVersion();
				BCnCarModelAttributeState state = carModelVersionEO.getExternalCarModelVersion().getState();

				if (BCnCarModelAttributeState.NEVER_OPENED.equals(state) || BCnCarModelAttributeState.DEPRECATED.equals(state)) {
					List<BCcCarModelVersionEO> carModelVersionList = carModelWarningMap.computeIfAbsent(carModelEO, aCarModelEO -> new ArrayList<>());
					carModelVersionList.add(carModelVersionEO);
				}
				else if (BCnCarModelAttributeState.CLOSED.equals(state)) {
					List<BCcCarModelVersionEO> carModelVersionList = carModelErrorMap.computeIfAbsent(carModelEO, aCarModelEO -> new ArrayList<>());
					carModelVersionList.add(carModelVersionEO);
				}
			}

			if (noSelectedCarModelVersion) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_PROFITABILITYSTUDYWITHOUL),
						BCnMessageType.ERROR);
			}
		}

		if (!carModelErrorMap.isEmpty()) {
			String msgStart = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_INVALIDVERSIONERRORSTART);
			String versionData = resolveProfitabilityStudyOutdatedVersionMessage(carModelErrorMap);
			String msgEnd = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_INVALIDVERSIONERROREND);
			throw localizableException(
					msgStart + "<br><br>" + versionData + "<br><br>" + msgEnd,
					BCnMessageType.ERROR);
		}
		if (!carModelWarningMap.isEmpty()) {
			String msgStart = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_INVALIDVERSIONWARNINGSTART);
			String versionData = resolveProfitabilityStudyOutdatedVersionMessage(carModelWarningMap);
			String msgEnd = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_INVALIDVERSIONWARNINGEND);

			aWarningList.add(msgStart + "<br><br>" + versionData + "<br><br>" + msgEnd);
		}

	}

	private String resolveProfitabilityStudyOutdatedVersionMessage(Map<BCiCarModelEO, List<BCcCarModelVersionEO>> aCarModelMap) {
		StringBuilder sb = new StringBuilder();
		sb.append("<table style='text-align:left'><tr>");  // table for messages with a header row, left-aligned content by default
		BCsHtmlMessageUtils.appendTableHeaderField(sb, BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_CARMODELCODE, null);
		BCsHtmlMessageUtils.appendTableHeaderField(sb, BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_CARMODELNAME, null);
		BCsHtmlMessageUtils.appendTableHeaderField(sb, BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_LCDVCODE, null);
		BCsHtmlMessageUtils.appendTableHeaderField(sb, BCrgPSAFSBundle.PROTOCOL_CORE_PROTOCOLCORESERVICE_STATE, null);
		sb.append("</tr>");
		for (Map.Entry<BCiCarModelEO, List<BCcCarModelVersionEO>> entry : aCarModelMap.entrySet()) {
			BCiCarModelEO carModelEO = entry.getKey();
			List<BCcCarModelVersionEO> carModelVersionList = entry.getValue();
			for (BCcCarModelVersionEO carModelVersionEO : carModelVersionList) {
				sb.append("<tr>");
				BCsHtmlMessageUtils.appendTableField(sb, carModelEO.getCarModelCode(), null, false);
				BCsHtmlMessageUtils.appendTableField(sb, carModelEO.getCarModelName(), null, false);
				BCsHtmlMessageUtils.appendTableField(sb, carModelVersionEO.getExternalCarModelVersion().getCarModelVersionCode(), null, false);
				BCsHtmlMessageUtils.appendTableField(
						sb,
						BCsLocalizator.getText(carModelVersionEO.getExternalCarModelVersion().getState().getLocalizationKey()),
						null,
						false);
				sb.append("</tr>");
			}
		}
		sb.append("</table><br/>");
		return sb.toString();
	}

}