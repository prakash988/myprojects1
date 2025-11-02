package com.bcpraha.prj.hdsm.bl.core.vbmonitor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.vbmonitor.BCnVbMonitorPeriodType;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCcHaendlerCore;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorPeriodOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorZieleErreichungOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorPeriodOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorZieleErreichungOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCigdVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2019.BCiLwPlaner2019DAO;
import com.bcpraha.prj.hdsm.dal.dao.vbmonitor.BCiVbMonitorDAO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzVorschlagEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbBonusDefinitionEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbErreichungStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbJahrEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbJvzStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVbPeriodeEO;

/**
 * <p>
 * Title: {@link BCcVbMonitorCore}
 * </p>
 * <p>
 * Description: {@link BCcVbMonitorCore}
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/15/2019 8:33 AM
 */
@Service
public class BCcVbMonitorCore implements BCiVbMonitorCore {

	@Autowired
	private BCcVbMonitorTOHelper vbMonitorToHelper;

	@Autowired
	private BCiVbMonitorDAO vbMonitorDAO;

	@Autowired
	private BCiHaendlerJvzDAO jvzDAO;

	@Autowired
	private BCiLwPlaner2019DAO lwPlanerDAO;

	@Autowired
	private BCcHaendlerCore haendlerCore;

	@Override
	public BCiVbMonitorOTO calculateStufe(Date aDate, Integer aJahr, long aIdHaendler) {

		// Get current month index
		LocalDate localDate = aDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int month = localDate.getMonthValue();

		/////////////////////////////////////////////////////////////////////////
		// Load data for calculation
		/////////////////////////////////////////////////////////////////////////

		List<BCcVbErreichungStufeEO> vbErreichungStufeList = vbMonitorDAO.getVbErreichungStufeList(aJahr);
		List<BCcVbJvzStufeEO> jvzStufeList = vbMonitorDAO.getVbJvzStufeList(aJahr);
		List<BCcVbPeriodeEO> vbPeriodeList = vbMonitorDAO.getVbPeriodeList(aJahr);
		List<BCcHaendlerMvzEO> haendlerMvzList = jvzDAO.getHaendlerMvzList(aIdHaendler, aJahr);
		List<Long> aIdHaendlerList = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(aJahr, aIdHaendler);
		List<BCiPlanerBestellungOTO> bestellungList = lwPlanerDAO.getBestellungList(aJahr, aIdHaendlerList);

		// Get JVZ and JVZ vorschlag
		Integer jvz = jvzDAO.getJvz(aIdHaendler, aJahr).getJvz();
		BCcHaendlerJvzVorschlagEO jvzVorschlag = jvzDAO.getHaendlerJvzVorschlagByIdHaendler(aIdHaendler);
		Integer jvzVorschlagValue = jvzVorschlag != null ? jvzVorschlag.getJvzVorschlag() : null;

		/////////////////////////////////////////////////////////////////////////
		// Calculate: Sicherheitsstufe Status,  Stufe Row Index
		/////////////////////////////////////////////////////////////////////////

		boolean sicherheitsstufeStatus = (jvzVorschlagValue != null && jvz >= jvzVorschlagValue);
		int stufeRowIndex = 0;
		for (int i = 0; i < jvzStufeList.size(); i++) {
			BCcVbJvzStufeEO jvzStufe = jvzStufeList.get(i);
			if (jvzStufe.getJvzVon() <= jvz && jvz <= jvzStufe.getJvzBis()) {
				stufeRowIndex = i;
			}
		}

		/////////////////////////////////////////////////////////////////////////
		// Calculate Targets for current periode
		/////////////////////////////////////////////////////////////////////////

		// TODO sfelber: need to rename
		Map<Long, Integer> jvzMapForSpecificPeriode = new HashMap<>();
		vbPeriodeList.forEach(periode -> {
			int jvzForPeriode = 0;
			for (int i = periode.getMonatVon(); i <= periode.getMonatBis(); i++) {
				int monat = i;
				Optional<BCcHaendlerMvzEO> mvzEO = haendlerMvzList.stream().filter(mvz -> mvz.getMonat() == monat).findAny();
				if (mvzEO.isPresent()) {
					jvzForPeriode += mvzEO.get().getMvz();
				}
			}
			jvzMapForSpecificPeriode.put(periode.getId(), jvzForPeriode);
		});


		/////////////////////////////////////////////////////////////////////////
		// Calculate count of bestellung for current periode and fill
		// OTO period list
		/////////////////////////////////////////////////////////////////////////

		List<BCiVbMonitorPeriodOTO> vbMonitorPeriodList = new ArrayList<>();
		int finalStufeRowIndex = stufeRowIndex;
		for (int periodeIndex = 0; periodeIndex < vbPeriodeList.size(); periodeIndex++) {

			// Values to fill for periods OTO
			BCcVbPeriodeEO aPeriode = vbPeriodeList.get(periodeIndex);
			List<BCiVbMonitorZieleErreichungOTO> aSteigernAufList = new ArrayList<>();
			int bestellungCount = 0;
			BigDecimal zieleErreichungInPercent = null;
			BigDecimal bonusszat = new BigDecimal(0);
			int erreichungColumnIndex = 0;
			boolean istPeriodAktiv = false;


			/////////////////////////////////////////////////////////////////////////
			// Calculate values for periods which is current or past. Do not, calculate
			// future periods
			/////////////////////////////////////////////////////////////////////////

			if (aPeriode.getMonatVon() <= month) {
				istPeriodAktiv = true;
				int periodeTarget = jvzMapForSpecificPeriode.get(aPeriode.getId());

				// Create starting aDatum for period
				Date datumVon = BCsCommonUtils.parseShortDate(
						"1." + aPeriode.getMonatVon() + "." + aJahr,
						BCsCommonConsts.DEFAULT_TIME_ZONE,
						BCsCommonConsts.DEFAULT_LOCALE);

				// Create end of the period
				// Handling of case if we are on end of the year
				int monatBisToUse = aPeriode.getMonatBis() == 12 ? 1 : aPeriode.getMonatBis() + 1;
				int jahrBis = aPeriode.getMonatBis() == 12 ? aJahr + 1 : aJahr;

				Date datumBis = BCsCommonUtils.parseShortDate(
						"1." + monatBisToUse + "." + jahrBis,
						BCsCommonConsts.DEFAULT_TIME_ZONE,
						BCsCommonConsts.DEFAULT_LOCALE);

				// Get bestellung list for specific period
				List<BCiPlanerBestellungOTO> periodeBestellungList = bestellungList.stream()
						.filter(
								bestellung -> datumVon != null && datumBis != null
										&& (bestellung.getBestellungDatum().compareTo(datumBis) < 0
										&& (bestellung.getZulassungDatum() == null || (bestellung.getZulassungDatum() != null
										&& bestellung.getZulassungDatum().compareTo(datumVon) >= 0))
										&& (bestellung.getFakturaDatum() == null && bestellung.getProduktionDatum() == null
										|| ((bestellung.getFakturaDatum() != null && bestellung.getFakturaDatum().compareTo(datumVon) >= 0)
										|| (bestellung.getFakturaDatum() == null && bestellung.getProduktionDatum() != null
										&& bestellung.getProduktionDatum().compareTo(datumVon) >= 0))
								)
								)
						).collect(Collectors.toList());

				// Calculate all values for current periode like steigernAuf values
				bestellungCount = periodeBestellungList.size();

				zieleErreichungInPercent = (new BigDecimal(bestellungCount).multiply(new BigDecimal(100))).divide(
						new BigDecimal(periodeTarget), 2, RoundingMode.DOWN);

				// Get column index and bonusszat erreichung in percent
				for (int i = 0; i < vbErreichungStufeList.size(); i++) {

					// IF Sicherheitsstufe and sicherheitsstufeStatus false then bonus set to 0
					BCcVbErreichungStufeEO vbErreichungStufe = vbErreichungStufeList.get(i);
					if (vbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.SICHERHEITSSTUFE && !sicherheitsstufeStatus) {
						for (BCcVbBonusDefinitionEO bonusDefinition : vbErreichungStufe.getBonusDefinitionList()) {

							/* HPTASK ladislav.nagy 03.10.2019 15:20 Do we realy want to overwrite this read-only EO here ??? Please analyse and discuss with Lada. */
							// bonusDefinition.setBonusProzent(new BigDecimal(0));
						}
					}

					if ((vbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.NORMAL
							|| vbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.SICHERHEITSSTUFE)
							&& (vbErreichungStufe.getProzentVonInklusive().compareTo(zieleErreichungInPercent) < 0
							|| vbErreichungStufe.getProzentVonInklusive().compareTo(zieleErreichungInPercent) == 0)
							&& vbErreichungStufe.getProzentBisExklusive().compareTo(zieleErreichungInPercent) > 0) {
						erreichungColumnIndex = i;
						bonusszat = vbErreichungStufe.getBonusDefinitionList().get(
								finalStufeRowIndex).getBonusProzent();
					}
					else if (vbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.ZU_WENIG
							&& vbErreichungStufe.getProzentBisExklusive().compareTo(zieleErreichungInPercent) > 0) {
						erreichungColumnIndex = i;
					}
					else if (vbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.ZU_VIEL
							&& vbErreichungStufe.getProzentVonInklusive().compareTo(zieleErreichungInPercent) <= 0) {
						erreichungColumnIndex = i;
					}
				}

				// Steigern Auf calculation
				for (int i = erreichungColumnIndex + 1; i < vbErreichungStufeList.size(); i++) {
					BCcVbErreichungStufeEO vbErreichungStufe = vbErreichungStufeList.get(i);
					if (vbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.NORMAL
							|| vbErreichungStufe.getTyp() == BCnVbMonitorPeriodType.SICHERHEITSSTUFE) {

						BigDecimal targetInPercent = vbErreichungStufe.getProzentVonInklusive();
						BigDecimal target = new BigDecimal(periodeTarget).multiply(targetInPercent.divide(new BigDecimal(100), 2, RoundingMode.UP));
						BigDecimal targetToConvert = target.setScale(0, RoundingMode.UP);

						BCiVbMonitorZieleErreichungOTO zieleErreichungOTO = vbMonitorToHelper.fillZieleErreichungOTO(
								new BCcgdVbMonitorZieleErreichungOTO(),
								null,
								vbErreichungStufe.getBonusDefinitionList().get(finalStufeRowIndex).getBonusProzent(),
								zieleErreichungInPercent,
								bestellungCount,
								targetToConvert.intValue() - bestellungCount);

						aSteigernAufList.add(zieleErreichungOTO);
					}
				}

			}

			// Add vb monitor period in period list
			vbMonitorPeriodList.add(vbMonitorToHelper.fillVbMonitorPeriodOTO(
					new BCcgdVbMonitorPeriodOTO(),
					aPeriode,
					istPeriodAktiv,
					aSteigernAufList,
					jvzMapForSpecificPeriode.get(aPeriode.getId()),
					bestellungCount,
					bonusszat,
					zieleErreichungInPercent,
					erreichungColumnIndex));
		}

		return vbMonitorToHelper.fillVbMonitorData(new BCcgdVbMonitorOTO(),
				aJahr,
				jvzVorschlagValue,
				jvz,
				finalStufeRowIndex,
				sicherheitsstufeStatus, vbMonitorPeriodList,
				jvzStufeList,
				vbErreichungStufeList);
	}

	@Override
	public BCigdVbMonitorBrowseOTO resolveVbMonitorBrowseOTO(BCiDataFilterITO<?> aDataFilter) {
		List<BCiVbMonitorBrowseItemOTO> browseItemList = vbMonitorDAO.getVbMonitorBrowseItemList(aDataFilter);
		Long browseItemsCount = vbMonitorDAO.getVbMonitorBrowseTotalCountOfHaendler(aDataFilter);
		return vbMonitorToHelper.fillBaseDataList(new BCcgdVbMonitorBrowseOTO(), browseItemList, browseItemsCount);
	}

	@Override
	public List<Integer> getSupportedJahre() {
		List<BCcVbJahrEO> jahreList = vbMonitorDAO.getVbJahreList();
		return jahreList.stream().map(BCcVbJahrEO::getJahr).collect(Collectors.toList());
	}

	@Override
	public List<BCiVbMonitorBrowseItemOTO> getVbMonitorBrowseItemList(BCiDataFilterITO<?> aDataFilter) {
	 return	vbMonitorDAO.getVbMonitorBrowseItemList(aDataFilter);
	}


}
