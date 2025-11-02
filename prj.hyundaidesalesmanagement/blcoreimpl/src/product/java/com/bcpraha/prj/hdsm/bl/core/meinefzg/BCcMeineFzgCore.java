package com.bcpraha.prj.hdsm.bl.core.meinefzg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgBestellungPhase;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgTagenInterval;
import com.bcpraha.prj.hdsm.bl.core.common.BCiRegionDistrictCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCigdMeineFzgBrowseOTO;
import com.bcpraha.prj.hdsm.dal.dao.meinefzg.BCiMeineFzgDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcMeineFzgCore}
 * </p>
 * <p>
 * Description: Meine Fahrzeuge Core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 05.12.2019 07:23:12
 */
@Service
public class BCcMeineFzgCore implements BCiMeineFzgCore {

	@Autowired
	private BCiMeineFzgDAO meineFzgDAO;

	@Autowired
	private BCiRegionDistrictCore regionDistrictCore;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	@Autowired
	private BCiMeineFzgTOHelper meineFzgTOHelper;

	private List<Long> getIdHaendlerListForBrowseRestrictionWhenDealerIsLoggedIn(int aJahr, Long aCurrentIdHaendler) {

		List<Long> result;
		if (aCurrentIdHaendler != null) {
			result = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(aJahr, aCurrentIdHaendler);
		}
		else {
			result = new ArrayList<>();
		}
		return result;
	}

	@Override
	public BCigdMeineFzgBrowseOTO getBrowseData(BCiDataFilterITO<?> aDataFilter, int aJahr, Long aCurrentIdHaendler) {

		List<Long> restrictedIdHaendlerList = getIdHaendlerListForBrowseRestrictionWhenDealerIsLoggedIn(aJahr, aCurrentIdHaendler);
		List<BCiMeineFzgBrowseItemOTO> meineFzgList = meineFzgDAO.getBrowseItemList(
				aDataFilter,
				restrictedIdHaendlerList,false);
		Long totalCount = this.getBrowseItemListCount(aDataFilter, aJahr, aCurrentIdHaendler);
		return meineFzgTOHelper.fillBrowseOTO(new BCcgdMeineFzgBrowseOTO(), meineFzgList, totalCount);
	}

	@Override
	public List<BCiMeineFzgBrowseItemOTO> getBrowseExportData(BCiDataFilterITO<?> aDataFilter, int aJahr, Long aCurrentIdHaendler) {

		List<Long> restrictedIdHaendlerList = getIdHaendlerListForBrowseRestrictionWhenDealerIsLoggedIn(aJahr, aCurrentIdHaendler);
		List<BCiMeineFzgBrowseItemOTO> meineFzgList = meineFzgDAO.getBrowseItemList(
				aDataFilter,
				restrictedIdHaendlerList,true);

		return meineFzgList;
	}

	@Override
	public Long getBrowseItemListCount(BCiDataFilterITO<?> aDataFilter, int aJahr, Long aCurrentIdHaendler) {
		return meineFzgDAO.getBrowseTotalCountOfItems(
				aDataFilter,
				getIdHaendlerListForBrowseRestrictionWhenDealerIsLoggedIn(aJahr, aCurrentIdHaendler));
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getPossibleValuesTagenInterval() {
		List<BCiKeyValueOTO<String, String>> possibleTagenInterval = new LinkedList<>();
		for (BCnMeineFzgTagenInterval tagenInterval : BCnMeineFzgTagenInterval.values()) {
			BCcgdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
			keyValueOTO.setId(tagenInterval.getItemCode());
			keyValueOTO.setText(tagenInterval.getText());
			possibleTagenInterval.add(keyValueOTO);
		}
		return possibleTagenInterval;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getPossibleValuesBestellungPhase() {
		List<BCiKeyValueOTO<String, String>> possibleTagenInterval = new LinkedList<>();
		for (BCnMeineFzgBestellungPhase bestellungPhase : BCnMeineFzgBestellungPhase.values()) {
			BCcgdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
			keyValueOTO.setId(String.valueOf(bestellungPhase.getItemCode()));
			keyValueOTO.setText(bestellungPhase.getText());
			possibleTagenInterval.add(keyValueOTO);
		}
		return possibleTagenInterval;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getPossibleValuesFor(String aTOPropertyName) {

		String columnName;
		List<BCiKeyValueOTO<String, String>> result = new ArrayList<>();

		if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REGION.equals(aTOPropertyName)) {
			List<BCcRegionEO> availableRegion = regionDistrictCore.getAvailableRegionList();
			availableRegion.forEach(region -> {
				BCcgdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
				keyValueOTO.setId(region.getItemName());
				keyValueOTO.setText(region.getItemName());
				result.add(keyValueOTO);
			});
			return result;

		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.DISTRIKT.equals(aTOPropertyName)) {
			List<BCcDistriktEO> availableDistrikt = regionDistrictCore.getAvailableDistriktList();
			availableDistrikt.forEach(distrikt -> {
				BCcgdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
				keyValueOTO.setId(distrikt.getItemName());
				keyValueOTO.setText(distrikt.getItemName());
				result.add(keyValueOTO);
			});
			return result;

		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_GRUPPE_NAME.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MODELL_GRUPPE_NAME;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_NAME.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MODELL_NAME;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUFTRAGSART.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.AUFTRAGSART;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STATUS_BESTELLUNG.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.STATUS;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.VERKAUFSTYP_CODE;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_NAME.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.VERKAUFSTYP_NAME;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_CODE.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ENDKUNDE_VERKAUFSTYP_CODE;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_NAME.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ENDKUNDE_VERKAUFSTYP_NAME;
		}
		else if (BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_ART.equals(aTOPropertyName)) {
			columnName = BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.KUNDENVERTRAG_ART;
		}
		else {
			return Collections.emptyList();
		}

		List<String> possibleValuesForColumn = meineFzgDAO.getPossibleValuesFor(columnName);
		possibleValuesForColumn.forEach(value -> {
			BCcgdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
			keyValueOTO.setId(value);
			keyValueOTO.setText(value);
			result.add(keyValueOTO);
		});
		return result;
	}

}
