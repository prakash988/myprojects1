package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventTyp;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerCommons;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPortletDataOTO;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerPortletFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 02.05.2020 13:15
 */
public abstract class BCcAbstractPlanerPortletFacade extends BCcCommonFacade {

	@Autowired
	protected BCiPlanerSecurityResolver planerSecurityResolver;

	@Autowired
	protected BCiPlanerCommons planerCommons;

	@Autowired
	protected BCiHaendlerCore haendlerCore;

	protected abstract BCiAbstractPlanerCore getAbstractPlanerCore();

	protected BCiPortletBasicInfoOTO createPortletBasicInfo(
			BCnPermissionLevel aSearchHaendlerPermissionLevel,
			Date aCalculationDate,
			List<Integer> aSupportedJahre) {

		BCigdPortletBasicInfoOTO result = new BCcgdPortletBasicInfoOTO();
		result.setSearchHaendlerPermissionLevel(aSearchHaendlerPermissionLevel);
		result.setCalculationDate(aCalculationDate);
		result.setSupportedJahre(aSupportedJahre);

		return result;
	}

	protected BCiPortletDataOTO resolvePortletDataFromCache(BCiPlanerCache aPlanerCache) {
		return planerCommons.resolvePortletDataFromCache(aPlanerCache, getAbstractPlanerCore());
	}

	protected BCiMessageOTO createNoPlanerDataMessage() {
		BCigdMessageOTO result = new BCcgdMessageOTO();
		result.setMessageType(BCnMessageType.INFO);
		result.setText(getNoPlanerDataMessageText());
		return result;
	}

	;

	protected abstract String getNoPlanerDataMessageText();

//		protected BCiPortletDataOTO calculatePortletDataWithMinAnzahl (
//				BCiPortletDataOTO aDataWithoutMinAnzahl, BCiPlanerCache aInputData, BCnModellSetGruppe aModellSetGruppe){
//
//			// New list with calculated values
//			List<BCiPlanerPortletModellSetDetailOTO> planerPortletModellSetDetailOTOS = new ArrayList<>();
//
//			Date calculationDate = aInputData.getCalculationForDate();
//
//			aInputData.getObsoleteModellSetsList().forEach(modellSet -> {
//
//				BCiPlanerAktuelleAnzahlOTO aktuelleAnzahlOTO = aInputData.getAktuelleAnzahlPerModellSet().get(modellSet.getId());
//				BCiPlanerMinAnzahlOTO minAnzahlOTO = aInputData.getObsoleteModellSetsMinAnzahlMap().get(modellSet.getId());
//
//				Integer minAnzahl = minAnzahlOTO.getMinAnzahl();
//				Integer minAnzahlUnterschiedlicherModelle = minAnzahlOTO.getMinAnzahlUnterschiedlicherModelle();
//
//				Integer aktuelleAnzahl = aktuelleAnzahlOTO.getAktuelleAnzahl();
//				Integer aktuelleAnzahlUnterschiedlicherModelle = aktuelleAnzahlOTO.getAktuelleAnzahlUnterschiedlicherModelle();
//
//				int result = aktuelleAnzahl - minAnzahl;
//
//				if (minAnzahlUnterschiedlicherModelle > 0) {  // If minAnzahlUnterschiedlicherModelle is defined
//					result = Math.min(aktuelleAnzahl - minAnzahl, aktuelleAnzahlUnterschiedlicherModelle - minAnzahlUnterschiedlicherModelle);
//					if (result >= 0) {
//						result = aktuelleAnzahl - minAnzahl;
//					}
//				}
//
//				// Last check if we include modell set in result to be displayed
//				if (true /*hasHaendlerToFulfillModellSetOnCalculationDate(
//					aInputData.getHauptHaendlerEO(),
//					modellSet,
//					aInputData.getCalculationForDate()) */ /*today in portlet*/) {
//
//					AtomicBoolean inKarenzzeit = new AtomicBoolean(false);
//					AtomicInteger tagenZumEndeKarenzzeit = new AtomicInteger(Integer.MAX_VALUE);
//
//					aInputData.getPlanerSubTabData().forEach(subTab -> {
//						if (subTab.getIdModellSet().equals(modellSet.getId())) {
//
//							// Take first resource which represents top line in planer
//							subTab.getGroups().get(0).getResources().get(0).getEvents().forEach(event -> {
//								if (event.getColor().equalsIgnoreCase(BCnPlanerEventColor.GREY.getColorText())
//										&& event.getStartDate().getTime() <= calculationDate.getTime()
//										&& calculationDate.getTime() <= event.getEndDate().getTime()) {
//									inKarenzzeit.set(true);
//									int differenceDays = (int) BCsCommonUtils.getDifferenceDays(calculationDate, event.getEndDate());
//									if (differenceDays < tagenZumEndeKarenzzeit.get()) {
//										tagenZumEndeKarenzzeit.set(differenceDays);
//									}
//								}
//							});
//						}
//					});
//
//					BCigdPlanerPortletModellSetDetailOTO portletModellSetDetailOTO = new BCcgdPlanerPortletModellSetDetailOTO();
//					portletModellSetDetailOTO.setModellSetId(modellSet.getId());
//					portletModellSetDetailOTO.setModellSetName(modellSet.getName());
//					portletModellSetDetailOTO.setCount(result);
//					portletModellSetDetailOTO.setInKarenzzeit(inKarenzzeit.get());
//					if (inKarenzzeit.get()) {
//						portletModellSetDetailOTO.setTagenZumEndeKarenzzeit(tagenZumEndeKarenzzeit.get());
//					}
//					else {
//						portletModellSetDetailOTO.setTagenZumEndeKarenzzeit(0);
//					}
//					planerPortletModellSetDetailOTOS.add(portletModellSetDetailOTO);
//				}
//			});
//
//			// Sort in revert order
//			Collections.reverse(planerPortletModellSetDetailOTOS);
//
//			return fillPortletData(
//					new BCcgdPortletDataOTO(),
//					planerPortletModellSetDetailOTOS,
//					aDataWithoutMinAnzahl.getPositiveResultsCount(),
//					aDataWithoutMinAnzahl.getNegativeResultsCount(),
//					aDataWithoutMinAnzahl.getExceptionResultsCount(),
//					/* HPTASK ladislav.nagy 30.03.2020 15:40  Is it ok? */
//					null);
//		}
//
//		/**
//		 * Fill portlet transfer object
//		 *
//		 * @param aBCcgdPortletDataOTO object to fill
//		 * @param aPortletModellSetDetailOTOList planer portlet modell set detail list
//		 * @param aPositiveStichtagResults number of positive stichtags
//		 * @param aNegativeStichtagResults number of negative stichtags
//		 * @param aExceptionalResult number of exception result
//		 * @return filled portlet TO
//		 */
//		private BCiPortletDataOTO fillPortletData (
//				BCcgdPortletDataOTO aBCcgdPortletDataOTO,
//				List < BCiPlanerPortletModellSetDetailOTO > aPortletModellSetDetailOTOList,
//		int aPositiveStichtagResults,
//		int aNegativeStichtagResults,
//		int aExceptionalResult,
//		String aInsteadOfResourcesMessage){
//			aBCcgdPortletDataOTO.setPositiveResultsCount(aPositiveStichtagResults);
//			aBCcgdPortletDataOTO.setNegativeResultsCount(aNegativeStichtagResults);
//			aBCcgdPortletDataOTO.setExceptionResultsCount(aExceptionalResult);
//			aBCcgdPortletDataOTO.setResources(aPortletModellSetDetailOTOList);
//			/* HPTASK ladislav.nagy 30.03.2020 15:40  Is it ok? */
//			aBCcgdPortletDataOTO.setInsteadOfResourcesMessage(aInsteadOfResourcesMessage);
//			return aBCcgdPortletDataOTO;
//		}
//
//		protected BCigdMessageOTO fillAndGetNoPlanerDataMessage (BCigdMessageOTO aMessageOTO){
//			aMessageOTO.setMessageType(BCnMessageType.INFO);
//			aMessageOTO.setText(getNoPlanerDataMessageText());
//			return aMessageOTO;
//		}

}
