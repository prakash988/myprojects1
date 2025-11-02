package com.bcpraha.prj.hdsm.bl.core.planer;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventTyp;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerPortletModellSetDetailCarsToBeReplacedItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerPortletModellSetDetailCarsToBeReplacedItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPortletDataOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;

/**
 * <p>
 * Title: {@link BCcPlanerCommons}
 * </p>
 * <p>
 * Description: Very basic common methods which belongs logically to planer module but can be used without need of specific planer (LW/VFW)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.03.2020 06:33:39
 */
@Service
public class BCcPlanerCommons implements BCiPlanerCommons {

	@Autowired
	private BCiCommonPlanerDAO planerDAO;

	@Deprecated
	@Override
	public Date resolveCalculationDateWithTime(int aJahr) {
		int currentJahr = BCsHMDDateUtils.getCurrentYear();

		if (aJahr == currentJahr) {
			return new Date();
		}
		else if (aJahr < currentJahr) {
			/* HPTASK ladislav.nagy 02.05.2020 12:05 Do not use time, only date. */
			return BCsCommonUtils.getEndOfYearTimestamp(aJahr);
		}
		return BCsCommonUtils.getStartOfYearTimestamp(aJahr);
	}

	@Override
	public Date resolveCalculationDateWithoutTime(int aJahr) {
		int currentJahr = BCsHMDDateUtils.getCurrentYear();

		if (aJahr == currentJahr) {
			return BCsHMDDateUtils.getCurrentDateWithoutTime();
		}
		else if (aJahr < currentJahr) {
			return BCsHMDDateUtils.getLastDateOfYear(aJahr);
		}
		else {
			return BCsHMDDateUtils.getFirstDateOfYear(aJahr);
		}
	}

	@Override
	public Integer getDefaultJahr(BCnModellSetGruppe aModellSetGruppe) {
		List<Integer> supportedJahre = getSupportedJahre(aModellSetGruppe);
		Integer currentJahr = getCurrentJahr();
		if (supportedJahre.contains(currentJahr)) {
			return currentJahr;
		}
		supportedJahre.sort(Comparator.naturalOrder());
		return supportedJahre.get(supportedJahre.size() - 1);
	}

	@Override
	public Date getDefaultCalculationDate(BCnModellSetGruppe aModellSetGruppe) {
		return resolveCalculationDateWithoutTime(getDefaultJahr(aModellSetGruppe));
	}

	@Override
	public Integer getCurrentJahr() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.YEAR);
	}

	@Override
	public List<Integer> getSupportedJahre(BCnModellSetGruppe aModellSetGruppe) {
		return planerDAO.getSupportedJahreForModellSetGruppeTyp(aModellSetGruppe);
	}

	@Override
	public BCiPortletDataOTO resolvePortletDataFromCache(BCiPlanerCache aPlanerCache, BCiAbstractPlanerCore planCore) {

		BCigdPortletDataOTO result = new BCcgdPortletDataOTO();

		// 3x 0 because Stichtage are not calculated, but PL still expects them
		result.setPositiveResultsCount(0);
		result.setNegativeResultsCount(0);
		result.setExceptionResultsCount(0);

		result.setResources(new ArrayList<>());

		for (BCiPlanerModellSetCache ms : aPlanerCache.getModellSetCacheList()) {

			// Decide whether to show the current ModellSet in portlet.
			if (ms.getModellSetTestPeriods() != null
					&& ms.getModellSetTestPeriods().size() >= 1
					/* Option to show only ModellSets starting in max. <Karenzzeit-length> days:
					  && ms.getModellSetTestPeriods().get(0).getBegin().compareTo(
					   BCsDateUtils.addDays(aPlanerCache.getCalculationForDate(), ms.getModellSetEO().getModellSetGruppe().getKarenzzeitInTagen())) <= 0
					 */) {
				BCigdPlanerPortletModellSetDetailOTO portletModellSetDetail = new BCcgdPlanerPortletModellSetDetailOTO();
				portletModellSetDetail.setModellSetId(ms.getModellSetEO().getId());
				portletModellSetDetail.setModellSetName(ms.getModellSetEO().getName());
				portletModellSetDetail.setIdModellSetAlsHaupt(ms.getModellSetEO().getIdModellSetAlsHaupt());

				BCiPlanerEventForNotConsolidatedRichtlinieOTO calculatedNotConsolidatedRichtlinieOTO = ms.findNotConsolidatedRichtlinieEventWithDetailsForADate(
						aPlanerCache.getCalculationDateWithoutTime());
				Integer count = null;
				if (calculatedNotConsolidatedRichtlinieOTO.getPlanerEventTyp() != BCnPlanerEventTyp.TEST_STOP) {
					count = planCore.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
							ms,
							calculatedNotConsolidatedRichtlinieOTO,
							true,
							true);
				}

				portletModellSetDetail.setCount(count);

				// Now calculate information about cars of the just tested ModellSet that have to be replaced
				portletModellSetDetail.setCarsToBeReplacedList(new ArrayList<>());
				int highestCountOfCarsMissingInPreviousEvents = (count == null || count >= 0) ? 0 : -count; // count is null when TEST_STOP

				if (count != null && count < 0) {
					BCigdPlanerPortletModellSetDetailCarsToBeReplacedItemOTO carsToBeReplacedItem = new BCcgdPlanerPortletModellSetDetailCarsToBeReplacedItemOTO();
					carsToBeReplacedItem.setAreCarsMissingAlreadyNow(true);
					carsToBeReplacedItem.setCountOfCars(-count);
					carsToBeReplacedItem.setCountOfDays(-1);   // it cannot be 0, because if the UNGUELTIG starts tomorrow, then the dealer has 0 next days to solve it
					carsToBeReplacedItem.setWarningMessage(buildFullWarningMessageForCarsMissingAlreadyNow(-count));

					portletModellSetDetail.getCarsToBeReplacedList().add(carsToBeReplacedItem);
				}

				for (BCiPlanerEventForNotConsolidatedRichtlinieOTO futureNotConsolidatedRichtlinieOTO : ms.getNotConsolidatedRichtlinieEventWithDetailsList()) {
					if (BCsDateUtils.addDays(
							aPlanerCache.getCalculationDateWithoutTime(),
							ms.getModellSetEO().getModellSetGruppe().getKarenzzeitInTagen()).compareTo(futureNotConsolidatedRichtlinieOTO.getDatumVon())
							< 0) {
						break; // It makes no sense to test next steps. They are too far in the future.
					}
					if (aPlanerCache.getCalculationDateWithoutTime().compareTo(futureNotConsolidatedRichtlinieOTO.getDatumVon()) < 0
							&& futureNotConsolidatedRichtlinieOTO.getPlanerEventTyp() == BCnPlanerEventTyp.UNGUELTIG) {

						Integer futureCount = planCore.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
								ms,
								futureNotConsolidatedRichtlinieOTO,
								true,
								true);
						int countOfCarsMissingInTheFuture = (futureCount < 0) ? -futureCount : 0;

						// There might be defined Ausnahmegenehmigungen in the future. That is why add a new CarsToBeReplacedItem only if the count of missing cars grows, otherwise skip the future event.
						if (countOfCarsMissingInTheFuture > highestCountOfCarsMissingInPreviousEvents) {
							BCigdPlanerPortletModellSetDetailCarsToBeReplacedItemOTO carsToBeReplacedItem = new BCcgdPlanerPortletModellSetDetailCarsToBeReplacedItemOTO();
							carsToBeReplacedItem.setAreCarsMissingAlreadyNow(false);
							carsToBeReplacedItem.setCountOfCars(countOfCarsMissingInTheFuture - highestCountOfCarsMissingInPreviousEvents);
							carsToBeReplacedItem.setCountOfDays(BCsHMDDateUtils.getDayDifferenceBetweenDates(
									futureNotConsolidatedRichtlinieOTO.getDatumVon(),
									aPlanerCache.getCalculationDateWithoutTime(),
									RoundingMode.HALF_UP).intValue()    /* HPTASK ladislav.nagy 13.10.2020 15:19  A rounding is necessary here */
									- 1);   // -1, because if the UNGUELTIG starts tomorrow, then the dealer has 0 next days to solve it

							carsToBeReplacedItem.setWarningMessage(buildFullWarningMessageForCarsMissingInTheFuture(
									carsToBeReplacedItem,
									(count != null && count < 0) // There are already missing some cars now
											|| !portletModellSetDetail.getCarsToBeReplacedList().isEmpty())); // there are already another cars that will be missing in an earlier future|

							portletModellSetDetail.getCarsToBeReplacedList().add(carsToBeReplacedItem);
							highestCountOfCarsMissingInPreviousEvents = countOfCarsMissingInTheFuture;
						}
					}
				}

				portletModellSetDetail.setShortWarningMessageAboutCarsToBeReplaced(buildShortWarningMessage(
						count,
						portletModellSetDetail.getCarsToBeReplacedList()));
				result.getResources().add(portletModellSetDetail);
			}
		}

		// The used PL component requires a reverse order (The component looks like x+y axes. The ModellSets are on y-axe that starts at the bottom and goes up.)
		Collections.reverse(result.getResources());

		/* HPTASK ladislav.nagy 02.05.2020 21:48  Discuss with Mr. Lee the requested behavior. */
		result.setInsteadOfResourcesMessage(null);
//		/* We used the following logic in May 2020 at VFW*/
//		// If the list of ModellSets is empty, then show a message instead of it
//		if ((result instanceof BCigdPortletDataOTO) && (((BCigdPortletDataOTO) result).getResources().isEmpty())) {
//			((BCigdPortletDataOTO) result).setInsteadOfResourcesMessage("Keine Messung bis 30.04.2020");
//		}

		return result;
	}

	/**
	 * @param aCountOfCarsMissingAlreadyNow count of cars that have been missing already now
	 * @return One row of the full warning message text that is used in Portlet mouse over text and also in the emails sent by Emailbenachrichtigung.
	 */
	private String buildFullWarningMessageForCarsMissingAlreadyNow(Integer aCountOfCarsMissingAlreadyNow) {

		final String FAHRZEUGE_FEHLEN = "Fahrzeuge fehlen";
		final String FAHRZEUG_FEHLT = "Fahrzeug fehlt";

		String messageTemplateSgPl = "%d " + ((aCountOfCarsMissingAlreadyNow > 1) ? FAHRZEUGE_FEHLEN : FAHRZEUG_FEHLT);

		return String.format(messageTemplateSgPl, aCountOfCarsMissingAlreadyNow);
	}

	/**
	 * @param aCarsToBeReplacedItem object encapsulating information about the found out future problem
	 * @param aAddInfoThatTheseAreAdditionalMissingCarsInFullWarningMessage information whether the system has to add a text into the message
	 * 		saying that it is an additional problem (next to the previous problems).
	 * @return One row of the full warning message text that is used in Portlet mouse over text and also in the emails sent by Emailbenachrichtigung.
	 */
	private String buildFullWarningMessageForCarsMissingInTheFuture(
			BCigdPlanerPortletModellSetDetailCarsToBeReplacedItemOTO aCarsToBeReplacedItem,
			boolean aAddInfoThatTheseAreAdditionalMissingCarsInFullWarningMessage) {

		final String FULL_TEMPLATE_TODAY = "%d %s%s heute ersetzen!!!";
		final String FULL_TEMPLATE_1_DAY = "%d %s%s ersetzen in 1 Tag!!";
		final String FULL_TEMPLATE_2PLUS_DAYS = "%d %s%s ersetzen in %d Tagen!";

		Integer countOfDays = aCarsToBeReplacedItem.getCountOfDays();
		Integer countOfCars = aCarsToBeReplacedItem.getCountOfCars();

		String weiteresSgPl = "";
		if (aAddInfoThatTheseAreAdditionalMissingCarsInFullWarningMessage) {
			weiteresSgPl = (countOfCars > 1) ? "weitere " : "weiteres ";
		}

		String fahrzeugSgPl = (countOfCars > 1) ? "Fahrzeuge" : "Fahrzeug";

		String result;

		if (countOfDays.equals(0)) {
			result = String.format(FULL_TEMPLATE_TODAY, countOfCars, weiteresSgPl, fahrzeugSgPl);
		}
		else if (countOfDays.equals(1)) {
			result = String.format(FULL_TEMPLATE_1_DAY, countOfCars, weiteresSgPl, fahrzeugSgPl);
		}
		else {
			result = String.format(FULL_TEMPLATE_2PLUS_DAYS, countOfCars, weiteresSgPl, fahrzeugSgPl, countOfDays);
		}

		return result;
	}

	/**
	 * @param aCarsToBeReplacedList list of found out future problems
	 * @return Warning text that has to be shown in the portlet (red text next to the exclamation symbol).
	 * 		If it is null, it means no warning text has to be shown in the portlet.
	 */
	private String buildShortWarningMessage(
			Integer aCurrentyOverfulfillingCount,
			List<BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO> aCarsToBeReplacedList) {

		final String SHORT_TEMPLATE_TODAY = "%d Fzg. heute!!!";
		final String SHORT_TEMPLATE_1_DAY = "%d Fzg. in 1 Tag!!";
		final String SHORT_TEMPLATE_2PLUS_DAYS = "%d Fzg. in %d Tagen!";

		// Do not show any short warning when some cars are alread missing now.
		// It is because of technical reasons. Technical limits of PL component used for the portlet bars does not allow more titles at one bar.
		// That is why we agreed on with Mr. Lee on 16.9.2020 not to show any short warning at such RED bar.

		if ((aCurrentyOverfulfillingCount != null && aCurrentyOverfulfillingCount < 0)
				|| aCarsToBeReplacedList == null || aCarsToBeReplacedList.isEmpty()) {
			return null; // it means do not show any warning message in the portlet
		}

		// build short warning message according to the first problem that could occur.
		BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO carsToBeReplacedItem = aCarsToBeReplacedList.get(0);

		Integer countOfDays = carsToBeReplacedItem.getCountOfDays();
		Integer countOfCars = carsToBeReplacedItem.getCountOfCars();

		String result;

		if (countOfDays.equals(0)) {
			result = String.format(SHORT_TEMPLATE_TODAY, countOfCars);
		}
		else if (countOfDays.equals(1)) {
			result = String.format(SHORT_TEMPLATE_1_DAY, countOfCars);
		}
		else {
			result = String.format(SHORT_TEMPLATE_2PLUS_DAYS, countOfCars, countOfDays);
		}

		return result;
	}

}
